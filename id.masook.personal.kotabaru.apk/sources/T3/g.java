package T3;

import java.util.NoSuchElementException;

public final class g extends p {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5463b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5464c;

    public g(Object obj) {
        super(0);
        this.f5464c = obj;
    }

    public final boolean hasNext() {
        return !this.f5463b;
    }

    public final Object next() {
        if (!this.f5463b) {
            this.f5463b = true;
            return this.f5464c;
        }
        throw new NoSuchElementException();
    }
}
