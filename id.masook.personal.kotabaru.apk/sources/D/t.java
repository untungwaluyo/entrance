package d;

import H7.r;
import V7.a;
import kotlin.jvm.internal.l;

public final class t extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15513h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y f15514i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(y yVar, int i6) {
        super(0);
        this.f15513h = i6;
        this.f15514i = yVar;
    }

    public final Object invoke() {
        switch (this.f15513h) {
            case 0:
                this.f15514i.c();
                return r.f2055a;
            case 1:
                this.f15514i.b();
                return r.f2055a;
            default:
                this.f15514i.c();
                return r.f2055a;
        }
    }
}
