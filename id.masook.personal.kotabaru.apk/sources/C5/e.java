package c5;

import I7.n;
import R8.K;
import java.time.YearMonth;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;

public final class e extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ t f9116h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ r f9117i;
    public final /* synthetic */ int j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(t tVar, r rVar, int i6) {
        super(1);
        this.f9116h = tVar;
        this.f9117i = rVar;
        this.j = i6;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        k.f(list, "monthDays");
        YearMonth p5 = K.p(this.f9116h.f20330a);
        List p02 = n.p0(list);
        r rVar = this.f9117i;
        int i6 = rVar.f20328a;
        rVar.f20328a = i6 + 1;
        return new C0460b(p5, p02, i6, this.j);
    }
}
