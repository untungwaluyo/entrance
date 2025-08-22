package com.microsoft.clarity.q;

import V7.a;
import android.os.Trace;
import com.microsoft.clarity.g.b0;
import kotlin.jvm.internal.k;

public abstract class x {
    public static Object a(String str, b0 b0Var, a aVar) {
        k.f(str, "section");
        k.f(aVar, "code");
        try {
            Trace.beginSection(str);
            long currentTimeMillis = System.currentTimeMillis();
            Object invoke = aVar.invoke();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (b0Var != null) {
                b0Var.a(str, (double) currentTimeMillis2);
            }
            return invoke;
        } finally {
            Trace.endSection();
        }
    }
}
