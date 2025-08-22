package com.microsoft.clarity.o;

import H7.r;
import V7.a;
import android.os.Trace;
import kotlin.jvm.internal.l;

public final class c extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f15246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ double f15247b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e f15248c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(String str, double d9, e eVar) {
        super(0);
        this.f15246a = str;
        this.f15247b = d9;
        this.f15248c = eVar;
    }

    public final Object invoke() {
        Trace.setCounter(this.f15246a, (long) this.f15247b);
        this.f15248c.f15251b.a(this.f15246a, this.f15247b);
        return r.f2055a;
    }
}
