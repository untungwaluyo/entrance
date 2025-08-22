package d1;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.bumptech.glide.c;
import m1.h;

public final class l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ boolean f15616e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Context f15617f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(Context context, d dVar) {
        super(2, dVar);
        this.f15617f = context;
    }

    public final d d(d dVar, Object obj) {
        l lVar = new l(this.f15617f, dVar);
        lVar.f15616e = ((Boolean) obj).booleanValue();
        return lVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        h.a(this.f15617f, RescheduleReceiver.class, this.f15616e);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        r rVar = r.f2055a;
        ((l) d((d) obj2, bool)).g(rVar);
        return rVar;
    }
}
