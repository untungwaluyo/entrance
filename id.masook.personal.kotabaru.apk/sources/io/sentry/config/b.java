package io.sentry.config;

import io.sentry.util.j;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class b implements c {
    public static String c(String str) {
        return "SENTRY_" + str.replace(".", "_").replace("-", "_").toUpperCase(Locale.ROOT);
    }

    public final String a(String str) {
        return j.b(System.getenv(c(str)));
    }

    public final Map b() {
        String b9;
        String str = c("tags") + "_";
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry next : System.getenv().entrySet()) {
            String str2 = (String) next.getKey();
            if (str2.startsWith(str) && (b9 = j.b((String) next.getValue())) != null) {
                concurrentHashMap.put(str2.substring(str.length()).toLowerCase(Locale.ROOT), b9);
            }
        }
        return concurrentHashMap;
    }
}
