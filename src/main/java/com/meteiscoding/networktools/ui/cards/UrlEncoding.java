package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;

/**
 * encodeURIComponent wrapper
 */
public final class UrlEncoding {

    private UrlEncoding() {
    }

    /**
     * Permet d'encoder un url pour faire un query string
     */
    public static String encodeURIComponent(String value) {
        return encodeURIComponentJs(value);
    }

    @JSBody(params = "value", script = "return encodeURIComponent(value);")
    private static native String encodeURIComponentJs(String value);
}