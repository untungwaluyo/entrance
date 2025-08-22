package io.sentry.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f18897a;

    public a(ArrayList arrayList) {
        this.f18897a = arrayList;
    }

    public final String a(String str) {
        Iterator it = this.f18897a.iterator();
        while (it.hasNext()) {
            String a3 = ((c) it.next()).a(str);
            if (a3 != null) {
                return a3;
            }
        }
        return null;
    }

    public final Map b() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = this.f18897a.iterator();
        while (it.hasNext()) {
            concurrentHashMap.putAll(((c) it.next()).b());
        }
        return concurrentHashMap;
    }

    public final Boolean c(String str) {
        String a3 = a(str);
        if (a3 != null) {
            return Boolean.valueOf(a3);
        }
        return null;
    }
}
