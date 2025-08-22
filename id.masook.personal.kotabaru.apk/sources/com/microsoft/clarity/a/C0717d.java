package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.ClarityConfig;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.d  reason: case insensitive filesystem */
public final class C0717d extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f14655b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0717d(ClarityConfig clarityConfig, String str) {
        super(0);
        this.f14654a = clarityConfig;
        this.f14655b = str;
    }

    public final Object invoke() {
        this.f14654a.userId = this.f14655b;
        return r.f2055a;
    }
}
