package com.meteiscoding.networktools.ui.cards;

import com.meteiscoding.networktools.ui.interop.JsonTexteAccess;
import com.meteiscoding.networktools.ui.interop.UrlEncoding;
import org.teavm.jso.JSBody;
import org.teavm.jso.ajax.XMLHttpRequest;
import org.teavm.jso.dom.html.HTMLButtonElement;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;
import org.teavm.jso.dom.html.HTMLInputElement;
import org.teavm.jso.dom.html.HTMLSelectElement;

/**
 * DNS via dns.google
 */
public final class DnsCard extends BaseCard {

    private HTMLInputElement domainInput;
    private HTMLSelectElement typeSelect;

    private HTMLElement queryCell;
    private HTMLElement statusCell;
    private HTMLElement timeMsCell;
    private HTMLElement commentCell;
    private HTMLElement answerCell;
    private HTMLElement providerCell;

    @Override
    protected String getTitle() {
        return "DNS (DoH)";
    }

    @Override
    protected String getBadgeText() {
        return "";
    }

    @Override
    protected String getRootCssClass() {
        return "dnsCardRoot";
    }

    @Override
    protected String getBodyCssClass() {
        return "dnsCardBody";
    }

    /**
     * UI DNS et lookup initial
     */
    @Override
    protected void buildBody(HTMLDocument document, HTMLElement body) {
        domainInput = (HTMLInputElement) document.createElement("input");
        domainInput.setClassName("fieldInput");
        domainInput.setValue("example.com");
        domainInput.setAttribute("placeholder", "example.com");

        typeSelect = (HTMLSelectElement) document.createElement("select");
        typeSelect.setClassName("fieldSelect");
        addOption(document, typeSelect, "PTR");
        addOption(document, typeSelect, "SOA");
        addOption(document, typeSelect, "NS");
        addOption(document, typeSelect, "MX");
        addOption(document, typeSelect, "TXT");
        addOption(document, typeSelect, "CNAME");
        addOption(document, typeSelect, "AAAA");
        addOption(document, typeSelect, "A");

        HTMLButtonElement lookupBtn = (HTMLButtonElement) document.createElement("button");
        lookupBtn.setClassName("smallBtn");
        lookupBtn.setTextContent("Lookup");
        lookupBtn.addEventListener("click", evt -> doLookup());

        HTMLElement formRow = document.createElement("div");
        formRow.setClassName("dnsFormRow");
        formRow.appendChild(domainInput);
        formRow.appendChild(typeSelect);
        formRow.appendChild(lookupBtn);
        body.appendChild(formRow);

        queryCell = createValueCell(document, body, "query");
        statusCell = createValueCell(document, body, "status");
        timeMsCell = createValueCell(document, body, "time (ms)");
        commentCell = createValueCell(document, body, "comment");
        answerCell = createMonoCell(document, body, "answer");
        providerCell = createValueCell(document, body, "Provider");

        providerCell.setTextContent("dns.google");

        doLookup();
    }

    /**
     * Permet d'exécuter la requête DoH
     */
    private void doLookup() {
        String domain = safe(domainInput.getValue());
        String type = safe(typeSelect.getValue());
        if (domain.isEmpty()) {
            return;
        }

        queryCell.setTextContent(domain + " (" + type + ")");
        statusCell.setTextContent("…");
        timeMsCell.setTextContent("…");
        commentCell.setTextContent("…");
        answerCell.setTextContent("…");
        providerCell.setTextContent("dns.google");

        String url = "https://dns.google/resolve?name=" + UrlEncoding.encode(domain) + "&type="
                + UrlEncoding.encode(type);

        double startMs = nowMs();
        XMLHttpRequest xhr = XMLHttpRequest.create();
        xhr.open("GET", url, true);
        xhr.setOnReadyStateChange(() -> {
            if (xhr.getReadyState() != 4) {
                return;
            }

            double duration = nowMs() - startMs;
            timeMsCell.setTextContent(toMs(duration));

            int httpStatus = xhr.getStatus();
            if (httpStatus < 200 || httpStatus >= 300) {
                statusCell.setTextContent(String.valueOf(httpStatus));
                commentCell.setTextContent("HTTP error");
                answerCell.setTextContent("—");
                return;
            }

            String jsonText = xhr.getResponseText();

            String status = JsonTexteAccess.getNumberAsString(jsonText, "Status");
            String comment = JsonTexteAccess.getString(jsonText, "Comment");

            statusCell.setTextContent(status.isEmpty() ? "0" : status);
            commentCell.setTextContent(comment);

            String answerText = formatAnswers(jsonText);
            answerCell.setTextContent(answerText.isEmpty() ? "—" : answerText);
        });
        xhr.send();
    }

    /**
     * Permet de formater les réponses DNS d'un JSON brut en string
     */
    private String formatAnswers(String jsonText) {
        int n = JsonTexteAccess.getArrayLength(jsonText, "Answer");
        if (n <= 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        // Pour chaque answer, on affiche name, TTL et data
        for (int i = 0; i < n; i++) {
            String name = JsonTexteAccess.getString(jsonText, "Answer[" + i + "].name");
            String ttl = JsonTexteAccess.getNumberAsString(jsonText, "Answer[" + i + "].TTL");
            String data = JsonTexteAccess.getString(jsonText, "Answer[" + i + "].data");

            if (i > 0) {
                sb.append("\n");
            }

            sb.append(safe(name)).append("  ");
            sb.append(safe(ttl)).append("s  ");
            sb.append(safe(data));
        }
        return sb.toString();
    }

    /**
     * Permet d'ajouter une option dans un select
     */
    private void addOption(HTMLDocument document, HTMLSelectElement select, String value) {
        HTMLElement opt = document.createElement("option");
        opt.setAttribute("value", value);
        opt.setTextContent(value);
        select.appendChild(opt);
    }

    /**
     * Permet de créer une cellule clé/valeur dans le body
     */
    private HTMLElement createValueCell(HTMLDocument document, HTMLElement body, String key) {
        HTMLElement row = document.createElement("div");
        row.setClassName("row");

        HTMLElement rowKey = document.createElement("div");
        rowKey.setClassName("rowKey");
        rowKey.setTextContent(key);

        HTMLElement rowValue = document.createElement("div");
        rowValue.setClassName("rowValue");
        rowValue.setTextContent("");

        row.appendChild(rowKey);
        row.appendChild(rowValue);
        body.appendChild(row);

        return rowValue;
    }

    /**
     * Permet de créer une cellule mono
     */
    private HTMLElement createMonoCell(HTMLDocument document, HTMLElement body, String key) {
        HTMLElement row = document.createElement("div");
        row.setClassName("row");

        HTMLElement rowKey = document.createElement("div");
        rowKey.setClassName("rowKey");
        rowKey.setTextContent(key);

        HTMLElement rowValue = document.createElement("div");
        rowValue.setClassName("rowValue");

        HTMLElement mono = document.createElement("div");
        mono.setClassName("monoBox");
        mono.setTextContent("");

        rowValue.appendChild(mono);
        row.appendChild(rowKey);
        row.appendChild(rowValue);
        body.appendChild(row);

        return mono;
    }

    /**
     * Permet d'afficher un string vide
     * I might put this kind of stuff in a utility helper class one day
     */
    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    /**
     * nowMs via performance.now si disponible
     */
    @JSBody(script = "return (typeof performance !== 'undefined' && performance.now) ? performance.now() : Date.now();")
    private static native double nowMs();

    /**
     * Permet d'afficher un double arrondi en ms sans décimales
     */
    private String toMs(double ms) {
        long v = (long) Math.rint(ms);
        return String.valueOf(v);
    }
}