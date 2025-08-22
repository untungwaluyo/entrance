package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.i.t;
import kotlin.jvm.internal.l;

public final class y extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionStartedCallback f14684a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(SessionStartedCallback sessionStartedCallback) {
        super(0);
        this.f14684a = sessionStartedCallback;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        SessionStartedCallback sessionStartedCallback = this.f14684a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    tVar.a(sessionStartedCallback);
                } else {
                    G.f14636k = sessionStartedCallback;
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
