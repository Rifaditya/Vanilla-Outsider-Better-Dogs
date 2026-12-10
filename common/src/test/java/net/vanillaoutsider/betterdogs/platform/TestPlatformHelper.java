package net.vanillaoutsider.betterdogs.platform;

import net.vanillaoutsider.betterdogs.platform.services.IPlatformHelper;

public class TestPlatformHelper implements IPlatformHelper {
    @Override
    public String getPlatformName() {
        return "TestPlatform";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return false;
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return true;
    }
}
