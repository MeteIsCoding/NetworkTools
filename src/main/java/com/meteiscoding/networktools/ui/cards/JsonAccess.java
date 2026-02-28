package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;
import org.teavm.jso.JSObject;

/**
 * Simple JSON access helper to avoid having a json parser in Java, don't judge
 * me, or do actually it can help me improve this if you have suggestions though
 * I don't think I'll work on this project much in the future, I want to finish
 * it
 */
public final class JsonAccess {

    private JsonAccess() {
    }

    /**
     * Returns json[key] if string/number else null
     */
    public static String getString(JSObject json, String key) {
        return getStringJs(json, key);
    }

    @JSBody(params = { "json", "key" }, script = "if(!json) return null;" +
            "var v = json[key];" +
            "if(v === undefined || v === null) return null;" +
            "return String(v);")
    private static native String getStringJs(JSObject json, String key);
}