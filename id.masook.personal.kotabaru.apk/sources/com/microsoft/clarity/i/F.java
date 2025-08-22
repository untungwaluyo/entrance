package com.microsoft.clarity.i;

import H7.r;
import com.microsoft.clarity.g.M;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class F extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14938a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F(M m4) {
        super(1);
        this.f14938a = m4;
    }

    public final Object invoke(Object obj) {
        M m4 = (M) obj;
        k.f(m4, "result");
        M m9 = this.f14938a;
        m9.f14952D.add(new E(m9, m4));
        return r.f2055a;
    }
}
