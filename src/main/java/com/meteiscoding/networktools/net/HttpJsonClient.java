package com.meteiscoding.networktools.net;

import org.teavm.jso.JSObject;
import org.teavm.jso.ajax.XMLHttpRequest;

/**
 * XMLHttpRequest based http client for get json
 */
public final class HttpJsonClient {

    /**
     * Success callback
     */
    public interface JsonSuccess {
        void onSuccess(JSObject json);
    }

    /**
     * Callback si c'est le bordel
     * Houston I have unremembered
     */
    public interface ErrorCallback {
        void onError(String message);
    }

    /**
     * Permet de faire un GET JSON avec headers
     */
    public void getJson(String url, String acceptHeader, JsonSuccess success, ErrorCallback error) {

        // allez deprecated c'est chiiiiiiiiiill
        XMLHttpRequest req = XMLHttpRequest.create();
        req.open("GET", url, true);

        // Si on a un accept header alors on le met
        if (acceptHeader != null && !acceptHeader.isBlank()) {
            req.setRequestHeader("Accept", acceptHeader);
        }

        // Quand la requête est finie, check le status et parse le json ou error
        req.setOnReadyStateChange(() -> {
            if (req.getReadyState() != XMLHttpRequest.DONE) {
                return;
            }

            int status = req.getStatus();
            if (status >= 200 && status < 300) {
                JSObject json = (JSObject) req.getResponse();
                success.onSuccess(json);
            } else {
                error.onError("HTTP " + status + " sur " + url);
            }
        });

        req.setResponseType("json");
        req.send();
    }
}