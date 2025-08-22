package I0;

import M0.a;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.jvm.internal.k;

public final class K {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f2198a;

    public K(int i6) {
        switch (i6) {
            case 1:
                this.f2198a = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.f2198a = new LinkedHashMap();
                return;
        }
    }

    public void a(a aVar) {
        k.f(aVar, "migration");
        LinkedHashMap linkedHashMap = this.f2198a;
        Integer valueOf = Integer.valueOf(aVar.f3901a);
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new TreeMap();
            linkedHashMap.put(valueOf, obj);
        }
        TreeMap treeMap = (TreeMap) obj;
        int i6 = aVar.f3902b;
        if (treeMap.containsKey(Integer.valueOf(i6))) {
            Objects.toString(treeMap.get(Integer.valueOf(i6)));
            aVar.toString();
        }
        treeMap.put(Integer.valueOf(i6), aVar);
    }
}
