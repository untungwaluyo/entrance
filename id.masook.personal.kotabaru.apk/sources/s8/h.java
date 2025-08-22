package s8;

import I8.C0109i;
import I8.F;
import I8.p;
import V7.l;
import java.io.IOException;
import kotlin.jvm.internal.k;

public final class h extends p {

    /* renamed from: b  reason: collision with root package name */
    public final l f23320b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23321c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(F f9, l lVar) {
        super(f9);
        k.f(f9, "delegate");
        this.f23320b = lVar;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (this.f23321c) {
            iVar.C0(j);
            return;
        }
        try {
            super.U(iVar, j);
        } catch (IOException e9) {
            this.f23321c = true;
            this.f23320b.invoke(e9);
        }
    }

    public final void close() {
        try {
            super.close();
        } catch (IOException e9) {
            this.f23321c = true;
            this.f23320b.invoke(e9);
        }
    }

    public final void flush() {
        if (!this.f23321c) {
            try {
                super.flush();
            } catch (IOException e9) {
                this.f23321c = true;
                this.f23320b.invoke(e9);
            }
        }
    }
}
