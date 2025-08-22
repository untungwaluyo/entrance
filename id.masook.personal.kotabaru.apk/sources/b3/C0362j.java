package b3;

import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import b7.C0412a;
import c.C0426d;
import com.google.android.material.datepicker.C0647b;
import com.google.android.material.datepicker.C0650e;
import com.google.android.material.datepicker.s;
import com.google.android.material.datepicker.z;
import d3.C0842b;
import d3.f;
import f.C0882a;
import f.i;
import j3.C1289b;
import p.C1531j;
import p.H;
import p1.C1576e;
import q3.b;
import s0.C1686B;
import s0.C1691G;
import s0.C1694b;
import s0.C1695c;
import s0.J;

/* renamed from: b3.j  reason: case insensitive filesystem */
public final class C0362j implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8613a;

    public /* synthetic */ C0362j(int i6) {
        this.f8613a = i6;
    }

    public static void a(C0397w wVar, Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.B(parcel, 2, wVar.f8794a);
        e.A(parcel, 3, wVar.f8795b, i6);
        e.B(parcel, 4, wVar.f8796c);
        e.G(parcel, 5, 8);
        parcel.writeLong(wVar.f8797d);
        e.F(parcel, E9);
    }

    public static void b(M1 m12, Parcel parcel) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(m12.f8280a);
        e.B(parcel, 2, m12.f8281b);
        e.G(parcel, 3, 8);
        parcel.writeLong(m12.f8282c);
        Long l5 = m12.f8283d;
        if (l5 != null) {
            e.G(parcel, 4, 8);
            parcel.writeLong(l5.longValue());
        }
        e.B(parcel, 6, m12.f8284e);
        e.B(parcel, 7, m12.f8285f);
        Double d9 = m12.f8286g;
        if (d9 != null) {
            e.G(parcel, 8, 8);
            parcel.writeDouble(d9.doubleValue());
        }
        e.F(parcel, E9);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: android.os.Bundle} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: android.os.Bundle} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: F2.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v25, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v29, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v32, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r2v8, types: [int] */
    /* JADX WARNING: type inference failed for: r9v10, types: [java.util.ArrayList] */
    /* JADX WARNING: type inference failed for: r1v11, types: [c.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v13, types: [c.b] */
    /* JADX WARNING: type inference failed for: r9v14, types: [c.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v17, types: [android.content.Intent] */
    /* JADX WARNING: type inference failed for: r9v25, types: [android.content.Intent] */
    /* JADX WARNING: type inference failed for: r1v27, types: [java.lang.Object, j3.b] */
    /* JADX WARNING: type inference failed for: r1v28, types: [java.lang.Object, p.j] */
    /* JADX WARNING: type inference failed for: r1v29, types: [android.view.View$BaseSavedState, java.lang.Object, p.H] */
    /* JADX WARNING: type inference failed for: r1v30, types: [android.view.View$BaseSavedState, java.lang.Object, p1.e] */
    /* JADX WARNING: type inference failed for: r1v31, types: [android.view.View$BaseSavedState, q3.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v34, types: [s0.B, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v35, types: [s0.G, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v29 */
    /* JADX WARNING: type inference failed for: r9v32 */
    /* JADX WARNING: type inference failed for: r9v37 */
    /* JADX WARNING: type inference failed for: r9v39 */
    /* JADX WARNING: type inference failed for: r9v41 */
    /* JADX WARNING: type inference failed for: r9v42 */
    /* JADX WARNING: type inference failed for: r9v46 */
    /* JADX WARNING: type inference failed for: r9v51 */
    /* JADX WARNING: type inference failed for: r9v53 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r54) {
        /*
            r53 = this;
            r0 = r54
            java.lang.String r1 = "parcel"
            r2 = 4
            r3 = 3
            r4 = 0
            r6 = 2
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = r53
            int r11 = r10.f8613a
            switch(r11) {
                case 0: goto L_0x06d6;
                case 1: goto L_0x06b3;
                case 2: goto L_0x066d;
                case 3: goto L_0x063a;
                case 4: goto L_0x05d6;
                case 5: goto L_0x058d;
                case 6: goto L_0x0568;
                case 7: goto L_0x04d9;
                case 8: goto L_0x0385;
                case 9: goto L_0x0364;
                case 10: goto L_0x033c;
                case 11: goto L_0x0301;
                case 12: goto L_0x02f7;
                case 13: goto L_0x02ea;
                case 14: goto L_0x02ca;
                case 15: goto L_0x0293;
                case 16: goto L_0x0256;
                case 17: goto L_0x021b;
                case 18: goto L_0x01fe;
                case 19: goto L_0x01d0;
                case 20: goto L_0x00e5;
                case 21: goto L_0x00d9;
                case 22: goto L_0x00ca;
                case 23: goto L_0x009d;
                case 24: goto L_0x0085;
                case 25: goto L_0x007f;
                case 26: goto L_0x0079;
                case 27: goto L_0x0067;
                case 28: goto L_0x0019;
                default: goto L_0x0013;
            }
        L_0x0013:
            s0.J r1 = new s0.J
            r1.<init>((android.os.Parcel) r0)
            return r1
        L_0x0019:
            s0.G r1 = new s0.G
            r1.<init>()
            r1.f22936e = r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f22937f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f22938g = r2
            java.util.ArrayList r2 = r54.createStringArrayList()
            r1.f22932a = r2
            java.util.ArrayList r2 = r54.createStringArrayList()
            r1.f22933b = r2
            android.os.Parcelable$Creator<s0.b> r2 = s0.C1694b.CREATOR
            java.lang.Object[] r2 = r0.createTypedArray(r2)
            s0.b[] r2 = (s0.C1694b[]) r2
            r1.f22934c = r2
            int r2 = r54.readInt()
            r1.f22935d = r2
            java.lang.String r2 = r54.readString()
            r1.f22936e = r2
            java.util.ArrayList r2 = r54.createStringArrayList()
            r1.f22937f = r2
            android.os.Parcelable$Creator<s0.c> r2 = s0.C1695c.CREATOR
            java.util.ArrayList r2 = r0.createTypedArrayList(r2)
            r1.f22938g = r2
            android.os.Parcelable$Creator<s0.B> r2 = s0.C1686B.CREATOR
            java.util.ArrayList r0 = r0.createTypedArrayList(r2)
            r1.f22939h = r0
            return r1
        L_0x0067:
            s0.B r1 = new s0.B
            r1.<init>()
            java.lang.String r2 = r54.readString()
            r1.f22891a = r2
            int r0 = r54.readInt()
            r1.f22892b = r0
            return r1
        L_0x0079:
            s0.c r1 = new s0.c
            r1.<init>(r0)
            return r1
        L_0x007f:
            s0.b r1 = new s0.b
            r1.<init>((android.os.Parcel) r0)
            return r1
        L_0x0085:
            q3.b r1 = new q3.b
            r1.<init>(r0)
            java.lang.Class<q3.b> r2 = q3.b.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            java.lang.Object r0 = r0.readValue(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.f22338a = r0
            return r1
        L_0x009d:
            p1.e r1 = new p1.e
            r1.<init>(r0)
            java.lang.String r2 = r54.readString()
            r1.f21981a = r2
            float r2 = r54.readFloat()
            r1.f21983c = r2
            int r2 = r54.readInt()
            if (r2 != r8) goto L_0x00b5
            r7 = 1
        L_0x00b5:
            r1.f21984d = r7
            java.lang.String r2 = r54.readString()
            r1.f21985e = r2
            int r2 = r54.readInt()
            r1.f21986f = r2
            int r0 = r54.readInt()
            r1.f21987g = r0
            return r1
        L_0x00ca:
            p.H r1 = new p.H
            r1.<init>(r0)
            byte r0 = r54.readByte()
            if (r0 == 0) goto L_0x00d6
            r7 = 1
        L_0x00d6:
            r1.f21683a = r7
            return r1
        L_0x00d9:
            p.j r1 = new p.j
            r1.<init>()
            int r0 = r54.readInt()
            r1.f21820a = r0
            return r1
        L_0x00e5:
            j3.b r1 = new j3.b
            r1.<init>()
            r2 = 255(0xff, float:3.57E-43)
            r1.f19640i = r2
            r2 = -2
            r1.f19641k = r2
            r1.f19642l = r2
            r1.f19643m = r2
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.f19650t = r2
            int r2 = r54.readInt()
            r1.f19632a = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19633b = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19634c = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19635d = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19636e = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19637f = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19638g = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19639h = r2
            int r2 = r54.readInt()
            r1.f19640i = r2
            java.lang.String r2 = r54.readString()
            r1.j = r2
            int r2 = r54.readInt()
            r1.f19641k = r2
            int r2 = r54.readInt()
            r1.f19642l = r2
            int r2 = r54.readInt()
            r1.f19643m = r2
            java.lang.String r2 = r54.readString()
            r1.f19645o = r2
            java.lang.String r2 = r54.readString()
            r1.f19646p = r2
            int r2 = r54.readInt()
            r1.f19647q = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19649s = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19651u = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19652v = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19653w = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.x = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19654y = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19655z = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19630C = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19628A = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.f19629B = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r1.f19650t = r2
            java.io.Serializable r2 = r54.readSerializable()
            java.util.Locale r2 = (java.util.Locale) r2
            r1.f19644n = r2
            java.io.Serializable r0 = r54.readSerializable()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1.f19631D = r0
            return r1
        L_0x01d0:
            java.lang.String r1 = "inParcel"
            kotlin.jvm.internal.k.f(r0, r1)
            f.i r1 = new f.i
            java.lang.Class<android.content.IntentSender> r2 = android.content.IntentSender.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r0.readParcelable(r2)
            kotlin.jvm.internal.k.c(r2)
            android.content.IntentSender r2 = (android.content.IntentSender) r2
            java.lang.Class<android.content.Intent> r3 = android.content.Intent.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r3 = r0.readParcelable(r3)
            android.content.Intent r3 = (android.content.Intent) r3
            int r4 = r54.readInt()
            int r0 = r54.readInt()
            r1.<init>(r2, r3, r4, r0)
            return r1
        L_0x01fe:
            kotlin.jvm.internal.k.f(r0, r1)
            f.a r1 = new f.a
            int r2 = r54.readInt()
            int r3 = r54.readInt()
            if (r3 != 0) goto L_0x020e
            goto L_0x0217
        L_0x020e:
            android.os.Parcelable$Creator r3 = android.content.Intent.CREATOR
            java.lang.Object r0 = r3.createFromParcel(r0)
            r9 = r0
            android.content.Intent r9 = (android.content.Intent) r9
        L_0x0217:
            r1.<init>(r9, r2)
            return r1
        L_0x021b:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r2 = r9
        L_0x0220:
            int r4 = r54.dataPosition()
            if (r4 >= r1) goto L_0x024d
            int r4 = r54.readInt()
            char r5 = (char) r4
            if (r5 == r8) goto L_0x0248
            if (r5 == r6) goto L_0x023e
            if (r5 == r3) goto L_0x0235
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r4)
            goto L_0x0220
        L_0x0235:
            android.os.Parcelable$Creator<I2.w> r2 = I2.w.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.C0540e2.g(r0, r4, r2)
            I2.w r2 = (I2.w) r2
            goto L_0x0220
        L_0x023e:
            android.os.Parcelable$Creator<F2.b> r5 = F2.b.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r0, r4, r5)
            r9 = r4
            F2.b r9 = (F2.b) r9
            goto L_0x0220
        L_0x0248:
            int r7 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r4)
            goto L_0x0220
        L_0x024d:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            d3.f r0 = new d3.f
            r0.<init>(r7, r9, r2)
            return r0
        L_0x0256:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r2 = r9
            r3 = r2
        L_0x025c:
            int r4 = r54.dataPosition()
            if (r4 >= r1) goto L_0x028a
            int r4 = r54.readInt()
            char r5 = (char) r4
            if (r5 == r8) goto L_0x0274
            if (r5 == r6) goto L_0x026f
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r4)
            goto L_0x025c
        L_0x026f:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r4)
            goto L_0x025c
        L_0x0274:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r4)
            int r4 = r54.dataPosition()
            if (r2 != 0) goto L_0x0280
            r2 = r9
            goto L_0x025c
        L_0x0280:
            java.util.ArrayList r5 = r54.createStringArrayList()
            int r4 = r4 + r2
            r0.setDataPosition(r4)
            r2 = r5
            goto L_0x025c
        L_0x028a:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            d3.e r0 = new d3.e
            r0.<init>(r3, r2)
            return r0
        L_0x0293:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r2 = 0
        L_0x0298:
            int r4 = r54.dataPosition()
            if (r4 >= r1) goto L_0x02c1
            int r4 = r54.readInt()
            char r5 = (char) r4
            if (r5 == r8) goto L_0x02bc
            if (r5 == r6) goto L_0x02b7
            if (r5 == r3) goto L_0x02ad
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r4)
            goto L_0x0298
        L_0x02ad:
            android.os.Parcelable$Creator r5 = android.content.Intent.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r0, r4, r5)
            r9 = r4
            android.content.Intent r9 = (android.content.Intent) r9
            goto L_0x0298
        L_0x02b7:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r4)
            goto L_0x0298
        L_0x02bc:
            int r7 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r4)
            goto L_0x0298
        L_0x02c1:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            d3.b r0 = new d3.b
            r0.<init>(r7, r2, r9)
            return r0
        L_0x02ca:
            com.google.android.material.datepicker.z r1 = new com.google.android.material.datepicker.z
            r1.<init>()
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            java.lang.ClassLoader r3 = r2.getClassLoader()
            java.lang.Object r3 = r0.readValue(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            r1.f14060b = r3
            java.lang.ClassLoader r2 = r2.getClassLoader()
            java.lang.Object r0 = r0.readValue(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            r1.f14061c = r0
            return r1
        L_0x02ea:
            int r1 = r54.readInt()
            int r0 = r54.readInt()
            com.google.android.material.datepicker.s r0 = com.google.android.material.datepicker.s.b(r1, r0)
            return r0
        L_0x02f7:
            com.google.android.material.datepicker.e r1 = new com.google.android.material.datepicker.e
            long r2 = r54.readLong()
            r1.<init>(r2)
            return r1
        L_0x0301:
            java.lang.Class<com.google.android.material.datepicker.s> r1 = com.google.android.material.datepicker.s.class
            java.lang.ClassLoader r2 = r1.getClassLoader()
            android.os.Parcelable r2 = r0.readParcelable(r2)
            r4 = r2
            com.google.android.material.datepicker.s r4 = (com.google.android.material.datepicker.s) r4
            java.lang.ClassLoader r2 = r1.getClassLoader()
            android.os.Parcelable r2 = r0.readParcelable(r2)
            r5 = r2
            com.google.android.material.datepicker.s r5 = (com.google.android.material.datepicker.s) r5
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r0.readParcelable(r1)
            r7 = r1
            com.google.android.material.datepicker.s r7 = (com.google.android.material.datepicker.s) r7
            java.lang.Class<com.google.android.material.datepicker.e> r1 = com.google.android.material.datepicker.C0650e.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r0.readParcelable(r1)
            r6 = r1
            com.google.android.material.datepicker.e r6 = (com.google.android.material.datepicker.C0650e) r6
            int r8 = r54.readInt()
            com.google.android.material.datepicker.b r0 = new com.google.android.material.datepicker.b
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L_0x033c:
            c.d r1 = new c.d
            r1.<init>()
            android.os.IBinder r0 = r54.readStrongBinder()
            int r2 = c.C0425c.f8908h
            if (r0 != 0) goto L_0x034a
            goto L_0x0361
        L_0x034a:
            java.lang.String r2 = c.C0424b.f8907f
            android.os.IInterface r2 = r0.queryLocalInterface(r2)
            if (r2 == 0) goto L_0x035a
            boolean r3 = r2 instanceof c.C0424b
            if (r3 == 0) goto L_0x035a
            r9 = r2
            c.b r9 = (c.C0424b) r9
            goto L_0x0361
        L_0x035a:
            c.a r9 = new c.a
            r9.<init>()
            r9.f8906g = r0
        L_0x0361:
            r1.f8910a = r9
            return r1
        L_0x0364:
            kotlin.jvm.internal.k.f(r0, r1)
            b7.a r1 = new b7.a
            java.lang.String r3 = r54.readString()
            java.lang.String r4 = r54.readString()
            java.lang.String r5 = r54.readString()
            java.lang.String r6 = r54.readString()
            int r0 = r54.readInt()
            if (r0 == 0) goto L_0x0380
            r7 = 1
        L_0x0380:
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            return r1
        L_0x0385:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            java.lang.String r3 = ""
            r6 = 100
            r11 = -2147483648(0xffffffff80000000, double:NaN)
            r37 = r3
            r38 = r37
            r44 = r38
            r49 = r44
            r18 = r4
            r20 = r18
            r28 = r20
            r34 = r28
            r41 = r34
            r46 = r41
            r50 = r46
            r14 = r9
            r15 = r14
            r16 = r15
            r17 = r16
            r22 = r17
            r27 = r22
            r33 = r27
            r36 = r33
            r39 = r36
            r48 = r39
            r25 = r11
            r23 = 1
            r24 = 0
            r30 = 0
            r31 = 1
            r32 = 0
            r40 = 0
            r43 = 100
            r45 = 0
            r52 = 0
        L_0x03cc:
            int r3 = r54.dataPosition()
            if (r3 >= r1) goto L_0x04cf
            int r3 = r54.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x04c9;
                case 3: goto L_0x04c3;
                case 4: goto L_0x04bd;
                case 5: goto L_0x04b7;
                case 6: goto L_0x04af;
                case 7: goto L_0x04a7;
                case 8: goto L_0x04a1;
                case 9: goto L_0x049b;
                case 10: goto L_0x0495;
                case 11: goto L_0x048d;
                case 12: goto L_0x0487;
                case 13: goto L_0x03da;
                case 14: goto L_0x047f;
                case 15: goto L_0x0479;
                case 16: goto L_0x0473;
                case 17: goto L_0x03da;
                case 18: goto L_0x046d;
                case 19: goto L_0x03da;
                case 20: goto L_0x03da;
                case 21: goto L_0x044f;
                case 22: goto L_0x0447;
                case 23: goto L_0x042f;
                case 24: goto L_0x03da;
                case 25: goto L_0x0428;
                case 26: goto L_0x0421;
                case 27: goto L_0x041c;
                case 28: goto L_0x0417;
                case 29: goto L_0x0410;
                case 30: goto L_0x0409;
                case 31: goto L_0x0402;
                case 32: goto L_0x03fd;
                case 33: goto L_0x03da;
                case 34: goto L_0x03f6;
                case 35: goto L_0x03f1;
                case 36: goto L_0x03ea;
                case 37: goto L_0x03e3;
                case 38: goto L_0x03de;
                default: goto L_0x03da;
            }
        L_0x03da:
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r3)
            goto L_0x03cc
        L_0x03de:
            int r52 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r3)
            goto L_0x03cc
        L_0x03e3:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r50 = r3
            goto L_0x03cc
        L_0x03ea:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            r49 = r3
            goto L_0x03cc
        L_0x03f1:
            java.lang.String r48 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x03f6:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r46 = r3
            goto L_0x03cc
        L_0x03fd:
            int r45 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r3)
            goto L_0x03cc
        L_0x0402:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            r44 = r3
            goto L_0x03cc
        L_0x0409:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r3)
            r43 = r3
            goto L_0x03cc
        L_0x0410:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r41 = r3
            goto L_0x03cc
        L_0x0417:
            boolean r40 = com.google.android.gms.internal.measurement.C0540e2.A(r0, r3)
            goto L_0x03cc
        L_0x041c:
            java.lang.String r39 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x0421:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            r38 = r3
            goto L_0x03cc
        L_0x0428:
            java.lang.String r3 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            r37 = r3
            goto L_0x03cc
        L_0x042f:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            int r4 = r54.dataPosition()
            if (r3 != 0) goto L_0x043c
            r36 = r9
            goto L_0x03cc
        L_0x043c:
            java.util.ArrayList r5 = r54.createStringArrayList()
            int r4 = r4 + r3
            r0.setDataPosition(r4)
            r36 = r5
            goto L_0x03cc
        L_0x0447:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r34 = r3
            goto L_0x03cc
        L_0x044f:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            if (r3 != 0) goto L_0x0459
            r33 = r9
            goto L_0x03cc
        L_0x0459:
            com.google.android.gms.internal.measurement.C0540e2.I(r0, r3, r2)
            int r3 = r54.readInt()
            if (r3 == 0) goto L_0x0464
            r3 = 1
            goto L_0x0465
        L_0x0464:
            r3 = 0
        L_0x0465:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r33 = r3
            goto L_0x03cc
        L_0x046d:
            boolean r32 = com.google.android.gms.internal.measurement.C0540e2.A(r0, r3)
            goto L_0x03cc
        L_0x0473:
            boolean r31 = com.google.android.gms.internal.measurement.C0540e2.A(r0, r3)
            goto L_0x03cc
        L_0x0479:
            int r30 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r3)
            goto L_0x03cc
        L_0x047f:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r28 = r3
            goto L_0x03cc
        L_0x0487:
            java.lang.String r27 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x048d:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r25 = r3
            goto L_0x03cc
        L_0x0495:
            boolean r24 = com.google.android.gms.internal.measurement.C0540e2.A(r0, r3)
            goto L_0x03cc
        L_0x049b:
            boolean r23 = com.google.android.gms.internal.measurement.C0540e2.A(r0, r3)
            goto L_0x03cc
        L_0x04a1:
            java.lang.String r22 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x04a7:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r20 = r3
            goto L_0x03cc
        L_0x04af:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r18 = r3
            goto L_0x03cc
        L_0x04b7:
            java.lang.String r17 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x04bd:
            java.lang.String r16 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x04c3:
            java.lang.String r15 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x04c9:
            java.lang.String r14 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x03cc
        L_0x04cf:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.R1 r0 = new b3.R1
            r13 = r0
            r13.<init>((java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.lang.String) r17, (long) r18, (long) r20, (java.lang.String) r22, (boolean) r23, (boolean) r24, (long) r25, (java.lang.String) r27, (long) r28, (int) r30, (boolean) r31, (boolean) r32, (java.lang.Boolean) r33, (long) r34, (java.util.ArrayList) r36, (java.lang.String) r37, (java.lang.String) r38, (java.lang.String) r39, (boolean) r40, (long) r41, (int) r43, (java.lang.String) r44, (int) r45, (long) r46, (java.lang.String) r48, (java.lang.String) r49, (long) r50, (int) r52)
            return r0
        L_0x04d9:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r14 = r4
            r13 = r9
            r16 = r13
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r12 = 0
        L_0x04ea:
            int r3 = r54.dataPosition()
            if (r3 >= r1) goto L_0x055e
            int r3 = r54.readInt()
            char r4 = (char) r3
            r5 = 8
            switch(r4) {
                case 1: goto L_0x0558;
                case 2: goto L_0x0553;
                case 3: goto L_0x054d;
                case 4: goto L_0x0536;
                case 5: goto L_0x051f;
                case 6: goto L_0x051a;
                case 7: goto L_0x0515;
                case 8: goto L_0x04fe;
                default: goto L_0x04fa;
            }
        L_0x04fa:
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r3)
            goto L_0x04ea
        L_0x04fe:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            if (r3 != 0) goto L_0x0507
            r20 = r9
            goto L_0x04ea
        L_0x0507:
            com.google.android.gms.internal.measurement.C0540e2.I(r0, r3, r5)
            double r3 = r54.readDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r20 = r3
            goto L_0x04ea
        L_0x0515:
            java.lang.String r19 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x04ea
        L_0x051a:
            java.lang.String r18 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x04ea
        L_0x051f:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            if (r3 != 0) goto L_0x0528
            r17 = r9
            goto L_0x04ea
        L_0x0528:
            com.google.android.gms.internal.measurement.C0540e2.I(r0, r3, r2)
            float r3 = r54.readFloat()
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r17 = r3
            goto L_0x04ea
        L_0x0536:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            if (r3 != 0) goto L_0x053f
            r16 = r9
            goto L_0x04ea
        L_0x053f:
            com.google.android.gms.internal.measurement.C0540e2.I(r0, r3, r5)
            long r3 = r54.readLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r16 = r3
            goto L_0x04ea
        L_0x054d:
            long r3 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r3)
            r14 = r3
            goto L_0x04ea
        L_0x0553:
            java.lang.String r13 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r3)
            goto L_0x04ea
        L_0x0558:
            int r3 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r3)
            r12 = r3
            goto L_0x04ea
        L_0x055e:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.M1 r0 = new b3.M1
            r11 = r0
            r11.<init>(r12, r13, r14, r16, r17, r18, r19, r20)
            return r0
        L_0x0568:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
        L_0x056c:
            int r2 = r54.dataPosition()
            if (r2 >= r1) goto L_0x0584
            int r2 = r54.readInt()
            char r3 = (char) r2
            if (r3 == r8) goto L_0x057d
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r2)
            goto L_0x056c
        L_0x057d:
            android.os.Parcelable$Creator<b3.C1> r3 = b3.C1.CREATOR
            java.util.ArrayList r9 = com.google.android.gms.internal.measurement.C0540e2.k(r0, r2, r3)
            goto L_0x056c
        L_0x0584:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.E1 r0 = new b3.E1
            r0.<init>(r9)
            return r0
        L_0x058d:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
        L_0x0591:
            r2 = r9
        L_0x0592:
            int r3 = r54.dataPosition()
            if (r3 >= r1) goto L_0x05cd
            int r3 = r54.readInt()
            char r4 = (char) r3
            if (r4 == r8) goto L_0x05a3
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r3)
            goto L_0x0592
        L_0x05a3:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r3)
            int r3 = r54.dataPosition()
            if (r2 != 0) goto L_0x05ae
            goto L_0x0591
        L_0x05ae:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r54.readInt()
            r6 = 0
        L_0x05b8:
            if (r6 >= r5) goto L_0x05c7
            int r11 = r54.readInt()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r4.add(r11)
            int r6 = r6 + r8
            goto L_0x05b8
        L_0x05c7:
            int r3 = r3 + r2
            r0.setDataPosition(r3)
            r2 = r4
            goto L_0x0592
        L_0x05cd:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.D1 r0 = new b3.D1
            r0.<init>(r2)
            return r0
        L_0x05d6:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r12 = r4
            r18 = r12
            r14 = r9
            r15 = r14
            r16 = r15
            r20 = r16
            r17 = 0
        L_0x05e5:
            int r2 = r54.dataPosition()
            if (r2 >= r1) goto L_0x0630
            int r2 = r54.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 1: goto L_0x062a;
                case 2: goto L_0x0614;
                case 3: goto L_0x060f;
                case 4: goto L_0x060a;
                case 5: goto L_0x0603;
                case 6: goto L_0x05fc;
                case 7: goto L_0x05f7;
                default: goto L_0x05f3;
            }
        L_0x05f3:
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r2)
            goto L_0x05e5
        L_0x05f7:
            java.lang.String r20 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r2)
            goto L_0x05e5
        L_0x05fc:
            long r2 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r2)
            r18 = r2
            goto L_0x05e5
        L_0x0603:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r2)
            r17 = r2
            goto L_0x05e5
        L_0x060a:
            android.os.Bundle r16 = com.google.android.gms.internal.measurement.C0540e2.f(r0, r2)
            goto L_0x05e5
        L_0x060f:
            java.lang.String r15 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r2)
            goto L_0x05e5
        L_0x0614:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.E(r0, r2)
            int r3 = r54.dataPosition()
            if (r2 != 0) goto L_0x0620
            r14 = r9
            goto L_0x05e5
        L_0x0620:
            byte[] r4 = r54.createByteArray()
            int r3 = r3 + r2
            r0.setDataPosition(r3)
            r14 = r4
            goto L_0x05e5
        L_0x062a:
            long r2 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r2)
            r12 = r2
            goto L_0x05e5
        L_0x0630:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.C1 r0 = new b3.C1
            r11 = r0
            r11.<init>(r12, r14, r15, r16, r17, r18, r20)
            return r0
        L_0x063a:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
        L_0x063e:
            int r2 = r54.dataPosition()
            if (r2 >= r1) goto L_0x0664
            int r2 = r54.readInt()
            char r11 = (char) r2
            if (r11 == r8) goto L_0x065e
            if (r11 == r6) goto L_0x0659
            if (r11 == r3) goto L_0x0653
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r2)
            goto L_0x063e
        L_0x0653:
            int r2 = com.google.android.gms.internal.measurement.C0540e2.C(r0, r2)
            r7 = r2
            goto L_0x063e
        L_0x0659:
            long r4 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r2)
            goto L_0x063e
        L_0x065e:
            java.lang.String r2 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r2)
            r9 = r2
            goto L_0x063e
        L_0x0664:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.z1 r0 = new b3.z1
            r0.<init>(r7, r4, r9)
            return r0
        L_0x066d:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
            r15 = r4
            r12 = r9
            r13 = r12
            r14 = r13
        L_0x0675:
            int r4 = r54.dataPosition()
            if (r4 >= r1) goto L_0x06a9
            int r4 = r54.readInt()
            char r5 = (char) r4
            if (r5 == r6) goto L_0x06a3
            if (r5 == r3) goto L_0x0699
            if (r5 == r2) goto L_0x0693
            r7 = 5
            if (r5 == r7) goto L_0x068d
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r4)
            goto L_0x0675
        L_0x068d:
            long r4 = com.google.android.gms.internal.measurement.C0540e2.D(r0, r4)
            r15 = r4
            goto L_0x0675
        L_0x0693:
            java.lang.String r4 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r4)
            r14 = r4
            goto L_0x0675
        L_0x0699:
            android.os.Parcelable$Creator<b3.v> r5 = b3.C0395v.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C0540e2.g(r0, r4, r5)
            b3.v r4 = (b3.C0395v) r4
            r13 = r4
            goto L_0x0675
        L_0x06a3:
            java.lang.String r4 = com.google.android.gms.internal.measurement.C0540e2.i(r0, r4)
            r12 = r4
            goto L_0x0675
        L_0x06a9:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.w r0 = new b3.w
            r11 = r0
            r11.<init>(r12, r13, r14, r15)
            return r0
        L_0x06b3:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
        L_0x06b7:
            int r2 = r54.dataPosition()
            if (r2 >= r1) goto L_0x06cd
            int r2 = r54.readInt()
            char r3 = (char) r2
            if (r3 == r6) goto L_0x06c8
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r2)
            goto L_0x06b7
        L_0x06c8:
            android.os.Bundle r9 = com.google.android.gms.internal.measurement.C0540e2.f(r0, r2)
            goto L_0x06b7
        L_0x06cd:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.v r0 = new b3.v
            r0.<init>(r9)
            return r0
        L_0x06d6:
            int r1 = com.google.android.gms.internal.measurement.C0540e2.H(r54)
        L_0x06da:
            int r2 = r54.dataPosition()
            if (r2 >= r1) goto L_0x06f0
            int r2 = r54.readInt()
            char r3 = (char) r2
            if (r3 == r8) goto L_0x06eb
            com.google.android.gms.internal.measurement.C0540e2.F(r0, r2)
            goto L_0x06da
        L_0x06eb:
            android.os.Bundle r9 = com.google.android.gms.internal.measurement.C0540e2.f(r0, r2)
            goto L_0x06da
        L_0x06f0:
            com.google.android.gms.internal.measurement.C0540e2.m(r0, r1)
            b3.i r0 = new b3.i
            r0.<init>(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0362j.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i6) {
        switch (this.f8613a) {
            case 0:
                return new C0359i[i6];
            case 1:
                return new C0395v[i6];
            case 2:
                return new C0397w[i6];
            case 3:
                return new z1[i6];
            case 4:
                return new C1[i6];
            case 5:
                return new D1[i6];
            case 6:
                return new E1[i6];
            case 7:
                return new M1[i6];
            case 8:
                return new R1[i6];
            case 9:
                return new C0412a[i6];
            case 10:
                return new C0426d[i6];
            case 11:
                return new C0647b[i6];
            case 12:
                return new C0650e[i6];
            case 13:
                return new s[i6];
            case 14:
                return new z[i6];
            case 15:
                return new C0842b[i6];
            case 16:
                return new d3.e[i6];
            case 17:
                return new f[i6];
            case 18:
                return new C0882a[i6];
            case 19:
                return new i[i6];
            case 20:
                return new C1289b[i6];
            case 21:
                return new C1531j[i6];
            case 22:
                return new H[i6];
            case 23:
                return new C1576e[i6];
            case 24:
                return new b[i6];
            case 25:
                return new C1694b[i6];
            case 26:
                return new C1695c[i6];
            case 27:
                return new C1686B[i6];
            case 28:
                return new C1691G[i6];
            default:
                return new J[i6];
        }
    }
}
