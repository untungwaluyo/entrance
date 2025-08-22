package androidx.datastore.preferences.protobuf;

import java.util.Map;

public final class H {
    public static int a(Object obj, Object obj2, int i6) {
        G g5 = (G) obj;
        F f9 = (F) obj2;
        int i9 = 0;
        if (!g5.isEmpty()) {
            for (Map.Entry entry : g5.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                f9.getClass();
                int L9 = C0287k.L(i6);
                int a3 = F.a(f9.f7355a, key, value);
                i9 += C0287k.N(a3) + a3 + L9;
            }
        }
        return i9;
    }

    public static G b(Object obj, Object obj2) {
        G g5 = (G) obj;
        G g9 = (G) obj2;
        if (!g9.isEmpty()) {
            if (!g5.f7357a) {
                g5 = g5.b();
            }
            g5.a();
            if (!g9.isEmpty()) {
                g5.putAll(g9);
            }
        }
        return g5;
    }

    public static void c(Object obj) {
        ((G) obj).f7357a = false;
    }
}
