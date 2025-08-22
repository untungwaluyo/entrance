package N6;

import C.c;
import M6.d;
import android.app.Dialog;
import android.view.View;
import c5.C0459a;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4336a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4337b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4338c;

    public /* synthetic */ l(Object obj, Object obj2, int i6) {
        this.f4336a = i6;
        this.f4337b = obj;
        this.f4338c = obj2;
    }

    public final void onClick(View view) {
        Object obj = this.f4338c;
        Object obj2 = this.f4337b;
        switch (this.f4336a) {
            case 0:
                C0459a aVar = (C0459a) ((c) obj2).f464c;
                if (aVar == null) {
                    k.m("day");
                    throw null;
                } else if (aVar.f9109b != 2) {
                    return;
                } else {
                    if (aVar != null) {
                        ((m) obj).b0(aVar.f9108a);
                        return;
                    }
                    k.m("day");
                    throw null;
                }
            case 1:
                int i6 = WebviewActivity.f17939J;
                ((Dialog) obj2).dismiss();
                ((WebviewActivity) obj).u();
                return;
            default:
                long currentTimeMillis = System.currentTimeMillis();
                s sVar = (s) obj2;
                if (currentTimeMillis - sVar.f20329a >= 2000) {
                    sVar.f20329a = currentTimeMillis;
                    k.c(view);
                    ((d) obj).invoke(view);
                    return;
                }
                return;
        }
    }
}
