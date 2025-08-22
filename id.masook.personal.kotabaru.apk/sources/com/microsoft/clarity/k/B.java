package com.microsoft.clarity.k;

import H7.r;
import com.microsoft.clarity.i.C0750b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class B extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L f15055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ z f15056b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(L l5, z zVar) {
        super(1);
        this.f15055a = l5;
        this.f15056b = zVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        L l5 = this.f15055a;
        ErrorType errorType = ErrorType.ClarityJsInjection;
        Iterator it = l5.f15073b.iterator();
        while (it.hasNext()) {
            ((C0750b) it.next()).a(exc, errorType);
        }
        this.f15055a.f15080i.add(this.f15056b.f15159a);
        return r.f2055a;
    }
}
