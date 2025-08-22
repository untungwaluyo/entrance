package z4;

import B4.b;
import a.C0252a;
import android.content.Context;
import com.bumptech.glide.d;
import f3.C0939p;
import java.util.Set;
import java.util.concurrent.Executor;

public final class c implements e, f {

    /* renamed from: a  reason: collision with root package name */
    public final V3.c f24676a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f24677b;

    /* renamed from: c  reason: collision with root package name */
    public final b f24678c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f24679d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f24680e;

    public c(Context context, String str, Set set, b bVar, Executor executor) {
        this.f24676a = new V3.c(context, str);
        this.f24679d = set;
        this.f24680e = executor;
        this.f24678c = bVar;
        this.f24677b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        h hVar = (h) this.f24676a.get();
        if (!hVar.i(currentTimeMillis)) {
            return 1;
        }
        hVar.g();
        return 3;
    }

    public final C0939p b() {
        if (!d.t(this.f24677b)) {
            return C0252a.q("");
        }
        return C0252a.g(this.f24680e, new b(this, 0));
    }

    public final void c() {
        if (this.f24679d.size() <= 0) {
            C0252a.q((Object) null);
        } else if (!d.t(this.f24677b)) {
            C0252a.q((Object) null);
        } else {
            C0252a.g(this.f24680e, new b(this, 1));
        }
    }
}
