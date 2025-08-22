package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import kotlin.jvm.internal.l;

public final class K extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14948a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public K(M m4) {
        super(0);
        this.f14948a = m4;
    }

    public final Object invoke() {
        com.microsoft.clarity.q.l.b("Enqueuing setting network disconnected tag.");
        this.f14948a.a("Network Disconnected", "true");
        return r.f2055a;
    }
}
