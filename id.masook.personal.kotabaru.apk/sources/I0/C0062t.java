package I0;

import android.os.RemoteException;
import java.util.Set;
import kotlin.jvm.internal.k;

/* renamed from: I0.t  reason: case insensitive filesystem */
public final class C0062t extends C0051h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0064v f2400b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0062t(C0064v vVar, String[] strArr) {
        super(strArr);
        this.f2400b = vVar;
    }

    public final void a(Set set) {
        k.f(set, "tables");
        C0064v vVar = this.f2400b;
        if (!vVar.f2407e.get()) {
            try {
                C0049f fVar = vVar.f2409g;
                if (fVar != null) {
                    fVar.I(vVar.f2408f, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }
}
