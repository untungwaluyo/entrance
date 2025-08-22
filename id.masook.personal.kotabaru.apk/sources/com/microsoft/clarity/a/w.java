package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class w extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14682a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(String str) {
        super(0);
        this.f14682a = str;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        String str = this.f14682a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    k.f(str, "customUserId");
                    tVar.f15043b.c(str);
                } else {
                    G.f14632f = str;
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
