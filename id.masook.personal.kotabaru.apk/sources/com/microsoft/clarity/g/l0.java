package com.microsoft.clarity.g;

import V7.a;
import java.net.URL;
import kotlin.jvm.internal.l;

public final class l0 extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f14874a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14875b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, String str) {
        super(0);
        this.f14874a = m0Var;
        this.f14875b = str;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.f14874a.a(new URL(this.f14875b)));
    }
}
