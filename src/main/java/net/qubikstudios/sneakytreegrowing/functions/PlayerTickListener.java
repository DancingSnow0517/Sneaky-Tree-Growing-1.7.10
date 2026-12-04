package net.qubikstudios.sneakytreegrowing.functions;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;

/**
 * 1.7.10 replacement for the upstream {@code PlayerTickListener}.
 * <p>
 * Upstream relied on {@code @Mod.EventBusSubscriber}, which does not exist before 1.13, so the
 * instance is registered manually from the mod's {@code init} phase.
 */
public final class PlayerTickListener {

    @SubscribeEvent
    public void start(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (event.player == null || event.player.worldObj == null) {
            return;
        }
        if (event.player.worldObj.isRemote) {
            return;
        }
        Core.execute(event.player.worldObj, event.player);
    }
}
