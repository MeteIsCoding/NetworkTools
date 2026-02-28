package com.meteiscoding.networktools.ui.cards;

import org.teavm.jso.JSBody;

/**
 * Interop WebRTC en js
 */
public final class WebrtcInterop {

    private WebrtcInterop() {
    }

    /**
     * Détecte support RTCPeerConnection
     */
    public static boolean isSupported() {
        return isSupportedJs();
    }

    /**
     * Permet de démarrer la collecte et retourne un token
     */
    public static String startGathering() {
        return startGatheringJs();
    }

    /**
     * Permet de récupérer le texte accumulé
     */
    public static String getCandidatesText(String token) {
        return getCandidatesTextJs(token);
    }

    /**
     * Permet d'indiquer si la collecte est finie
     */
    public static boolean isDone(String token) {
        return isDoneJs(token);
    }

    @JSBody(script = "return typeof RTCPeerConnection !== 'undefined';")
    private static native boolean isSupportedJs();

    @JSBody(script =
        "try {\n" +
        "  if (typeof RTCPeerConnection === 'undefined') {\n" +
        "    return '';\n" +
        "  }\n" +
        "  if (!window.__ntWebrtc) {\n" +
        "    window.__ntWebrtc = {};\n" +
        "  }\n" +
        "  var token = 't' + Math.random().toString(16).slice(2);\n" +
        "  window.__ntWebrtc[token] = { text: '', done: false };\n" +
        "  var store = window.__ntWebrtc[token];\n" +
        "\n" +
        "  var pc = new RTCPeerConnection({ iceServers: [] });\n" +
        "  pc.createDataChannel('nt');\n" +
        "  pc.onicecandidate = function(ev) {\n" +
        "    if (ev && ev.candidate && ev.candidate.candidate) {\n" +
        "      store.text += ev.candidate.candidate + '\\n';\n" +
        "    } else {\n" +
        "      store.done = true;\n" +
        "      try { pc.close(); } catch (e) {}\n" +
        "    }\n" +
        "  };\n" +
        "\n" +
        "  pc.createOffer().then(function(offer) {\n" +
        "    return pc.setLocalDescription(offer);\n" +
        "  }).catch(function(err) {\n" +
        "    store.text += 'Erreur: ' + String(err) + '\\n';\n" +
        "    store.done = true;\n" +
        "    try { pc.close(); } catch (e) {}\n" +
        "  });\n" +
        "\n" +
        "  return token;\n" +
        "} catch (e) { return ''; }"
    )
    private static native String startGatheringJs();

    @JSBody(params = "token", script =
        "try {\n" +
        "  if (!window.__ntWebrtc) return '';\n" +
        "  var store = window.__ntWebrtc[token];\n" +
        "  if (!store) return '';\n" +
        "  return String(store.text || '');\n" +
        "} catch (e) { return ''; }"
    )
    private static native String getCandidatesTextJs(String token);

    @JSBody(params = "token", script =
        "try {\n" +
        "  if (!window.__ntWebrtc) return true;\n" +
        "  var store = window.__ntWebrtc[token];\n" +
        "  if (!store) return true;\n" +
        "  return !!store.done;\n" +
        "} catch (e) { return true; }"
    )
    private static native boolean isDoneJs(String token);
}