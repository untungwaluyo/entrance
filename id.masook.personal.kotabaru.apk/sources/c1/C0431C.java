package c1;

import H7.r;
import V7.a;
import androidx.lifecycle.F;
import java.util.concurrent.Executor;
import y.C1857i;
import y.C1858j;

/* renamed from: c1.C  reason: case insensitive filesystem */
public final /* synthetic */ class C0431C implements C1858j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f8952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ G f8953b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f8954c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f8955d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ F f8956e;

    public /* synthetic */ C0431C(Executor executor, G g5, String str, a aVar, F f9) {
        this.f8952a = executor;
        this.f8953b = g5;
        this.f8954c = str;
        this.f8955d = aVar;
        this.f8956e = f9;
    }

    public final Object b(C1857i iVar) {
        this.f8952a.execute(new D(this.f8953b, this.f8954c, this.f8955d, this.f8956e, iVar, 0));
        return r.f2055a;
    }
}
