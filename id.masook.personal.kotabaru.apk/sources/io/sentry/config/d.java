package io.sentry.config;

import A1.c;
import io.sentry.util.j;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import k4.u0;

public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f18898a;

    /* renamed from: b  reason: collision with root package name */
    public final Properties f18899b;

    public d(String str, Properties properties) {
        this.f18898a = str;
        u0.y(properties, "properties are required");
        this.f18899b = properties;
    }

    public final String a(String str) {
        return j.b(this.f18899b.getProperty(c.n(new StringBuilder(), this.f18898a, str)));
    }

    public final Map b() {
        String n5 = c.n(new StringBuilder(), this.f18898a, "tags.");
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f18899b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str = (String) entry.getKey();
                if (str.startsWith(n5)) {
                    hashMap.put(str.substring(n5.length()), j.b((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    public d(Properties properties) {
        this("", properties);
    }
}
