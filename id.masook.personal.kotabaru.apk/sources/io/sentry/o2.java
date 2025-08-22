package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import k4.u0;
import v7.C1806a;

public final class o2 extends A1 implements C1269y0 {

    /* renamed from: p  reason: collision with root package name */
    public File f19056p;

    /* renamed from: q  reason: collision with root package name */
    public String f19057q = "replay_event";

    /* renamed from: r  reason: collision with root package name */
    public n2 f19058r = n2.SESSION;

    /* renamed from: s  reason: collision with root package name */
    public t f19059s = new t();

    /* renamed from: t  reason: collision with root package name */
    public int f19060t;

    /* renamed from: u  reason: collision with root package name */
    public Date f19061u = u0.f();

    /* renamed from: v  reason: collision with root package name */
    public Date f19062v;

    /* renamed from: w  reason: collision with root package name */
    public List f19063w = new ArrayList();
    public List x = new ArrayList();

    /* renamed from: y  reason: collision with root package name */
    public List f19064y = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    public HashMap f19065z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o2.class != obj.getClass()) {
            return false;
        }
        o2 o2Var = (o2) obj;
        if (this.f19060t != o2Var.f19060t || !u0.d(this.f19057q, o2Var.f19057q) || this.f19058r != o2Var.f19058r || !u0.d(this.f19059s, o2Var.f19059s) || !u0.d(this.f19063w, o2Var.f19063w) || !u0.d(this.x, o2Var.x) || !u0.d(this.f19064y, o2Var.f19064y)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19057q, this.f19058r, this.f19059s, Integer.valueOf(this.f19060t), this.f19063w, this.x, this.f19064y});
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("type");
        nVar.H(this.f19057q);
        nVar.p("replay_type");
        nVar.E(iLogger, this.f19058r);
        nVar.p("segment_id");
        nVar.D((long) this.f19060t);
        nVar.p("timestamp");
        nVar.E(iLogger, this.f19061u);
        if (this.f19059s != null) {
            nVar.p("replay_id");
            nVar.E(iLogger, this.f19059s);
        }
        if (this.f19062v != null) {
            nVar.p("replay_start_timestamp");
            nVar.E(iLogger, this.f19062v);
        }
        if (this.f19063w != null) {
            nVar.p("urls");
            nVar.E(iLogger, this.f19063w);
        }
        if (this.x != null) {
            nVar.p("error_ids");
            nVar.E(iLogger, this.x);
        }
        if (this.f19064y != null) {
            nVar.p("trace_ids");
            nVar.E(iLogger, this.f19064y);
        }
        C1806a.m(this, nVar, iLogger);
        HashMap hashMap = this.f19065z;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19065z, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
