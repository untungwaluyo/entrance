package u;

import androidx.datastore.preferences.protobuf.Z;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class e extends i implements Map {

    /* renamed from: d  reason: collision with root package name */
    public Z f23394d;

    /* renamed from: e  reason: collision with root package name */
    public C1747b f23395e;

    /* renamed from: f  reason: collision with root package name */
    public C1749d f23396f;

    public e() {
        super(0);
    }

    public final Set entrySet() {
        Z z9 = this.f23394d;
        if (z9 != null) {
            return z9;
        }
        Z z10 = new Z(this, 3);
        this.f23394d = z10;
        return z10;
    }

    public final boolean k(Collection collection) {
        for (Object containsKey : collection) {
            if (!super.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public final Set keySet() {
        C1747b bVar = this.f23395e;
        if (bVar != null) {
            return bVar;
        }
        C1747b bVar2 = new C1747b(this);
        this.f23395e = bVar2;
        return bVar2;
    }

    public final boolean l(Collection collection) {
        int i6 = this.f23408c;
        for (Object remove : collection) {
            super.remove(remove);
        }
        if (i6 != this.f23408c) {
            return true;
        }
        return false;
    }

    public final void putAll(Map map) {
        b(map.size() + this.f23408c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Collection values() {
        C1749d dVar = this.f23396f;
        if (dVar != null) {
            return dVar;
        }
        C1749d dVar2 = new C1749d(this);
        this.f23396f = dVar2;
        return dVar2;
    }

    public e(e eVar) {
        super(0);
        g(eVar);
    }
}
