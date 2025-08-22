package n0;

import java.nio.ByteBuffer;
import o0.C1478a;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public int f20754a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final p f20755b;

    /* renamed from: c  reason: collision with root package name */
    public p f20756c;

    /* renamed from: d  reason: collision with root package name */
    public p f20757d;

    /* renamed from: e  reason: collision with root package name */
    public int f20758e;

    /* renamed from: f  reason: collision with root package name */
    public int f20759f;

    public m(p pVar) {
        this.f20755b = pVar;
        this.f20756c = pVar;
    }

    public final void a() {
        this.f20754a = 1;
        this.f20756c = this.f20755b;
        this.f20759f = 0;
    }

    public final boolean b() {
        C1478a c9 = this.f20756c.f20770b.c();
        int a3 = c9.a(6);
        if ((a3 == 0 || ((ByteBuffer) c9.f3203d).get(a3 + c9.f3200a) == 0) && this.f20758e != 65039) {
            return false;
        }
        return true;
    }
}
