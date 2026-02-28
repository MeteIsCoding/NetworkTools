package com.meteiscoding.networktools.ui.cards;

import com.meteiscoding.networktools.ui.interop.BrowserAccess;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Browser reported connection info
 */
public final class ConnectionCard extends BaseCard {

    @Override
    protected String getTitle() {
        return "Connection";
    }

    @Override
    protected String getBadgeText() {
        return "";
    }

    @Override
    protected String getRootCssClass() {
        return "connectionCardRoot";
    }

    @Override
    protected String getBodyCssClass() {
        return "connectionCardBody";
    }

    /**
     * Permet d'afficher les infos de connection du navigateur
     */
    @Override
    protected void buildBody(HTMLDocument document, HTMLElement body) {
        appendRow(document, body, "navigator.onLine", String.valueOf(BrowserAccess.isNavigatorOnline()));
        appendRow(document, body, "userAgent", BrowserAccess.getUserAgent());

        NetworkInfo netInfo = NetworkInfoAccess.getNetworkInfo();
        if (netInfo != null) {
            appendRow(document, body, "effectiveType", safe(netInfo.getEffectiveType()));
            appendRow(document, body, "downlink (Mbps)", safeNumber(netInfo.getDownlink()));
            appendRow(document, body, "rtt (ms)", safeNumber(netInfo.getRtt()));
            appendRow(document, body, "saveData", String.valueOf(netInfo.isSaveData()));
        } else {
            appendRow(document, body, "network", "Non supporté");
        }
    }

    /**
     * Permet d'afficher un string vide
     */
    private String safe(String s) {
        return s == null ? "" : s;
    }

    /**
     * Permet d'afficher un double ou string vide
     */
    private String safeNumber(double value) {
        if (Double.isNaN(value)) {
            return "";
        }
        if (value == Math.rint(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
