package org.joda.time.tz;

import org.joda.time.DateTimeZone;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f21619a;

    /* renamed from: b  reason: collision with root package name */
    public final DateTimeZone f21620b;

    /* renamed from: c  reason: collision with root package name */
    public a f21621c;

    /* renamed from: d  reason: collision with root package name */
    public String f21622d;

    /* renamed from: e  reason: collision with root package name */
    public int f21623e = Integer.MIN_VALUE;

    /* renamed from: f  reason: collision with root package name */
    public int f21624f = Integer.MIN_VALUE;

    public a(long j, DateTimeZone dateTimeZone) {
        this.f21619a = j;
        this.f21620b = dateTimeZone;
    }

    public final String a(long j) {
        a aVar = this.f21621c;
        if (aVar != null && j >= aVar.f21619a) {
            return aVar.a(j);
        }
        if (this.f21622d == null) {
            this.f21622d = this.f21620b.j(this.f21619a);
        }
        return this.f21622d;
    }

    public final int b(long j) {
        a aVar = this.f21621c;
        if (aVar != null && j >= aVar.f21619a) {
            return aVar.b(j);
        }
        if (this.f21623e == Integer.MIN_VALUE) {
            this.f21623e = this.f21620b.l(this.f21619a);
        }
        return this.f21623e;
    }

    public final int c(long j) {
        a aVar = this.f21621c;
        if (aVar != null && j >= aVar.f21619a) {
            return aVar.c(j);
        }
        if (this.f21624f == Integer.MIN_VALUE) {
            this.f21624f = this.f21620b.p(this.f21619a);
        }
        return this.f21624f;
    }
}
