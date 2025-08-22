package com.microsoft.clarity.g;

import I4.C0094h;
import V7.a;
import V7.l;
import com.microsoft.clarity.q.g;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

public final class V {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f14788a = new ThreadPoolExecutor(3, 3, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    public static final void b(a aVar, l lVar, a aVar2) {
        k.f(aVar, "$logic");
        g.a(aVar, lVar, aVar2, 2);
    }

    public final void a(a aVar, l lVar, a aVar2) {
        k.f(aVar, "logic");
        this.f14788a.execute(new C0094h(aVar, lVar, aVar2, 8));
    }
}
