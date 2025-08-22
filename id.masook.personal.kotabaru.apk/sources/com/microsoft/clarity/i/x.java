package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.LogLevel;
import kotlin.jvm.internal.l;

public final class x extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f15046a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(M m4) {
        super(0);
        this.f15046a = m4;
    }

    public final Object invoke() {
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Task deque size: " + this.f15046a.f14952D.size() + '.');
        ((a) this.f15046a.f14952D.take()).invoke();
        return r.f2055a;
    }
}
