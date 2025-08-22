package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.models.LogLevel;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.c  reason: case insensitive filesystem */
public final class C0716c extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogLevel f14653b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0716c(ClarityConfig clarityConfig, LogLevel logLevel) {
        super(0);
        this.f14652a = clarityConfig;
        this.f14653b = logLevel;
    }

    public final Object invoke() {
        this.f14652a.logLevel = this.f14653b;
        return r.f2055a;
    }
}
