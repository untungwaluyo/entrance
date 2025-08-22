package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.ob;
import java.util.List;

public final class pj implements ob.b {

    /* renamed from: c  reason: collision with root package name */
    public static int f12498c;

    /* renamed from: e  reason: collision with root package name */
    public static int f12499e;

    /* renamed from: a  reason: collision with root package name */
    final pc f12500a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ob> f12501b;

    /* renamed from: d  reason: collision with root package name */
    final pg f12502d;

    /* renamed from: f  reason: collision with root package name */
    private final nz f12503f;

    /* renamed from: g  reason: collision with root package name */
    private final pi f12504g;

    /* renamed from: h  reason: collision with root package name */
    private final no f12505h;

    /* renamed from: i  reason: collision with root package name */
    private final on f12506i;
    private final int j;

    /* renamed from: k  reason: collision with root package name */
    private final int f12507k;

    /* renamed from: l  reason: collision with root package name */
    private final int f12508l;

    /* renamed from: n  reason: collision with root package name */
    private final int f12509n;

    /* renamed from: o  reason: collision with root package name */
    private int f12510o;

    public pj(List<ob> list, pi piVar, pg pgVar, pc pcVar, int i6, on onVar, no noVar, nz nzVar, int i9, int i10, int i11) {
        this.f12501b = list;
        this.f12500a = pcVar;
        this.f12504g = piVar;
        this.f12502d = pgVar;
        this.j = i6;
        this.f12506i = onVar;
        this.f12505h = noVar;
        this.f12503f = nzVar;
        this.f12509n = i9;
        this.f12507k = i10;
        this.f12508l = i11;
    }

    public static int h() {
        int i6 = f12499e;
        int i9 = i6 % 5881462;
        f12499e = i6 + 1;
        if (i9 != 0) {
            return f12498c;
        }
        int myPid = Process.myPid();
        f12498c = myPid;
        return myPid;
    }

    public final int a() {
        return this.f12507k;
    }

    public final pi b() {
        return this.f12504g;
    }

    public final on c() {
        return this.f12506i;
    }

    public final int d() {
        return this.f12508l;
    }

    public final int e() {
        return this.f12509n;
    }

    public final nz g() {
        return this.f12503f;
    }

    public final no i() {
        return this.f12505h;
    }

    public final oo c(on onVar) {
        return e(onVar, this.f12504g, this.f12502d, this.f12500a);
    }

    public final oo e(on onVar, pi piVar, pg pgVar, pc pcVar) {
        if (this.j < this.f12501b.size()) {
            this.f12510o++;
            if (this.f12502d != null && !this.f12500a.d(onVar.e())) {
                StringBuilder sb = new StringBuilder("network interceptor ");
                sb.append(this.f12501b.get(this.j - 1));
                sb.append(" must retain the same host and port");
                throw new IllegalStateException(sb.toString());
            } else if (this.f12502d == null || this.f12510o <= 1) {
                pj pjVar = new pj(this.f12501b, piVar, pgVar, pcVar, this.j + 1, onVar, this.f12505h, this.f12503f, this.f12509n, this.f12507k, this.f12508l);
                ob obVar = this.f12501b.get(this.j);
                oo b9 = obVar.b(pjVar);
                if (pgVar != null && this.j + 1 < this.f12501b.size() && pjVar.f12510o != 1) {
                    StringBuilder sb2 = new StringBuilder("network interceptor ");
                    sb2.append(obVar);
                    sb2.append(" must call proceed() exactly once");
                    throw new IllegalStateException(sb2.toString());
                } else if (b9 == null) {
                    StringBuilder sb3 = new StringBuilder("interceptor ");
                    sb3.append(obVar);
                    sb3.append(" returned null");
                    throw new NullPointerException(sb3.toString());
                } else if (b9.c() != null) {
                    return b9;
                } else {
                    StringBuilder sb4 = new StringBuilder("interceptor ");
                    sb4.append(obVar);
                    sb4.append(" returned a response with no body");
                    throw new IllegalStateException(sb4.toString());
                }
            } else {
                StringBuilder sb5 = new StringBuilder("network interceptor ");
                sb5.append(this.f12501b.get(this.j - 1));
                sb5.append(" must call proceed() exactly once");
                throw new IllegalStateException(sb5.toString());
            }
        } else {
            throw new AssertionError();
        }
    }
}
