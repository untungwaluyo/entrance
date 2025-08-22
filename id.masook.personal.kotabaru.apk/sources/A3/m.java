package A3;

import C5.b;
import F2.d;
import F2.q;
import F6.f;
import H0.E;
import H0.u0;
import H0.v0;
import I2.C0074f;
import I2.C0076h;
import I2.C0077i;
import I2.C0082n;
import I2.C0085q;
import I2.K;
import I2.r;
import I2.v;
import I2.w;
import K5.e;
import L5.a;
import L5.g;
import L5.h;
import L5.i;
import L5.j;
import L5.k;
import L5.l;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;

public final class m implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f109a;

    public /* synthetic */ m(int i6) {
        this.f109a = i6;
    }

    public static void a(C0077i iVar, Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(iVar.f2513a);
        e.G(parcel, 2, 4);
        parcel.writeInt(iVar.f2514b);
        e.G(parcel, 3, 4);
        parcel.writeInt(iVar.f2515c);
        e.B(parcel, 4, iVar.f2516d);
        e.z(parcel, 5, iVar.f2517e);
        e.C(parcel, 6, iVar.f2518f, i6);
        e.y(parcel, 7, iVar.f2519g);
        e.A(parcel, 8, iVar.f2520h, i6);
        e.C(parcel, 10, iVar.f2521i, i6);
        e.C(parcel, 11, iVar.j, i6);
        e.G(parcel, 12, 4);
        parcel.writeInt(iVar.f2522k ? 1 : 0);
        e.G(parcel, 13, 4);
        parcel.writeInt(iVar.f2523l);
        boolean z9 = iVar.f2524m;
        e.G(parcel, 14, 4);
        parcel.writeInt(z9 ? 1 : 0);
        e.B(parcel, 15, iVar.f2525n);
        e.F(parcel, E9);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, A3.n] */
    /* JADX WARNING: type inference failed for: r2v3, types: [android.view.View$BaseSavedState, C5.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v11, types: [java.lang.Object, H0.E] */
    /* JADX WARNING: type inference failed for: r2v12, types: [java.lang.Object, H0.u0] */
    /* JADX WARNING: type inference failed for: r2v13, types: [java.lang.Object, H0.v0] */
    /* JADX WARNING: type inference failed for: r3v99, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r1v19, types: [I2.K, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v63, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v111, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r3v112, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v113, types: [java.lang.Object[]] */
    /* JADX WARNING: type inference failed for: r3v114, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            int r2 = r0.f109a
            switch(r2) {
                case 0: goto L_0x0896;
                case 1: goto L_0x0810;
                case 2: goto L_0x0804;
                case 3: goto L_0x07bf;
                case 4: goto L_0x0787;
                case 5: goto L_0x0746;
                case 6: goto L_0x0733;
                case 7: goto L_0x0705;
                case 8: goto L_0x06bc;
                case 9: goto L_0x069f;
                case 10: goto L_0x0675;
                case 11: goto L_0x0618;
                case 12: goto L_0x05ea;
                case 13: goto L_0x05ba;
                case 14: goto L_0x054e;
                case 15: goto L_0x0505;
                case 16: goto L_0x04b4;
                case 17: goto L_0x0469;
                case 18: goto L_0x0418;
                case 19: goto L_0x03ad;
                case 20: goto L_0x0310;
                case 21: goto L_0x02eb;
                case 22: goto L_0x02b1;
                case 23: goto L_0x0258;
                case 24: goto L_0x01e6;
                case 25: goto L_0x0192;
                case 26: goto L_0x011f;
                case 27: goto L_0x00c3;
                case 28: goto L_0x0037;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.l r2 = new L5.l
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0019
            r3 = 0
        L_0x0017:
            r4 = r3
            goto L_0x0022
        L_0x0019:
            long r3 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x0017
        L_0x0022:
            java.lang.String r5 = r24.readString()
            java.lang.String r6 = r24.readString()
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            return r2
        L_0x0037:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.k r2 = new L5.k
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x0047
            r5 = r4
            goto L_0x0050
        L_0x0047:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5 = r3
        L_0x0050:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0058
            r6 = r4
            goto L_0x0061
        L_0x0058:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6 = r3
        L_0x0061:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0069
            r7 = r4
            goto L_0x0072
        L_0x0069:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7 = r3
        L_0x0072:
            java.lang.String r8 = r24.readString()
            java.lang.String r9 = r24.readString()
            java.lang.String r10 = r24.readString()
            java.lang.String r11 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x008a
            r12 = r4
            goto L_0x0093
        L_0x008a:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r12 = r3
        L_0x0093:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x009b
            r13 = r4
            goto L_0x00a4
        L_0x009b:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r13 = r3
        L_0x00a4:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x00ac
            r1 = r4
            goto L_0x00b4
        L_0x00ac:
            int r1 = r24.readInt()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x00b4:
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x00c3:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.j r2 = new L5.j
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x00d3
            r5 = r4
            goto L_0x00dc
        L_0x00d3:
            long r5 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r5 = r3
        L_0x00dc:
            java.lang.String r6 = r24.readString()
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x00f0
            r9 = r4
            goto L_0x00f9
        L_0x00f0:
            double r9 = r24.readDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r9)
            r9 = r3
        L_0x00f9:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0101
            r10 = r4
            goto L_0x010a
        L_0x0101:
            double r3 = r24.readDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r10 = r3
        L_0x010a:
            java.lang.String r11 = r24.readString()
            java.lang.String r1 = r24.readString()
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
        L_0x011f:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.i r2 = new L5.i
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x012f
            r5 = r4
            goto L_0x0138
        L_0x012f:
            long r5 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r5 = r3
        L_0x0138:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0140
            r6 = r4
            goto L_0x0149
        L_0x0140:
            long r6 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            r6 = r3
        L_0x0149:
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0159
            r9 = r4
            goto L_0x0162
        L_0x0159:
            double r9 = r24.readDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r9)
            r9 = r3
        L_0x0162:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x016a
            r10 = r4
            goto L_0x0173
        L_0x016a:
            double r3 = r24.readDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r10 = r3
        L_0x0173:
            java.lang.String r11 = r24.readString()
            java.lang.String r12 = r24.readString()
            java.lang.String r13 = r24.readString()
            java.lang.String r1 = r24.readString()
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x0192:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.h r2 = new L5.h
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x01a2
            r5 = r4
            goto L_0x01ab
        L_0x01a2:
            long r5 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r5 = r3
        L_0x01ab:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x01b3
            r6 = r4
            goto L_0x01bc
        L_0x01b3:
            long r3 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r6 = r3
        L_0x01bc:
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            java.lang.String r9 = r24.readString()
            java.lang.String r10 = r24.readString()
            java.lang.String r11 = r24.readString()
            java.lang.String r12 = r24.readString()
            java.lang.String r1 = r24.readString()
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
        L_0x01e6:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.g r2 = new L5.g
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x01f6
            r5 = r4
            goto L_0x01ff
        L_0x01f6:
            long r5 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r5 = r3
        L_0x01ff:
            java.lang.String r6 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x020b
            r7 = r4
            goto L_0x0214
        L_0x020b:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r7 = r3
        L_0x0214:
            java.lang.String r8 = r24.readString()
            java.lang.String r9 = r24.readString()
            java.lang.String r10 = r24.readString()
            java.lang.String r11 = r24.readString()
            java.lang.String r12 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0230
            r13 = r4
            goto L_0x0239
        L_0x0230:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r13 = r3
        L_0x0239:
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0241
            r1 = r4
            goto L_0x0249
        L_0x0241:
            int r1 = r24.readInt()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x0249:
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x0258:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.b r2 = new L5.b
            int r3 = r24.readInt()
            r4 = 0
            if (r3 != 0) goto L_0x0268
            r5 = r4
            goto L_0x0271
        L_0x0268:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5 = r3
        L_0x0271:
            java.lang.String r6 = r24.readString()
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            java.lang.String r9 = r24.readString()
            java.lang.String r10 = r24.readString()
            java.lang.String r11 = r24.readString()
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x0291
            r12 = r4
            goto L_0x029a
        L_0x0291:
            int r3 = r24.readInt()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r12 = r3
        L_0x029a:
            java.lang.String r13 = r24.readString()
            java.lang.String r1 = r24.readString()
            r3 = r2
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
        L_0x02b1:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            L5.a r2 = new L5.a
            int r3 = r24.readInt()
            if (r3 != 0) goto L_0x02c1
            r3 = 0
        L_0x02bf:
            r4 = r3
            goto L_0x02ca
        L_0x02c1:
            long r3 = r24.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x02bf
        L_0x02ca:
            java.lang.String r5 = r24.readString()
            java.lang.String r6 = r24.readString()
            java.lang.String r7 = r24.readString()
            java.lang.String r8 = r24.readString()
            java.lang.String r9 = r24.readString()
            java.lang.String r10 = r24.readString()
            java.lang.String r11 = r24.readString()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
        L_0x02eb:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
        L_0x02f0:
            int r4 = r24.dataPosition()
            if (r4 >= r2) goto L_0x0307
            int r4 = r24.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L_0x0302
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r4)
            goto L_0x02f0
        L_0x0302:
            android.os.Bundle r3 = com.google.android.gms.internal.measurement.C0540e2.f(r1, r4)
            goto L_0x02f0
        L_0x0307:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I4.v r1 = new I4.v
            r1.<init>(r3)
            return r1
        L_0x0310:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            com.google.android.gms.common.api.Scope[] r3 = I2.C0077i.f2511o
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            F2.d[] r5 = I2.C0077i.f2512p
            r6 = 0
            r7 = 0
            r14 = r3
            r15 = r4
            r17 = r5
            r18 = r17
            r12 = r6
            r13 = r12
            r16 = r13
            r22 = r16
            r9 = 0
            r10 = 0
            r11 = 0
            r19 = 0
            r20 = 0
            r21 = 0
        L_0x0334:
            int r3 = r24.dataPosition()
            if (r3 >= r2) goto L_0x03a3
            int r3 = r24.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x039e;
                case 2: goto L_0x0399;
                case 3: goto L_0x0394;
                case 4: goto L_0x038f;
                case 5: goto L_0x038a;
                case 6: goto L_0x0380;
                case 7: goto L_0x037b;
                case 8: goto L_0x0370;
                case 9: goto L_0x0342;
                case 10: goto L_0x0365;
                case 11: goto L_0x035a;
                case 12: goto L_0x0355;
                case 13: goto L_0x0350;
                case 14: goto L_0x034b;
                case 15: goto L_0x0346;
                default: goto L_0x0342;
            }
        L_0x0342:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0334
        L_0x0346:
            java.lang.String r22 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x0334
        L_0x034b:
            boolean r21 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0334
        L_0x0350:
            int r20 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0334
        L_0x0355:
            boolean r19 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0334
        L_0x035a:
            android.os.Parcelable$Creator<F2.d> r4 = F2.d.CREATOR
            java.lang.Object[] r3 = com.google.android.gms.internal.measurement.C0540e2.j(r1, r3, r4)
            r18 = r3
            F2.d[] r18 = (F2.d[]) r18
            goto L_0x0334
        L_0x0365:
            android.os.Parcelable$Creator<F2.d> r4 = F2.d.CREATOR
            java.lang.Object[] r3 = com.google.android.gms.internal.measurement.C0540e2.j(r1, r3, r4)
            r17 = r3
            F2.d[] r17 = (F2.d[]) r17
            goto L_0x0334
        L_0x0370:
            android.os.Parcelable$Creator r4 = android.accounts.Account.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r16 = r3
            android.accounts.Account r16 = (android.accounts.Account) r16
            goto L_0x0334
        L_0x037b:
            android.os.Bundle r15 = com.google.android.gms.internal.measurement.C0540e2.f(r1, r3)
            goto L_0x0334
        L_0x0380:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Scope> r4 = com.google.android.gms.common.api.Scope.CREATOR
            java.lang.Object[] r3 = com.google.android.gms.internal.measurement.C0540e2.j(r1, r3, r4)
            r14 = r3
            com.google.android.gms.common.api.Scope[] r14 = (com.google.android.gms.common.api.Scope[]) r14
            goto L_0x0334
        L_0x038a:
            android.os.IBinder r13 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x0334
        L_0x038f:
            java.lang.String r12 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            goto L_0x0334
        L_0x0394:
            int r11 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0334
        L_0x0399:
            int r10 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0334
        L_0x039e:
            int r9 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0334
        L_0x03a3:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.i r1 = new I2.i
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r1
        L_0x03ad:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r6 = r3
            r9 = r6
            r11 = r9
            r7 = 0
            r8 = 0
            r10 = 0
        L_0x03b9:
            int r4 = r24.dataPosition()
            if (r4 >= r2) goto L_0x040e
            int r4 = r24.readInt()
            char r5 = (char) r4
            switch(r5) {
                case 1: goto L_0x0404;
                case 2: goto L_0x03ff;
                case 3: goto L_0x03fa;
                case 4: goto L_0x03e5;
                case 5: goto L_0x03e0;
                case 6: goto L_0x03cb;
                default: goto L_0x03c7;
            }
        L_0x03c7:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r4)
            goto L_0x03b9
        L_0x03cb:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.E(r1, r4)
            int r5 = r24.dataPosition()
            if (r4 != 0) goto L_0x03d7
            r11 = r3
            goto L_0x03b9
        L_0x03d7:
            int[] r11 = r24.createIntArray()
            int r5 = r5 + r4
            r1.setDataPosition(r5)
            goto L_0x03b9
        L_0x03e0:
            int r10 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r4)
            goto L_0x03b9
        L_0x03e5:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.E(r1, r4)
            int r5 = r24.dataPosition()
            if (r4 != 0) goto L_0x03f1
            r9 = r3
            goto L_0x03b9
        L_0x03f1:
            int[] r9 = r24.createIntArray()
            int r5 = r5 + r4
            r1.setDataPosition(r5)
            goto L_0x03b9
        L_0x03fa:
            boolean r8 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r4)
            goto L_0x03b9
        L_0x03ff:
            boolean r7 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r4)
            goto L_0x03b9
        L_0x0404:
            android.os.Parcelable$Creator<I2.q> r5 = I2.C0085q.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r4, r5)
            r6 = r4
            I2.q r6 = (I2.C0085q) r6
            goto L_0x03b9
        L_0x040e:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.h r1 = new I2.h
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r1
        L_0x0418:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r4 = r3
            r5 = r4
            r6 = 0
        L_0x0421:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x0458
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x0453
            r9 = 2
            if (r8 == r9) goto L_0x044a
            r9 = 3
            if (r8 == r9) goto L_0x0445
            r9 = 4
            if (r8 == r9) goto L_0x043c
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x0421
        L_0x043c:
            android.os.Parcelable$Creator<I2.h> r5 = I2.C0076h.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r5)
            I2.h r5 = (I2.C0076h) r5
            goto L_0x0421
        L_0x0445:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x0421
        L_0x044a:
            android.os.Parcelable$Creator<F2.d> r4 = F2.d.CREATOR
            java.lang.Object[] r4 = com.google.android.gms.internal.measurement.C0540e2.j(r1, r7, r4)
            F2.d[] r4 = (F2.d[]) r4
            goto L_0x0421
        L_0x0453:
            android.os.Bundle r3 = com.google.android.gms.internal.measurement.C0540e2.f(r1, r7)
            goto L_0x0421
        L_0x0458:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.K r1 = new I2.K
            r1.<init>()
            r1.f2448a = r3
            r1.f2449b = r4
            r1.f2450c = r6
            r1.f2451d = r5
            return r1
        L_0x0469:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
        L_0x0473:
            int r3 = r24.dataPosition()
            if (r3 >= r2) goto L_0x04aa
            int r3 = r24.readInt()
            char r4 = (char) r3
            r10 = 1
            if (r4 == r10) goto L_0x04a5
            r10 = 2
            if (r4 == r10) goto L_0x04a0
            r10 = 3
            if (r4 == r10) goto L_0x049b
            r10 = 4
            if (r4 == r10) goto L_0x0496
            r10 = 5
            if (r4 == r10) goto L_0x0491
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0473
        L_0x0491:
            int r9 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0473
        L_0x0496:
            int r8 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0473
        L_0x049b:
            boolean r7 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0473
        L_0x04a0:
            boolean r6 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x0473
        L_0x04a5:
            int r5 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x0473
        L_0x04aa:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.q r1 = new I2.q
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9)
            return r1
        L_0x04b4:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r7 = r4
            r8 = r7
            r6 = 0
            r9 = 0
            r10 = 0
        L_0x04bf:
            int r3 = r24.dataPosition()
            if (r3 >= r2) goto L_0x04fb
            int r3 = r24.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x04f6
            r5 = 2
            if (r4 == r5) goto L_0x04f1
            r5 = 3
            if (r4 == r5) goto L_0x04e7
            r5 = 4
            if (r4 == r5) goto L_0x04e2
            r5 = 5
            if (r4 == r5) goto L_0x04dd
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x04bf
        L_0x04dd:
            boolean r10 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x04bf
        L_0x04e2:
            boolean r9 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r3)
            goto L_0x04bf
        L_0x04e7:
            android.os.Parcelable$Creator<F2.b> r4 = F2.b.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            r8 = r3
            F2.b r8 = (F2.b) r8
            goto L_0x04bf
        L_0x04f1:
            android.os.IBinder r7 = com.google.android.gms.internal.measurement.C0540e2.B(r1, r3)
            goto L_0x04bf
        L_0x04f6:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            goto L_0x04bf
        L_0x04fb:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.w r1 = new I2.w
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            return r1
        L_0x0505:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r4 = r3
            r5 = 0
            r6 = 0
        L_0x050e:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x0545
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x0540
            r9 = 2
            if (r8 == r9) goto L_0x0537
            r9 = 3
            if (r8 == r9) goto L_0x0532
            r9 = 4
            if (r8 == r9) goto L_0x0529
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x050e
        L_0x0529:
            android.os.Parcelable$Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> r4 = com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r4)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r4 = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) r4
            goto L_0x050e
        L_0x0532:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x050e
        L_0x0537:
            android.os.Parcelable$Creator r3 = android.accounts.Account.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r3)
            android.accounts.Account r3 = (android.accounts.Account) r3
            goto L_0x050e
        L_0x0540:
            int r5 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x050e
        L_0x0545:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.v r1 = new I2.v
            r1.<init>(r5, r3, r6, r4)
            return r1
        L_0x054e:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = -1
            r4 = 0
            r5 = 0
            r6 = 0
            r16 = r5
            r17 = r16
            r12 = r6
            r14 = r12
            r9 = 0
            r10 = 0
            r11 = 0
            r18 = 0
            r19 = -1
        L_0x0564:
            int r3 = r24.dataPosition()
            if (r3 >= r2) goto L_0x05b0
            int r3 = r24.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x05aa;
                case 2: goto L_0x05a4;
                case 3: goto L_0x059e;
                case 4: goto L_0x0598;
                case 5: goto L_0x0592;
                case 6: goto L_0x058b;
                case 7: goto L_0x0584;
                case 8: goto L_0x057d;
                case 9: goto L_0x0576;
                default: goto L_0x0572;
            }
        L_0x0572:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0564
        L_0x0576:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r19 = r3
            goto L_0x0564
        L_0x057d:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r18 = r3
            goto L_0x0564
        L_0x0584:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r17 = r3
            goto L_0x0564
        L_0x058b:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r16 = r3
            goto L_0x0564
        L_0x0592:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r14 = r3
            goto L_0x0564
        L_0x0598:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r12 = r3
            goto L_0x0564
        L_0x059e:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r11 = r3
            goto L_0x0564
        L_0x05a4:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r10 = r3
            goto L_0x0564
        L_0x05aa:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r9 = r3
            goto L_0x0564
        L_0x05b0:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.n r1 = new I2.n
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r14, r16, r17, r18, r19)
            return r1
        L_0x05ba:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
        L_0x05c0:
            int r5 = r24.dataPosition()
            if (r5 >= r2) goto L_0x05e1
            int r5 = r24.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x05dc
            r7 = 2
            if (r6 == r7) goto L_0x05d5
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r5)
            goto L_0x05c0
        L_0x05d5:
            android.os.Parcelable$Creator<I2.n> r3 = I2.C0082n.CREATOR
            java.util.ArrayList r3 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r5, r3)
            goto L_0x05c0
        L_0x05dc:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r5)
            goto L_0x05c0
        L_0x05e1:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.r r1 = new I2.r
            r1.<init>(r4, r3)
            return r1
        L_0x05ea:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
        L_0x05f0:
            int r5 = r24.dataPosition()
            if (r5 >= r2) goto L_0x060f
            int r5 = r24.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x060a
            r7 = 2
            if (r6 == r7) goto L_0x0605
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r5)
            goto L_0x05f0
        L_0x0605:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r5)
            goto L_0x05f0
        L_0x060a:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r5)
            goto L_0x05f0
        L_0x060f:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            I2.f r1 = new I2.f
            r1.<init>(r4, r3)
            return r1
        L_0x0618:
            H0.v0 r2 = new H0.v0
            r2.<init>()
            int r3 = r24.readInt()
            r2.f1826a = r3
            int r3 = r24.readInt()
            r2.f1827b = r3
            int r3 = r24.readInt()
            r2.f1828c = r3
            if (r3 <= 0) goto L_0x0638
            int[] r3 = new int[r3]
            r2.f1829d = r3
            r1.readIntArray(r3)
        L_0x0638:
            int r3 = r24.readInt()
            r2.f1830e = r3
            if (r3 <= 0) goto L_0x0647
            int[] r3 = new int[r3]
            r2.f1831f = r3
            r1.readIntArray(r3)
        L_0x0647:
            int r3 = r24.readInt()
            r4 = 0
            r5 = 1
            if (r3 != r5) goto L_0x0651
            r3 = 1
            goto L_0x0652
        L_0x0651:
            r3 = 0
        L_0x0652:
            r2.f1833h = r3
            int r3 = r24.readInt()
            if (r3 != r5) goto L_0x065c
            r3 = 1
            goto L_0x065d
        L_0x065c:
            r3 = 0
        L_0x065d:
            r2.f1834i = r3
            int r3 = r24.readInt()
            if (r3 != r5) goto L_0x0666
            r4 = 1
        L_0x0666:
            r2.j = r4
            java.lang.Class<H0.u0> r3 = H0.u0.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            java.util.ArrayList r1 = r1.readArrayList(r3)
            r2.f1832g = r1
            return r2
        L_0x0675:
            H0.u0 r2 = new H0.u0
            r2.<init>()
            int r3 = r24.readInt()
            r2.f1794a = r3
            int r3 = r24.readInt()
            r2.f1795b = r3
            int r3 = r24.readInt()
            r4 = 1
            if (r3 != r4) goto L_0x068e
            goto L_0x068f
        L_0x068e:
            r4 = 0
        L_0x068f:
            r2.f1797d = r4
            int r3 = r24.readInt()
            if (r3 <= 0) goto L_0x069e
            int[] r3 = new int[r3]
            r2.f1796c = r3
            r1.readIntArray(r3)
        L_0x069e:
            return r2
        L_0x069f:
            H0.E r2 = new H0.E
            r2.<init>()
            int r3 = r24.readInt()
            r2.f1550a = r3
            int r3 = r24.readInt()
            r2.f1551b = r3
            int r1 = r24.readInt()
            r3 = 1
            if (r1 != r3) goto L_0x06b8
            goto L_0x06b9
        L_0x06b8:
            r3 = 0
        L_0x06b9:
            r2.f1552c = r3
            return r2
        L_0x06bc:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r4 = r3
            r5 = r4
            r6 = 0
        L_0x06c5:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x06fc
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x06f7
            r9 = 2
            if (r8 == r9) goto L_0x06f2
            r9 = 3
            if (r8 == r9) goto L_0x06e9
            r9 = 4
            if (r8 == r9) goto L_0x06e0
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x06c5
        L_0x06e0:
            android.os.Parcelable$Creator<F2.b> r5 = F2.b.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r5)
            F2.b r5 = (F2.b) r5
            goto L_0x06c5
        L_0x06e9:
            android.os.Parcelable$Creator r4 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r4)
            android.app.PendingIntent r4 = (android.app.PendingIntent) r4
            goto L_0x06c5
        L_0x06f2:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r7)
            goto L_0x06c5
        L_0x06f7:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x06c5
        L_0x06fc:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r1.<init>(r6, r3, r4, r5)
            return r1
        L_0x0705:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
        L_0x070b:
            int r5 = r24.dataPosition()
            if (r5 >= r2) goto L_0x072a
            int r5 = r24.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x0725
            r7 = 2
            if (r6 == r7) goto L_0x0720
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r5)
            goto L_0x070b
        L_0x0720:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r5)
            goto L_0x070b
        L_0x0725:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r5)
            goto L_0x070b
        L_0x072a:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.common.api.Scope r1 = new com.google.android.gms.common.api.Scope
            r1.<init>(r4, r3)
            return r1
        L_0x0733:
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.k.f(r1, r2)
            F6.f r2 = new F6.f
            java.lang.String r3 = r24.readString()
            java.lang.String r1 = r24.readString()
            r2.<init>(r3, r1)
            return r2
        L_0x0746:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r6 = r4
            r4 = 0
            r5 = 0
        L_0x074f:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x077e
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x0779
            r9 = 2
            if (r8 == r9) goto L_0x0774
            r9 = 3
            if (r8 == r9) goto L_0x076f
            r9 = 4
            if (r8 == r9) goto L_0x076a
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x074f
        L_0x076a:
            int r5 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x074f
        L_0x076f:
            int r4 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x074f
        L_0x0774:
            java.lang.String r6 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r7)
            goto L_0x074f
        L_0x0779:
            boolean r3 = com.google.android.gms.internal.measurement.C0540e2.A(r1, r7)
            goto L_0x074f
        L_0x077e:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            F2.q r1 = new F2.q
            r1.<init>(r6, r4, r5, r3)
            return r1
        L_0x0787:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = -1
            r5 = 0
            r6 = 0
        L_0x078f:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x07b6
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x07b1
            r9 = 2
            if (r8 == r9) goto L_0x07ac
            r9 = 3
            if (r8 == r9) goto L_0x07a7
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x078f
        L_0x07a7:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r7)
            goto L_0x078f
        L_0x07ac:
            int r5 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x078f
        L_0x07b1:
            java.lang.String r6 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r7)
            goto L_0x078f
        L_0x07b6:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            F2.d r1 = new F2.d
            r1.<init>(r5, r3, r6)
            return r1
        L_0x07bf:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r4 = r3
            r5 = 0
            r6 = 0
        L_0x07c8:
            int r7 = r24.dataPosition()
            if (r7 >= r2) goto L_0x07fb
            int r7 = r24.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x07f6
            r9 = 2
            if (r8 == r9) goto L_0x07f1
            r9 = 3
            if (r8 == r9) goto L_0x07e8
            r9 = 4
            if (r8 == r9) goto L_0x07e3
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r7)
            goto L_0x07c8
        L_0x07e3:
            java.lang.String r4 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r7)
            goto L_0x07c8
        L_0x07e8:
            android.os.Parcelable$Creator r3 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r7, r3)
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3
            goto L_0x07c8
        L_0x07f1:
            int r6 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x07c8
        L_0x07f6:
            int r5 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r7)
            goto L_0x07c8
        L_0x07fb:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            F2.b r1 = new F2.b
            r1.<init>(r5, r6, r3, r4)
            return r1
        L_0x0804:
            C5.b r2 = new C5.b
            r2.<init>(r1)
            int r1 = r24.readInt()
            r2.f590a = r1
            return r2
        L_0x0810:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.H(r24)
            r3 = 0
            r4 = 0
            r6 = 0
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r17 = r14
            r18 = r17
            r19 = r18
            r20 = r19
            r15 = r4
            r8 = 0
        L_0x0828:
            int r3 = r24.dataPosition()
            if (r3 >= r2) goto L_0x088c
            int r3 = r24.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0886;
                case 2: goto L_0x0880;
                case 3: goto L_0x087a;
                case 4: goto L_0x0874;
                case 5: goto L_0x086e;
                case 6: goto L_0x0864;
                case 7: goto L_0x085e;
                case 8: goto L_0x0858;
                case 9: goto L_0x0851;
                case 10: goto L_0x0848;
                case 11: goto L_0x0841;
                case 12: goto L_0x083a;
                default: goto L_0x0836;
            }
        L_0x0836:
            com.google.android.gms.internal.measurement.C0540e2.F(r1, r3)
            goto L_0x0828
        L_0x083a:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r20 = r3
            goto L_0x0828
        L_0x0841:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r19 = r3
            goto L_0x0828
        L_0x0848:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Scope> r4 = com.google.android.gms.common.api.Scope.CREATOR
            java.util.ArrayList r3 = com.google.android.gms.internal.measurement.C0540e2.k(r1, r3, r4)
            r18 = r3
            goto L_0x0828
        L_0x0851:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r17 = r3
            goto L_0x0828
        L_0x0858:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r1, r3)
            r15 = r3
            goto L_0x0828
        L_0x085e:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r14 = r3
            goto L_0x0828
        L_0x0864:
            android.os.Parcelable$Creator r4 = android.net.Uri.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C0540e2.g(r1, r3, r4)
            android.net.Uri r3 = (android.net.Uri) r3
            r13 = r3
            goto L_0x0828
        L_0x086e:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r12 = r3
            goto L_0x0828
        L_0x0874:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r11 = r3
            goto L_0x0828
        L_0x087a:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r10 = r3
            goto L_0x0828
        L_0x0880:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r1, r3)
            r9 = r3
            goto L_0x0828
        L_0x0886:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r1, r3)
            r8 = r3
            goto L_0x0828
        L_0x088c:
            com.google.android.gms.internal.measurement.C0540e2.m(r1, r2)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r1 = new com.google.android.gms.auth.api.signin.GoogleSignInAccount
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20)
            return r1
        L_0x0896:
            A3.n r2 = new A3.n
            r2.<init>()
            int r3 = r24.readInt()
            r2.f110a = r3
            java.lang.Class<A3.n> r3 = A3.n.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r1 = r1.readParcelable(r3)
            y3.u r1 = (y3.u) r1
            r2.f111b = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.m.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i6) {
        switch (this.f109a) {
            case 0:
                return new n[i6];
            case 1:
                return new GoogleSignInAccount[i6];
            case 2:
                return new b[i6];
            case 3:
                return new F2.b[i6];
            case 4:
                return new d[i6];
            case 5:
                return new q[i6];
            case 6:
                return new f[i6];
            case 7:
                return new Scope[i6];
            case 8:
                return new Status[i6];
            case 9:
                return new E[i6];
            case 10:
                return new u0[i6];
            case 11:
                return new v0[i6];
            case 12:
                return new C0074f[i6];
            case 13:
                return new r[i6];
            case 14:
                return new C0082n[i6];
            case 15:
                return new v[i6];
            case 16:
                return new w[i6];
            case 17:
                return new C0085q[i6];
            case 18:
                return new K[i6];
            case 19:
                return new C0076h[i6];
            case 20:
                return new C0077i[i6];
            case 21:
                return new I4.v[i6];
            case 22:
                return new a[i6];
            case 23:
                return new L5.b[i6];
            case 24:
                return new g[i6];
            case 25:
                return new h[i6];
            case 26:
                return new i[i6];
            case 27:
                return new j[i6];
            case 28:
                return new k[i6];
            default:
                return new l[i6];
        }
    }
}
