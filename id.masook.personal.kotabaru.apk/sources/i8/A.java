package I8;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.k;

public final class A implements C0110j {

    /* renamed from: a  reason: collision with root package name */
    public final F f2847a;

    /* renamed from: b  reason: collision with root package name */
    public final C0109i f2848b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f2849c;

    /* JADX WARNING: type inference failed for: r2v1, types: [I8.i, java.lang.Object] */
    public A(F f9) {
        k.f(f9, "sink");
        this.f2847a = f9;
    }

    public final C0109i F() {
        return this.f2848b;
    }

    public final I G() {
        return this.f2847a.G();
    }

    public final long O(G g5) {
        long j = 0;
        while (true) {
            long h5 = ((C0104d) g5).h(this.f2848b, 8192);
            if (h5 == -1) {
                return j;
            }
            j += h5;
            b();
        }
    }

    public final C0110j S(int i6) {
        if (!this.f2849c) {
            this.f2848b.H0(i6);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (!this.f2849c) {
            this.f2848b.U(iVar, j);
            b();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j V(l lVar) {
        k.f(lVar, "byteString");
        if (!this.f2849c) {
            this.f2848b.F0(lVar);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j W(byte[] bArr) {
        k.f(bArr, "source");
        if (!this.f2849c) {
            this.f2848b.G0(bArr, 0, bArr.length);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j b() {
        if (!this.f2849c) {
            C0109i iVar = this.f2848b;
            long n5 = iVar.n();
            if (n5 > 0) {
                this.f2847a.U(iVar, n5);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j c(int i6) {
        if (!this.f2849c) {
            this.f2848b.K0(i6);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j c0(byte[] bArr, int i6) {
        if (!this.f2849c) {
            this.f2848b.G0(bArr, 0, i6);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final void close() {
        F f9 = this.f2847a;
        if (!this.f2849c) {
            try {
                C0109i iVar = this.f2848b;
                long j = iVar.f2893b;
                if (j > 0) {
                    f9.U(iVar, j);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                f9.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f2849c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    public final C0110j f0(String str) {
        k.f(str, "string");
        if (!this.f2849c) {
            this.f2848b.L0(str);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final void flush() {
        if (!this.f2849c) {
            C0109i iVar = this.f2848b;
            long j = iVar.f2893b;
            F f9 = this.f2847a;
            if (j > 0) {
                f9.U(iVar, j);
            }
            f9.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final C0110j h0(long j) {
        if (!this.f2849c) {
            this.f2848b.I0(j);
            b();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final boolean isOpen() {
        return !this.f2849c;
    }

    public final OutputStream k0() {
        return new C0108h(this, 1);
    }

    public final String toString() {
        return "buffer(" + this.f2847a + ')';
    }

    public final int write(ByteBuffer byteBuffer) {
        k.f(byteBuffer, "source");
        if (!this.f2849c) {
            int write = this.f2848b.write(byteBuffer);
            b();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
