package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class q implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19232a;

    /* renamed from: b  reason: collision with root package name */
    public Integer f19233b;

    /* renamed from: c  reason: collision with root package name */
    public Integer f19234c;

    /* renamed from: d  reason: collision with root package name */
    public Integer f19235d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f19236e;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19232a != null) {
            nVar.p("sdk_name");
            nVar.H(this.f19232a);
        }
        if (this.f19233b != null) {
            nVar.p("version_major");
            nVar.G(this.f19233b);
        }
        if (this.f19234c != null) {
            nVar.p("version_minor");
            nVar.G(this.f19234c);
        }
        if (this.f19235d != null) {
            nVar.p("version_patchlevel");
            nVar.G(this.f19235d);
        }
        HashMap hashMap = this.f19236e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19236e, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
