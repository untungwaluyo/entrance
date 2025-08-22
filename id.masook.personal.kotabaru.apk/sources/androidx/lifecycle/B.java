package androidx.lifecycle;

public abstract class B {

    /* renamed from: a  reason: collision with root package name */
    public final G f7553a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7554b;

    /* renamed from: c  reason: collision with root package name */
    public int f7555c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C f7556d;

    public B(C c9, G g5) {
        this.f7556d = c9;
        this.f7553a = g5;
    }

    public final void b(boolean z9) {
        int i6;
        boolean z10;
        boolean z11;
        if (z9 != this.f7554b) {
            this.f7554b = z9;
            if (z9) {
                i6 = 1;
            } else {
                i6 = -1;
            }
            C c9 = this.f7556d;
            int i9 = c9.f7560c;
            c9.f7560c = i6 + i9;
            if (!c9.f7561d) {
                c9.f7561d = true;
                while (true) {
                    try {
                        int i10 = c9.f7560c;
                        if (i9 == i10) {
                            break;
                        }
                        if (i9 != 0 || i10 <= 0) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (i9 <= 0 || i10 != 0) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z10) {
                            c9.f();
                        } else if (z11) {
                            c9.g();
                        }
                        i9 = i10;
                    } catch (Throwable th) {
                        c9.f7561d = false;
                        throw th;
                    }
                }
                c9.f7561d = false;
            }
            if (this.f7554b) {
                c9.c(this);
            }
        }
    }

    public void c() {
    }

    public boolean d(C0322v vVar) {
        return false;
    }

    public abstract boolean e();
}
