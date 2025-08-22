package com.microsoft.clarity.g;

import O2.a;
import java.util.Comparator;
import java.util.Map;

/* renamed from: com.microsoft.clarity.g.w  reason: case insensitive filesystem */
public final class C0745w implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Long.valueOf(((C0743u) ((Map.Entry) obj2).getValue()).f14906c), Long.valueOf(((C0743u) ((Map.Entry) obj).getValue()).f14906c));
    }
}
