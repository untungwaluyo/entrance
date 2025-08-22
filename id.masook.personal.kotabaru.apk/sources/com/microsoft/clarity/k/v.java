package com.microsoft.clarity.k;

import H7.r;
import com.microsoft.clarity.i.C0749a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class v extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f15148a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v(x xVar) {
        super(1);
        this.f15148a = xVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        x xVar = this.f15148a;
        ErrorType errorType = ErrorType.SettingWindowCallback;
        Iterator it = xVar.f15153a.iterator();
        while (it.hasNext()) {
            ((C0749a) it.next()).a(exc, errorType);
        }
        return r.f2055a;
    }
}
