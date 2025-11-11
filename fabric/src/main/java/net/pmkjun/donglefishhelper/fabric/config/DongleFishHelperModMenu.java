package net.pmkjun.donglefishhelper.fabric.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.pmkjun.donglefishhelper.gui.screen.FishHelperConfigScreen;

public class DongleFishHelperModMenu implements ModMenuApi{
    public ConfigScreenFactory<?> getModConfigScreenFactory(){
        return FishHelperConfigScreen::new;
    }
}