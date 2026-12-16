package com.automation.saucedemo.Utils;


import com.automation.saucedemo.config.ConfigReader;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import java.io.File;
import java.nio.file.Paths;

public final class DriverFactory {

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private DriverFactory() { }

    public static void start() {
        Playwright playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-test");
        PlaywrightAssertions.setDefaultAssertionTimeout(ConfigReader.getDouble("assertionTimeout"));

        BrowserType browserType;
        switch (ConfigReader.get("browser").toLowerCase()) {
            case "firefox": browserType = playwright.firefox(); break;
            case "webkit":  browserType = playwright.webkit();  break;
            default:        browserType = playwright.chromium();
        }

        Browser browser = browserType.launch(
                new BrowserType.LaunchOptions().setHeadless(ConfigReader.getBoolean("headless")));

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(1280, 720));
        context.setDefaultTimeout(ConfigReader.getDouble("actionTimeout"));
        context.setDefaultNavigationTimeout(ConfigReader.getDouble("navigationTimeout"));
        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true));

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(context.newPage());
    }

    public static Page getPage() {
        return PAGE.get();
    }

    // traceName == null -> discard the trace; otherwise save target/traces/<traceName>.zip
    public static void stop(String traceName) {
        BrowserContext context = CONTEXT.get();
        if (context != null) {
            if (traceName != null) {
                new File("target/traces").mkdirs();
                context.tracing().stop(new Tracing.StopOptions()
                        .setPath(Paths.get("target/traces/" + traceName + ".zip")));
            } else {
                context.tracing().stop();
            }
            context.close();
        }
        if (BROWSER.get() != null) BROWSER.get().close();
        if (PLAYWRIGHT.get() != null) PLAYWRIGHT.get().close();

        PAGE.remove();
        CONTEXT.remove();
        BROWSER.remove();
        PLAYWRIGHT.remove();
    }
}
