package O1;

import H1.g;
import L8.h;
import N1.o;
import N1.p;
import N1.q;
import N1.r;
import com.bumptech.glide.load.data.k;
import java.util.ArrayDeque;

public final class a implements r {

    /* renamed from: b  reason: collision with root package name */
    public static final g f4459b = g.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a  reason: collision with root package name */
    public final h f4460a;

    public a(h hVar) {
        this.f4460a = hVar;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        N1.h hVar = (N1.h) obj;
        return true;
    }

    public final q b(Object obj, int i6, int i9, H1.h hVar) {
        N1.h hVar2 = (N1.h) obj;
        h hVar3 = this.f4460a;
        if (hVar3 != null) {
            p a3 = p.a(hVar2);
            o oVar = (o) hVar3.f3856b;
            Object a7 = oVar.a(a3);
            ArrayDeque arrayDeque = p.f4234b;
            synchronized (arrayDeque) {
                arrayDeque.offer(a3);
            }
            N1.h hVar4 = (N1.h) a7;
            if (hVar4 == null) {
                oVar.d(p.a(hVar2), hVar2);
            } else {
                hVar2 = hVar4;
            }
        }
        return new q(hVar2, new k(hVar2, ((Integer) hVar.c(f4459b)).intValue()));
    }
}
