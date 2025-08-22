package com.microsoft.clarity.g;

import kotlin.jvm.internal.k;

public final class M {

    /* renamed from: a  reason: collision with root package name */
    public final String f14764a;

    /* renamed from: b  reason: collision with root package name */
    public final long f14765b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14766c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14767d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14768e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14769f;

    /* renamed from: g  reason: collision with root package name */
    public final String f14770g;

    public M(String str, long j, long j5, long j9, long j10, boolean z9, String str2) {
        k.f(str, "url");
        k.f(str2, "installVersion");
        this.f14764a = str;
        this.f14765b = j;
        this.f14766c = j5;
        this.f14767d = j9;
        this.f14768e = j10;
        this.f14769f = z9;
        this.f14770g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m4 = (M) obj;
        if (k.a(this.f14764a, m4.f14764a) && this.f14765b == m4.f14765b && this.f14766c == m4.f14766c && this.f14767d == m4.f14767d && this.f14768e == m4.f14768e && this.f14769f == m4.f14769f && k.a(this.f14770g, m4.f14770g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f14765b;
        int i6 = (int) (j ^ (j >>> 32));
        long j5 = this.f14766c;
        int i9 = (int) (j5 ^ (j5 >>> 32));
        long j9 = this.f14767d;
        long j10 = this.f14768e;
        int i10 = (int) (j10 ^ (j10 >>> 32));
        int hashCode = (i10 + ((((int) (j9 ^ (j9 >>> 32))) + ((i9 + ((i6 + (this.f14764a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z9 = this.f14769f;
        if (z9) {
            z9 = true;
        }
        return this.f14770g.hashCode() + ((hashCode + (z9 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return "ReferrerDetails(url=" + this.f14764a + ", clickTime=" + this.f14765b + ", appInstallTime=" + this.f14766c + ", serverClickTime=" + this.f14767d + ", serverAppInstallTime=" + this.f14768e + ", instantExperienceLaunched=" + this.f14769f + ", installVersion=" + this.f14770g + ')';
    }
}
