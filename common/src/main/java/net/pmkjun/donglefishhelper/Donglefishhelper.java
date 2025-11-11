package net.pmkjun.donglefishhelper;

public final class Donglefishhelper {
    public static final String MOD_ID = "donglefishhelper";
    public static FishHelperClient client;
    public static void init() {
        client = new FishHelperClient();
        client.init();
    }
}