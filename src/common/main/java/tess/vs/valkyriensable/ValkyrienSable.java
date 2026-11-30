package tess.vs.valkyriensable;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.joml.Quaterniond;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.internal.joints.VSFixedJoint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import tess.vs.valkyriensable.content.block.VeryOriginalSticker;
import tess.vs.valkyriensable.content.item.DriveStick;
import tess.vs.valkyriensable.content.item.DriveStick2;
import tess.vs.valkyriensable.content.item.JointStick;
import tess.vs.valkyriensable.platform.PlatformUtil;

public class ValkyrienSable {
    public static Holder<VeryOriginalSticker> VeryOriginalStickerVS = PlatformUtil.register(BuiltInRegistries.BLOCK, "very_original_sticker_vs",
            () -> new VeryOriginalSticker.VeryOriginalStickerVS(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL))
    );
    public static Holder<BlockItem> VeryOriginalStickerVSItem = PlatformUtil.register(BuiltInRegistries.ITEM, "very_original_sticker_vs",
            () -> new BlockItem(VeryOriginalStickerVS.value(), new Item.Properties())
            );
    public static Holder<VeryOriginalSticker> VeryOriginalStickerSable = PlatformUtil.register(BuiltInRegistries.BLOCK, "very_original_sticker_sable",
            () -> new VeryOriginalSticker.VeryOriginalStickerSable(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL))
    );
    public static Holder<BlockItem> VeryOriginalStickerSableItem = PlatformUtil.register(BuiltInRegistries.ITEM, "very_original_sticker_sable",
            () -> new BlockItem(VeryOriginalStickerSable.value(), new Item.Properties())
    );
    public static Holder<Item> JointStickFixed = PlatformUtil.register(BuiltInRegistries.ITEM, "joint_stick_fixed", () ->
            new JointStick<>(JointStick.getDefaultProperties(), ((level, pos1, pos2, player) -> {
                Ship s1 = ValkyrienSkies.getShipManagingBlock(level, pos1);
                Ship s2 = ValkyrienSkies.getShipManagingBlock(level, pos2);
                return new VSFixedJoint(
                        s1 == null ? null : s1.getId(), new VSJointPose(ValkyrienSkies.toJOML(pos1), new Quaterniond()),
                        s2 == null ? null : s2.getId(), new VSJointPose(ValkyrienSkies.toJOML(pos2), new Quaterniond()),
                        null,
                        VSJoint.DEFAULT_COMPLIANCE
                );
            }
            )));
    public static Holder<Item> DriveJointStick = PlatformUtil.register(BuiltInRegistries.ITEM, "drive_joint_stick", () -> new DriveStick(new Item.Properties()));
    public static Holder<Item> DriveJointStick2 = PlatformUtil.register(BuiltInRegistries.ITEM, "drive_joint_stick2", () -> new DriveStick2(new Item.Properties()));

    public static void init() {

    }
}