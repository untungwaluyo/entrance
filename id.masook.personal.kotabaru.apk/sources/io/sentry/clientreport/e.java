package io.sentry.clientreport;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;

public final class e implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f18893a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18894b;

    /* renamed from: c  reason: collision with root package name */
    public final Long f18895c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f18896d;

    public e(String str, String str2, Long l5) {
        this.f18893a = str;
        this.f18894b = str2;
        this.f18895c = l5;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("reason");
        nVar.H(this.f18893a);
        nVar.p("category");
        nVar.H(this.f18894b);
        nVar.p("quantity");
        nVar.G(this.f18895c);
        HashMap hashMap = this.f18896d;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f18896d, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }

    public final String toString() {
        return "DiscardedEvent{reason='" + this.f18893a + "', category='" + this.f18894b + "', quantity=" + this.f18895c + '}';
    }
}
