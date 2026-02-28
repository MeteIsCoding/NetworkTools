package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;

/**
 * GPS interop via navigator.geolocation
 * Also updates DOM elements with status and lat/lon
 */
public final class GpsInterop {

    private GpsInterop() {
    }

    /**
     * Permet de demander la position GPS et écrit le résultat dans le DOM
     *
     * @param gpsStatusElementId id de l'élément status
     * @param gpsLatLonElementId id de l'élément lat/lon
     * @param osmIframeId        id de l'iframe OSM à mettre à jour
     */
    public static void requestGps(String gpsStatusElementId, String gpsLatLonElementId, String osmIframeId) {
        requestGpsJs(gpsStatusElementId, gpsLatLonElementId, osmIframeId);
    }

    @JSBody(params = { "statusId", "latLonId", "iframeId" }, script = "try {\n" +
            "  var statusEl = document.getElementById(statusId);\n" +
            "  var latLonEl = document.getElementById(latLonId);\n" +
            "  var iframeEl = iframeId ? document.getElementById(iframeId) : null;\n" +
            "\n" +
            "  if (statusEl) statusEl.textContent = 'pending';\n" +
            "  if (latLonEl) latLonEl.textContent = '';\n" +
            "\n" +
            "  if (!navigator || !navigator.geolocation) {\n" +
            "    if (statusEl) statusEl.textContent = 'not supported';\n" +
            "    return;\n" +
            "  }\n" +
            "\n" +
            "  function buildOsmSrc(lat, lon) {\n" +
            "    var delta = 0.02;\n" +
            "    var left = (lon - delta);\n" +
            "    var right = (lon + delta);\n" +
            "    var top = (lat + delta);\n" +
            "    var bottom = (lat - delta);\n" +
            "    return 'https://www.openstreetmap.org/export/embed.html?bbox=' +\n" +
            "      left + '%2C' + bottom + '%2C' + right + '%2C' + top +\n" +
            "      '&layer=mapnik&marker=' + lat + '%2C' + lon;\n" +
            "  }\n" +
            "\n" +
            "  navigator.geolocation.getCurrentPosition(function(pos) {\n" +
            "    var lat = pos && pos.coords ? Number(pos.coords.latitude) : NaN;\n" +
            "    var lon = pos && pos.coords ? Number(pos.coords.longitude) : NaN;\n" +
            "\n" +
            "    if (statusEl) statusEl.textContent = 'ok';\n" +
            "    if (latLonEl) latLonEl.textContent = String(lat) + ', ' + String(lon);\n" +
            "\n" +
            "    if (iframeEl && !isNaN(lat) && !isNaN(lon)) {\n" +
            "      iframeEl.setAttribute('src', buildOsmSrc(lat, lon));\n" +
            "    }\n" +
            "  }, function(err) {\n" +
            "    if (statusEl) statusEl.textContent = 'denied';\n" +
            "    if (latLonEl) latLonEl.textContent = err ? String(err.message || err.code) : 'error';\n" +
            "  }, { enableHighAccuracy: true, timeout: 12000, maximumAge: 0 });\n" +
            "} catch (e) {}")
    private static native void requestGpsJs(String statusId, String latLonId, String iframeId);
}