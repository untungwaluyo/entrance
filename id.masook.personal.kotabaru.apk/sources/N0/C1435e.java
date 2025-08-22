package n0;

import A3.f;
import I4.w;
import android.os.Build;
import android.support.v4.media.session.i;
import b3.C0334A;
import c1.K;
import g6.V;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: n0.e  reason: case insensitive filesystem */
public final class C1435e extends i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ H2.i f20739a;

    public C1435e(H2.i iVar) {
        this.f20739a = iVar;
    }

    public final void w(Throwable th) {
        ((C1438h) this.f20739a.f1923c).d(th);
    }

    /* JADX INFO: finally extract failed */
    public final void x(w wVar) {
        Set<int[]> set;
        H2.i iVar = this.f20739a;
        iVar.f1922b = wVar;
        w wVar2 = (w) iVar.f1922b;
        C1438h hVar = (C1438h) iVar.f1923c;
        C0334A a3 = hVar.f20747g;
        C1434d dVar = hVar.f20749i;
        if (Build.VERSION.SDK_INT >= 34) {
            set = k.a();
        } else {
            set = K.l();
        }
        iVar.f1921a = new V(wVar2, a3, dVar, (Set) set);
        C1438h hVar2 = (C1438h) iVar.f1923c;
        hVar2.getClass();
        ArrayList arrayList = new ArrayList();
        hVar2.f20741a.writeLock().lock();
        try {
            hVar2.f20743c = 1;
            arrayList.addAll(hVar2.f20742b);
            hVar2.f20742b.clear();
            hVar2.f20741a.writeLock().unlock();
            hVar2.f20744d.post(new f((List) arrayList, hVar2.f20743c, (Throwable) null));
        } catch (Throwable th) {
            hVar2.f20741a.writeLock().unlock();
            throw th;
        }
    }
}
