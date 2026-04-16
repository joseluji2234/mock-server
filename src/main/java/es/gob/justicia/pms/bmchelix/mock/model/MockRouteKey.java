package es.gob.justicia.pms.bmchelix.mock.model;

import java.util.Locale;

public record MockRouteKey(String method, String path) {

    public MockRouteKey {
        method = normalizeMethod(method);
        path = normalizePath(path);
    }

    public static String normalizeMethod(String method) {
        return method == null ? "GET" : method.trim().toUpperCase(Locale.ROOT);
    }

    public static String normalizePath(String path) {
        if (path == null || path.isBlank()) {
            return "/";
        }
        String normalized = path.startsWith("/") ? path : "/" + path;
        return normalized.endsWith("/") && normalized.length() > 1
                ? normalized.substring(0, normalized.length() - 1)
                : normalized;
    }
}
