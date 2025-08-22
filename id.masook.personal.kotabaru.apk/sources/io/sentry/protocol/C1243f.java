package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import k4.u0;

/* renamed from: io.sentry.protocol.f  reason: case insensitive filesystem */
public final class C1243f implements C1269y0 {

    /* renamed from: A  reason: collision with root package name */
    public String f19137A;

    /* renamed from: B  reason: collision with root package name */
    public String f19138B;

    /* renamed from: C  reason: collision with root package name */
    public String f19139C;

    /* renamed from: D  reason: collision with root package name */
    public Float f19140D;

    /* renamed from: E  reason: collision with root package name */
    public Integer f19141E;

    /* renamed from: F  reason: collision with root package name */
    public Double f19142F;

    /* renamed from: G  reason: collision with root package name */
    public String f19143G;

    /* renamed from: H  reason: collision with root package name */
    public String f19144H;

    /* renamed from: I  reason: collision with root package name */
    public ConcurrentHashMap f19145I;

    /* renamed from: a  reason: collision with root package name */
    public String f19146a;

    /* renamed from: b  reason: collision with root package name */
    public String f19147b;

    /* renamed from: c  reason: collision with root package name */
    public String f19148c;

    /* renamed from: d  reason: collision with root package name */
    public String f19149d;

    /* renamed from: e  reason: collision with root package name */
    public String f19150e;

    /* renamed from: f  reason: collision with root package name */
    public String f19151f;

    /* renamed from: g  reason: collision with root package name */
    public String[] f19152g;

    /* renamed from: h  reason: collision with root package name */
    public Float f19153h;

    /* renamed from: i  reason: collision with root package name */
    public Boolean f19154i;
    public Boolean j;

    /* renamed from: k  reason: collision with root package name */
    public C1242e f19155k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f19156l;

    /* renamed from: m  reason: collision with root package name */
    public Long f19157m;

    /* renamed from: n  reason: collision with root package name */
    public Long f19158n;

    /* renamed from: o  reason: collision with root package name */
    public Long f19159o;

    /* renamed from: p  reason: collision with root package name */
    public Boolean f19160p;

    /* renamed from: q  reason: collision with root package name */
    public Long f19161q;

    /* renamed from: r  reason: collision with root package name */
    public Long f19162r;

    /* renamed from: s  reason: collision with root package name */
    public Long f19163s;

    /* renamed from: t  reason: collision with root package name */
    public Long f19164t;

    /* renamed from: u  reason: collision with root package name */
    public Integer f19165u;

    /* renamed from: v  reason: collision with root package name */
    public Integer f19166v;

    /* renamed from: w  reason: collision with root package name */
    public Float f19167w;
    public Integer x;

    /* renamed from: y  reason: collision with root package name */
    public Date f19168y;

    /* renamed from: z  reason: collision with root package name */
    public TimeZone f19169z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1243f.class != obj.getClass()) {
            return false;
        }
        C1243f fVar = (C1243f) obj;
        if (!u0.d(this.f19146a, fVar.f19146a) || !u0.d(this.f19147b, fVar.f19147b) || !u0.d(this.f19148c, fVar.f19148c) || !u0.d(this.f19149d, fVar.f19149d) || !u0.d(this.f19150e, fVar.f19150e) || !u0.d(this.f19151f, fVar.f19151f) || !Arrays.equals(this.f19152g, fVar.f19152g) || !u0.d(this.f19153h, fVar.f19153h) || !u0.d(this.f19154i, fVar.f19154i) || !u0.d(this.j, fVar.j) || this.f19155k != fVar.f19155k || !u0.d(this.f19156l, fVar.f19156l) || !u0.d(this.f19157m, fVar.f19157m) || !u0.d(this.f19158n, fVar.f19158n) || !u0.d(this.f19159o, fVar.f19159o) || !u0.d(this.f19160p, fVar.f19160p) || !u0.d(this.f19161q, fVar.f19161q) || !u0.d(this.f19162r, fVar.f19162r) || !u0.d(this.f19163s, fVar.f19163s) || !u0.d(this.f19164t, fVar.f19164t) || !u0.d(this.f19165u, fVar.f19165u) || !u0.d(this.f19166v, fVar.f19166v) || !u0.d(this.f19167w, fVar.f19167w) || !u0.d(this.x, fVar.x) || !u0.d(this.f19168y, fVar.f19168y) || !u0.d(this.f19137A, fVar.f19137A) || !u0.d(this.f19138B, fVar.f19138B) || !u0.d(this.f19139C, fVar.f19139C) || !u0.d(this.f19140D, fVar.f19140D) || !u0.d(this.f19141E, fVar.f19141E) || !u0.d(this.f19142F, fVar.f19142F) || !u0.d(this.f19143G, fVar.f19143G) || !u0.d(this.f19144H, fVar.f19144H)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(new Object[]{this.f19146a, this.f19147b, this.f19148c, this.f19149d, this.f19150e, this.f19151f, this.f19153h, this.f19154i, this.j, this.f19155k, this.f19156l, this.f19157m, this.f19158n, this.f19159o, this.f19160p, this.f19161q, this.f19162r, this.f19163s, this.f19164t, this.f19165u, this.f19166v, this.f19167w, this.x, this.f19168y, this.f19169z, this.f19137A, this.f19138B, this.f19139C, this.f19140D, this.f19141E, this.f19142F, this.f19143G, this.f19144H}) * 31) + Arrays.hashCode(this.f19152g);
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19146a != null) {
            nVar.p("name");
            nVar.H(this.f19146a);
        }
        if (this.f19147b != null) {
            nVar.p("manufacturer");
            nVar.H(this.f19147b);
        }
        if (this.f19148c != null) {
            nVar.p("brand");
            nVar.H(this.f19148c);
        }
        if (this.f19149d != null) {
            nVar.p("family");
            nVar.H(this.f19149d);
        }
        if (this.f19150e != null) {
            nVar.p("model");
            nVar.H(this.f19150e);
        }
        if (this.f19151f != null) {
            nVar.p("model_id");
            nVar.H(this.f19151f);
        }
        if (this.f19152g != null) {
            nVar.p("archs");
            nVar.E(iLogger, this.f19152g);
        }
        if (this.f19153h != null) {
            nVar.p("battery_level");
            nVar.G(this.f19153h);
        }
        if (this.f19154i != null) {
            nVar.p("charging");
            nVar.F(this.f19154i);
        }
        if (this.j != null) {
            nVar.p("online");
            nVar.F(this.j);
        }
        if (this.f19155k != null) {
            nVar.p("orientation");
            nVar.E(iLogger, this.f19155k);
        }
        if (this.f19156l != null) {
            nVar.p("simulator");
            nVar.F(this.f19156l);
        }
        if (this.f19157m != null) {
            nVar.p("memory_size");
            nVar.G(this.f19157m);
        }
        if (this.f19158n != null) {
            nVar.p("free_memory");
            nVar.G(this.f19158n);
        }
        if (this.f19159o != null) {
            nVar.p("usable_memory");
            nVar.G(this.f19159o);
        }
        if (this.f19160p != null) {
            nVar.p("low_memory");
            nVar.F(this.f19160p);
        }
        if (this.f19161q != null) {
            nVar.p("storage_size");
            nVar.G(this.f19161q);
        }
        if (this.f19162r != null) {
            nVar.p("free_storage");
            nVar.G(this.f19162r);
        }
        if (this.f19163s != null) {
            nVar.p("external_storage_size");
            nVar.G(this.f19163s);
        }
        if (this.f19164t != null) {
            nVar.p("external_free_storage");
            nVar.G(this.f19164t);
        }
        if (this.f19165u != null) {
            nVar.p("screen_width_pixels");
            nVar.G(this.f19165u);
        }
        if (this.f19166v != null) {
            nVar.p("screen_height_pixels");
            nVar.G(this.f19166v);
        }
        if (this.f19167w != null) {
            nVar.p("screen_density");
            nVar.G(this.f19167w);
        }
        if (this.x != null) {
            nVar.p("screen_dpi");
            nVar.G(this.x);
        }
        if (this.f19168y != null) {
            nVar.p("boot_time");
            nVar.E(iLogger, this.f19168y);
        }
        if (this.f19169z != null) {
            nVar.p("timezone");
            nVar.E(iLogger, this.f19169z);
        }
        if (this.f19137A != null) {
            nVar.p("id");
            nVar.H(this.f19137A);
        }
        if (this.f19139C != null) {
            nVar.p("connection_type");
            nVar.H(this.f19139C);
        }
        if (this.f19140D != null) {
            nVar.p("battery_temperature");
            nVar.G(this.f19140D);
        }
        if (this.f19138B != null) {
            nVar.p("locale");
            nVar.H(this.f19138B);
        }
        if (this.f19141E != null) {
            nVar.p("processor_count");
            nVar.G(this.f19141E);
        }
        if (this.f19142F != null) {
            nVar.p("processor_frequency");
            nVar.G(this.f19142F);
        }
        if (this.f19143G != null) {
            nVar.p("cpu_description");
            nVar.H(this.f19143G);
        }
        if (this.f19144H != null) {
            nVar.p("chipset");
            nVar.H(this.f19144H);
        }
        ConcurrentHashMap concurrentHashMap = this.f19145I;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19145I, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
