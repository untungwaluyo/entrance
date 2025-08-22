package s8;

import I8.A;
import I8.C0109i;
import I8.G;
import I8.I;
import I8.k;
import io.sentry.C1;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import r8.C1683e;

/* renamed from: s8.a  reason: case insensitive filesystem */
public final class C1732a implements G {

    /* renamed from: a  reason: collision with root package name */
    public boolean f23275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f23276b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1 f23277c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ A f23278d;

    public C1732a(k kVar, C1 c12, A a3) {
        this.f23276b = kVar;
        this.f23277c = c12;
        this.f23278d = a3;
    }

    public final I G() {
        return this.f23276b.G();
    }

    public final void close() {
        if (!this.f23275a && !C1683e.d(this, TimeUnit.MILLISECONDS)) {
            this.f23275a = true;
            this.f23277c.g();
        }
        this.f23276b.close();
    }

    public final long h(C0109i iVar, long j) {
        kotlin.jvm.internal.k.f(iVar, "sink");
        try {
            long h5 = this.f23276b.h(iVar, j);
            A a3 = this.f23278d;
            if (h5 == -1) {
                if (!this.f23275a) {
                    this.f23275a = true;
                    a3.close();
                }
                return -1;
            }
            iVar.o(a3.f2848b, iVar.f2893b - h5, h5);
            a3.b();
            return h5;
        } catch (IOException e9) {
            if (!this.f23275a) {
                this.f23275a = true;
                this.f23277c.g();
            }
            throw e9;
        }
    }
}
