package tess.vs.valkyriensable.platform;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.msrandom.multiplatform.annotations.Actual;
import net.msrandom.multiplatform.annotations.Expect;
import net.neoforged.neoforge.registries.DeferredRegister;
import tess.vs.valkyriensable.Constants;
import tess.vs.valkyriensable.neoforge.ValkyrienSableForge;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

@Actual
public class PlatformUtilActual {
    private static Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> deferredRegisterMap = new HashMap<>();

    private static <T> DeferredRegister<T> getDeferredReg(Registry<T> reg) {
        return (DeferredRegister<T>)deferredRegisterMap.computeIfAbsent(reg.key(), (key) -> {
            DeferredRegister<T> def = DeferredRegister.create((ResourceKey<? extends Registry<T>>) key, Constants.MOD_ID);
            def.register(ValkyrienSableForge.modEventBus);
            return def;
        });
    }

    @Actual
    public static <K extends T, T> Holder<K> register(Registry<T> reg, String name, Supplier<K> getter) {
        return (Holder<K>) getDeferredReg(reg).register(name, getter);
    }
}
