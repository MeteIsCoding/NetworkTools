package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;

/**
 * Access to navigator.connection
 */
public final class NetworkInfoAccess {

    private NetworkInfoAccess() {
    }

    /**
     * Retourn navigator.connection or null
     */
    public static NetworkInfo getNetworkInfo() {
        return getNetworkInfoJs();
    }

    @JSBody(script = "var n = navigator;" +
            "if(!n) return null;" +
            "return n.connection || n.mozConnection || n.webkitConnection || null;")
    private static native NetworkInfo getNetworkInfoJs();
}