package b3;

import S2.a;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.C0636y;
import java.util.ArrayList;
import java.util.List;

public final class I extends a implements K {
    public I(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 3);
    }

    public final String A(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        Parcel e9 = e(g5, 11);
        String readString = e9.readString();
        e9.recycle();
        return readString;
    }

    public final void B(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 26);
    }

    public final void C(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 25);
    }

    public final void D(R1 r12, Bundle bundle, M m4) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        C0636y.b(g5, bundle);
        C0636y.c(g5, m4);
        P(g5, 31);
    }

    public final void F(C0347e eVar, R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, eVar);
        C0636y.b(g5, r12);
        P(g5, 12);
    }

    public final List G(String str, String str2, boolean z9, R1 r12) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        ClassLoader classLoader = C0636y.f13726a;
        g5.writeInt(z9 ? 1 : 0);
        C0636y.b(g5, r12);
        Parcel e9 = e(g5, 14);
        ArrayList<M1> createTypedArrayList = e9.createTypedArrayList(M1.CREATOR);
        e9.recycle();
        return createTypedArrayList;
    }

    public final void H(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 27);
    }

    public final void J(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 4);
    }

    public final void K(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 18);
    }

    public final void L(M1 m12, R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, m12);
        C0636y.b(g5, r12);
        P(g5, 2);
    }

    public final void M(C0397w wVar, R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, wVar);
        C0636y.b(g5, r12);
        P(g5, 1);
    }

    public final void i(R1 r12, D1 d12, O o5) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        C0636y.b(g5, d12);
        C0636y.c(g5, o5);
        P(g5, 29);
    }

    public final List j(String str, String str2, String str3, boolean z9) {
        Parcel g5 = g();
        g5.writeString((String) null);
        g5.writeString(str2);
        g5.writeString(str3);
        ClassLoader classLoader = C0636y.f13726a;
        g5.writeInt(z9 ? 1 : 0);
        Parcel e9 = e(g5, 15);
        ArrayList<M1> createTypedArrayList = e9.createTypedArrayList(M1.CREATOR);
        e9.recycle();
        return createTypedArrayList;
    }

    public final void k(Bundle bundle, R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, bundle);
        C0636y.b(g5, r12);
        P(g5, 19);
    }

    public final void l(String str, long j, String str2, String str3) {
        Parcel g5 = g();
        g5.writeLong(j);
        g5.writeString(str);
        g5.writeString(str2);
        g5.writeString(str3);
        P(g5, 10);
    }

    public final C0359i n(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        Parcel e9 = e(g5, 21);
        C0359i iVar = (C0359i) C0636y.a(e9, C0359i.CREATOR);
        e9.recycle();
        return iVar;
    }

    public final void q(R1 r12, C0344d dVar) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        C0636y.b(g5, dVar);
        P(g5, 30);
    }

    public final void v(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 6);
    }

    public final void w(R1 r12) {
        Parcel g5 = g();
        C0636y.b(g5, r12);
        P(g5, 20);
    }

    public final byte[] x(C0397w wVar, String str) {
        Parcel g5 = g();
        C0636y.b(g5, wVar);
        g5.writeString(str);
        Parcel e9 = e(g5, 9);
        byte[] createByteArray = e9.createByteArray();
        e9.recycle();
        return createByteArray;
    }

    public final List y(String str, String str2, R1 r12) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        C0636y.b(g5, r12);
        Parcel e9 = e(g5, 16);
        ArrayList<C0347e> createTypedArrayList = e9.createTypedArrayList(C0347e.CREATOR);
        e9.recycle();
        return createTypedArrayList;
    }

    public final List z(String str, String str2, String str3) {
        Parcel g5 = g();
        g5.writeString((String) null);
        g5.writeString(str2);
        g5.writeString(str3);
        Parcel e9 = e(g5, 17);
        ArrayList<C0347e> createTypedArrayList = e9.createTypedArrayList(C0347e.CREATOR);
        e9.recycle();
        return createTypedArrayList;
    }
}
