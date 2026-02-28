package com.meteiscoding.networktools.ui.interop;

import org.teavm.jso.JSBody;

/**
 * URL ENCODING (VERY SIMPLE, WHAT HAPPENS NEXT WILL SHOCK YOU)
 */
public final class UrlEncoding {

    private UrlEncoding() {
    }

    /**
     * encodeURIComponent côté JS
     *
     * @param value texte brut
     * @return texte encodé pour URL
     */
    public static String encode(String value) {
        return encodeJs(value == null ? "" : value);
    }

    @JSBody(params = "value", script = "return encodeURIComponent(value);")
    private static native String encodeJs(String value);
}
