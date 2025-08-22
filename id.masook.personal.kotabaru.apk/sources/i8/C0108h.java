package I8;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.k;

/* renamed from: I8.h  reason: case insensitive filesystem */
public final class C0108h extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2890a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0110j f2891b;

    public /* synthetic */ C0108h(C0110j jVar, int i6) {
        this.f2890a = i6;
        this.f2891b = jVar;
    }

    public final void close() {
        switch (this.f2890a) {
            case 0:
                return;
            default:
                ((A) this.f2891b).close();
                return;
        }
    }

    public final void flush() {
        switch (this.f2890a) {
            case 0:
                return;
            default:
                A a3 = (A) this.f2891b;
                if (!a3.f2849c) {
                    a3.flush();
                    return;
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f2890a) {
            case 0:
                return ((C0109i) this.f2891b) + ".outputStream()";
            default:
                return ((A) this.f2891b) + ".outputStream()";
        }
    }

    public final void write(int i6) {
        switch (this.f2890a) {
            case 0:
                ((C0109i) this.f2891b).H0(i6);
                return;
            default:
                A a3 = (A) this.f2891b;
                if (!a3.f2849c) {
                    a3.f2848b.H0((byte) i6);
                    a3.b();
                    return;
                }
                throw new IOException("closed");
        }
    }

    public final void write(byte[] bArr, int i6, int i9) {
        switch (this.f2890a) {
            case 0:
                k.f(bArr, "data");
                ((C0109i) this.f2891b).G0(bArr, i6, i9);
                return;
            default:
                k.f(bArr, "data");
                A a3 = (A) this.f2891b;
                if (!a3.f2849c) {
                    a3.f2848b.G0(bArr, i6, i9);
                    a3.b();
                    return;
                }
                throw new IOException("closed");
        }
    }

    private final void b() {
    }

    private final void e() {
    }
}
