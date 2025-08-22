package p6;

import H7.r;
import L8.d;
import V7.l;
import W6.a;
import android.app.Dialog;
import androidx.fragment.app.FragmentActivity;
import g6.Q;
import id.masook.masookpersonal.data.remote.responses.DataPostKuesioner;
import kotlin.jvm.internal.k;

/* renamed from: p6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1589a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22205a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1591c f22206b;

    public /* synthetic */ C1589a(C1591c cVar, int i6) {
        this.f22205a = i6;
        this.f22206b = cVar;
    }

    public final Object invoke(Object obj) {
        int i6;
        switch (this.f22205a) {
            case 0:
                String str = (String) obj;
                FragmentActivity P9 = this.f22206b.P();
                k.c(str);
                a.g(P9, str);
                return r.f2055a;
            case 1:
                Q g0 = this.f22206b.g0();
                if (((Boolean) obj).booleanValue()) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                g0.f16466w.setVisibility(i6);
                return r.f2055a;
            default:
                DataPostKuesioner dataPostKuesioner = (DataPostKuesioner) obj;
                d.b().e(new Object());
                Dialog dialog = this.f22206b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                }
                return r.f2055a;
        }
    }
}
