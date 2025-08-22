package com.google.android.material.datepicker;

import G6.c;
import I6.e;
import U.b;
import android.view.View;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import java.util.Iterator;
import z6.C1911a;

public final class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f13982b;

    public /* synthetic */ m(q qVar, int i6) {
        this.f13981a = i6;
        this.f13982b = qVar;
    }

    public final void onClick(View view) {
        q qVar = this.f13982b;
        switch (this.f13981a) {
            case 0:
                Iterator it = qVar.f13993A0.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    z g0 = qVar.g0();
                    b bVar = new b(g0.f14060b, g0.f14061c);
                    switch (eVar.f2712a) {
                        case 0:
                            ((c) eVar.f2713b).invoke(bVar);
                            break;
                        default:
                            int i6 = FormPengajuanCutiActivity.f17727T;
                            ((C1911a) eVar.f2713b).invoke(bVar);
                            break;
                    }
                }
                qVar.a0(false, false);
                return;
            default:
                Iterator it2 = qVar.f13994B0.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                qVar.a0(false, false);
                return;
        }
    }
}
