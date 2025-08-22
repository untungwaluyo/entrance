package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class V1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18173a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f18174b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractMap f18175c;

    public /* synthetic */ V1(Object obj, int i6) {
        this.f18173a = i6;
        this.f18174b = obj;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        switch (this.f18173a) {
            case 0:
                n nVar = (n) v0;
                nVar.a();
                nVar.p("items");
                nVar.E(iLogger, (List) this.f18174b);
                HashMap hashMap = (HashMap) this.f18175c;
                if (hashMap != null) {
                    for (String str : hashMap.keySet()) {
                        h.x((HashMap) this.f18175c, str, nVar, str, iLogger);
                    }
                }
                nVar.f();
                return;
            default:
                n nVar2 = (n) v0;
                nVar2.a();
                String str2 = (String) this.f18174b;
                if (str2 != null) {
                    nVar2.p("source");
                    nVar2.E(iLogger, str2);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f18175c;
                if (concurrentHashMap != null) {
                    for (String str3 : concurrentHashMap.keySet()) {
                        h.y((ConcurrentHashMap) this.f18175c, str3, nVar2, str3, iLogger);
                    }
                }
                nVar2.f();
                return;
        }
    }
}
