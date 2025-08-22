package c1;

import V7.a;
import androidx.work.Worker;
import kotlin.jvm.internal.l;

public final class M extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f8997h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Worker f8998i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(Worker worker, int i6) {
        super(0);
        this.f8997h = i6;
        this.f8998i = worker;
    }

    public final Object invoke() {
        switch (this.f8997h) {
            case 0:
                this.f8998i.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            default:
                return this.f8998i.c();
        }
    }
}
