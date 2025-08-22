package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.g.e0;
import com.microsoft.clarity.p.c;
import kotlin.jvm.internal.k;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final e0 f15189a;

    /* renamed from: b  reason: collision with root package name */
    public final c f15190b;

    public s(e0 e0Var, c cVar) {
        k.f(e0Var, "typefaceCollection");
        k.f(cVar, "typefaceStore");
        this.f15189a = e0Var;
        this.f15190b = cVar;
    }

    public final l a(long j, K k2) {
        if (j < 86) {
            return new r(j, k2, this);
        }
        if (j < 91) {
            return new m(j, k2, this);
        }
        if (j < 92) {
            return new n(j, k2, this);
        }
        if (j < 93) {
            return new o(j, k2, this);
        }
        if (j < 94) {
            return new p(j, k2, this);
        }
        return new q(j, k2, this);
    }
}
