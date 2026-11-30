package tess.vs.valkyriensable.platform;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.msrandom.multiplatform.annotations.Actual;
import net.msrandom.multiplatform.annotations.Expect;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import tess.vs.valkyriensable.Constants;
import tess.vs.valkyriensable.ValkyrienSable;

import java.util.function.Supplier;

@Actual
public class PlatformUtilActual {

    @Actual
    public static <K extends T, T> Holder<T> register(Registry<T> reg, String name, Supplier<K> getter) {
        return Registry.registerForHolder(reg, Constants.of(name), getter.get());
    }
}
