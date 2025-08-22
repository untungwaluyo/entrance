package com.microsoft.clarity.g;

import com.microsoft.clarity.i.C0760l;
import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

public final /* synthetic */ class K implements a, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0760l f14758a;

    public K(C0760l lVar) {
        k.f(lVar, "function");
        this.f14758a = lVar;
    }

    public final /* synthetic */ void a(Exception exc, ErrorType errorType) {
        this.f14758a.invoke(exc, errorType);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a) || !(obj instanceof f)) {
            return false;
        }
        return k.a(this.f14758a, ((f) obj).getFunctionDelegate());
    }

    public final H7.a getFunctionDelegate() {
        return this.f14758a;
    }

    public final int hashCode() {
        return this.f14758a.hashCode();
    }
}
