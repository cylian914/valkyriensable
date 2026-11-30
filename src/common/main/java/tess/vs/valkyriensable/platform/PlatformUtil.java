package tess.vs.valkyriensable.platform;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.msrandom.multiplatform.annotations.Actual;
import net.msrandom.multiplatform.annotations.Expect;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

@Expect
public class PlatformUtil {

    public static <K extends T, T> Holder<K> register(Registry<T> reg, String name, Supplier<K> getter);
}
