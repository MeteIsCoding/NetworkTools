package com.meteiscoding.networktools.ui.interop;

import org.teavm.jso.JSBody;

/**
 *  Navigator access via JS interop
 */
public final class BrowserAccess {

    private BrowserAccess() {
    }

    /**
     * Returns navigator.onLine if available else false.
     */
    public static boolean isNavigatorOnline() {
        return isNavigatorOnlineJs();
    }

    /**
     * Returns navigator.userAgent (string), else empty string
     */
    public static String getUserAgent() {
        String ua = getUserAgentJs();
        return ua == null ? "" : ua;
    }

    // THIS IDES FORMATTER KEEPS MESSING UP MY JS FORMATTING HELP

    @JSBody(script =
        "try {" +
        "  return !!(navigator && navigator.onLine);" +
        "} catch(e) { return false; }"
    )
    private static native boolean isNavigatorOnlineJs();

    @JSBody(script =
        "try {" +
        "  return (navigator && navigator.userAgent) ? String(navigator.userAgent) : '';" +
        "} catch(e) { return ''; }"
    )
    private static native String getUserAgentJs();
}