package org.joda.time.chrono;

import N8.d;
import java.util.Locale;
import org.joda.time.field.b;

public final class n extends b {

    /* renamed from: c  reason: collision with root package name */
    public final d f21576c;

    /* renamed from: d  reason: collision with root package name */
    public final d f21577d;

    /* renamed from: e  reason: collision with root package name */
    public final d f21578e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ LimitChronology f21579f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(LimitChronology limitChronology, N8.b bVar, d dVar, d dVar2, d dVar3) {
        super(bVar, bVar.y());
        this.f21579f = limitChronology;
        this.f21576c = dVar;
        this.f21577d = dVar2;
        this.f21578e = dVar3;
    }

    public final long C(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long C2 = this.f21592b.C(j);
        limitChronology.U(C2, "resulting");
        return C2;
    }

    public final long D(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long D9 = this.f21592b.D(j);
        limitChronology.U(D9, "resulting");
        return D9;
    }

    public final long E(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long E9 = this.f21592b.E(j);
        limitChronology.U(E9, "resulting");
        return E9;
    }

    public final long F(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long F4 = this.f21592b.F(j);
        limitChronology.U(F4, "resulting");
        return F4;
    }

    public final long G(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long G9 = this.f21592b.G(j);
        limitChronology.U(G9, "resulting");
        return G9;
    }

    public final long H(long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long H8 = this.f21592b.H(j);
        limitChronology.U(H8, "resulting");
        return H8;
    }

    public final long I(int i6, long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long I5 = this.f21592b.I(i6, j);
        limitChronology.U(I5, "resulting");
        return I5;
    }

    public final long J(long j, String str, Locale locale) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long J9 = this.f21592b.J(j, str, locale);
        limitChronology.U(J9, "resulting");
        return J9;
    }

    public final long a(int i6, long j) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long a3 = this.f21592b.a(i6, j);
        limitChronology.U(a3, "resulting");
        return a3;
    }

    public final long b(long j, long j5) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, (String) null);
        long b9 = this.f21592b.b(j, j5);
        limitChronology.U(b9, "resulting");
        return b9;
    }

    public final int c(long j) {
        this.f21579f.U(j, (String) null);
        return this.f21592b.c(j);
    }

    public final String e(long j, Locale locale) {
        this.f21579f.U(j, (String) null);
        return this.f21592b.e(j, locale);
    }

    public final String h(long j, Locale locale) {
        this.f21579f.U(j, (String) null);
        return this.f21592b.h(j, locale);
    }

    public final int j(long j, long j5) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, "minuend");
        limitChronology.U(j5, "subtrahend");
        return this.f21592b.j(j, j5);
    }

    public final long k(long j, long j5) {
        LimitChronology limitChronology = this.f21579f;
        limitChronology.U(j, "minuend");
        limitChronology.U(j5, "subtrahend");
        return this.f21592b.k(j, j5);
    }

    public final d l() {
        return this.f21576c;
    }

    public final d m() {
        return this.f21578e;
    }

    public final int n(Locale locale) {
        return this.f21592b.n(locale);
    }

    public final int p(long j) {
        this.f21579f.U(j, (String) null);
        return this.f21592b.p(j);
    }

    public final d x() {
        return this.f21577d;
    }

    public final boolean z(long j) {
        this.f21579f.U(j, (String) null);
        return this.f21592b.z(j);
    }
}
