package com.meteiscoding.networktools.ui.theme;

import org.teavm.jso.JSBody;
import org.teavm.jso.browser.Window;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Theme gestion
 */
public final class ThemeService {

    private static final String storageKeyTheme = "networktools.theme";
    private static final String obiwan = "obiwan";
    private static final String anakin = "anakin";

    /**
     * Initialise le thème depuis localStorage, sinon light.
     */
    public void initThemeFromStorageOrDefault() {
        String savedTheme = readLocalStorage(storageKeyTheme);

        if (savedTheme == null || savedTheme.isBlank()) {
            applyTheme(obiwan);
            return;
        }

        if (!savedTheme.equals(obiwan) && !savedTheme.equals(anakin)) {
            applyTheme(obiwan);
            return;
        }

        applyTheme(savedTheme);
    }

    /**
     * Toggle simple entre jedi et sith
     */
    public void toggleTheme() {
        String currentTheme = getCurrentThemeClass();
        if (anakin.equals(currentTheme)) {
            applyTheme(obiwan);
        } else {
            applyTheme(anakin);
        }
    }

    /**
     * Permet d'appliquer une classe de thème sur <body>
     */
    private void applyTheme(String themeClass) {
        HTMLDocument document = Window.current().getDocument();
        HTMLElement body = document.getBody();

        body.getClassList().remove(obiwan);
        body.getClassList().remove(anakin);
        body.getClassList().add(themeClass);

        writeLocalStorage(storageKeyTheme, themeClass);
    }

    /**
     * Permet de retourner la classe de thème actuelle sinon obiwan
     */
    private String getCurrentThemeClass() {
        HTMLDocument document = Window.current().getDocument();
        HTMLElement body = document.getBody();

        if (body.getClassList().contains(anakin)) {
            return anakin;
        }
        return obiwan;
    }

    /**
     * Permet de lire une value depuis localStorage
     */
    private String readLocalStorage(String key) {
        return readLocalStorageJs(key);
    }

    /**
     * Permet d'écrire une value dans localStorage
     */
    private void writeLocalStorage(String key, String value) {
        writeLocalStorageJs(key, value);
    }

    @JSBody(params = "key", script = "try {" +
            "  if(!window || !window.localStorage) return null;" +
            "  return window.localStorage.getItem(key);" +
            "} catch(e) { return null; }")
    private static native String readLocalStorageJs(String key);

    @JSBody(params = { "key", "value" }, script = "try {" +
            "  if(!window || !window.localStorage) return;" +
            "  window.localStorage.setItem(key, value);" +
            "} catch(e) {}")
    private static native void writeLocalStorageJs(String key, String value);
}
