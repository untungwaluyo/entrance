package com.microsoft.clarity.g;

import H7.r;
import android.support.v4.media.session.i;
import com.microsoft.clarity.models.LogLevel;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class a0 extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f14807a = new a0();

    public a0() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        if (com.microsoft.clarity.q.l.a(LogLevel.Error)) {
            com.microsoft.clarity.q.l.c(exc.getMessage());
            com.microsoft.clarity.q.l.c(i.B(exc));
        }
        return r.f2055a;
    }
}
