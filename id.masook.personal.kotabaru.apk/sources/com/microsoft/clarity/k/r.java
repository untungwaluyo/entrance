package com.microsoft.clarity.k;

import com.microsoft.clarity.i.C0749a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class r extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f15130a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(x xVar) {
        super(1);
        this.f15130a = xVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        x xVar = this.f15130a;
        ErrorType errorType = ErrorType.CapturingTouchEvent;
        Iterator it = xVar.f15153a.iterator();
        while (it.hasNext()) {
            ((C0749a) it.next()).a(exc, errorType);
        }
        return H7.r.f2055a;
    }
}
