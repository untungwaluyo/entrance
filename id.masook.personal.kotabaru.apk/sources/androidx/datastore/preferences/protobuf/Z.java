package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.K2;
import com.google.protobuf.C0657b1;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import u.C1748c;
import u.e;

public class Z extends AbstractSet {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7407a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f7408b;

    public /* synthetic */ Z(Map map, int i6) {
        this.f7407a = i6;
        this.f7408b = map;
    }

    public boolean add(Object obj) {
        switch (this.f7407a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                Object value = entry.getValue();
                ((W) this.f7408b).put((Comparable) entry.getKey(), value);
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                Object value2 = entry2.getValue();
                ((K2) this.f7408b).put((Comparable) entry2.getKey(), value2);
                return true;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                Object value3 = entry3.getValue();
                ((C0657b1) this.f7408b).put((Comparable) entry3.getKey(), value3);
                return true;
            default:
                return super.add(obj);
        }
    }

    public void clear() {
        switch (this.f7407a) {
            case 0:
                ((W) this.f7408b).clear();
                return;
            case 1:
                ((K2) this.f7408b).clear();
                return;
            case 2:
                ((C0657b1) this.f7408b).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.f7407a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((W) this.f7408b).get(entry.getKey());
                Object value = entry.getValue();
                if (obj2 == value || (obj2 != null && obj2.equals(value))) {
                    return true;
                }
                return false;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((K2) this.f7408b).get(entry2.getKey());
                Object value2 = entry2.getValue();
                boolean z9 = true;
                if (obj3 != value2) {
                    if (obj3 == null) {
                        z9 = false;
                    } else if (!obj3.equals(value2)) {
                        return false;
                    }
                }
                return z9;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((C0657b1) this.f7408b).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 == value3 || (obj4 != null && obj4.equals(value3))) {
                    return true;
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    public Iterator iterator() {
        switch (this.f7407a) {
            case 0:
                return new Y((W) this.f7408b, 0);
            case 1:
                return new Y((K2) this.f7408b);
            case 2:
                return new Y((C0657b1) this.f7408b, 2);
            default:
                return new C1748c((e) this.f7408b);
        }
    }

    public boolean remove(Object obj) {
        switch (this.f7407a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((W) this.f7408b).remove(entry.getKey());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((K2) this.f7408b).remove(entry2.getKey());
                return true;
            case 2:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((C0657b1) this.f7408b).remove(entry3.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    public final int size() {
        switch (this.f7407a) {
            case 0:
                return ((W) this.f7408b).size();
            case 1:
                return ((K2) this.f7408b).size();
            case 2:
                return ((C0657b1) this.f7408b).size();
            default:
                return ((e) this.f7408b).f23408c;
        }
    }
}
