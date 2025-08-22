package com.microsoft.clarity.k;

import H7.r;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.k.k  reason: case insensitive filesystem */
public final class C0772k extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f15110a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0772k(n nVar) {
        super(1);
        this.f15110a = nVar;
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        n nVar = this.f15110a;
        ErrorType errorType = ErrorType.ActivityLifecycle;
        Iterator it = nVar.f15115b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(exc, errorType);
        }
        return r.f2055a;
    }
}
