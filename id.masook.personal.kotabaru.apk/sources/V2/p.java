package V2;

import I2.D;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;

public final class p extends a {
    public static final Parcelable.Creator<p> CREATOR = new N5.a(5);

    /* renamed from: a  reason: collision with root package name */
    public final LocationRequest f5937a;

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(com.google.android.gms.location.LocationRequest r13, java.util.ArrayList r14, boolean r15, boolean r16, boolean r17, boolean r18, long r19) {
        /*
            r12 = this;
            r0 = r13
            r1 = r19
            r3 = 1
            r4 = 0
            r12.<init>()
            Y2.c r5 = new Y2.c
            int r6 = r0.f13738a
            long r7 = r0.f13739b
            r5.<init>(r6, r7)
            long r6 = r0.f13740c
            r5.d(r6)
            long r6 = r0.f13741d
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0020
            r10 = 1
            goto L_0x0021
        L_0x0020:
            r10 = 0
        L_0x0021:
            java.lang.String r11 = "maxUpdateDelayMillis must be greater than or equal to 0"
            I2.D.a(r11, r10)
            r5.f6469d = r6
            long r6 = r0.f13742e
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 <= 0) goto L_0x0030
            r8 = 1
            goto L_0x0031
        L_0x0030:
            r8 = 0
        L_0x0031:
            java.lang.String r9 = "durationMillis must be greater than 0"
            I2.D.a(r9, r8)
            r5.f6470e = r6
            int r6 = r0.f13743f
            if (r6 <= 0) goto L_0x003e
            r7 = 1
            goto L_0x003f
        L_0x003e:
            r7 = 0
        L_0x003f:
            java.lang.String r8 = "maxUpdates must be greater than 0"
            I2.D.a(r8, r7)
            r5.f6471f = r6
            float r6 = r0.f13744g
            r7 = 0
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x004f
            r7 = 1
            goto L_0x0050
        L_0x004f:
            r7 = 0
        L_0x0050:
            java.lang.String r8 = "minUpdateDistanceMeters must be greater than or equal to 0"
            I2.D.a(r8, r7)
            r5.f6472g = r6
            boolean r6 = r0.f13745h
            r5.f6473h = r6
            long r6 = r0.f13746i
            r5.c(r6)
            int r6 = r0.j
            r5.b(r6)
            r6 = 2
            int r7 = r0.f13747k
            if (r7 == 0) goto L_0x0074
            if (r7 == r3) goto L_0x0074
            if (r7 != r6) goto L_0x0071
            r8 = 2
        L_0x006f:
            r9 = 1
            goto L_0x0076
        L_0x0071:
            r8 = r7
            r9 = 0
            goto L_0x0076
        L_0x0074:
            r8 = r7
            goto L_0x006f
        L_0x0076:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r10[r4] = r8
            if (r9 == 0) goto L_0x00e5
            r5.f6475k = r7
            boolean r7 = r0.f13748l
            r5.f6476l = r7
            android.os.WorkSource r7 = r0.f13749m
            r5.f6477m = r7
            V2.m r0 = r0.f13750n
            if (r0 == 0) goto L_0x0093
            V2.m r0 = r0.f5928f
            if (r0 == 0) goto L_0x0093
            goto L_0x0094
        L_0x0093:
            r4 = 1
        L_0x0094:
            I2.D.b(r4)
            if (r14 == 0) goto L_0x00c0
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L_0x00a1
            r0 = 0
            goto L_0x00be
        L_0x00a1:
            android.os.WorkSource r0 = new android.os.WorkSource
            r0.<init>()
            java.util.Iterator r4 = r14.iterator()
        L_0x00aa:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x00be
            java.lang.Object r7 = r4.next()
            I2.f r7 = (I2.C0074f) r7
            int r8 = r7.f2497a
            java.lang.String r7 = r7.f2498b
            M2.d.a(r0, r8, r7)
            goto L_0x00aa
        L_0x00be:
            r5.f6477m = r0
        L_0x00c0:
            if (r15 == 0) goto L_0x00c5
            r5.b(r3)
        L_0x00c5:
            if (r16 == 0) goto L_0x00c9
            r5.f6475k = r6
        L_0x00c9:
            if (r17 == 0) goto L_0x00cd
            r5.f6476l = r3
        L_0x00cd:
            if (r18 == 0) goto L_0x00d1
            r5.f6473h = r3
        L_0x00d1:
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x00dd
            r5.c(r1)
        L_0x00dd:
            com.google.android.gms.location.LocationRequest r0 = r5.a()
            r1 = r12
            r1.f5937a = r0
            return
        L_0x00e5:
            r1 = r12
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant"
            java.lang.String r2 = java.lang.String.format(r2, r10)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.p.<init>(com.google.android.gms.location.LocationRequest, java.util.ArrayList, boolean, boolean, boolean, boolean, long):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return D.j(this.f5937a, ((p) obj).f5937a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5937a.hashCode();
    }

    public final String toString() {
        return this.f5937a.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.A(parcel, 1, this.f5937a, i6);
        e.F(parcel, E9);
    }
}
