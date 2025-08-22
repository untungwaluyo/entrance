package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.protocol.d  reason: case insensitive filesystem */
public final class C1241d implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public q f19134a;

    /* renamed from: b  reason: collision with root package name */
    public List f19135b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f19136c;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: io.sentry.protocol.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: io.sentry.protocol.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: io.sentry.protocol.d} */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0061, code lost:
        return null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.protocol.C1241d a(io.sentry.protocol.C1241d r4, io.sentry.m2 r5) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = r5.getProguardUuid()
            if (r1 == 0) goto L_0x001f
            io.sentry.protocol.DebugImage r1 = new io.sentry.protocol.DebugImage
            r1.<init>()
            java.lang.String r2 = "proguard"
            r1.setType(r2)
            java.lang.String r2 = r5.getProguardUuid()
            r1.setUuid(r2)
            r0.add(r1)
        L_0x001f:
            java.util.Set r5 = r5.getBundleIds()
            java.util.Iterator r5 = r5.iterator()
        L_0x0027:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0044
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            io.sentry.protocol.DebugImage r2 = new io.sentry.protocol.DebugImage
            r2.<init>()
            java.lang.String r3 = "jvm"
            r2.setType(r3)
            r2.setDebugId(r1)
            r0.add(r2)
            goto L_0x0027
        L_0x0044:
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L_0x0061
            if (r4 != 0) goto L_0x0051
            io.sentry.protocol.d r4 = new io.sentry.protocol.d
            r4.<init>()
        L_0x0051:
            java.util.List r5 = r4.f19135b
            if (r5 != 0) goto L_0x005d
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r0)
            r4.f19135b = r5
            goto L_0x0060
        L_0x005d:
            r5.addAll(r0)
        L_0x0060:
            return r4
        L_0x0061:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.protocol.C1241d.a(io.sentry.protocol.d, io.sentry.m2):io.sentry.protocol.d");
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19134a != null) {
            nVar.p("sdk_info");
            nVar.E(iLogger, this.f19134a);
        }
        if (this.f19135b != null) {
            nVar.p("images");
            nVar.E(iLogger, this.f19135b);
        }
        HashMap hashMap = this.f19136c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19136c, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
