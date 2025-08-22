package androidx.work;

import L7.g;
import Q2.e;
import android.content.Context;
import c1.C0437f;
import c1.C0438g;
import c1.C0439h;
import c1.w;
import com.bumptech.glide.d;
import f8.C0966w;
import f8.Z;
import kotlin.jvm.internal.k;
import y.C1860l;

public abstract class CoroutineWorker extends w {

    /* renamed from: e  reason: collision with root package name */
    public final WorkerParameters f7948e;

    /* renamed from: f  reason: collision with root package name */
    public final C0437f f7949f = C0437f.f9027c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "appContext");
        k.f(workerParameters, "params");
        this.f7948e = workerParameters;
    }

    public final C1860l a() {
        Z c9 = C0966w.c();
        C0437f fVar = this.f7949f;
        fVar.getClass();
        return d.u(e.w(fVar, c9), new C0438g(this, (L7.d) null));
    }

    public final C1860l b() {
        C0437f fVar = C0437f.f9027c;
        g gVar = this.f7949f;
        if (k.a(gVar, fVar)) {
            gVar = this.f7948e.f7953d;
        }
        k.e(gVar, "if (coroutineContext != …rkerContext\n            }");
        return d.u(e.w(gVar, C0966w.c()), new C0439h(this, (L7.d) null));
    }

    public abstract Object c(C0439h hVar);
}
