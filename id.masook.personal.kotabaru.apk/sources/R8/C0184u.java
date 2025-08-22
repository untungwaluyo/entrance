package R8;

import I8.C0109i;
import I8.G;
import I8.k;
import I8.q;
import java.io.IOException;
import q8.C1632P;
import q8.C1637c;

/* renamed from: R8.u  reason: case insensitive filesystem */
public final class C0184u extends q {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5206b = 1;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1632P f5207c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0184u(C0185v vVar, k kVar) {
        super(kVar);
        this.f5207c = vVar;
    }

    public void close() {
        switch (this.f5206b) {
            case 1:
                ((C1637c) this.f5207c).f22521a.close();
                super.close();
                return;
            default:
                super.close();
                return;
        }
    }

    public long h(C0109i iVar, long j) {
        switch (this.f5206b) {
            case 0:
                try {
                    return super.h(iVar, j);
                } catch (IOException e9) {
                    ((C0185v) this.f5207c).f5210c = e9;
                    throw e9;
                }
            default:
                return super.h(iVar, j);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0184u(G g5, C1637c cVar) {
        super(g5);
        this.f5207c = cVar;
    }
}
