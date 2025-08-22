package com.microsoft.clarity.q;

import V7.a;
import com.microsoft.clarity.c.c;
import kotlin.jvm.internal.k;

public final class v {
    public static s a(a aVar) {
        k.f(aVar, "task");
        int i6 = 0;
        while (i6 < 3) {
            try {
                u uVar = (u) aVar.invoke();
                if (uVar instanceof s) {
                    return (s) uVar;
                }
                if (uVar instanceof r) {
                    i6++;
                }
            } catch (Exception e9) {
                i6++;
                if (i6 >= 3) {
                    throw e9;
                }
            }
        }
        throw new c(3);
    }
}
