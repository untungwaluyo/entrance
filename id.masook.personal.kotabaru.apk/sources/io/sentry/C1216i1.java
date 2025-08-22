package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.vendor.gson.stream.c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import k4.u0;

/* renamed from: io.sentry.i1  reason: case insensitive filesystem */
public final class C1216i1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public Integer f18986a;

    /* renamed from: b  reason: collision with root package name */
    public List f18987b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f18988c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1216i1.class != obj.getClass()) {
            return false;
        }
        C1216i1 i1Var = (C1216i1) obj;
        if (!u0.d(this.f18986a, i1Var.f18986a) || !u0.d(this.f18987b, i1Var.f18987b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18986a, this.f18987b});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f18986a != null) {
            nVar.p("segment_id");
            nVar.G(this.f18986a);
        }
        HashMap hashMap = this.f18988c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f18988c, str, nVar, str, iLogger);
            }
        }
        nVar.f();
        c cVar = (c) nVar.f5930b;
        cVar.f19514f = true;
        if (this.f18986a != null) {
            cVar.t();
            cVar.b();
            cVar.f19509a.append("\n");
        }
        List list = this.f18987b;
        if (list != null) {
            nVar.E(iLogger, list);
        }
        cVar.f19514f = false;
    }
}
