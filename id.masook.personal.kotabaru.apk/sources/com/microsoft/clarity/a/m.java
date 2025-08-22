package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.l;

public final class m extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public static final m f14671a = new m();

    public m() {
        super(0);
    }

    public final Object invoke() {
        r rVar;
        synchronized (G.f14640o) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    com.microsoft.clarity.i.r rVar2 = tVar.f15042a;
                    rVar2.f15036u = true;
                    rVar2.b();
                }
                G.f14639n = true;
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
