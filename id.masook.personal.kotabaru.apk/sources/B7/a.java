package B7;

import H7.r;
import L7.d;
import L7.j;
import androidx.work.impl.WorkDatabase;
import b3.C0334A;
import b3.C0367k1;
import d1.h;
import dagger.android.support.DaggerAppCompatActivity;
import f8.C0966w;
import i1.C1107a;
import i1.C1109c;
import j1.C1280f;
import j7.C1302c;
import java.util.UUID;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import n7.C1467a;
import o7.C1510b;
import o7.e;
import q7.f;

public final class a extends l implements V7.a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f427h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f428i;
    public final /* synthetic */ Object j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, int i6) {
        super(0);
        this.f427h = i6;
        this.f428i = obj;
        this.j = obj2;
    }

    public final Object invoke() {
        switch (this.f427h) {
            case 0:
                ((e) ((b) this.f428i).f430i).c().a((f) this.j);
                return r.f2055a;
            case 1:
                return new q7.e((DaggerAppCompatActivity) this.j, ((e7.e) this.f428i).f15897b);
            case 2:
                e7.e eVar = (e7.e) this.f428i;
                eVar.f15900e.getClass();
                C0334A.h();
                e eVar2 = eVar.f15897b;
                k.g(eVar2, "receiver$0");
                C1510b c9 = eVar2.c();
                eVar2.d((C1302c) this.j);
                k.g(c9, "cameraDevice");
                Object unused = C0966w.u(j.f3822a, new A7.a(eVar2, c9, (d) null));
                return r.f2055a;
            case 3:
                C1280f fVar = ((C1109c) this.f428i).f17418a;
                C1107a aVar = (C1107a) this.j;
                fVar.getClass();
                synchronized (fVar.f19597c) {
                    if (fVar.f19598d.remove(aVar) && fVar.f19598d.isEmpty()) {
                        fVar.d();
                    }
                }
                return r.f2055a;
            case 4:
                ((V7.l) ((b) this.f428i).f430i).invoke((C1467a) this.j);
                return r.f2055a;
            case 5:
                d1.r rVar = (d1.r) this.f428i;
                WorkDatabase workDatabase = rVar.f15635e;
                k.e(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.s(new A6.f(new io.sentry.android.replay.capture.f(rVar, (UUID) this.j, 13), 6));
                h.b(rVar.f15634d, rVar.f15635e, rVar.f15637g);
                return r.f2055a;
            default:
                ((V7.l) ((C0367k1) this.f428i).f8629b).invoke(this.j);
                return r.f2055a;
        }
    }
}
