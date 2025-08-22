package k4;

import android.support.v4.media.session.h;

/* renamed from: k4.c0  reason: case insensitive filesystem */
public final class C1330c0 extends F0 {

    /* renamed from: a  reason: collision with root package name */
    public final Double f20059a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20060b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f20061c;

    /* renamed from: d  reason: collision with root package name */
    public final int f20062d;

    /* renamed from: e  reason: collision with root package name */
    public final long f20063e;

    /* renamed from: f  reason: collision with root package name */
    public final long f20064f;

    public C1330c0(Double d9, int i6, boolean z9, int i9, long j, long j5) {
        this.f20059a = d9;
        this.f20060b = i6;
        this.f20061c = z9;
        this.f20062d = i9;
        this.f20063e = j;
        this.f20064f = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        Double d9 = this.f20059a;
        if (d9 != null ? d9.equals(((C1330c0) f02).f20059a) : ((C1330c0) f02).f20059a == null) {
            if (this.f20060b == ((C1330c0) f02).f20060b) {
                C1330c0 c0Var = (C1330c0) f02;
                if (this.f20061c == c0Var.f20061c && this.f20062d == c0Var.f20062d && this.f20063e == c0Var.f20063e && this.f20064f == c0Var.f20064f) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        Double d9 = this.f20059a;
        if (d9 == null) {
            i6 = 0;
        } else {
            i6 = d9.hashCode();
        }
        int i10 = (((i6 ^ 1000003) * 1000003) ^ this.f20060b) * 1000003;
        if (this.f20061c) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        long j = this.f20063e;
        long j5 = this.f20064f;
        return ((((((i10 ^ i9) * 1000003) ^ this.f20062d) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{batteryLevel=");
        sb.append(this.f20059a);
        sb.append(", batteryVelocity=");
        sb.append(this.f20060b);
        sb.append(", proximityOn=");
        sb.append(this.f20061c);
        sb.append(", orientation=");
        sb.append(this.f20062d);
        sb.append(", ramUsed=");
        sb.append(this.f20063e);
        sb.append(", diskUsed=");
        return h.p(sb, this.f20064f, "}");
    }
}
