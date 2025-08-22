package d1;

import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import java.util.List;
import java.util.concurrent.Executor;
import l1.j;

/* renamed from: d1.f  reason: case insensitive filesystem */
public final /* synthetic */ class C0839f implements C0834a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f15600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f15601b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0433b f15602c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f15603d;

    public /* synthetic */ C0839f(Executor executor, List list, C0433b bVar, WorkDatabase workDatabase) {
        this.f15600a = executor;
        this.f15601b = list;
        this.f15602c = bVar;
        this.f15603d = workDatabase;
    }

    public final void a(j jVar, boolean z9) {
        this.f15600a.execute(new g(this.f15601b, jVar, this.f15602c, this.f15603d, 0));
    }
}
