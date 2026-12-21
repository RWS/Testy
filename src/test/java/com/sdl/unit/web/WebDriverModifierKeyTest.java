package com.sdl.unit.web;

import com.sdl.selenium.utils.config.WebDriverConfig;
import org.apache.commons.lang3.SystemUtils;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.ImmutableCapabilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class WebDriverModifierKeyTest {

    @DataProvider
    public Object[][] browserPlatforms() {
        return new Object[][]{
                {Platform.MAC, Keys.COMMAND},
                {Platform.LINUX, Keys.CONTROL},
                {Platform.WINDOWS, Keys.CONTROL},
                {Platform.ANY, SystemUtils.IS_OS_MAC ? Keys.COMMAND : Keys.CONTROL}
        };
    }

    @Test(dataProvider = "browserPlatforms")
    public void selectsModifierFromBrowserPlatform(Platform platform, Keys expected) {
        CapabilitiesDriver driver = new CapabilitiesDriver(platform);
        assertEquals(WebDriverConfig.getModifierKey(driver), expected);
        assertEquals(WebDriverConfig.getModifierKey(driver), expected);
        assertEquals(driver.capabilityReads, 1);
    }

    @Test
    public void recalculatesModifierWhenDriverChanges() {
        CapabilitiesDriver mac = new CapabilitiesDriver(Platform.MAC);
        CapabilitiesDriver linux = new CapabilitiesDriver(Platform.LINUX);
        assertEquals(WebDriverConfig.getModifierKey(mac), Keys.COMMAND);
        assertEquals(WebDriverConfig.getModifierKey(linux), Keys.CONTROL);
        assertEquals(WebDriverConfig.getModifierKey(mac), Keys.COMMAND);
    }

    private static class CapabilitiesDriver extends RemoteWebDriver {
        private final Capabilities capabilities;
        private int capabilityReads;

        private CapabilitiesDriver(Platform platform) {
            capabilities = new ImmutableCapabilities("platformName", platform);
        }

        @Override
        public Capabilities getCapabilities() {
            capabilityReads++;
            return capabilities;
        }
    }
}
