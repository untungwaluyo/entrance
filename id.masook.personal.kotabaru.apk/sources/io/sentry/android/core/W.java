package io.sentry.android.core;

public final class W implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final long f18370a;

    /* renamed from: b  reason: collision with root package name */
    public final long f18371b;

    /* renamed from: c  reason: collision with root package name */
    public final long f18372c;

    /* renamed from: d  reason: collision with root package name */
    public final long f18373d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f18374e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f18375f;

    /* renamed from: g  reason: collision with root package name */
    public final long f18376g;

    public W(long j) {
        this(j, j, 0, 0, false, false, 0);
    }

    public final int compareTo(Object obj) {
        return Long.compare(this.f18371b, ((W) obj).f18371b);
    }

    public W(long j, long j5, long j9, long j10, boolean z9, boolean z10, long j11) {
        this.f18370a = j;
        this.f18371b = j5;
        this.f18372c = j9;
        this.f18373d = j10;
        this.f18374e = z9;
        this.f18375f = z10;
        this.f18376g = j11;
    }
}
