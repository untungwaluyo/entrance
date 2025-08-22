package b3;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.C0631x;
import com.google.android.gms.internal.measurement.C0636y;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: b3.e1  reason: case insensitive filesystem */
public final class C0349e1 extends C0631x implements M {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f8551g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0349e1(C0376n1 n1Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f8551g = atomicReference;
    }

    public final void E(List list) {
        AtomicReference atomicReference = this.f8551g;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }

    public final boolean d(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        ArrayList<z1> createTypedArrayList = parcel.createTypedArrayList(z1.CREATOR);
        C0636y.d(parcel);
        E(createTypedArrayList);
        return true;
    }
}
