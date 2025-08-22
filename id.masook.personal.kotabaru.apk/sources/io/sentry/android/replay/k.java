package io.sentry.android.replay;

import d8.l;
import io.sentry.C1237p1;
import io.sentry.V;
import java.util.ArrayList;
import kotlin.jvm.internal.t;

public final /* synthetic */ class k implements C1237p1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f18757b;

    public /* synthetic */ k(t tVar, int i6) {
        this.f18756a = i6;
        this.f18757b = tVar;
    }

    public final void c(V v9) {
        String str;
        t tVar = this.f18757b;
        switch (this.f18756a) {
            case 0:
                int i6 = ReplayIntegration.f18638q;
                kotlin.jvm.internal.k.f(v9, "it");
                String n5 = v9.n();
                if (n5 != null) {
                    str = l.b0('.', n5, n5);
                } else {
                    str = null;
                }
                tVar.f20330a = str;
                return;
            default:
                kotlin.jvm.internal.k.f(v9, "scope");
                tVar.f20330a = new ArrayList(v9.v());
                return;
        }
    }
}
