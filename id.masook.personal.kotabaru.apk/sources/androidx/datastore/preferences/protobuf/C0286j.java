package androidx.datastore.preferences.protobuf;

import H0.C0024w;
import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.j  reason: case insensitive filesystem */
public abstract class C0286j {

    /* renamed from: a  reason: collision with root package name */
    public int f7453a;

    /* renamed from: b  reason: collision with root package name */
    public C0024w f7454b;

    public abstract void a(int i6);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int i6);

    public abstract int e(int i6);

    public abstract boolean f();

    public abstract C0283g g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i6);

    public final void y() {
        int u9;
        do {
            u9 = u();
            if (u9 != 0) {
                int i6 = this.f7453a;
                if (i6 < 100) {
                    this.f7453a = i6 + 1;
                    this.f7453a--;
                } else {
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
            } else {
                return;
            }
        } while (x(u9));
    }
}
