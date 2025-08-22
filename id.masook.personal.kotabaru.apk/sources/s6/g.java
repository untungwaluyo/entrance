package S6;

import L7.d;
import L7.i;
import M5.b;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Q;
import androidx.lifecycle.X;
import b6.C0410b;
import f8.C0965v;
import f8.C0966w;
import kotlin.jvm.internal.k;

public final class g extends X {

    /* renamed from: b  reason: collision with root package name */
    public final C0410b f5369b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5370c;

    /* renamed from: d  reason: collision with root package name */
    public final E f5371d;

    /* renamed from: e  reason: collision with root package name */
    public final E f5372e;

    /* renamed from: f  reason: collision with root package name */
    public final E f5373f;

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public g(C0410b bVar, b bVar2) {
        k.f(bVar, "presensiDitolakRepository");
        k.f(bVar2, "sessionManager");
        this.f5369b = bVar;
        ? c9 = new C();
        this.f5370c = c9;
        this.f5371d = Q.h(c9, new e(0));
        this.f5372e = Q.h(c9, new e(1));
        this.f5373f = Q.h(c9, new e(2));
    }

    public final void e(String str, int i6, int i9) {
        try {
            C0966w.q(Q.g(this), (i) null, (C0965v) null, new f(this, i6, str, i9, (d) null), 3);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
