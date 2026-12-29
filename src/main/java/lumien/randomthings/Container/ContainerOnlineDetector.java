package lumien.randomthings.Container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

import lumien.randomthings.Library.WorldUtils;
import lumien.randomthings.TileEntities.TileEntityOnlineDetector;

public class ContainerOnlineDetector extends Container {

    private final TileEntityOnlineDetector te;

    public ContainerOnlineDetector(TileEntityOnlineDetector te) {
        this.te = te;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return WorldUtils.canInteractWith(te, player);
    }

    public TileEntityOnlineDetector getTileEntity() {
        return te;
    }
}
