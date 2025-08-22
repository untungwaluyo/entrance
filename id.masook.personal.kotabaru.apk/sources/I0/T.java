package I0;

import A3.u;
import android.os.Looper;
import java.util.Set;
import kotlin.jvm.internal.k;
import q.a;

public final class T extends C0051h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C f2237b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public T(String[] strArr, C c9) {
        super(strArr);
        this.f2237b = c9;
    }

    public final void a(Set set) {
        boolean z9;
        k.f(set, "tables");
        a q5 = a.q();
        u uVar = new u((Object) this.f2237b, 3);
        q5.f22242a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            uVar.run();
        } else {
            q5.r(uVar);
        }
    }
}
