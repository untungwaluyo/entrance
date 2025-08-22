package S7;

import I7.l;
import W7.a;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public final class i implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public String f5393a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5394b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f5395c;

    public i(l lVar) {
        this.f5395c = lVar;
    }

    public final boolean hasNext() {
        if (this.f5393a == null && !this.f5394b) {
            String readLine = ((BufferedReader) this.f5395c.f2834b).readLine();
            this.f5393a = readLine;
            if (readLine == null) {
                this.f5394b = true;
            }
        }
        if (this.f5393a != null) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            String str = this.f5393a;
            this.f5393a = null;
            k.c(str);
            return str;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
