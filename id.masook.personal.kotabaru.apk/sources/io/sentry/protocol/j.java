package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class j implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19190a = 1;

    /* renamed from: b  reason: collision with root package name */
    public String f19191b;

    /* renamed from: c  reason: collision with root package name */
    public Object f19192c;

    /* renamed from: d  reason: collision with root package name */
    public AbstractMap f19193d;

    public /* synthetic */ j() {
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        switch (this.f19190a) {
            case 0:
                n nVar = (n) v0;
                nVar.a();
                nVar.p("value");
                nVar.G((Number) this.f19192c);
                String str = this.f19191b;
                if (str != null) {
                    nVar.p("unit");
                    nVar.H(str);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f19193d;
                if (concurrentHashMap != null) {
                    for (String str2 : concurrentHashMap.keySet()) {
                        h.y((ConcurrentHashMap) this.f19193d, str2, nVar, str2, iLogger);
                    }
                }
                nVar.f();
                return;
            default:
                n nVar2 = (n) v0;
                nVar2.a();
                nVar2.p("type");
                nVar2.E(iLogger, this.f19191b);
                nVar2.p("value");
                nVar2.E(iLogger, this.f19192c);
                HashMap hashMap = (HashMap) this.f19193d;
                if (hashMap != null) {
                    for (String str3 : hashMap.keySet()) {
                        h.x((HashMap) this.f19193d, str3, nVar2, str3, iLogger);
                    }
                }
                nVar2.f();
                return;
        }
    }

    public j(String str, Number number) {
        this.f19192c = number;
        this.f19191b = str;
    }
}
