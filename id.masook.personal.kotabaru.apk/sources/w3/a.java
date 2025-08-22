package W3;

import android.os.Bundle;
import b3.S0;
import com.google.android.gms.internal.measurement.C0518a0;
import com.google.android.gms.internal.measurement.C0523b0;
import com.google.android.gms.internal.measurement.C0533d0;
import com.google.android.gms.internal.measurement.C0543f0;
import com.google.android.gms.internal.measurement.C0573l0;
import com.google.android.gms.internal.measurement.G;
import com.google.android.gms.internal.measurement.X;
import com.google.android.gms.internal.measurement.Y;
import com.google.android.gms.internal.measurement.Z;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class a implements S0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f6196a;

    public a(C0573l0 l0Var) {
        this.f6196a = l0Var;
    }

    public final void b(String str, String str2, Bundle bundle) {
        C0573l0 l0Var = this.f6196a;
        l0Var.a(new Z(l0Var, str, str2, bundle, 1));
    }

    public final long c() {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0533d0(l0Var, g5, 2));
        Long l5 = (Long) G.g(g5.e(500), Long.class);
        if (l5 != null) {
            return l5.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i6 = l0Var.f13578d + 1;
        l0Var.f13578d = i6;
        return nextLong + ((long) i6);
    }

    public final void d(String str, String str2, Bundle bundle) {
        C0573l0 l0Var = this.f6196a;
        l0Var.a(new Z(l0Var, str, str2, bundle, 0));
    }

    public final String e() {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0533d0(l0Var, g5, 3));
        return (String) G.g(g5.e(500), String.class);
    }

    public final String f() {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0533d0(l0Var, g5, 4));
        return (String) G.g(g5.e(500), String.class);
    }

    public final List g(String str, String str2) {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0518a0(l0Var, str, str2, g5));
        List list = (List) G.g(g5.e(5000), List.class);
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public final void h(Bundle bundle) {
        C0573l0 l0Var = this.f6196a;
        l0Var.a(new Y(l0Var, bundle, 0));
    }

    public final int i(String str) {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0523b0(l0Var, str, g5));
        Integer num = (Integer) G.g(g5.e(10000), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final String j() {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0533d0(l0Var, g5, 1));
        return (String) G.g(g5.e(50), String.class);
    }

    public final void k(String str) {
        C0573l0 l0Var = this.f6196a;
        l0Var.a(new X(l0Var, str, 2));
    }

    public final String l() {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0533d0(l0Var, g5, 0));
        return (String) G.g(g5.e(500), String.class);
    }

    public final Map m(String str, String str2, boolean z9) {
        C0573l0 l0Var = this.f6196a;
        G g5 = new G();
        l0Var.a(new C0543f0(l0Var, str, str2, z9, g5));
        Bundle e9 = g5.e(5000);
        if (e9 == null || e9.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(e9.size());
        for (String next : e9.keySet()) {
            Object obj = e9.get(next);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(next, obj);
            }
        }
        return hashMap;
    }

    public final void n(String str) {
        C0573l0 l0Var = this.f6196a;
        l0Var.a(new X(l0Var, str, 1));
    }
}
