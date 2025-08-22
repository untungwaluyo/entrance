package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class s extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14677a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(String str) {
        super(0);
        this.f14677a = str;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        String str = this.f14677a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    k.f(str, "customSessionId");
                    tVar.f15043b.b(str);
                } else {
                    G.f14633g = str;
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
