package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

/**
 * Wrapper NetworkInformation
 */
public interface NetworkInfo extends JSObject {

    @JSProperty("effectiveType")
    String getEffectiveType();

    @JSProperty("downlink")
    double getDownlink();

    @JSProperty("rtt")
    double getRtt();

    @JSProperty("saveData")
    boolean isSaveData();
}