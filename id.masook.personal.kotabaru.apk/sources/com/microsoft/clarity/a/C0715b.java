package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import V7.p;
import com.microsoft.clarity.ClarityConfig;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.b  reason: case insensitive filesystem */
public final class C0715b extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f14651b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0715b(ClarityConfig clarityConfig, p pVar) {
        super(0);
        this.f14650a = clarityConfig;
        this.f14651b = pVar;
    }

    public final Object invoke() {
        this.f14650a.customSignalsCallback = this.f14651b;
        return r.f2055a;
    }
}
