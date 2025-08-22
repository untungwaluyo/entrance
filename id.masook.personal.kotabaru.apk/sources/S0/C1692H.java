package s0;

import android.util.Log;
import androidx.lifecycle.P;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: s0.H  reason: case insensitive filesystem */
public final class C1692H extends X {

    /* renamed from: h  reason: collision with root package name */
    public static final P f22940h = new P(2);

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f22941b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f22942c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f22943d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22944e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f22945f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f22946g = false;

    public C1692H(boolean z9) {
        this.f22944e = z9;
    }

    public final void d() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        this.f22945f = true;
    }

    public final void e(String str) {
        HashMap hashMap = this.f22942c;
        C1692H h5 = (C1692H) hashMap.get(str);
        if (h5 != null) {
            h5.d();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f22943d;
        a0 a0Var = (a0) hashMap2.get(str);
        if (a0Var != null) {
            a0Var.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1692H.class != obj.getClass()) {
            return false;
        }
        C1692H h5 = (C1692H) obj;
        if (!this.f22941b.equals(h5.f22941b) || !this.f22942c.equals(h5.f22942c) || !this.f22943d.equals(h5.f22943d)) {
            return false;
        }
        return true;
    }

    public final void f(C1709q qVar) {
        if (this.f22946g) {
            Log.isLoggable("FragmentManager", 2);
        } else if (this.f22941b.remove(qVar.f23094f) != null && Log.isLoggable("FragmentManager", 2)) {
            qVar.toString();
        }
    }

    public final int hashCode() {
        int hashCode = this.f22942c.hashCode();
        return this.f22943d.hashCode() + ((hashCode + (this.f22941b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f22941b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f22942c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f22943d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
