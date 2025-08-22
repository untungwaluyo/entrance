package com.google.protobuf;

import C.c;
import java.util.Map;

public final class C0 {
    public static c a(Object obj) {
        return ((A0) obj).f14344a;
    }

    public static B0 b(Object obj) {
        return (B0) obj;
    }

    public static int c(Object obj, Object obj2, int i6) {
        B0 b02 = (B0) obj;
        A0 a02 = (A0) obj2;
        int i9 = 0;
        if (!b02.isEmpty()) {
            for (Map.Entry entry : b02.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                a02.getClass();
                int t02 = C0706w.t0(i6);
                c cVar = a02.f14344a;
                int c9 = P.c((H1) cVar.f464c, 2, value) + P.c((F1) cVar.f463b, 1, key);
                i9 += C0706w.v0(c9) + c9 + t02;
            }
        }
        return i9;
    }

    public static boolean d(Object obj) {
        return !((B0) obj).f14346a;
    }

    public static B0 e(Object obj, Object obj2) {
        B0 b02 = (B0) obj;
        B0 b03 = (B0) obj2;
        if (!b03.isEmpty()) {
            if (!b02.f14346a) {
                b02 = b02.c();
            }
            b02.b();
            if (!b03.isEmpty()) {
                b02.putAll(b03);
            }
        }
        return b02;
    }

    public static B0 f() {
        return B0.f14345b.c();
    }

    public static void g(Object obj) {
        ((B0) obj).f14346a = false;
    }
}
