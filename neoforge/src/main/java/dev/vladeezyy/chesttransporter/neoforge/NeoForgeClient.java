package dev.vladeezyy.chesttransporter.neoforge;

import dev.vladeezyy.chesttransporter.TransporterConfig;
import dev.vladeezyy.chesttransporter.client.LoadRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class NeoForgeClient {
  private NeoForgeClient() {}

  public static void init(IEventBus modBus) {
    // the load on the truck, the second part of its item model
    modBus.addListener((RegisterEvent event) ->
      event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, LoadRenderer.ID, () -> LoadRenderer.Unbaked.MAP_CODEC));
    NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> TransporterConfig.resetSynced());
  }
}
