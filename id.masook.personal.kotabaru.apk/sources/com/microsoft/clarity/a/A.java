package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.l;

public final class A extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f14621a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(String str) {
        super(0);
        this.f14621a = str;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        String str = this.f14621a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    tVar.f15042a.f15040z = str;
                } else {
                    G.j = str;
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
