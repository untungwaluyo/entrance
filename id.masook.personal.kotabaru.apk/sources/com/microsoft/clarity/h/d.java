package com.microsoft.clarity.h;

import H7.r;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class d extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f14924a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(t tVar) {
        super(1);
        this.f14924a = tVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        b0 b0Var = (b0) this.f14924a.f20330a;
        if (b0Var != null) {
            b0Var.a(exc, ErrorType.UploadSession, (PageMetadata) null);
        }
        return r.f2055a;
    }
}
