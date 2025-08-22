package s8;

import I8.G;
import I8.q;

/* renamed from: s8.b  reason: case insensitive filesystem */
public final class C1733b extends q {

    /* renamed from: b  reason: collision with root package name */
    public boolean f23279b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f23280c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f23281d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1733b(G g5, g gVar, c cVar) {
        super(g5);
        this.f23280c = gVar;
        this.f23281d = cVar;
    }

    public final void close() {
        super.close();
        if (!this.f23279b) {
            this.f23279b = true;
            g gVar = this.f23280c;
            c cVar = this.f23281d;
            synchronized (gVar) {
                int i6 = cVar.f23289h - 1;
                cVar.f23289h = i6;
                if (i6 == 0 && cVar.f23287f) {
                    gVar.y(cVar);
                }
            }
        }
    }
}
