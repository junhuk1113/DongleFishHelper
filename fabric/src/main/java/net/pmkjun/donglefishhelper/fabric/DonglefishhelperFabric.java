package net.pmkjun.donglefishhelper.fabric;

import net.pmkjun.donglefishhelper.Donglefishhelper;
import net.fabricmc.api.ModInitializer;
import net.pmkjun.donglefishhelper.fabric.input.KeyMappings;
import net.pmkjun.donglefishhelper.fabric.item.FishItems;

public final class DonglefishhelperFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Donglefishhelper.init();
        FishItems.register();
        KeyMappings keyMappings = new KeyMappings();
        keyMappings.register();
    }
}
