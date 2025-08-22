package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.models.ApplicationFramework;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.a  reason: case insensitive filesystem */
public final class C0714a extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ApplicationFramework f14649b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0714a(ClarityConfig clarityConfig, ApplicationFramework applicationFramework) {
        super(0);
        this.f14648a = clarityConfig;
        this.f14649b = applicationFramework;
    }

    public final Object invoke() {
        this.f14648a.applicationFramework = this.f14649b;
        return r.f2055a;
    }
}
