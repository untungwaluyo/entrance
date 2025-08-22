package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.List;

public final class F implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19102a;

    /* renamed from: b  reason: collision with root package name */
    public final List f19103b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f19104c;

    public F(String str, List list) {
        this.f19102a = str;
        this.f19103b = list;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        String str = this.f19102a;
        if (str != null) {
            nVar.p("rendering_system");
            nVar.H(str);
        }
        List list = this.f19103b;
        if (list != null) {
            nVar.p("windows");
            nVar.E(iLogger, list);
        }
        HashMap hashMap = this.f19104c;
        if (hashMap != null) {
            for (String str2 : hashMap.keySet()) {
                h.x(this.f19104c, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
    }
}
