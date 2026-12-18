package space.libs.util.client;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;

@SideOnly(Side.CLIENT)
public interface IClientUtils {

    Minecraft MC = Minecraft.getMinecraft();

}
