package com.microsoft.clarity.g;

import H7.r;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.g.z  reason: case insensitive filesystem */
public final class C0748z extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A f14915a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0748z(A a3) {
        super(1);
        this.f14915a = a3;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        this.f14915a.f14731d.a(exc, ErrorType.RetrievingAppInstallReferrer, (PageMetadata) null);
        return r.f2055a;
    }
}
