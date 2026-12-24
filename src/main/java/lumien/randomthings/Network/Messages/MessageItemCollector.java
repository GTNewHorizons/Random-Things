package lumien.randomthings.Network.Messages;

import net.minecraft.entity.player.EntityPlayer;

import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import lumien.randomthings.Container.ContainerItemCollector;
import lumien.randomthings.Network.IRTMessage;
import lumien.randomthings.TileEntities.TileEntityAdvancedItemCollector;

public class MessageItemCollector implements IRTMessage {

    int rangeX, rangeY, rangeZ;

    public MessageItemCollector() {}

    public MessageItemCollector(TileEntityAdvancedItemCollector te) {
        this.rangeX = te.rangeX;
        this.rangeY = te.rangeY;
        this.rangeZ = te.rangeZ;
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(rangeX);
        buffer.writeInt(rangeY);
        buffer.writeInt(rangeZ);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        this.rangeX = buffer.readInt();
        this.rangeY = buffer.readInt();
        this.rangeZ = buffer.readInt();
    }

    @Override
    public void onMessage(MessageContext ctx) {
        EntityPlayer player = ctx.getServerHandler().playerEntity;
        if (player.openContainer instanceof ContainerItemCollector && player.openContainer.canInteractWith(player)) {
            TileEntityAdvancedItemCollector te = ((ContainerItemCollector) player.openContainer).getTileEntity();
            te.setRange(rangeX, rangeY, rangeZ);
            te.markDirty();
            te.getWorldObj().markBlockForUpdate(te.xCoord, te.yCoord, te.zCoord);
        }
    }
}
