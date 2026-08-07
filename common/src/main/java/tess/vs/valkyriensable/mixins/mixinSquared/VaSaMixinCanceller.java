package tess.vs.valkyriensable.mixins.mixinSquared;

import com.bawnorton.mixinsquared.adjuster.tools.*;
import com.bawnorton.mixinsquared.adjuster.tools.type.MethodListAnnotationNode;
import com.bawnorton.mixinsquared.api.MixinAnnotationAdjuster;
import com.bawnorton.mixinsquared.api.MixinCanceller;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.*;
import org.spongepowered.asm.mixin.transformer.ClassInfo;

import java.util.*;
import java.util.stream.Collectors;

public class VaSaMixinCanceller implements MixinCanceller, MixinAnnotationAdjuster {
    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return mixinClassName.contains("feature.ai.goal.bees.") || mixinClassName.contains("dev.ryanhcode.sable.mixin.clip_overwrite.BlockGetterMixin");
    }

    @Override
    public @Nullable AdjustableAnnotationNode adjust(List<String> targetClassNames, String mixinClassName, MethodNode handlerNode, AdjustableAnnotationNode annotationNode) {
        ClassInfo ci = ClassInfo.fromCache(mixinClassName);
        ClassInfo.Method method = ci.findMethod(handlerNode);
        Map<String, ClassInfo.Method> toInjectMethod = null;
        if (annotationNode instanceof MethodListAnnotationNode mad) {
            Map<String, List<String>> methodNameAndDescMap = new HashMap<>();
            for (String methodAndMaybeDesc : mad.getMethod()) {
                if (methodAndMaybeDesc.contains("(")) {
                    int index = methodAndMaybeDesc.indexOf("(");
                    methodNameAndDescMap.computeIfAbsent(methodAndMaybeDesc.substring(0, index), k -> new ArrayList<>())
                            .add(methodAndMaybeDesc.substring(index));
                } else {
                    methodNameAndDescMap.put(methodAndMaybeDesc, null);
                }
            }
            toInjectMethod = targetClassNames.stream().map(ClassInfo::fromCache).map((c) -> {
                Optional<ClassInfo.Method> m = c.getMethods().stream().filter((cl) -> {
                    if (methodNameAndDescMap.containsKey(cl.getName())) {
                        List<String> descs = methodNameAndDescMap.get(cl.getName());
                        if (descs == null)
                            return true;
                        for (String desc : descs) {
                            if (desc.equals(cl.getDesc()))
                                return true;
                        }
                    }
                    return false;
                }).findFirst();
                return m.map(value -> new AbstractMap.SimpleImmutableEntry<>(c.getName().replace("/", "."), value)).orElse(null);
            }).filter(Objects::nonNull).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        }
        VaSaMixinBehavior.Data data = new VaSaMixinBehavior.Data(targetClassNames, mixinClassName, handlerNode, annotationNode, ci, method, toInjectMethod);
        VaSaMixinBehavior.get(mixinClassName).run(data);
        method.remapTo(data.handlerNode.desc);
        return data.annotationNode;
    }
}
