package com.microsoft.clarity.g;

import O2.a;
import android.view.Window;
import java.util.Comparator;

/* renamed from: com.microsoft.clarity.g.o  reason: case insensitive filesystem */
public final class C0738o implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Float.valueOf(((Window) obj).getDecorView().getRootView().getZ()), Float.valueOf(((Window) obj2).getDecorView().getRootView().getZ()));
    }
}
