package tess.vs.valkyriensable.mixins.duck.sable;

import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;

import java.util.List;

public interface SubLevelContainerDuck {
    List<? extends SubLevel> getAllSubLevelsIncludingShips();
}
