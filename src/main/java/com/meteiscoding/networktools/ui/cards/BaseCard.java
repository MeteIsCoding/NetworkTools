package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Abstract base card with common layout and utilities.
 * Each card should extend this.
 */
public abstract class BaseCard {

    /**
     * Permet de construire la carte dans le document donné
     */
    public final HTMLElement render(HTMLDocument document) {
        HTMLElement cardRoot = document.createElement("article");
        cardRoot.setClassName("cardRoot " + getRootCssClass());

        HTMLElement header = document.createElement("div");
        header.setClassName("cardHeader");

        HTMLElement title = document.createElement("h2");
        title.setClassName("cardTitle");
        title.setTextContent(getTitle());

        HTMLElement badge = document.createElement("span");
        badge.setClassName("cardBadge");
        badge.setTextContent(getBadgeText());

        header.appendChild(title);
        header.appendChild(badge);

        HTMLElement body = document.createElement("div");
        body.setClassName("cardBody " + getBodyCssClass());

        buildBody(document, body);

        cardRoot.appendChild(header);
        cardRoot.appendChild(body);
        return cardRoot;
    }

    /**
     * Titre
     */
    protected abstract String getTitle();

    /**
     * Petit badge texte
     */
    protected abstract String getBadgeText();

    /**
     * Classe CSS racine
     */
    protected abstract String getRootCssClass();

    /**
     * Classe CSS body
     */
    protected abstract String getBodyCssClass();

    /**
     * Permet de construire le body de la carte
     */
    protected abstract void buildBody(HTMLDocument document, HTMLElement body);

    /**
     * Permet d'ajouter une ligne clé valeur dans le body
     */
    protected final void appendRow(HTMLDocument document, HTMLElement body, String key, String value) {
        HTMLElement row = document.createElement("div");
        row.setClassName("row");

        HTMLElement rowKey = document.createElement("div");
        rowKey.setClassName("rowKey");
        rowKey.setTextContent(key);

        HTMLElement rowValue = document.createElement("div");
        rowValue.setClassName("rowValue");
        rowValue.setTextContent(value == null ? "" : value);

        row.appendChild(rowKey);
        row.appendChild(rowValue);
        body.appendChild(row);
    }
}