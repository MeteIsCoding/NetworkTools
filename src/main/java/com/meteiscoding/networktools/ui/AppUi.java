package com.meteiscoding.networktools.ui;

import com.meteiscoding.networktools.ui.cards.ConnectionCard;
import com.meteiscoding.networktools.ui.cards.DnsCard;
import com.meteiscoding.networktools.ui.cards.LocationCard;
import com.meteiscoding.networktools.ui.cards.PublicIpCard;
import com.meteiscoding.networktools.ui.cards.WebrtcCard;
import com.meteiscoding.networktools.ui.theme.ThemeService;
import org.teavm.jso.browser.Window;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

/**
 * App UI builder in forms of cards in a grid
 */
public final class AppUi {

    private final ThemeService themeService;

    public AppUi(ThemeService themeService) {
        this.themeService = themeService;
    }

    /**
     * Builds the UI in the page
     */
    public void mountToDom() {

        HTMLDocument document = Window.current().getDocument();

        hookThemeToggleButton(document);

        HTMLElement cardsGrid = (HTMLElement) document.getElementById("cardsGrid");
        if (cardsGrid == null) {
            return;
        }

        cardsGrid.appendChild(new PublicIpCard().render(document));
        cardsGrid.appendChild(new ConnectionCard().render(document));
        cardsGrid.appendChild(new LocationCard().render(document));
        cardsGrid.appendChild(new DnsCard().render(document));
        cardsGrid.appendChild(new WebrtcCard().render(document));
    }

    private void hookThemeToggleButton(HTMLDocument document) {
        HTMLElement themeToggleBtn = (HTMLElement) document.getElementById("themeToggleBtn");
        if (themeToggleBtn == null) {
            return;
        }

        themeToggleBtn.addEventListener("click", evt -> themeService.toggleTheme());
    }
}