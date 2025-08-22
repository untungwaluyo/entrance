package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.x2  reason: case insensitive filesystem */
public final class C0634x2 extends LinkedHashMap {

    /* renamed from: b  reason: collision with root package name */
    public static final C0634x2 f13722b;

    /* renamed from: a  reason: collision with root package name */
    public boolean f13723a = true;

    static {
        C0634x2 x2Var = new C0634x2();
        f13722b = x2Var;
        x2Var.f13723a = false;
    }

    public static C0634x2 a() {
        return f13722b;
    }

    public static int e(Object obj) {
        if (obj instanceof byte[]) {
            Charset charset = C0590o2.f13600a;
            int i6 = r1;
            for (byte b9 : (byte[]) obj) {
                i6 = (i6 * 31) + b9;
            }
            if (i6 == 0) {
                return 1;
            }
            return i6;
        } else if (!(obj instanceof C0565j2)) {
            return obj.hashCode();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.LinkedHashMap, com.google.android.gms.internal.measurement.x2] */
    public final C0634x2 b() {
        if (isEmpty()) {
            return new C0634x2();
        }
        ? linkedHashMap = new LinkedHashMap(this);
        linkedHashMap.f13723a = true;
        return linkedHashMap;
    }

    public final void c() {
        this.f13723a = false;
    }

    public final void clear() {
        f();
        super.clear();
    }

    public final boolean d() {
        return this.f13723a;
    }

    public final Set entrySet() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        return super.entrySet();
    }

    public final boolean equals(Object obj) {
        boolean z9;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(value instanceof byte[]) || !(obj2 instanceof byte[])) {
                z9 = value.equals(obj2);
                continue;
            } else {
                z9 = Arrays.equals((byte[]) value, (byte[]) obj2);
                continue;
            }
            if (!z9) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        if (!this.f13723a) {
            throw new UnsupportedOperationException();
        }
    }

    public final int hashCode() {
        int i6 = 0;
        for (Map.Entry entry : entrySet()) {
            i6 += e(entry.getValue()) ^ e(entry.getKey());
        }
        return i6;
    }

    public final Object put(Object obj, Object obj2) {
        f();
        Charset charset = C0590o2.f13600a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    public final void putAll(Map map) {
        f();
        for (Object next : map.keySet()) {
            Charset charset = C0590o2.f13600a;
            next.getClass();
            map.get(next).getClass();
        }
        super.putAll(map);
    }

    public final Object remove(Object obj) {
        f();
        return super.remove(obj);
    }
}
