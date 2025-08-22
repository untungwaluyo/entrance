package io.sentry.util;

import io.sentry.D;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f19468a = new ConcurrentHashMap();

    public static boolean a(String str, List list) {
        boolean z9;
        if (!(str == null || list == null || list.isEmpty())) {
            ConcurrentHashMap concurrentHashMap = f19468a;
            if (concurrentHashMap.containsKey(str)) {
                return ((Boolean) concurrentHashMap.get(str)).booleanValue();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((D) it.next()).f18031a.equalsIgnoreCase(str)) {
                    concurrentHashMap.put(str, Boolean.TRUE);
                    return true;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    Pattern pattern = ((D) it2.next()).f18032b;
                    if (pattern == null) {
                        z9 = false;
                    } else {
                        z9 = pattern.matcher(str).matches();
                    }
                    if (z9) {
                        concurrentHashMap.put(str, Boolean.TRUE);
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
            concurrentHashMap.put(str, Boolean.FALSE);
        }
        return false;
    }
}
