package com.microsoft.clarity.i;

import H7.r;
import V7.p;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.i.k  reason: case insensitive filesystem */
public final /* synthetic */ class C0759k extends i implements p {
    public C0759k(r rVar) {
        super(2, rVar, r.class, "processError", "processError(Ljava/lang/Exception;Lcom/microsoft/clarity/models/telemetry/ErrorType;)V", 0);
    }

    public final Object invoke(Object obj, Object obj2) {
        Exception exc = (Exception) obj;
        ErrorType errorType = (ErrorType) obj2;
        k.f(exc, "p0");
        k.f(errorType, "p1");
        r.a((r) this.receiver, exc, errorType);
        return r.f2055a;
    }
}
