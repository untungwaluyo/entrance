package io.sentry.protocol;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.AbstractMap;
import java.util.Arrays;
import k4.u0;

/* renamed from: io.sentry.protocol.g  reason: case insensitive filesystem */
public final class C1244g implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19170a;

    /* renamed from: b  reason: collision with root package name */
    public String f19171b;

    /* renamed from: c  reason: collision with root package name */
    public String f19172c;

    /* renamed from: d  reason: collision with root package name */
    public t f19173d;

    /* renamed from: e  reason: collision with root package name */
    public t f19174e;

    /* renamed from: f  reason: collision with root package name */
    public String f19175f;

    /* renamed from: g  reason: collision with root package name */
    public AbstractMap f19176g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1244g)) {
            return false;
        }
        C1244g gVar = (C1244g) obj;
        if (!u0.d(this.f19170a, gVar.f19170a) || !u0.d(this.f19171b, gVar.f19171b) || !u0.d(this.f19172c, gVar.f19172c) || !u0.d(this.f19173d, gVar.f19173d) || !u0.d(this.f19174e, gVar.f19174e) || !u0.d(this.f19175f, gVar.f19175f) || !u0.d(this.f19176g, gVar.f19176g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19170a, this.f19171b, this.f19172c, this.f19173d, this.f19174e, this.f19175f, this.f19176g});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("message");
        nVar.H(this.f19170a);
        if (this.f19171b != null) {
            nVar.p("contact_email");
            nVar.H(this.f19171b);
        }
        if (this.f19172c != null) {
            nVar.p("name");
            nVar.H(this.f19172c);
        }
        if (this.f19173d != null) {
            nVar.p("associated_event_id");
            this.f19173d.serialize(nVar, iLogger);
        }
        if (this.f19174e != null) {
            nVar.p("replay_id");
            this.f19174e.serialize(nVar, iLogger);
        }
        if (this.f19175f != null) {
            nVar.p("url");
            nVar.H(this.f19175f);
        }
        AbstractMap abstractMap = this.f19176g;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                Object obj = this.f19176g.get(str);
                nVar.p(str);
                nVar.E(iLogger, obj);
            }
        }
        nVar.f();
    }

    public final String toString() {
        return "Feedback{message='" + this.f19170a + "', contactEmail='" + this.f19171b + "', name='" + this.f19172c + "', associatedEventId=" + this.f19173d + ", replayId=" + this.f19174e + ", url='" + this.f19175f + "', unknown=" + this.f19176g + '}';
    }
}
