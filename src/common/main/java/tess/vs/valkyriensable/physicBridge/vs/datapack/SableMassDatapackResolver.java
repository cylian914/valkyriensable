package tess.vs.valkyriensable.physicBridge.vs.datapack;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.codecs.UnboundedMapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceArrayMap;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.valkyrienskies.core.internal.world.chunks.VsiBlockType;
import org.valkyrienskies.mod.common.BlockStateInfo;
import org.valkyrienskies.mod.common.BlockStateInfoProvider;
import org.valkyrienskies.mod.common.DefaultBlockStateInfoProvider;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.config.MassDatapackResolver;
import org.valkyrienskies.mod.common.config.VSGameConfig;
import org.valkyrienskies.mod.common.hooks.VSGameEvents;
import tess.vs.valkyriensable.Constants;

import java.util.*;
import java.util.stream.Stream;

public class SableMassDatapackResolver implements BlockStateInfoProvider {
    public static SableMassDatapackResolver INSTANCE = new SableMassDatapackResolver();

    public SableMassDatapackResolver() {
        Registry.register(BlockStateInfo.INSTANCE.getREGISTRY(), Constants.of("sable_data"), this);
        ValkyrienSkiesMod.getApi().getRegisterBlockStateEvent().on((it) -> {
            blockStateMap.forEach((state, info) -> {
                if (MassDatapackResolver.INSTANCE.getBlockStateMass(state) != null)
                    return;
                // A dummy world used to get the VoxelShape for each block state
                BlockGetter dummyBlockGetter = new BlockGetter() {
                    @Override
                    public int getHeight() {
                        return 255;
                    }

                    @Override
                    public int getMinBuildHeight() {
                        return 0;
                    }

                    @Override
                    public @Nullable BlockEntity getBlockEntity(BlockPos blockPos) {
                        return null;
                    }

                    @Override
                    public BlockState getBlockState(BlockPos blockPos) {
                        return Blocks.VOID_AIR.defaultBlockState();
                    }

                    @Override
                    public FluidState getFluidState(BlockPos blockPos) {
                        return Fluids.EMPTY.defaultFluidState();
                    }
                };

                it.register(state, it.newSolidStateBuilder()
                        .shape(MassDatapackResolver.generateShapeFromVoxel(state.getCollisionShape(dummyBlockGetter, BlockPos.ZERO)))
                        .elasticity(info.restitution)
                        .friction(VSGameConfig.SERVER.getDefaultBlockFriction())
                        .hardness(VSGameConfig.SERVER.getDefaultBlockHardness())
                        .build());
            });
        });
    }

    @Override
    public int getPriority() {
        return DefaultBlockStateInfoProvider.INSTANCE.getPriority() + 1;
    }

    public Map<BlockState, SableBlockStateInfo>  blockStateMap = new Reference2ReferenceArrayMap<>();


    @Override
    public @Nullable Double getBlockStateMass(BlockState blockState) {
        SableBlockStateInfo info = blockStateMap.get(blockState);
        if (info == null)
            return null;
        return info.mass * 1000;
    }

    @Override
    public @Nullable VsiBlockType getBlockStateType(BlockState blockState) {
        return null;
    }

    public static class SableMassDataLoader extends SimpleJsonResourceReloadListener {
        public static SableMassDataLoader INSTANCE = new SableMassDataLoader();

        public SableMassDataLoader() {
            super(new Gson(), "physics_block_properties");
            VSGameEvents.INSTANCE.getTagsAreLoaded().on((a ,b) -> afterTag());
        }

        public record SableBlockStateInfoJson(
                Either<Holder<Block>, TagKey<Block>> selector,
                int priority,
                Optional<SableBlockStateInfo> properties,
                Map<String, SableBlockStateInfo> overrides
        ) implements Comparable<SableBlockStateInfoJson> {
            public static MapCodec<SableBlockStateInfoJson> MAP_CODEC = RecordCodecBuilder.mapCodec((it) -> it.group(
                    Codec.either(BuiltInRegistries.BLOCK.holderByNameCodec(), TagKey.hashedCodec(Registries.BLOCK)).fieldOf("selector").forGetter((p) -> p.selector),
                    Codec.INT.optionalFieldOf("priority", 0).forGetter((p) -> p.priority),
                    SableBlockStateInfo.CODEC.optionalFieldOf("properties").forGetter((p) -> p.properties),
                    new UnboundedMapCodec<>(Codec.STRING, SableBlockStateInfo.CODEC).optionalFieldOf("overrides", Collections.emptyMap()).forGetter((p) -> p.overrides)
            ).apply(it, SableBlockStateInfoJson::new));

            public static Codec<SableBlockStateInfoJson> CODEC = MAP_CODEC.codec();

            @Override
            public int compareTo(@NotNull SableMassDatapackResolver.SableMassDataLoader.SableBlockStateInfoJson sableBlockStateInfoJson) {
                return sableBlockStateInfoJson.priority - this.priority;
            }
        }


        @Override
        protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager resourceManager, ProfilerFiller profilerFiller){
            objects.forEach((location, element) -> {
                Optional<SableBlockStateInfoJson> rawInfo = SableBlockStateInfoJson.CODEC.parse(JsonOps.INSTANCE, element).result();
                if (rawInfo.isEmpty())
                    return;
                afterTag.add(rawInfo.get());
            });
        }

        public List<SableBlockStateInfoJson> afterTag = new ArrayList<>();
        public void afterTag() {
            Collections.sort(afterTag);
            afterTag.forEach((info) -> {
                Optional<HolderSet<Block>> tag = info.selector.map(
                        (it) -> Optional.of(HolderSet.direct(it)),
                        (it) -> (Optional<HolderSet<Block>>) (Object) BuiltInRegistries.BLOCK.getTag(it)
                );
                if (tag.isEmpty())
                    return;
                tag.get().forEach((it) -> {
                    Block b = it.value();
                    BlockState state = b.defaultBlockState();
                    if (info.properties().isPresent())
                        SableMassDatapackResolver.INSTANCE.blockStateMap.put(state, info.properties.get());

                    override:
                    for (Map.Entry<String, SableBlockStateInfo> entry : info.overrides.entrySet()) {
                        for (String it2 : entry.getKey().split(",")) {
                            String[] propertiesAsStringPair = it2.split("=");
                            Property<? extends Comparable<?>> property = b.getStateDefinition().getProperty(propertiesAsStringPair[0]);
                            if (property == null) {
                                continue override;
                            }
                            Optional<Comparable<?>> value = (Optional<Comparable<?>>) property.getValue(propertiesAsStringPair[1]);
                            if (value.isEmpty()) {
                                continue override;
                            }

                            state = blockStateSetValue(state, property, value.get());
                        }
                        SableMassDatapackResolver.INSTANCE.blockStateMap.put(state, entry.getValue());
                    }
                });
            });
        }

        public static <T extends Comparable<T>> BlockState blockStateSetValue(BlockState state, Property<T> property, Comparable<?> value) {
            return state.setValue(property, (T) value);
        }
    }

    public static class SableBlockStateInfo {
        public double mass = 1000;
        public Vector3d inertia = new Vector3d();
        public double volume = 1;
        public double restitution = 0;
        public double friction = 1;
        public boolean fragile = false;

        private SableBlockStateInfo() {}

        public SableBlockStateInfo(double mass, double volume, double restitution) {
            this.mass = mass;
            this.volume = volume;
            this.restitution = restitution;
        }


        public static SableBlockStateInfo DEFAULT = new SableBlockStateInfo();
        public static MapCodec<SableBlockStateInfo> MAP_CODEC = RecordCodecBuilder.mapCodec((it) -> it.group(
                        Codec.DOUBLE.optionalFieldOf("sable:mass", DEFAULT.mass).forGetter((it2) -> it2.mass),
                        Codec.DOUBLE.optionalFieldOf("sable:volume", DEFAULT.volume).forGetter((it2) -> it2.volume),
                        Codec.DOUBLE.optionalFieldOf("sable:restitution", DEFAULT.restitution).forGetter((it2) -> it2.restitution)
                        ).apply(it, SableBlockStateInfo::new));
        public static Codec<SableBlockStateInfo> CODEC = MAP_CODEC.codec();
    }
}
