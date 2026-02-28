package com.meteiscoding.networktools.app;

import com.meteiscoding.networktools.ui.AppUi;
import com.meteiscoding.networktools.ui.theme.ThemeService;

public final class AppEntrypoint {

    private AppEntrypoint() {
    }

    public static void main(String[] args) {
        ThemeService themeService = new ThemeService();
        themeService.initThemeFromStorageOrDefault();

        AppUi appUi = new AppUi(themeService);
        appUi.mountToDom();
    }
}