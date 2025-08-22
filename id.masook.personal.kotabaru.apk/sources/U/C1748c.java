package u;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

/* renamed from: u.c  reason: case insensitive filesystem */
public final class C1748c implements Iterator, Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public int f23389a;

    /* renamed from: b  reason: collision with root package name */
    public int f23390b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23391c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f23392d;

    public C1748c(e eVar) {
        this.f23392d = eVar;
        this.f23389a = eVar.f23408c - 1;
    }

    public final boolean equals(Object obj) {
        if (!this.f23391c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        } else if (!(obj instanceof Map.Entry)) {
            return false;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i6 = this.f23390b;
            e eVar = this.f23392d;
            if (!k.a(key, eVar.f(i6)) || !k.a(entry.getValue(), eVar.j(this.f23390b))) {
                return false;
            }
            return true;
        }
    }

    public final Object getKey() {
        if (this.f23391c) {
            return this.f23392d.f(this.f23390b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object getValue() {
        if (this.f23391c) {
            return this.f23392d.j(this.f23390b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final boolean hasNext() {
        if (this.f23390b < this.f23389a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        if (this.f23391c) {
            int i9 = this.f23390b;
            e eVar = this.f23392d;
            Object f9 = eVar.f(i9);
            Object j = eVar.j(this.f23390b);
            int i10 = 0;
            if (f9 == null) {
                i6 = 0;
            } else {
                i6 = f9.hashCode();
            }
            if (j != null) {
                i10 = j.hashCode();
            }
            return i6 ^ i10;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object next() {
        if (hasNext()) {
            this.f23390b++;
            this.f23391c = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f23391c) {
            this.f23392d.h(this.f23390b);
            this.f23390b--;
            this.f23389a--;
            this.f23391c = false;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object setValue(Object obj) {
        if (this.f23391c) {
            return this.f23392d.i(this.f23390b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
