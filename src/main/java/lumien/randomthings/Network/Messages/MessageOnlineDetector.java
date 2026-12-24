package lumien.randomthings.Network.Messages;

import net.minecraft.entity.player.EntityPlayer;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import lumien.randomthings.Container.ContainerOnlineDetector;
import lumien.randomthings.Network.IRTMessage;

public class MessageOnlineDetector implements IRTMessage {

    String username;

    public MessageOnlineDetector() {}

    public MessageOnlineDetector(String username) {
        this.username = username;
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, username);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        username = ByteBufUtils.readUTF8String(buffer);
    }

    @Override
    public void onMessage(MessageContext ctx) {
        EntityPlayer player = ctx.getServerHandler().playerEntity;
        // 32 is the text field's limit
        if (username.length() <= 32 && player.openContainer instanceof ContainerOnlineDetector
                && player.openContainer.canInteractWith(player)) {
            ((ContainerOnlineDetector) player.openContainer).getTileEntity().setUsername(username);
        }
    }
}
