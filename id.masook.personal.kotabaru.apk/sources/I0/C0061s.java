package I0;

import L7.d;
import L7.i;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import f8.C0965v;
import f8.C0966w;
import kotlin.jvm.internal.k;

/* renamed from: I0.s  reason: case insensitive filesystem */
public final class C0061s extends Binder implements C0047d {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0064v f2399g;

    public C0061s(C0064v vVar) {
        this.f2399g = vVar;
        attachInterface(this, C0047d.f2286a);
    }

    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        String str = C0047d.f2286a;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i9);
        } else {
            s(parcel.createStringArray());
            return true;
        }
    }

    public final void s(String[] strArr) {
        k.f(strArr, "tables");
        C0064v vVar = this.f2399g;
        C0966w.q(vVar.f2406d, (i) null, (C0965v) null, new r(strArr, vVar, (d) null), 3);
    }

    public final IBinder asBinder() {
        return this;
    }
}
