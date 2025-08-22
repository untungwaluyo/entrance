package u;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: u.a  reason: case insensitive filesystem */
public final class C1746a implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public int f23383a;

    /* renamed from: b  reason: collision with root package name */
    public int f23384b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23385c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f23386d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f23387e;

    public C1746a(int i6) {
        this.f23383a = i6;
    }

    public final boolean hasNext() {
        if (this.f23384b < this.f23383a) {
            return true;
        }
        return false;
    }

    public final Object next() {
        Object obj;
        if (hasNext()) {
            int i6 = this.f23384b;
            switch (this.f23386d) {
                case 0:
                    obj = ((e) this.f23387e).f(i6);
                    break;
                case 1:
                    obj = ((e) this.f23387e).j(i6);
                    break;
                default:
                    obj = ((f) this.f23387e).f23398b[i6];
                    break;
            }
            this.f23384b++;
            this.f23385c = true;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f23385c) {
            int i6 = this.f23384b - 1;
            this.f23384b = i6;
            switch (this.f23386d) {
                case 0:
                    ((e) this.f23387e).h(i6);
                    break;
                case 1:
                    ((e) this.f23387e).h(i6);
                    break;
                default:
                    ((f) this.f23387e).a(i6);
                    break;
            }
            this.f23383a--;
            this.f23385c = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C1746a(f fVar) {
        this(fVar.f23399c);
        this.f23386d = 2;
        this.f23387e = fVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C1746a(e eVar, int i6) {
        this(eVar.f23408c);
        this.f23386d = i6;
        switch (i6) {
            case 1:
                this.f23387e = eVar;
                this(eVar.f23408c);
                return;
            default:
                this.f23387e = eVar;
                return;
        }
    }
}
