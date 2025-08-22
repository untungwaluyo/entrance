package b3;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.C0631x;
import com.google.android.gms.internal.measurement.C0636y;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: b3.f1  reason: case insensitive filesystem */
public final class C0352f1 extends C0631x implements O {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f8557g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8558h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0352f1(C0376n1 n1Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f8557g = atomicReference;
        this.f8558h = n1Var;
    }

    public final boolean d(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        C0636y.d(parcel);
        o((E1) C0636y.a(parcel, E1.CREATOR));
        return true;
    }

    public final void o(E1 e12) {
        AtomicReference atomicReference = this.f8557g;
        synchronized (atomicReference) {
            Y y8 = ((C0389s0) this.f8558h.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8428o.b(Integer.valueOf(e12.f8074a.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(e12);
            atomicReference.notifyAll();
        }
    }
}
