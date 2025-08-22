package T3;

import java.util.Map;

public final class j extends f {

    /* renamed from: d  reason: collision with root package name */
    public final transient m f5469d;

    /* renamed from: e  reason: collision with root package name */
    public final transient Object[] f5470e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f5471f;

    public j(m mVar, Object[] objArr, int i6) {
        this.f5469d = mVar;
        this.f5470e = objArr;
        this.f5471f = i6;
    }

    public final int a(Object[] objArr) {
        return g().a(objArr);
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (value == null || !value.equals(this.f5469d.get(key))) {
            return false;
        }
        return true;
    }

    public final d j() {
        return new i(this);
    }

    /* renamed from: k */
    public final p iterator() {
        return g().listIterator(0);
    }

    public final int size() {
        return this.f5471f;
    }
}
