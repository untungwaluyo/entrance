package c4;

import K4.c;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: c4.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0451d implements C0455h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0454g f9083b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f9084c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f9085d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f9086e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f9087f;

    public /* synthetic */ C0451d(C0454g gVar, Runnable runnable, long j, long j5, TimeUnit timeUnit, int i6) {
        this.f9082a = i6;
        this.f9083b = gVar;
        this.f9084c = runnable;
        this.f9085d = j;
        this.f9086e = j5;
        this.f9087f = timeUnit;
    }

    public final ScheduledFuture a(c cVar) {
        switch (this.f9082a) {
            case 0:
                C0454g gVar = this.f9083b;
                return gVar.f9097b.scheduleAtFixedRate(new C0452e(gVar, this.f9084c, cVar, 0), this.f9085d, this.f9086e, this.f9087f);
            default:
                C0454g gVar2 = this.f9083b;
                return gVar2.f9097b.scheduleWithFixedDelay(new C0452e(gVar2, this.f9084c, cVar, 2), this.f9085d, this.f9086e, this.f9087f);
        }
    }
}
