package T3;

import java.util.Iterator;

public final class o extends f {

    /* renamed from: d  reason: collision with root package name */
    public final transient Object f5490d;

    public o(Object obj) {
        this.f5490d = obj;
    }

    public final int a(Object[] objArr) {
        objArr[0] = this.f5490d;
        return 1;
    }

    public final boolean contains(Object obj) {
        return this.f5490d.equals(obj);
    }

    public final int hashCode() {
        return this.f5490d.hashCode();
    }

    public final Iterator iterator() {
        return new g(this.f5490d);
    }

    public final int size() {
        return 1;
    }

    public final String toString() {
        String obj = this.f5490d.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }
}
