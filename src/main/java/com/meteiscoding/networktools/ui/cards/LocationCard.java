package com.meteiscoding.networktools.ui.cards;

import com.meteiscoding.networktools.ui.interop.JsonTexteAccess;
import org.teavm.jso.ajax.XMLHttpRequest;
import org.teavm.jso.dom.html.HTMLButtonElement;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Allows to get location with IP approx and GPS button
 */
public final class LocationCard extends BaseCard {

    private HTMLElement ipApproxCell;
    private HTMLElement ipLatLonCell;

    private HTMLElement gpsStatusCell;
    private HTMLElement gpsLatLonCell;

    @Override
    protected String getTitle() {
        return "Location";
    }

    @Override
    protected String getBadgeText() {
        return "";
    }

    @Override
    protected String getRootCssClass() {
        return "locationCardRoot";
    }

    @Override
    protected String getBodyCssClass() {
        return "locationCardBody";
    }

    /**
     * UI + fetch IP + OPENSTREETMAP THE GOAT, THAT'S WHY HE'S THE GOAT + bouton GPS
     */
    @Override
    protected void buildBody(HTMLDocument document, HTMLElement body) {
        ipApproxCell = createValueCell(document, body, "IP approx");
        ipLatLonCell = createValueCell(document, body, "IP lat/lon");

        HTMLElement gpsRow = document.createElement("div");
        gpsRow.setClassName("gpsRow");

        HTMLButtonElement gpsBtn = (HTMLButtonElement) document.createElement("button");
        gpsBtn.setClassName("smallBtn");
        gpsBtn.setTextContent("Request GPS");
        gpsBtn.addEventListener("click", evt -> requestGps());

        gpsRow.appendChild(gpsBtn);
        body.appendChild(gpsRow);

        gpsStatusCell = createValueCell(document, body, "GPS");
        gpsLatLonCell = createValueCell(document, body, "GPS lat/lon");

        gpsStatusCell.setAttribute("id", "gpsStatusCell");
        gpsLatLonCell.setAttribute("id", "gpsLatLonCell");

        HTMLElement mapBox = document.createElement("div");
        mapBox.setClassName("mapBox");
        body.appendChild(mapBox);

        loadIpLocation(document, mapBox);
    }

    /**
     * Permet d'écrire dans le DOM via l'interop pour le GPS
     */
    private void requestGps() {
        GpsInterop.requestGps("gpsStatusCell", "gpsLatLonCell", "osmIframe");
    }

    /**
     * Permet d'avoir la location IP via FreeIPAPI
     */
    private void loadIpLocation(HTMLDocument document, HTMLElement mapBox) {
        XMLHttpRequest xhr = XMLHttpRequest.create();
        xhr.open("GET", "https://free.freeipapi.com/api/json/", true);
        xhr.setOnReadyStateChange(() -> {
            if (xhr.getReadyState() != 4) {
                return;
            }

            if (xhr.getStatus() < 200 || xhr.getStatus() >= 300) {
                ipApproxCell.setTextContent("Erreur");
                ipLatLonCell.setTextContent("HTTP " + xhr.getStatus());
                return;
            }

            String jsonText = xhr.getResponseText();

            String city = JsonTexteAccess.getString(jsonText, "cityName");
            String region = JsonTexteAccess.getString(jsonText, "regionName");
            String country = JsonTexteAccess.getString(jsonText, "countryName");

            String lat = JsonTexteAccess.getString(jsonText, "latitude");
            String lon = JsonTexteAccess.getString(jsonText, "longitude");

            ipApproxCell.setTextContent(cityRegionCountryMerger(city, region, country));
            ipLatLonCell.setTextContent(lat + ", " + lon);

            renderOsmIframe(document, mapBox, lat, lon);
        });
        xhr.send();
    }

    /**
     * Permet de construire l'URL OSM et d'afficher la carte dans une iframe
     */
    private void renderOsmIframe(HTMLDocument document, HTMLElement mapBox, String lat, String lon) {
        mapBox.setTextContent("");

        double latD = parseDoubleOrZero(lat);
        double lonD = parseDoubleOrZero(lon);

        double delta = 0.02;
        double left = lonD - delta;
        double right = lonD + delta;
        double top = latD + delta;
        double bottom = latD - delta;

        String src = "https://www.openstreetmap.org/export/embed.html?bbox="
                + left + "%2C" + bottom + "%2C" + right + "%2C" + top
                + "&layer=mapnik&marker=" + latD + "%2C" + lonD;

        HTMLElement iframe = document.createElement("iframe");
        iframe.setAttribute("src", src);
        iframe.setAttribute("loading", "lazy");
        iframe.setAttribute("referrerpolicy", "no-referrer-when-downgrade");
        iframe.setAttribute("title", "OpenStreetMap");
        iframe.setAttribute("id", "osmIframe");
        iframe.setClassName("osmIframe");

        mapBox.appendChild(iframe);
    }

    private HTMLElement createValueCell(HTMLDocument document, HTMLElement body, String key) {
        HTMLElement row = document.createElement("div");
        row.setClassName("row");

        HTMLElement rowKey = document.createElement("div");
        rowKey.setClassName("rowKey");
        rowKey.setTextContent(key);

        HTMLElement rowValue = document.createElement("div");
        rowValue.setClassName("rowValue");
        rowValue.setTextContent("...");

        row.appendChild(rowKey);
        row.appendChild(rowValue);
        body.appendChild(row);

        return rowValue;
    }

    /**
     * Permet de parser un double ou retourner 0.0 en cas d'erreur
     * 
     * @param s string à parser
     */
    private double parseDoubleOrZero(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception ex) {
            return 0.0;
        }
    }

    /**
     * Mdr le nom est horrible mais ça fait comprendre l'idée
     * ok you can 100% judge me on this one
     */
    private String cityRegionCountryMerger(String a, String b, String c) {
        StringBuilder sb = new StringBuilder();
        appendIfNotBlank(sb, a);
        appendIfNotBlank(sb, b);
        appendIfNotBlank(sb, c);
        return sb.toString();
    }

    private void appendIfNotBlank(StringBuilder sb, String s) {
        if (s == null) {
            return;
        }
        String t = s.trim();
        if (t.isEmpty()) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(t);
    }
}