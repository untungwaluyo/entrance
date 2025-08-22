package com.microsoft.clarity.k;

import H7.r;
import com.microsoft.clarity.i.C0750b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class H extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L f15066a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H(L l5) {
        super(1);
        this.f15066a = l5;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        L l5 = this.f15066a;
        ErrorType errorType = ErrorType.WebViewChannelMessageProcessing;
        Iterator it = l5.f15073b.iterator();
        while (it.hasNext()) {
            ((C0750b) it.next()).a(exc, errorType);
        }
        return r.f2055a;
    }
}
