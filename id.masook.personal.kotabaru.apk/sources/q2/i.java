package Q2;

import P2.b;
import S2.a;
import android.os.Parcel;

public final class i extends a {
    public final P2.a R(b bVar, String str, int i6) {
        Parcel g5 = g();
        U2.a.c(g5, bVar);
        g5.writeString(str);
        g5.writeInt(i6);
        Parcel d9 = d(g5, 2);
        P2.a R4 = b.R(d9.readStrongBinder());
        d9.recycle();
        return R4;
    }

    public final P2.a S(b bVar, String str, int i6, b bVar2) {
        Parcel g5 = g();
        U2.a.c(g5, bVar);
        g5.writeString(str);
        g5.writeInt(i6);
        U2.a.c(g5, bVar2);
        Parcel d9 = d(g5, 8);
        P2.a R4 = b.R(d9.readStrongBinder());
        d9.recycle();
        return R4;
    }

    public final P2.a T(b bVar, String str, int i6) {
        Parcel g5 = g();
        U2.a.c(g5, bVar);
        g5.writeString(str);
        g5.writeInt(i6);
        Parcel d9 = d(g5, 4);
        P2.a R4 = b.R(d9.readStrongBinder());
        d9.recycle();
        return R4;
    }

    public final P2.a U(b bVar, String str, boolean z9, long j) {
        Parcel g5 = g();
        U2.a.c(g5, bVar);
        g5.writeString(str);
        g5.writeInt(z9 ? 1 : 0);
        g5.writeLong(j);
        Parcel d9 = d(g5, 7);
        P2.a R4 = b.R(d9.readStrongBinder());
        d9.recycle();
        return R4;
    }
}
