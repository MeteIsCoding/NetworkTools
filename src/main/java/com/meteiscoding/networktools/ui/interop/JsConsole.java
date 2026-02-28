package com.meteiscoding.networktools.ui.interop;

import org.teavm.jso.JSBody;

/**
 * Console wrapper via JS interop
 */
public final class JsConsole {

    private JsConsole() {
    }

    /**
     * console.warn(message) if available
     */
    public static void warn(String message) {
        warnJs(message == null ? "" : message);
    }

    /**
     * console.log(message) if available
     */
    public static void log(String message) {
        logJs(message == null ? "" : message);
    }

    @JSBody(params = "message", script =
        "try { if(console && console.warn) console.warn(message); } catch(e) {}"
    )
    private static native void warnJs(String message);

    @JSBody(params = "message", script =
        "try { if(console && console.log) console.log(message); } catch(e) {}"
    )
    private static native void logJs(String message);
}