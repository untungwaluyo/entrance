package f;

import android.os.Bundle;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0320t;
import androidx.lifecycle.C0322v;
import c1.K;
import d.j;
import g.C0970a;
import java.util.LinkedHashMap;

public final /* synthetic */ class c implements C0320t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f15916a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15917b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f15918c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0970a f15919d;

    public /* synthetic */ c(j jVar, String str, b bVar, C0970a aVar) {
        this.f15916a = jVar;
        this.f15917b = str;
        this.f15918c = bVar;
        this.f15919d = aVar;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        C0315n nVar2 = C0315n.ON_START;
        String str = this.f15917b;
        j jVar = this.f15916a;
        if (nVar2 == nVar) {
            LinkedHashMap linkedHashMap = jVar.f15491e;
            b bVar = this.f15918c;
            linkedHashMap.put(str, new d(bVar, this.f15919d));
            LinkedHashMap linkedHashMap2 = jVar.f15492f;
            if (linkedHashMap2.containsKey(str)) {
                Object obj = linkedHashMap2.get(str);
                linkedHashMap2.remove(str);
                bVar.e(obj);
            }
            Bundle bundle = jVar.f15493g;
            C0882a aVar = (C0882a) K.m(str, bundle);
            if (aVar != null) {
                bundle.remove(str);
                bVar.e(new C0882a(aVar.f15915b, aVar.f15914a));
            }
        } else if (C0315n.ON_STOP == nVar) {
            jVar.f15491e.remove(str);
        } else if (C0315n.ON_DESTROY == nVar) {
            jVar.e(str);
        }
    }
}
