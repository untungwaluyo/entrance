package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class u extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14679a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14680b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(String str, String str2) {
        super(0);
        this.f14679a = str;
        this.f14680b = str2;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        String str = this.f14679a;
        String str2 = this.f14680b;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    k.f(str, "key");
                    k.f(str2, "value");
                    tVar.f15043b.a(str, str2);
                } else {
                    G.f14634h.put(str, str2);
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
