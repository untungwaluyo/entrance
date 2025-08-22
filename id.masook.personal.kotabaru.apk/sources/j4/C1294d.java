package j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: j4.d  reason: case insensitive filesystem */
public final class C1294d {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f19677a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final int f19678b = 64;

    /* renamed from: c  reason: collision with root package name */
    public final int f19679c;

    public C1294d(int i6) {
        this.f19679c = i6;
    }

    public static String b(int i6, String str) {
        if (str == null) {
            return str;
        }
        String trim = str.trim();
        if (trim.length() > i6) {
            return trim.substring(0, i6);
        }
        return trim;
    }

    public final synchronized Map a() {
        return Collections.unmodifiableMap(new HashMap(this.f19677a));
    }

    public final synchronized boolean c(String str) {
        boolean z9;
        String b9 = b(this.f19679c, "com.crashlytics.version-control-info");
        if (this.f19677a.size() >= this.f19678b && !this.f19677a.containsKey(b9)) {
            return false;
        }
        String b10 = b(this.f19679c, str);
        String str2 = (String) this.f19677a.get(b9);
        if (str2 != null) {
            z9 = str2.equals(b10);
        } else if (b10 == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            return false;
        }
        this.f19677a.put(b9, b10);
        return true;
    }

    public final synchronized void d(Map map) {
        String str;
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                if (str2 != null) {
                    String b9 = b(this.f19679c, str2);
                    if (this.f19677a.size() >= this.f19678b) {
                        if (this.f19677a.containsKey(b9)) {
                        }
                    }
                    String str3 = (String) entry.getValue();
                    HashMap hashMap = this.f19677a;
                    if (str3 == null) {
                        str = "";
                    } else {
                        str = b(this.f19679c, str3);
                    }
                    hashMap.put(b9, str);
                } else {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
            }
        } finally {
            while (true) {
            }
        }
    }
}
