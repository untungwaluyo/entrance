package com.microsoft.clarity.q;

import V7.a;
import V7.l;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.models.LogLevel;
import kotlin.jvm.internal.k;

public final class g {
    public static /* synthetic */ void a(a aVar, l lVar, a aVar2, int i6) {
        if ((i6 & 4) != 0) {
            lVar = null;
        }
        if ((i6 & 8) != 0) {
            aVar2 = null;
        }
        a(aVar, false, lVar, aVar2);
    }

    public static boolean a(a aVar, boolean z9, l lVar, a aVar2) {
        k.f(aVar, "logic");
        try {
            aVar.invoke();
            if (aVar2 == null) {
                return true;
            }
            aVar2.invoke();
            return true;
        } catch (Exception e9) {
            if (lVar != null) {
                try {
                    lVar.invoke(e9);
                } catch (Exception e10) {
                    LogLevel logLevel = l.f15423a;
                    String message = e10.getMessage();
                    if (l.a(LogLevel.Error)) {
                        l.a(message);
                    }
                }
            }
            if (z9) {
                throw e9;
            } else if (aVar2 == null) {
                return false;
            } else {
                aVar2.invoke();
                return false;
            }
        } catch (Throwable th) {
            if (aVar2 != null) {
                aVar2.invoke();
            }
            throw th;
        }
    }

    public static boolean a(a aVar, l lVar, p pVar, int i6) {
        b0 b0Var = null;
        if ((i6 & 4) != 0) {
            lVar = null;
        }
        if ((i6 & 8) != 0) {
            pVar = null;
        }
        k.f(aVar, "logic");
        try {
            b0Var = com.microsoft.clarity.b.a.f14689d;
        } catch (Exception unused) {
        }
        return ((Boolean) x.a("Clarity_UIThreadWork", b0Var, new f(aVar, false, lVar, pVar))).booleanValue();
    }
}
