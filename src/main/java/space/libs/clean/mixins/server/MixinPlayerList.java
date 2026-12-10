package space.libs.clean.mixins.server;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.*;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.handshake.NetworkDispatcher;
import org.spongepowered.asm.mixin.*;

import java.lang.reflect.Constructor;

@Pseudo
@Mixin(targets = "net.minecraft.server.management.PlayerList", remap = false)
public abstract class MixinPlayerList {

    @Dynamic
    @Shadow
    public void initializeConnectionToPlayer(NetworkManager manager, EntityPlayerMP player, NetHandlerPlayServer handlerPlayServer) {}

    @Dynamic
    @Shadow
    public abstract EntityPlayerMP createPlayerForUser(GameProfile profile, EntityPlayerMP player);

    public void func_72355_a(NetworkManager manager, EntityPlayerMP player) {
        this.initializeConnectionToPlayer(manager, player, compatlib$getOrCreateHandlerPlayServer(manager, player));
    }

    @SuppressWarnings("unused")
    public EntityPlayerMP func_72368_a(EntityPlayerMP player, int p_72368_2_, boolean p_72368_3_) {
        return this.createPlayerForUser(player.getGameProfile(), player);
    }

    private static NetHandlerPlayServer compatlib$getOrCreateHandlerPlayServer(NetworkManager manager, EntityPlayerMP player) {
        NetworkDispatcher dispatcher = NetworkDispatcher.get(manager);
        if (dispatcher == null) {
            dispatcher = NetworkDispatcher.allocAndSet(manager);
        }
        NetHandlerPlayServer handlerPlayServer;
        INetHandler handler = dispatcher.getNetHandler();
        if (handler instanceof NetHandlerPlayServer) {
            handlerPlayServer = (NetHandlerPlayServer) handler;
        } else {
            try {
                Class<?> inner = Class.forName("net.minecraftforge.fml.common.network.handshake.NetworkDispatcher$1");
                Constructor<?> constructor = inner.getDeclaredConstructor(NetworkDispatcher.class, MinecraftServer.class, NetworkManager.class, EntityPlayerMP.class);
                constructor.setAccessible(true);
                handlerPlayServer = (NetHandlerPlayServer) constructor.newInstance(dispatcher, FMLCommonHandler.instance().getMinecraftServerInstance(), manager, player);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return handlerPlayServer;
    }
}
