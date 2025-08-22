package N0;

import H7.r;
import I0.C0055l;
import L7.d;
import N7.j;
import V7.p;
import android.os.SystemClock;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4163e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b f4164f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(b bVar, d dVar) {
        super(2, dVar);
        this.f4164f = bVar;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f4164f, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f4163e;
        if (i6 == 0) {
            c.p(obj);
            long j = this.f4164f.f4169e;
            this.f4163e = 1;
            if (C0966w.g(j, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b bVar = this.f4164f;
        synchronized (bVar.f4168d) {
            try {
                if (SystemClock.uptimeMillis() - bVar.f4171g.get() >= bVar.f4169e) {
                    if (bVar.f4170f.get() == 0) {
                        C0055l lVar = bVar.f4167c;
                        if (lVar != null) {
                            lVar.invoke();
                            S0.a aVar2 = bVar.f4172h;
                            if (aVar2 != null && aVar2.isOpen()) {
                                aVar2.close();
                            }
                            bVar.f4172h = null;
                        } else {
                            throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
