package com.microsoft.clarity.g;

import H7.r;
import V7.a;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

public final class J extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f14757a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J(t tVar) {
        super(0);
        this.f14757a = tVar;
    }

    public final Object invoke() {
        CountDownLatch countDownLatch;
        H h5 = (H) this.f14757a.f20330a;
        if (!(h5 == null || (countDownLatch = h5.f14754d) == null)) {
            countDownLatch.countDown();
        }
        return r.f2055a;
    }
}
