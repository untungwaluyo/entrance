package com.microsoft.clarity.g;

import kotlin.jvm.internal.k;

public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final String f14789a;

    /* renamed from: b  reason: collision with root package name */
    public int f14790b;

    /* renamed from: c  reason: collision with root package name */
    public double f14791c;

    /* renamed from: d  reason: collision with root package name */
    public double f14792d;

    /* renamed from: e  reason: collision with root package name */
    public double f14793e;

    /* renamed from: f  reason: collision with root package name */
    public double f14794f;

    /* renamed from: g  reason: collision with root package name */
    public double f14795g;

    public W(String str) {
        k.f(str, "name");
        this.f14789a = str;
    }

    public final void a(double d9) {
        if (this.f14790b == 0) {
            this.f14793e = d9;
            this.f14792d = d9;
        } else {
            this.f14793e = Math.min(d9, this.f14793e);
            this.f14792d = Math.max(d9, this.f14792d);
        }
        int i6 = this.f14790b + 1;
        this.f14790b = i6;
        this.f14791c += d9;
        double d10 = this.f14794f;
        double d11 = d9 - d10;
        double d12 = (d11 / ((double) i6)) + d10;
        this.f14794f = d12;
        this.f14795g = (d11 * (d9 - d12)) + this.f14795g;
    }
}
