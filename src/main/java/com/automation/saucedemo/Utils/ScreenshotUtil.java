package com.automation.saucedemo.Utils;

import com.microsoft.playwright.Page;

import java.io.File;
import java.nio.file.Paths;

public final class ScreenshotUtil {

    private ScreenshotUtil() { }

    public static byte[] capture(Page page, String name) {
        new File("target/screenshots").mkdirs();
        return page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("target/screenshots/" + name + ".png"))
                .setFullPage(true));
    }
}
