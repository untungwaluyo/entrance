package V2;

import J2.a;
import K5.e;
import Y2.l;
import Y2.o;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class q extends a {
    public static final Parcelable.Creator<q> CREATOR = new N5.a(6);

    /* renamed from: a  reason: collision with root package name */
    public final int f5938a;

    /* renamed from: b  reason: collision with root package name */
    public final p f5939b;

    /* renamed from: c  reason: collision with root package name */
    public final o f5940c;

    /* renamed from: d  reason: collision with root package name */
    public final l f5941d;

    /* renamed from: e  reason: collision with root package name */
    public final PendingIntent f5942e;

    /* renamed from: f  reason: collision with root package name */
    public final B f5943f;

    /* renamed from: g  reason: collision with root package name */
    public final String f5944g;

    /* JADX WARNING: type inference failed for: r5v1, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r5v2, types: [S2.a] */
    /* JADX WARNING: type inference failed for: r6v5, types: [S2.a] */
    /* JADX WARNING: type inference failed for: r1v3, types: [S2.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public q(int r4, V2.p r5, android.os.IBinder r6, android.os.IBinder r7, android.app.PendingIntent r8, android.os.IBinder r9, java.lang.String r10) {
        /*
            r3 = this;
            r0 = 2
            r3.<init>()
            r3.f5938a = r4
            r3.f5939b = r5
            r4 = 0
            if (r6 == 0) goto L_0x0020
            int r5 = Y2.n.f6496h
            java.lang.String r5 = "com.google.android.gms.location.ILocationListener"
            android.os.IInterface r1 = r6.queryLocalInterface(r5)
            boolean r2 = r1 instanceof Y2.o
            if (r2 == 0) goto L_0x001a
            Y2.o r1 = (Y2.o) r1
            goto L_0x0021
        L_0x001a:
            Y2.m r1 = new Y2.m
            r1.<init>(r6, r5, r0)
            goto L_0x0021
        L_0x0020:
            r1 = r4
        L_0x0021:
            r3.f5940c = r1
            r3.f5942e = r8
            if (r7 == 0) goto L_0x003c
            int r5 = V2.k.f5918i
            java.lang.String r5 = "com.google.android.gms.location.ILocationCallback"
            android.os.IInterface r6 = r7.queryLocalInterface(r5)
            boolean r8 = r6 instanceof Y2.l
            if (r8 == 0) goto L_0x0036
            Y2.l r6 = (Y2.l) r6
            goto L_0x003d
        L_0x0036:
            Y2.k r6 = new Y2.k
            r6.<init>(r7, r5, r0)
            goto L_0x003d
        L_0x003c:
            r6 = r4
        L_0x003d:
            r3.f5941d = r6
            if (r9 == 0) goto L_0x0055
            java.lang.String r4 = "com.google.android.gms.location.internal.IFusedLocationProviderCallback"
            android.os.IInterface r5 = r9.queryLocalInterface(r4)
            boolean r6 = r5 instanceof V2.B
            if (r6 == 0) goto L_0x004f
            r4 = r5
            V2.B r4 = (V2.B) r4
            goto L_0x0055
        L_0x004f:
            V2.z r5 = new V2.z
            r5.<init>(r9, r4, r0)
            r4 = r5
        L_0x0055:
            r3.f5943f = r4
            r3.f5944g = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.q.<init>(int, V2.p, android.os.IBinder, android.os.IBinder, android.app.PendingIntent, android.os.IBinder, java.lang.String):void");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder iBinder;
        IBinder iBinder2;
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f5938a);
        e.A(parcel, 2, this.f5939b, i6);
        IBinder iBinder3 = null;
        o oVar = this.f5940c;
        if (oVar == null) {
            iBinder = null;
        } else {
            iBinder = oVar.asBinder();
        }
        e.z(parcel, 3, iBinder);
        e.A(parcel, 4, this.f5942e, i6);
        l lVar = this.f5941d;
        if (lVar == null) {
            iBinder2 = null;
        } else {
            iBinder2 = lVar.asBinder();
        }
        e.z(parcel, 5, iBinder2);
        B b9 = this.f5943f;
        if (b9 != null) {
            iBinder3 = b9.asBinder();
        }
        e.z(parcel, 6, iBinder3);
        e.B(parcel, 8, this.f5944g);
        e.F(parcel, E9);
    }
}
