package f8;

import I7.j;
import k8.C1375b;

public abstract class O extends r {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f16211f = 0;

    /* renamed from: c  reason: collision with root package name */
    public long f16212c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f16213d;

    /* renamed from: e  reason: collision with root package name */
    public j f16214e;

    public final r p0(int i6) {
        C1375b.a(1);
        return this;
    }

    public final void q0(boolean z9) {
        long j;
        long j5 = this.f16212c;
        if (z9) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        long j9 = j5 - j;
        this.f16212c = j9;
        if (j9 <= 0 && this.f16213d) {
            shutdown();
        }
    }

    public final void r0(D d9) {
        j jVar = this.f16214e;
        if (jVar == null) {
            jVar = new j();
            this.f16214e = jVar;
        }
        jVar.addLast(d9);
    }

    public abstract Thread s0();

    public abstract void shutdown();

    public final void t0(boolean z9) {
        long j;
        long j5 = this.f16212c;
        if (z9) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        this.f16212c = j + j5;
        if (!z9) {
            this.f16213d = true;
        }
    }

    public final boolean u0() {
        if (this.f16212c >= 4294967296L) {
            return true;
        }
        return false;
    }

    public abstract long v0();

    public final boolean w0() {
        Object obj;
        j jVar = this.f16214e;
        if (jVar == null) {
            return false;
        }
        if (jVar.isEmpty()) {
            obj = null;
        } else {
            obj = jVar.removeFirst();
        }
        D d9 = (D) obj;
        if (d9 == null) {
            return false;
        }
        d9.run();
        return true;
    }

    public void x0(long j, L l5) {
        C0967x.j.C0(j, l5);
    }
}
