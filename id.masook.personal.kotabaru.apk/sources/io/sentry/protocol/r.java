package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.Q1;
import io.sentry.V0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public final class r implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19237a;

    /* renamed from: b  reason: collision with root package name */
    public String f19238b;

    /* renamed from: c  reason: collision with root package name */
    public CopyOnWriteArraySet f19239c;

    /* renamed from: d  reason: collision with root package name */
    public CopyOnWriteArraySet f19240d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f19241e;

    public r(String str, String str2) {
        this.f19237a = str;
        this.f19238b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (!this.f19237a.equals(rVar.f19237a) || !this.f19238b.equals(rVar.f19238b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19237a, this.f19238b});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("name");
        nVar.H(this.f19237a);
        nVar.p("version");
        nVar.H(this.f19238b);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f19239c;
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = Q1.c().f18145b;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.f19240d;
        if (copyOnWriteArraySet2 == null) {
            copyOnWriteArraySet2 = Q1.c().f18144a;
        }
        if (!copyOnWriteArraySet.isEmpty()) {
            nVar.p("packages");
            nVar.E(iLogger, copyOnWriteArraySet);
        }
        if (!copyOnWriteArraySet2.isEmpty()) {
            nVar.p("integrations");
            nVar.E(iLogger, copyOnWriteArraySet2);
        }
        HashMap hashMap = this.f19241e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19241e, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
