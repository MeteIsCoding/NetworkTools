package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.dom.html.HTMLButtonElement;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * Gathers WebRTC candidates
 */
public final class WebrtcCard extends BaseCard {

    private HTMLElement candidatesBox;
    private String currentToken;

    @Override
    protected String getTitle() {
        return "WebRTC candidates";
    }

    @Override
    protected String getBadgeText() {
        return "";
    }

    @Override
    protected String getRootCssClass() {
        return "webrtcCardRoot";
    }

    @Override
    protected String getBodyCssClass() {
        return "webrtcCardBody";
    }

    /**
     * Permet de construire le UI avec un bouton gather et refresh + note sur le
     * blocage que je comprenais pas avant
     */
    @Override
    protected void buildBody(HTMLDocument document, HTMLElement body) {

        HTMLElement noteBox = document.createElement("div");
        noteBox.setClassName("noteBox");

        HTMLElement noteTitle = document.createElement("div");
        noteTitle.setClassName("noteTitle");
        noteTitle.setTextContent("Note");

        HTMLElement noteText = document.createElement("div");
        noteText.setClassName("noteText");
        noteText.setTextContent("Chrome blocks local IPs. Click on Gather and if nothing comes up click on refresh.");

        noteBox.appendChild(noteTitle);
        noteBox.appendChild(noteText);
        body.appendChild(noteBox);

        HTMLElement btnRow = document.createElement("div");
        btnRow.setClassName("btnRow");

        HTMLButtonElement gatherBtn = (HTMLButtonElement) document.createElement("button");
        gatherBtn.setClassName("smallBtn");
        gatherBtn.setTextContent("Gather");
        gatherBtn.addEventListener("click", evt -> onGather());

        HTMLButtonElement refreshBtn = (HTMLButtonElement) document.createElement("button");
        refreshBtn.setClassName("smallBtn");
        refreshBtn.setTextContent("Refresh");
        refreshBtn.addEventListener("click", evt -> refreshBox());

        btnRow.appendChild(gatherBtn);
        btnRow.appendChild(refreshBtn);

        body.appendChild(btnRow);

        candidatesBox = document.createElement("div");
        candidatesBox.setClassName("candidatesBox");
        candidatesBox.setTextContent("...");
        body.appendChild(candidatesBox);
    }

    /**
     * Permet de démarrer le gathering
     */
    private void onGather() {
        candidatesBox.setTextContent("gathering candidates...\n");

        if (!WebrtcInterop.isSupported()) {
            candidatesBox.setTextContent("WebRTC non supporté sur ce navigateur.");
            currentToken = null;
            return;
        }

        currentToken = WebrtcInterop.startGathering();
        if (currentToken == null || currentToken.isBlank()) {
            candidatesBox.setTextContent("Erreur: impossible de démarrer WebRTC.");
            currentToken = null;
            return;
        }

        refreshBox();
    }

    /**
     * Permet de mettre à jour l'affichage depuis le store JS
     */
    private void refreshBox() {
        if (currentToken == null || currentToken.isBlank()) {
            return;
        }

        String text = WebrtcInterop.getCandidatesText(currentToken);
        if (text == null || text.isBlank()) {
            candidatesBox.setTextContent("gathering candidates...\n");
        } else {
            candidatesBox.setTextContent(text);
        }

        if (WebrtcInterop.isDone(currentToken)) {
            candidatesBox.setTextContent(candidatesBox.getTextContent() + "\nDone.");
        }
    }
}