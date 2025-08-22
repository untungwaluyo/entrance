package com.microsoft.clarity.i;

import H7.r;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class y extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f15047a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(M m4) {
        super(1);
        this.f15047a = m4;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        M m4 = this.f15047a;
        ErrorType errorType = ErrorType.EventProcessingTaskExecution;
        m4.getClass();
        k.f(errorType, "errorType");
        m4.f14960h.a(exc, errorType, m4.a());
        return r.f2055a;
    }
}
