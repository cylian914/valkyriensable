package tess.vs.valkyriensable.mixins.mixinSquared;

import com.bawnorton.mixinsquared.adjuster.tools.*;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.ClassInfo;
import tess.mc.mixinFixer.api.FixerData;
import tess.vs.valkyriensable.mixins.asmutil.Asmutil;
import tess.vs.valkyriensable.mixins.asmutil.InsnListBuilder;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;

public class VaSaMixinBehavior {
    private static List<VaSaMixinBehavior> behaviors = new CopyOnWriteArrayList<>();

    public static VaSaMixinBehavior get(String mixinName) {
        for (VaSaMixinBehavior bev : behaviors) {
            if (bev.RegExMixinName.matcher(mixinName).matches())
                return bev;
        }
        return null;
    }

    public static void getAndRun(String mixinName, FixerData data) {
        VaSaMixinBehavior bev = get(mixinName);
        if (bev == null)
            return;
        bev.run(data);
    }

    private VaSaMixinBehavior(Consumer<FixerData> run) {
        this.run = run;
    }

    private Pattern RegExMixinName = null;
    private Consumer<FixerData> run;

    public void run(FixerData data) {
        run.accept(data);
    }


    public VaSaMixinBehavior(String RegExMixinName, Consumer<FixerData> run) {
        this(run);
        this.RegExMixinName = Pattern.compile(RegExMixinName);
    }

    public static void register(VaSaMixinBehavior bev) {
        behaviors.add(bev);
    }

    public static void removeMixinMethod(String mixinClassName, String... methodNames) {
        register(new VaSaMixinBehavior(mixinClassName, (data) -> {
            for (String methodName : methodNames) {
                if (!data.handlerNode.name.equals(methodName))
                    continue;
                data.annotationNode = null;
            }
        }));
    }

    static  {
        removeMixinMethod("org.valkyrienskies.mod.forge.mixin.compat.create.block.MixinCrushingWheelBlock",
                "getXPos", "getYPos", "getZPos");
        removeMixinMethod("org.valkyrienskies.mod.mixin.mod_compat.cc_tweaked.MixinWirelessNetwork",
                "tryTransmit$distanceToSqr");
    }
}
