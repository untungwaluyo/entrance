package o6;

import L7.d;
import M5.c;
import android.app.Dialog;
import android.view.View;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import kotlin.jvm.internal.k;
import l6.f;
import l6.i;

/* renamed from: o6.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1507d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21316a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1508e f21317b;

    public /* synthetic */ C1507d(C1508e eVar, int i6) {
        this.f21316a = i6;
        this.f21317b = eVar;
    }

    public final void onClick(View view) {
        switch (this.f21316a) {
            case 0:
                Dialog dialog = this.f21317b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                C1508e eVar = this.f21317b;
                i iVar = (i) eVar.f21322F0.getValue();
                c cVar = eVar.f21319C0;
                if (cVar != null) {
                    String valueOf = String.valueOf(cVar.f4133a.getString("fcm_token", ""));
                    iVar.getClass();
                    C0966w.q(Q.g(iVar), (L7.i) null, (C0965v) null, new f(iVar, valueOf, (d) null), 3);
                    return;
                }
                k.m("tokenHolder");
                throw null;
        }
    }
}
