package com.facetec.sdk;

import java.util.concurrent.TimeUnit;

public final class rd extends rn {

    /* renamed from: e  reason: collision with root package name */
    public rn f12988e;

    public rd(rn rnVar) {
        if (rnVar != null) {
            this.f12988e = rnVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final rn a(long j) {
        return this.f12988e.a(j);
    }

    public final long a_() {
        return this.f12988e.a_();
    }

    public final boolean b_() {
        return this.f12988e.b_();
    }

    public final long c_() {
        return this.f12988e.c_();
    }

    public final rn d(long j, TimeUnit timeUnit) {
        return this.f12988e.d(j, timeUnit);
    }

    public final rn d_() {
        return this.f12988e.d_();
    }

    public final rn e_() {
        return this.f12988e.e_();
    }

    public final void g() {
        this.f12988e.g();
    }
}
