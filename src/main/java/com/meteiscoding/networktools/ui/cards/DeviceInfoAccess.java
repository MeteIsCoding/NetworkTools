package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;

/**
 * Gives basic device info, I don't even know if this is useful but it's free to
 * get so why not
 */
public final class DeviceInfoAccess {

    private DeviceInfoAccess() {
    }

    /**
     * hardwareConcurrency si disponible
     */
    public static double getHardwareConcurrency() {
        return getHardwareConcurrencyJs();
    }

    @JSBody(script = "try {\n" +
            "  if (!navigator || navigator.deviceMemory === undefined) {\n" +
            "    return NaN;\n" +
            "  }\n" +
            "  return Number(navigator.deviceMemory);\n" +
            "} catch (e) {\n" +
            "  return NaN;\n" +
            "}")
    private static native double getDeviceMemoryGbJs();

    @JSBody(script = "try {\n" +
            "  if (!navigator || navigator.hardwareConcurrency === undefined) {\n" +
            "    return NaN;\n" +
            "  }\n" +
            "  return Number(navigator.hardwareConcurrency);\n" +
            "} catch (e) {\n" +
            "  return NaN;\n" +
            "}")
    private static native double getHardwareConcurrencyJs();
}