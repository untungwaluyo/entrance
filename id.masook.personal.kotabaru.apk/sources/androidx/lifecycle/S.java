package androidx.lifecycle;

import A6.f;
import H7.g;
import H7.j;
import K5.h;
import P0.d;
import android.os.Bundle;
import com.bumptech.glide.c;
import d.e;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class S implements d {

    /* renamed from: a  reason: collision with root package name */
    public final h f7594a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7595b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f7596c;

    /* renamed from: d  reason: collision with root package name */
    public final j f7597d;

    public S(h hVar, b0 b0Var) {
        k.f(hVar, "savedStateRegistry");
        this.f7594a = hVar;
        this.f7597d = new j(new f(b0Var, 16));
    }

    public final Bundle a() {
        Bundle c9 = c.c((g[]) Arrays.copyOf(new g[0], 0));
        Bundle bundle = this.f7596c;
        if (bundle != null) {
            c9.putAll(bundle);
        }
        for (Map.Entry entry : ((T) this.f7597d.getValue()).f7598b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a3 = ((e) ((N) entry.getValue()).f7574a.f670b).a();
            if (!a3.isEmpty()) {
                k.f(str, "key");
                c9.putBundle(str, a3);
            }
        }
        this.f7595b = false;
        return c9;
    }

    public final void b() {
        if (!this.f7595b) {
            Bundle p5 = this.f7594a.p("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle c9 = c.c((g[]) Arrays.copyOf(new g[0], 0));
            Bundle bundle = this.f7596c;
            if (bundle != null) {
                c9.putAll(bundle);
            }
            if (p5 != null) {
                c9.putAll(p5);
            }
            this.f7596c = c9;
            this.f7595b = true;
            T t2 = (T) this.f7597d.getValue();
        }
    }
}
