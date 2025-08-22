package com.google.android.gms.location;

import J2.a;
import M2.d;
import V2.m;
import V2.r;
import Y2.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import z.e;

public final class LocationRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new N5.a(12);

    /* renamed from: a  reason: collision with root package name */
    public final int f13738a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13739b;

    /* renamed from: c  reason: collision with root package name */
    public final long f13740c;

    /* renamed from: d  reason: collision with root package name */
    public final long f13741d;

    /* renamed from: e  reason: collision with root package name */
    public final long f13742e;

    /* renamed from: f  reason: collision with root package name */
    public final int f13743f;

    /* renamed from: g  reason: collision with root package name */
    public final float f13744g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f13745h;

    /* renamed from: i  reason: collision with root package name */
    public final long f13746i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f13747k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f13748l;

    /* renamed from: m  reason: collision with root package name */
    public final WorkSource f13749m;

    /* renamed from: n  reason: collision with root package name */
    public final m f13750n;

    public LocationRequest(int i6, long j5, long j9, long j10, long j11, long j12, int i9, float f9, boolean z9, long j13, int i10, int i11, boolean z10, WorkSource workSource, m mVar) {
        long j14;
        long j15;
        int i12 = i6;
        this.f13738a = i12;
        if (i12 == 105) {
            this.f13739b = Long.MAX_VALUE;
            j14 = j5;
        } else {
            j14 = j5;
            this.f13739b = j14;
        }
        this.f13740c = j9;
        this.f13741d = j10;
        if (j11 == Long.MAX_VALUE) {
            j15 = j12;
        } else {
            j15 = Math.min(Math.max(1, j11 - SystemClock.elapsedRealtime()), j12);
        }
        this.f13742e = j15;
        this.f13743f = i9;
        this.f13744g = f9;
        this.f13745h = z9;
        this.f13746i = j13 != -1 ? j13 : j14;
        this.j = i10;
        this.f13747k = i11;
        this.f13748l = z10;
        this.f13749m = workSource;
        this.f13750n = mVar;
    }

    public static String b(long j5) {
        String sb;
        if (j5 == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = r.f5946b;
        synchronized (sb2) {
            sb2.setLength(0);
            r.a(j5, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public final boolean a() {
        long j5 = this.f13741d;
        return j5 > 0 && (j5 >> 1) >= this.f13739b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r7 = (com.google.android.gms.location.LocationRequest) r7;
        r0 = r7.f13738a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.location.LocationRequest
            r1 = 0
            if (r0 == 0) goto L_0x007e
            com.google.android.gms.location.LocationRequest r7 = (com.google.android.gms.location.LocationRequest) r7
            int r0 = r7.f13738a
            int r2 = r6.f13738a
            if (r2 != r0) goto L_0x007e
            r0 = 105(0x69, float:1.47E-43)
            if (r2 != r0) goto L_0x0012
            goto L_0x001a
        L_0x0012:
            long r2 = r6.f13739b
            long r4 = r7.f13739b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
        L_0x001a:
            long r2 = r6.f13740c
            long r4 = r7.f13740c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
            boolean r0 = r6.a()
            boolean r2 = r7.a()
            if (r0 != r2) goto L_0x007e
            boolean r0 = r6.a()
            if (r0 == 0) goto L_0x003a
            long r2 = r6.f13741d
            long r4 = r7.f13741d
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
        L_0x003a:
            long r2 = r6.f13742e
            long r4 = r7.f13742e
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
            int r0 = r6.f13743f
            int r2 = r7.f13743f
            if (r0 != r2) goto L_0x007e
            float r0 = r6.f13744g
            float r2 = r7.f13744g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x007e
            boolean r0 = r6.f13745h
            boolean r2 = r7.f13745h
            if (r0 != r2) goto L_0x007e
            int r0 = r6.j
            int r2 = r7.j
            if (r0 != r2) goto L_0x007e
            int r0 = r6.f13747k
            int r2 = r7.f13747k
            if (r0 != r2) goto L_0x007e
            boolean r0 = r6.f13748l
            boolean r2 = r7.f13748l
            if (r0 != r2) goto L_0x007e
            android.os.WorkSource r0 = r6.f13749m
            android.os.WorkSource r2 = r7.f13749m
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x007e
            V2.m r0 = r6.f13750n
            V2.m r7 = r7.f13750n
            boolean r7 = I2.D.j(r0, r7)
            if (r7 == 0) goto L_0x007e
            r7 = 1
            return r7
        L_0x007e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationRequest.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13738a), Long.valueOf(this.f13739b), Long.valueOf(this.f13740c), this.f13749m});
    }

    public final String toString() {
        boolean z9;
        boolean z10;
        String str;
        String str2;
        StringBuilder b9 = e.b("Request[");
        int i6 = this.f13738a;
        boolean z11 = false;
        if (i6 == 105) {
            z9 = true;
        } else {
            z9 = false;
        }
        long j5 = this.f13741d;
        long j9 = this.f13739b;
        if (z9) {
            b9.append(b.c(i6));
            if (j5 > 0) {
                b9.append("/");
                r.a(j5, b9);
            }
        } else {
            b9.append("@");
            if (a()) {
                r.a(j9, b9);
                b9.append("/");
                r.a(j5, b9);
            } else {
                r.a(j9, b9);
            }
            b9.append(" ");
            b9.append(b.c(i6));
        }
        if (this.f13738a == 105) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j10 = this.f13740c;
        if (z10 || j10 != j9) {
            b9.append(", minUpdateInterval=");
            b9.append(b(j10));
        }
        float f9 = this.f13744g;
        if (((double) f9) > 0.0d) {
            b9.append(", minUpdateDistance=");
            b9.append(f9);
        }
        if (this.f13738a == 105) {
            z11 = true;
        }
        long j11 = this.f13746i;
        if (!z11 ? j11 != j9 : j11 != Long.MAX_VALUE) {
            b9.append(", maxUpdateAge=");
            b9.append(b(j11));
        }
        long j12 = this.f13742e;
        if (j12 != Long.MAX_VALUE) {
            b9.append(", duration=");
            r.a(j12, b9);
        }
        int i9 = this.f13743f;
        if (i9 != Integer.MAX_VALUE) {
            b9.append(", maxUpdates=");
            b9.append(i9);
        }
        int i10 = this.f13747k;
        if (i10 != 0) {
            b9.append(", ");
            if (i10 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i10 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else if (i10 == 2) {
                str2 = "THROTTLE_NEVER";
            } else {
                throw new IllegalArgumentException();
            }
            b9.append(str2);
        }
        int i11 = this.j;
        if (i11 != 0) {
            b9.append(", ");
            if (i11 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i11 == 1) {
                str = "GRANULARITY_COARSE";
            } else if (i11 == 2) {
                str = "GRANULARITY_FINE";
            } else {
                throw new IllegalArgumentException();
            }
            b9.append(str);
        }
        if (this.f13745h) {
            b9.append(", waitForAccurateLocation");
        }
        if (this.f13748l) {
            b9.append(", bypass");
        }
        WorkSource workSource = this.f13749m;
        if (!d.c(workSource)) {
            b9.append(", ");
            b9.append(workSource);
        }
        m mVar = this.f13750n;
        if (mVar != null) {
            b9.append(", impersonation=");
            b9.append(mVar);
        }
        b9.append(']');
        return b9.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = K5.e.E(parcel, 20293);
        K5.e.G(parcel, 1, 4);
        parcel.writeInt(this.f13738a);
        K5.e.G(parcel, 2, 8);
        parcel.writeLong(this.f13739b);
        K5.e.G(parcel, 3, 8);
        parcel.writeLong(this.f13740c);
        K5.e.G(parcel, 6, 4);
        parcel.writeInt(this.f13743f);
        K5.e.G(parcel, 7, 4);
        parcel.writeFloat(this.f13744g);
        K5.e.G(parcel, 8, 8);
        parcel.writeLong(this.f13741d);
        K5.e.G(parcel, 9, 4);
        parcel.writeInt(this.f13745h ? 1 : 0);
        K5.e.G(parcel, 10, 8);
        parcel.writeLong(this.f13742e);
        K5.e.G(parcel, 11, 8);
        parcel.writeLong(this.f13746i);
        K5.e.G(parcel, 12, 4);
        parcel.writeInt(this.j);
        K5.e.G(parcel, 13, 4);
        parcel.writeInt(this.f13747k);
        K5.e.G(parcel, 15, 4);
        parcel.writeInt(this.f13748l ? 1 : 0);
        K5.e.A(parcel, 16, this.f13749m, i6);
        K5.e.A(parcel, 17, this.f13750n, i6);
        K5.e.F(parcel, E9);
    }
}
