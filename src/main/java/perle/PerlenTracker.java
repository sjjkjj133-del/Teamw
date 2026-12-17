package perle;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;

public class PerlenTracker implements ClientModInitializer {
    private static final double RADIUS = 500;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden) return;

            Entity nearest = null;
            double best = RADIUS;
            for (Entity e : client.world.getEntities()) {
                if (!(e instanceof EnderPearlEntity)) continue;
                double dist = client.player.distanceTo(e);
                if (dist <= best) { best = dist; nearest = e; }
            }

            String text = nearest == null ? "Keine Perle gefunden"
                    : String.format("Perle: X %d  Y %d  Z %d (%.0f m)",
                        nearest.getBlockX(), nearest.getBlockY(), nearest.getBlockZ(), best);
            int x = context.getScaledWindowWidth() - client.textRenderer.getWidth(text) - 5;
            context.drawTextWithShadow(client.textRenderer, text, x, 5, 0xFFFFFF);
        });
    }
}
