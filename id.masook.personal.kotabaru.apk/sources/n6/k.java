package N6;

import H7.r;
import V7.l;
import g6.T;
import java.util.ArrayList;
import java.util.List;

public final /* synthetic */ class k implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f4335b;

    public /* synthetic */ k(m mVar, int i6) {
        this.f4334a = i6;
        this.f4335b = mVar;
    }

    public final Object invoke(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        switch (this.f4334a) {
            case 0:
                kotlin.jvm.internal.k.c(arrayList);
                boolean isEmpty = arrayList.isEmpty();
                m mVar = this.f4335b;
                if (!isEmpty) {
                    b bVar = mVar.f4341Y;
                    if (bVar != null) {
                        bVar.k(arrayList);
                    } else {
                        kotlin.jvm.internal.k.m("aktivitasAdapter");
                        throw null;
                    }
                } else {
                    b bVar2 = mVar.f4341Y;
                    if (bVar2 != null) {
                        bVar2.k((List) null);
                    } else {
                        kotlin.jvm.internal.k.m("aktivitasAdapter");
                        throw null;
                    }
                }
                return r.f2055a;
            default:
                boolean isEmpty2 = arrayList.isEmpty();
                m mVar2 = this.f4335b;
                if (isEmpty2) {
                    T t2 = mVar2.f4340X;
                    kotlin.jvm.internal.k.c(t2);
                    t2.f16474v.setVisibility(0);
                    T t4 = mVar2.f4340X;
                    kotlin.jvm.internal.k.c(t4);
                    t4.f16473u.setVisibility(8);
                } else {
                    T t5 = mVar2.f4340X;
                    kotlin.jvm.internal.k.c(t5);
                    t5.f16474v.setVisibility(8);
                    T t9 = mVar2.f4340X;
                    kotlin.jvm.internal.k.c(t9);
                    t9.f16473u.setVisibility(0);
                }
                return r.f2055a;
        }
    }
}
