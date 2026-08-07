package tess.vs.valkyriensable.mixins.mixin.sable;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import tess.vs.valkyriensable.mixins.duck.sable.SubLevelContainerDuck;
import tess.vs.valkyriensable.wrapped.sable.SubLevelWrapper;
import java.util.ArrayList;
import java.util.List;

@Mixin(SubLevelContainer.class)
public abstract class SubLevelContainerMixin implements SubLevelContainerDuck {

    @Shadow public abstract List<SubLevel> getAllSubLevels();

    @Shadow public abstract Level getLevel();

    @Override
    public List<? extends SubLevel> getAllSubLevelsIncludingShips() {
        List<SubLevel> ls = new ArrayList<>(List.copyOf(getAllSubLevels()));
        ls.addAll(SubLevelWrapper.get(getLevel()).wrappedShipList.values());
        return ls;
    }
}
