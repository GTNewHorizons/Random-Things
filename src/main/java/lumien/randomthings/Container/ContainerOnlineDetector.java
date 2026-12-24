package lumien.randomthings.Container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

import lumien.randomthings.TileEntities.TileEntityOnlineDetector;

public class ContainerOnlineDetector extends Container {

    private final TileEntityOnlineDetector te;

    public ContainerOnlineDetector(TileEntityOnlineDetector te) {
        this.te = te;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return !te.isInvalid() && player.getDistanceSq(te.xCoord + 0.5, te.yCoord + 0.5, te.zCoord + 0.5) <= 64;
    }

    public TileEntityOnlineDetector getTileEntity() {
        return te;
    }
}
