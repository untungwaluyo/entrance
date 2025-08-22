package io.sentry;

import A1.c;
import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.t;
import java.util.HashMap;

public final class H2 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f18073a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18074b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18075c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18076d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f18077e;

    public H2(t tVar, String str, String str2, String str3) {
        this.f18073a = tVar;
        this.f18074b = str;
        this.f18075c = str2;
        this.f18076d = str3;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("event_id");
        this.f18073a.serialize(nVar, iLogger);
        String str = this.f18074b;
        if (str != null) {
            nVar.p("name");
            nVar.H(str);
        }
        String str2 = this.f18075c;
        if (str2 != null) {
            nVar.p("email");
            nVar.H(str2);
        }
        String str3 = this.f18076d;
        if (str3 != null) {
            nVar.p("comments");
            nVar.H(str3);
        }
        HashMap hashMap = this.f18077e;
        if (hashMap != null) {
            for (String str4 : hashMap.keySet()) {
                h.x(this.f18077e, str4, nVar, str4, iLogger);
            }
        }
        nVar.f();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserFeedback{eventId=");
        sb.append(this.f18073a);
        sb.append(", name='");
        sb.append(this.f18074b);
        sb.append("', email='");
        sb.append(this.f18075c);
        sb.append("', comments='");
        return c.n(sb, this.f18076d, "'}");
    }
}
