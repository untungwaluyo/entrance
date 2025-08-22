package d1;

import A6.f;
import I0.Y;
import android.text.TextUtils;
import c1.G;
import c1.L;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.J1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.k;

public final class n extends C0540e2 {
    public final r j;

    /* renamed from: k  reason: collision with root package name */
    public final String f15620k;

    /* renamed from: l  reason: collision with root package name */
    public final int f15621l;

    /* renamed from: m  reason: collision with root package name */
    public final List f15622m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f15623n;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f15624o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    public boolean f15625p;

    /* renamed from: q  reason: collision with root package name */
    public G f15626q;

    static {
        G.c("WorkContinuationImpl");
    }

    public n(r rVar, String str, int i6, List list) {
        this.j = rVar;
        this.f15620k = str;
        this.f15621l = i6;
        this.f15622m = list;
        this.f15623n = new ArrayList(list.size());
        int i9 = 0;
        while (i9 < list.size()) {
            if (i6 != 1 || ((L) list.get(i9)).f8995b.f20403u == Long.MAX_VALUE) {
                String uuid = ((L) list.get(i9)).f8994a.toString();
                k.e(uuid, "id.toString()");
                this.f15623n.add(uuid);
                this.f15624o.add(uuid);
                i9++;
            } else {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
        }
    }

    public static HashSet M(n nVar) {
        HashSet hashSet = new HashSet();
        nVar.getClass();
        return hashSet;
    }

    public final G L() {
        String str;
        if (!this.f15625p) {
            r rVar = this.j;
            G g5 = rVar.f15634d.f9013l;
            int i6 = this.f15621l;
            if (i6 == 1) {
                str = "REPLACE";
            } else if (i6 == 2) {
                str = "KEEP";
            } else if (i6 == 3) {
                str = "APPEND";
            } else if (i6 == 4) {
                str = "APPEND_OR_REPLACE";
            } else {
                throw null;
            }
            this.f15626q = J1.l(g5, "EnqueueRunnable_".concat(str), (Y) rVar.f15636f.f2683b, new f(this, 17));
        } else {
            G b9 = G.b();
            TextUtils.join(", ", this.f15623n);
            b9.getClass();
        }
        return this.f15626q;
    }
}
