package h0;

import H7.r;
import I8.y;
import J8.c;
import V7.a;
import b3.C0403z;
import kotlin.jvm.internal.l;
import z4.d;

/* renamed from: h0.e  reason: case insensitive filesystem */
public final class C1019e extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16839h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C1020f f16840i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1019e(C1020f fVar, int i6) {
        super(0);
        this.f16839h = i6;
        this.f16840i = fVar;
    }

    public final Object invoke() {
        switch (this.f16839h) {
            case 0:
                C1020f fVar = this.f16840i;
                y yVar = (y) fVar.f16845c.invoke();
                if (c.a(yVar) != -1) {
                    return d.g(yVar.f2925a.r(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + fVar.f16845c + ", instead got " + yVar).toString());
            default:
                C0403z zVar = C1020f.f16842f;
                C1020f fVar2 = this.f16840i;
                synchronized (zVar) {
                    C1020f.f16841e.remove(((y) fVar2.f16846d.getValue()).f2925a.r());
                }
                return r.f2055a;
        }
    }
}
