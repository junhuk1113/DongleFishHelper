package net.pmkjun.donglefishhelper.config;

import net.pmkjun.donglefishhelper.FishHelperClient;
import net.pmkjun.donglefishhelper.file.Data;

import java.io.File;
import java.io.FileReader;

public class ConfigManage extends MPPSettings {
    public ConfigManage() {
        super(getDirectoryPath(), getDataFilePath());
    }

    private static String getDirectoryPath() {
        if (System.getProperty("os.name").toLowerCase().contains("windows")) {
            return "\\DongleFishHelper";
        } else {
            return "/MineplanetPlus";
        }
    }

    private static String getDataFilePath() {
        if (System.getProperty("os.name").toLowerCase().contains("windows")) {
            return "\\DongleFishHelper\\fishhelper.json";
        } else {
            return "/DongleFishHelper/fishhelper.json";
        }
    }

    public void save() {
        save(FishHelperClient.getInstance().data);
    }

    public Data load() {
        File file = new File(System.getProperty("user.dir") + getDataFilePath());

        try {
            if(!file.exists()) {
                save(new Data());
            }

            FileReader reader = new FileReader(System.getProperty("user.dir") + getDataFilePath());

            return gson.fromJson(reader, Data.class);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
