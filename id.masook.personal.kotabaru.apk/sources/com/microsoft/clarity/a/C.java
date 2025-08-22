package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.l;

public final class C extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionStartedCallback f14623a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C(SessionStartedCallback sessionStartedCallback) {
        super(0);
        this.f14623a = sessionStartedCallback;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        SessionStartedCallback sessionStartedCallback = this.f14623a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    tVar.f15042a.a((V7.l) sessionStartedCallback);
                } else {
                    G.f14638m = sessionStartedCallback;
                    G.f14637l = true;
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
