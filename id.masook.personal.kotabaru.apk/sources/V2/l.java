package V2;

import F2.d;
import H2.o;
import I2.C0075g;
import I2.C0078j;
import S2.a;
import Y2.b;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import u.i;

public final class l extends C0078j {

    /* renamed from: A  reason: collision with root package name */
    public final i f5920A = new i(0);

    /* renamed from: B  reason: collision with root package name */
    public final i f5921B = new i(0);

    /* renamed from: z  reason: collision with root package name */
    public final i f5922z = new i(0);

    public l(Context context, Looper looper, C0075g gVar, o oVar, o oVar2) {
        super(context, looper, 23, gVar, oVar, oVar2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0061 A[Catch:{ all -> 0x00ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ae A[Catch:{ all -> 0x00ac }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(V2.j r23, com.google.android.gms.location.LocationRequest r24, f3.C0933j r25) {
        /*
            r22 = this;
            r1 = r22
            r0 = r25
            H2.i r2 = r23.a()
            java.lang.Object r3 = r2.f1922b
            H2.g r3 = (H2.g) r3
            java.util.Objects.requireNonNull(r3)
            F2.d[] r4 = r22.h()
            r5 = 0
            r6 = 0
            if (r4 == 0) goto L_0x003a
            r7 = 0
        L_0x0018:
            int r8 = r4.length
            if (r7 >= r8) goto L_0x002b
            r8 = r4[r7]
            java.lang.String r9 = "location_updates_with_callback"
            java.lang.String r10 = r8.f1138a
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0028
            goto L_0x002c
        L_0x0028:
            int r7 = r7 + 1
            goto L_0x0018
        L_0x002b:
            r8 = r5
        L_0x002c:
            if (r8 != 0) goto L_0x002f
            goto L_0x003a
        L_0x002f:
            long r7 = r8.a()
            r9 = 1
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 < 0) goto L_0x003a
            r6 = 1
        L_0x003a:
            u.i r4 = r1.f5920A
            monitor-enter(r4)
            u.i r7 = r1.f5920A     // Catch:{ all -> 0x00ac }
            java.lang.Object r7 = r7.get(r3)     // Catch:{ all -> 0x00ac }
            V2.k r7 = (V2.k) r7     // Catch:{ all -> 0x00ac }
            if (r7 == 0) goto L_0x0052
            if (r6 == 0) goto L_0x004a
            goto L_0x0052
        L_0x004a:
            V2.j r8 = r7.f5919h     // Catch:{ all -> 0x00ac }
            r8.d(r2)     // Catch:{ all -> 0x00ac }
            r12 = r7
            r7 = r5
            goto L_0x005f
        L_0x0052:
            V2.k r2 = new V2.k     // Catch:{ all -> 0x00ac }
            r8 = r23
            r2.<init>(r8)     // Catch:{ all -> 0x00ac }
            u.i r8 = r1.f5920A     // Catch:{ all -> 0x00ac }
            r8.put(r3, r2)     // Catch:{ all -> 0x00ac }
            r12 = r2
        L_0x005f:
            if (r6 == 0) goto L_0x00ae
            android.os.IInterface r2 = r22.t()     // Catch:{ all -> 0x00ac }
            V2.C r2 = (V2.C) r2     // Catch:{ all -> 0x00ac }
            Y2.b r6 = r3.f1919a     // Catch:{ all -> 0x00ac }
            int r6 = java.lang.System.identityHashCode(r6)     // Catch:{ all -> 0x00ac }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ac }
            r8.<init>()     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = r3.f1920b     // Catch:{ all -> 0x00ac }
            r8.append(r3)     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = "@"
            r8.append(r3)     // Catch:{ all -> 0x00ac }
            r8.append(r6)     // Catch:{ all -> 0x00ac }
            java.lang.String r13 = r8.toString()     // Catch:{ all -> 0x00ac }
            V2.o r3 = new V2.o     // Catch:{ all -> 0x00ac }
            if (r7 != 0) goto L_0x0089
            r10 = r5
            goto L_0x008a
        L_0x0089:
            r10 = r7
        L_0x008a:
            r9 = 2
            r6 = 0
            r8 = r3
            r11 = r12
            r12 = r6
            r8.<init>(r9, r10, r11, r12, r13)     // Catch:{ all -> 0x00ac }
            V2.h r6 = new V2.h     // Catch:{ all -> 0x00ac }
            r6.<init>(r5, r0)     // Catch:{ all -> 0x00ac }
            android.os.Parcel r0 = r2.g()     // Catch:{ all -> 0x00ac }
            V2.C0218c.b(r0, r3)     // Catch:{ all -> 0x00ac }
            r5 = r24
            V2.C0218c.b(r0, r5)     // Catch:{ all -> 0x00ac }
            r0.writeStrongBinder(r6)     // Catch:{ all -> 0x00ac }
            r3 = 88
            r2.P(r0, r3)     // Catch:{ all -> 0x00ac }
            goto L_0x0102
        L_0x00ac:
            r0 = move-exception
            goto L_0x0104
        L_0x00ae:
            r5 = r24
            android.os.IInterface r2 = r22.t()     // Catch:{ all -> 0x00ac }
            V2.C r2 = (V2.C) r2     // Catch:{ all -> 0x00ac }
            V2.p r10 = new V2.p     // Catch:{ all -> 0x00ac }
            r18 = 0
            r19 = 0
            r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = 0
            r16 = 0
            r17 = 0
            r13 = r10
            r14 = r24
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00ac }
            V2.e r14 = new V2.e     // Catch:{ all -> 0x00ac }
            r14.<init>(r0, r12)     // Catch:{ all -> 0x00ac }
            Y2.b r0 = r3.f1919a     // Catch:{ all -> 0x00ac }
            int r0 = java.lang.System.identityHashCode(r0)     // Catch:{ all -> 0x00ac }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ac }
            r5.<init>()     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = r3.f1920b     // Catch:{ all -> 0x00ac }
            r5.append(r3)     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = "@"
            r5.append(r3)     // Catch:{ all -> 0x00ac }
            r5.append(r0)     // Catch:{ all -> 0x00ac }
            java.lang.String r15 = r5.toString()     // Catch:{ all -> 0x00ac }
            V2.q r0 = new V2.q     // Catch:{ all -> 0x00ac }
            r13 = 0
            r9 = 1
            r11 = 0
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x00ac }
            android.os.Parcel r3 = r2.g()     // Catch:{ all -> 0x00ac }
            V2.C0218c.b(r3, r0)     // Catch:{ all -> 0x00ac }
            r0 = 59
            r2.P(r3, r0)     // Catch:{ all -> 0x00ac }
        L_0x0102:
            monitor-exit(r4)     // Catch:{ all -> 0x00ac }
            return
        L_0x0104:
            monitor-exit(r4)     // Catch:{ all -> 0x00ac }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.l.B(V2.j, com.google.android.gms.location.LocationRequest, f3.j):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00bd, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(H2.g r10, boolean r11, f3.C0933j r12) {
        /*
            r9 = this;
            u.i r0 = r9.f5920A
            monitor-enter(r0)
            u.i r1 = r9.f5920A     // Catch:{ all -> 0x0015 }
            java.lang.Object r10 = r1.remove(r10)     // Catch:{ all -> 0x0015 }
            r5 = r10
            V2.k r5 = (V2.k) r5     // Catch:{ all -> 0x0015 }
            if (r5 != 0) goto L_0x0018
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0015 }
            r12.a(r10)     // Catch:{ all -> 0x0015 }
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r10 = move-exception
            goto L_0x00be
        L_0x0018:
            V2.j r10 = r5.f5919h     // Catch:{ all -> 0x0015 }
            H2.i r10 = r10.a()     // Catch:{ all -> 0x0015 }
            r1 = 0
            r10.f1921a = r1     // Catch:{ all -> 0x0015 }
            r10.f1922b = r1     // Catch:{ all -> 0x0015 }
            if (r11 == 0) goto L_0x00b7
            F2.d[] r10 = r9.h()     // Catch:{ all -> 0x0015 }
            if (r10 == 0) goto L_0x0094
            r11 = 0
        L_0x002c:
            int r2 = r10.length     // Catch:{ all -> 0x0015 }
            if (r11 >= r2) goto L_0x0040
            r2 = r10[r11]     // Catch:{ all -> 0x0015 }
            java.lang.String r3 = "location_updates_with_callback"
            java.lang.String r4 = r2.f1138a     // Catch:{ all -> 0x0015 }
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x0015 }
            if (r3 == 0) goto L_0x003d
            r1 = r2
            goto L_0x0040
        L_0x003d:
            int r11 = r11 + 1
            goto L_0x002c
        L_0x0040:
            if (r1 != 0) goto L_0x0043
            goto L_0x0094
        L_0x0043:
            long r10 = r1.a()     // Catch:{ all -> 0x0015 }
            r1 = 1
            int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r3 < 0) goto L_0x0094
            android.os.IInterface r10 = r9.t()     // Catch:{ all -> 0x0015 }
            V2.C r10 = (V2.C) r10     // Catch:{ all -> 0x0015 }
            java.lang.String r11 = "ILocationCallback@"
            int r1 = java.lang.System.identityHashCode(r5)     // Catch:{ all -> 0x0015 }
            java.lang.String r2 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x0015 }
            int r2 = r2.length()     // Catch:{ all -> 0x0015 }
            int r2 = r2 + 18
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0015 }
            r3.<init>(r2)     // Catch:{ all -> 0x0015 }
            r3.append(r11)     // Catch:{ all -> 0x0015 }
            r3.append(r1)     // Catch:{ all -> 0x0015 }
            java.lang.String r6 = r3.toString()     // Catch:{ all -> 0x0015 }
            V2.o r11 = new V2.o     // Catch:{ all -> 0x0015 }
            r2 = 2
            r7 = 0
            r3 = 0
            r1 = r11
            r4 = r5
            r5 = r7
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0015 }
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0015 }
            V2.h r2 = new V2.h     // Catch:{ all -> 0x0015 }
            r2.<init>(r1, r12)     // Catch:{ all -> 0x0015 }
            android.os.Parcel r12 = r10.g()     // Catch:{ all -> 0x0015 }
            V2.C0218c.b(r12, r11)     // Catch:{ all -> 0x0015 }
            r12.writeStrongBinder(r2)     // Catch:{ all -> 0x0015 }
            r11 = 89
            r10.P(r12, r11)     // Catch:{ all -> 0x0015 }
            goto L_0x00bc
        L_0x0094:
            android.os.IInterface r10 = r9.t()     // Catch:{ all -> 0x0015 }
            V2.C r10 = (V2.C) r10     // Catch:{ all -> 0x0015 }
            V2.i r7 = new V2.i     // Catch:{ all -> 0x0015 }
            r7.<init>(r12)     // Catch:{ all -> 0x0015 }
            V2.q r11 = new V2.q     // Catch:{ all -> 0x0015 }
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r2 = 2
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0015 }
            android.os.Parcel r12 = r10.g()     // Catch:{ all -> 0x0015 }
            V2.C0218c.b(r12, r11)     // Catch:{ all -> 0x0015 }
            r11 = 59
            r10.P(r12, r11)     // Catch:{ all -> 0x0015 }
            goto L_0x00bc
        L_0x00b7:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0015 }
            r12.a(r10)     // Catch:{ all -> 0x0015 }
        L_0x00bc:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x00be:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.l.C(H2.g, boolean, f3.j):void");
    }

    public final int f() {
        return 11717000;
    }

    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof C) {
            return (C) queryLocalInterface;
        }
        return new a(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 2);
    }

    public final d[] q() {
        return b.f6465a;
    }

    public final String u() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    public final String v() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    public final void x() {
        System.currentTimeMillis();
        synchronized (this.f5922z) {
            this.f5922z.clear();
        }
        synchronized (this.f5920A) {
            this.f5920A.clear();
        }
        synchronized (this.f5921B) {
            this.f5921B.clear();
        }
    }
}
