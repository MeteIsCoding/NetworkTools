package com.meteiscoding.networktools.ui.cards;

import com.meteiscoding.networktools.ui.interop.JsonTexteAccess;
import org.teavm.jso.ajax.XMLHttpRequest;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Public IP + ISP via FreeIPAPI
 */
public final class PublicIpCard extends BaseCard {

    @Override
    protected String getTitle() {
        return "Public IP + ISP";
    }

    @Override
    protected String getBadgeText() {
        return "";
    }

    @Override
    protected String getRootCssClass() {
        return "publicIpCardRoot";
    }

    @Override
    protected String getBodyCssClass() {
        return "publicIpCardBody";
    }

    /**
     * Permet de build le UI et fetch FreeIPAPI
     */
    @Override
    protected void buildBody(HTMLDocument document, HTMLElement body) {
        HTMLElement ipCell = createValueCell(document, body, "ip");
        HTMLElement orgCell = createValueCell(document, body, "org");
        HTMLElement asnCell = createValueCell(document, body, "asn");
        HTMLElement countryCell = createValueCell(document, body, "country");
        HTMLElement regionCell = createValueCell(document, body, "region");
        HTMLElement cityCell = createValueCell(document, body, "city");
        HTMLElement postalCell = createValueCell(document, body, "postal");
        HTMLElement timezoneCell = createValueCell(document, body, "timezone");
        HTMLElement latLonCell = createValueCell(document, body, "lat, lon");

        fetchFreeIpApi(ipCell, orgCell, asnCell, countryCell, regionCell, cityCell, postalCell, timezoneCell,
                latLonCell);
    }

    /**
     * Permet de fetch freeipapi
     */
    private void fetchFreeIpApi(
            HTMLElement ipCell,
            HTMLElement orgCell,
            HTMLElement asnCell,
            HTMLElement countryCell,
            HTMLElement regionCell,
            HTMLElement cityCell,
            HTMLElement postalCell,
            HTMLElement timezoneCell,
            HTMLElement latLonCell) {
        XMLHttpRequest xhr = XMLHttpRequest.create();
        xhr.open("GET", "https://free.freeipapi.com/api/json/", true);
        xhr.setOnReadyStateChange(() -> {
            if (xhr.getReadyState() != 4) {
                return;
            }

            if (xhr.getStatus() < 200 || xhr.getStatus() >= 300) {
                ipCell.setTextContent("Erreur");
                orgCell.setTextContent("HTTP " + xhr.getStatus());
                return;
            }

            String jsonText = xhr.getResponseText();

            ipCell.setTextContent(JsonTexteAccess.getString(jsonText, "ipAddress"));
            orgCell.setTextContent(JsonTexteAccess.getString(jsonText, "asnOrganization"));
            asnCell.setTextContent(JsonTexteAccess.getString(jsonText, "asn"));

            countryCell.setTextContent(JsonTexteAccess.getString(jsonText, "countryName"));
            regionCell.setTextContent(JsonTexteAccess.getString(jsonText, "regionName"));
            cityCell.setTextContent(JsonTexteAccess.getString(jsonText, "cityName"));
            postalCell.setTextContent(JsonTexteAccess.getString(jsonText, "zipCode"));

            // timeZones[0] si présent
            String tz0 = JsonTexteAccess.getString(jsonText, "timeZones[0]");
            timezoneCell.setTextContent(tz0);

            String lat = JsonTexteAccess.getString(jsonText, "latitude");
            String lon = JsonTexteAccess.getString(jsonText, "longitude");
            latLonCell.setTextContent(lat + ", " + lon);
        });
        xhr.send();
    }

    /**
     * Pemet de faire une cellule
     */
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
}