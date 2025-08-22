package n6;

import H0.Y;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import g6.W;
import io.sentry.android.core.Z;
import java.util.TimerTask;
import kotlin.jvm.internal.k;

/* renamed from: n6.f  reason: case insensitive filesystem */
public final class C1453f extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1454g f20861b;

    public /* synthetic */ C1453f(C1454g gVar, int i6) {
        this.f20860a = i6;
        this.f20861b = gVar;
    }

    public final void run() {
        int i6;
        switch (this.f20860a) {
            case 0:
                C1454g gVar = this.f20861b;
                LinearLayoutManager e0 = gVar.e0();
                int i9 = -1;
                View O02 = e0.O0(e0.v() - 1, -1, true, false);
                if (O02 == null) {
                    i6 = -1;
                } else {
                    i6 = Y.G(O02);
                }
                u uVar = gVar.f20874p0;
                if (uVar == null) {
                    k.m("kuesionersAdapter");
                    throw null;
                } else if (i6 < uVar.a() - 1) {
                    LinearLayoutManager e02 = gVar.e0();
                    W w7 = gVar.f20873Z;
                    k.c(w7);
                    LinearLayoutManager e03 = gVar.e0();
                    View O03 = e03.O0(e03.v() - 1, -1, true, false);
                    if (O03 != null) {
                        i9 = Y.G(O03);
                    }
                    e02.y0(w7.f16490E, i9 + 1);
                    return;
                } else {
                    LinearLayoutManager e04 = gVar.e0();
                    W w9 = gVar.f20873Z;
                    k.c(w9);
                    e04.y0(w9.f16490E, 0);
                    return;
                }
            default:
                C1454g gVar2 = this.f20861b;
                gVar2.f20863B0.post(new Z(gVar2, 14));
                return;
        }
    }
}
