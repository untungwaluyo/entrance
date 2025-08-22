package J7;

import W7.a;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class e implements Map.Entry, a {

    /* renamed from: a  reason: collision with root package name */
    public final g f3197a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3198b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3199c;

    public e(g gVar, int i6) {
        k.f(gVar, "map");
        this.f3197a = gVar;
        this.f3198b = i6;
        this.f3199c = gVar.f3212h;
    }

    public final void a() {
        if (this.f3197a.f3212h != this.f3199c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (!k.a(entry.getKey(), getKey()) || !k.a(entry.getValue(), getValue())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final Object getKey() {
        a();
        return this.f3197a.f3205a[this.f3198b];
    }

    public final Object getValue() {
        a();
        Object[] objArr = this.f3197a.f3206b;
        k.c(objArr);
        return objArr[this.f3198b];
    }

    public final int hashCode() {
        int i6;
        Object key = getKey();
        int i9 = 0;
        if (key != null) {
            i6 = key.hashCode();
        } else {
            i6 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i9 = value.hashCode();
        }
        return i6 ^ i9;
    }

    public final Object setValue(Object obj) {
        a();
        g gVar = this.f3197a;
        gVar.c();
        Object[] objArr = gVar.f3206b;
        if (objArr == null) {
            int length = gVar.f3205a.length;
            if (length >= 0) {
                objArr = new Object[length];
                gVar.f3206b = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        int i6 = this.f3198b;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
