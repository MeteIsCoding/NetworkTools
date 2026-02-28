package com.meteiscoding.networktools.ui.interop;

import org.teavm.jso.JSBody;

/**
 * JSON helpers that are purposfully built via JS interop to avoid dependencies
 * because I prefer keeping my sanity
 */
public final class JsonTexteAccess {

    private JsonTexteAccess() {
    }

    /**
     * Permet de récupérer une valeur string depuis JSON text via un path de type ip
     * timezone.id et Answer[0].data
     * 
     * @param jsonText JSON text
     * @param path     path that goes like "a.b[0].c"
     * @return value as string or empty string if not found
     */
    public static String getString(String jsonText, String path) {
        return getStringJs(jsonText, path);
    }

    /**
     * Wake up samurai we have a number to get from JSON text
     */
    public static String getNumberAsString(String jsonText, String path) {
        return getNumberAsStringJs(jsonText, path);
    }

    /**
     * Returns the length of the array
     */
    public static int getArrayLength(String jsonText, String arrayPath) {
        return getArrayLengthJs(jsonText, arrayPath);
    }

    // I know how it looks like 🥺👉👈 and yes I do feel guilty for it 😭

    @JSBody(params = { "jsonText", "path" }, script = "try {\n" +
            "  var obj = JSON.parse(jsonText);\n" +
            "  var p = String(path || '');\n" +
            "  if (!p) return '';\n" +
            "  var cur = obj;\n" +
            "  var re = /([^[.\\]]+)|(\\[(\\d+)\\])/g;\n" +
            "  var m;\n" +
            "  while ((m = re.exec(p)) !== null) {\n" +
            "    if (m[1]) { cur = cur ? cur[m[1]] : undefined; }\n" +
            "    else if (m[3]) { cur = cur ? cur[parseInt(m[3], 10)] : undefined; }\n" +
            "  }\n" +
            "  if (cur === undefined || cur === null) return '';\n" +
            "  return String(cur);\n" +
            "} catch (e) { return ''; }")
    private static native String getStringJs(String jsonText, String path);

    @JSBody(params = { "jsonText", "path" }, script = "try {\n" +
            "  var obj = JSON.parse(jsonText);\n" +
            "  var p = String(path || '');\n" +
            "  if (!p) return '';\n" +
            "  var cur = obj;\n" +
            "  var re = /([^[.\\]]+)|(\\[(\\d+)\\])/g;\n" +
            "  var m;\n" +
            "  while ((m = re.exec(p)) !== null) {\n" +
            "    if (m[1]) { cur = cur ? cur[m[1]] : undefined; }\n" +
            "    else if (m[3]) { cur = cur ? cur[parseInt(m[3], 10)] : undefined; }\n" +
            "  }\n" +
            "  if (typeof cur !== 'number') return '';\n" +
            "  return String(cur);\n" +
            "} catch (e) { return ''; }")
    private static native String getNumberAsStringJs(String jsonText, String path);

    @JSBody(params = { "jsonText", "arrayPath" }, script = "try {\n" +
            "  var obj = JSON.parse(jsonText);\n" +
            "  var p = String(arrayPath || '');\n" +
            "  if (!p) return 0;\n" +
            "  var cur = obj;\n" +
            "  var parts = p.split('.');\n" +
            "  for (var i = 0; i < parts.length; i++) {\n" +
            "    var key = parts[i];\n" +
            "    if (!key) continue;\n" +
            "    cur = cur ? cur[key] : undefined;\n" +
            "  }\n" +
            "  if (!cur || typeof cur.length !== 'number') return 0;\n" +
            "  return cur.length;\n" +
            "} catch (e) { return 0; }")
    private static native int getArrayLengthJs(String jsonText, String arrayPath);
}