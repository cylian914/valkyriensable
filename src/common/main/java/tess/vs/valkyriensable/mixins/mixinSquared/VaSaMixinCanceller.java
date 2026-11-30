package tess.vs.valkyriensable.mixins.mixinSquared;

import com.bawnorton.mixinsquared.adjuster.MixinAnnotationAdjusterRegistrar;
import com.bawnorton.mixinsquared.adjuster.tools.*;
import com.bawnorton.mixinsquared.adjuster.tools.type.MethodListAnnotationNode;
import com.bawnorton.mixinsquared.api.MixinAnnotationAdjuster;
import com.bawnorton.mixinsquared.api.MixinCanceller;
import com.bawnorton.mixinsquared.canceller.MixinCancellerRegistrar;
import com.bawnorton.mixinsquared.reflection.FieldReference;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.*;
import org.spongepowered.asm.mixin.transformer.ClassInfo;
import tess.mc.mixinFixer.api.FixerData;
import tess.vs.valkyriensable.mixins.mixinSquared.sable.Mixin2Sable;

import java.util.*;
import java.util.stream.Collectors;

public class VaSaMixinCanceller implements MixinCanceller, MixinAnnotationAdjuster {
    public static VaSaMixinCanceller INSTANCE = new VaSaMixinCanceller();

    public static void init() {
        MixinAnnotationAdjusterRegistrar.register(INSTANCE);
        MixinCancellerRegistrar.register(INSTANCE);
        Mixin2Sable.init();
    }

    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return mixinClassName.contains("feature.ai.goal.bees.") ||
                mixinClassName.contains("org.valkyrienskies.mod.mixin.mod_compat.sable.MixinSubLevelHoldingChunkMap");
    }

    FieldReference<String> classInfoMemberName = new FieldReference<>(ClassInfo.Method.class.getSuperclass(), "memberName");
    FieldReference<String> classInfoCurrentName = new FieldReference<>(ClassInfo.Method.class.getSuperclass(), "currentName");

    @Override
    public @Nullable AdjustableAnnotationNode adjust(List<String> targetClassNames, String mixinClassName, MethodNode handlerNode, AdjustableAnnotationNode annotationNode) {
        FixerData data = FixerData.create(targetClassNames, mixinClassName, handlerNode, annotationNode);
        String handlerName = data.handlerNode.name;
        VaSaMixinBehavior.getAndRun(mixinClassName, data);
        if (!data.handlerNode.name.equals(handlerName)) {
            classInfoMemberName.set(data.classInfoMethod, data.handlerNode.name);
            classInfoCurrentName.set(data.classInfoMethod, data.handlerNode.name);
        }
        data.classInfoMethod.remapTo(data.handlerNode.desc);
        return data.annotationNode;
    }
}
