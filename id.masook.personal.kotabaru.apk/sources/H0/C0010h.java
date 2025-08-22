package H0;

import C.c;
import I2.D;
import I8.B;
import M2.a;
import f3.C0928e;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.k;

/* renamed from: H0.h  reason: case insensitive filesystem */
public final class C0010h implements C0928e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1664a;

    /* renamed from: b  reason: collision with root package name */
    public long f1665b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1666c;

    public /* synthetic */ C0010h(c cVar, long j) {
        this.f1664a = 1;
        this.f1666c = cVar;
        this.f1665b = j;
    }

    public void a(int i6) {
        if (i6 >= 64) {
            C0010h hVar = (C0010h) this.f1666c;
            if (hVar != null) {
                hVar.a(i6 - 64);
                return;
            }
            return;
        }
        this.f1665b &= ~(1 << i6);
    }

    public int b(int i6) {
        C0010h hVar = (C0010h) this.f1666c;
        if (hVar == null) {
            if (i6 >= 64) {
                return Long.bitCount(this.f1665b);
            }
            return Long.bitCount(this.f1665b & ((1 << i6) - 1));
        } else if (i6 < 64) {
            return Long.bitCount(this.f1665b & ((1 << i6) - 1));
        } else {
            return Long.bitCount(this.f1665b) + hVar.b(i6 - 64);
        }
    }

    public void c() {
        if (((C0010h) this.f1666c) == null) {
            this.f1666c = new C0010h();
        }
    }

    public boolean d(int i6) {
        if (i6 >= 64) {
            c();
            return ((C0010h) this.f1666c).d(i6 - 64);
        } else if ((this.f1665b & (1 << i6)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public void e(int i6, boolean z9) {
        boolean z10;
        if (i6 >= 64) {
            c();
            ((C0010h) this.f1666c).e(i6 - 64, z9);
            return;
        }
        long j = this.f1665b;
        if ((Long.MIN_VALUE & j) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j5 = (1 << i6) - 1;
        this.f1665b = ((j & (~j5)) << 1) | (j & j5);
        if (z9) {
            h(i6);
        } else {
            a(i6);
        }
        if (z10 || ((C0010h) this.f1666c) != null) {
            c();
            ((C0010h) this.f1666c).e(0, z10);
        }
    }

    public boolean f(int i6) {
        boolean z9;
        if (i6 >= 64) {
            c();
            return ((C0010h) this.f1666c).f(i6 - 64);
        }
        long j = 1 << i6;
        long j5 = this.f1665b;
        if ((j5 & j) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        long j9 = j5 & (~j);
        this.f1665b = j9;
        long j10 = j - 1;
        this.f1665b = (j9 & j10) | Long.rotateRight((~j10) & j9, 1);
        C0010h hVar = (C0010h) this.f1666c;
        if (hVar != null) {
            if (hVar.d(0)) {
                h(63);
            }
            ((C0010h) this.f1666c).f(0);
        }
        return z9;
    }

    public void g() {
        this.f1665b = 0;
        C0010h hVar = (C0010h) this.f1666c;
        if (hVar != null) {
            hVar.g();
        }
    }

    public void h(int i6) {
        if (i6 >= 64) {
            c();
            ((C0010h) this.f1666c).h(i6 - 64);
            return;
        }
        this.f1665b |= 1 << i6;
    }

    public /* synthetic */ void o(Exception exc) {
        ((AtomicLong) ((c) this.f1666c).f465d).set(this.f1665b);
    }

    public String toString() {
        switch (this.f1664a) {
            case 0:
                if (((C0010h) this.f1666c) == null) {
                    return Long.toBinaryString(this.f1665b);
                }
                return ((C0010h) this.f1666c).toString() + "xx" + Long.toBinaryString(this.f1665b);
            default:
                return super.toString();
        }
    }

    public C0010h(a aVar) {
        this.f1664a = 2;
        D.g(aVar);
        this.f1666c = aVar;
    }

    public C0010h(B b9) {
        this.f1664a = 3;
        k.f(b9, "source");
        this.f1666c = b9;
        this.f1665b = 262144;
    }

    public C0010h() {
        this.f1664a = 0;
        this.f1665b = 0;
    }
}
