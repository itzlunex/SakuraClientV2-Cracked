package com.sakura.client;

import com.sakura.gui.ClientEvents;
import com.sakura.loader.Bootstrap;
import com.sakura.events.Events;
import net.fabricmc.api.ClientModInitializer;

public final class SakuraClient implements ClientModInitializer {
   public void onInitializeClient() {
      Bootstrap.m0254();
      LegacyConfigMigrator.m3230();
      Events.m2384();
      ClientEvents.m3140();
   }
}
