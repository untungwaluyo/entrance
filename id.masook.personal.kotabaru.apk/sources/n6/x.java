package n6;

import H7.r;
import I6.s;
import I6.y;
import K.e;
import L7.d;
import L7.i;
import V7.l;
import W6.a;
import android.app.Dialog;
import android.content.Context;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import g6.C0986c0;
import id.masook.masookpersonal.data.remote.responses.DataPresensiToday;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class x implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20950a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f20951b;

    public /* synthetic */ x(y yVar, int i6) {
        this.f20950a = i6;
        this.f20951b = yVar;
    }

    public final Object invoke(Object obj) {
        int i6;
        int i9;
        switch (this.f20950a) {
            case 0:
                Boolean bool = (Boolean) obj;
                y yVar = this.f20951b;
                C0986c0 c0Var = yVar.f20953C0;
                k.c(c0Var);
                if (!bool.booleanValue()) {
                    i6 = 0;
                } else {
                    i6 = 4;
                }
                c0Var.x.setVisibility(i6);
                if (!bool.booleanValue()) {
                    yVar.g0().f();
                } else {
                    C0986c0 c0Var2 = yVar.f20953C0;
                    k.c(c0Var2);
                    c0Var2.f16552u.setBackground(e.e(yVar.R(), R.drawable.bg_success_rounded_bordered));
                    C0986c0 c0Var3 = yVar.f20953C0;
                    k.c(c0Var3);
                    c0Var3.f16555y.setTextColor(e.c(yVar.R(), R.color.colorSuccess));
                    C0986c0 c0Var4 = yVar.f20953C0;
                    k.c(c0Var4);
                    c0Var4.f16555y.setText(yVar.r(R.string.info_sudah_presensi));
                }
                return r.f2055a;
            case 1:
                String str = (String) obj;
                y yVar2 = this.f20951b;
                Context R4 = yVar2.R();
                k.c(str);
                a.g(R4, str);
                Dialog dialog = yVar2.v0;
                if (dialog != null) {
                    dialog.dismiss();
                }
                return r.f2055a;
            case 2:
                C0986c0 c0Var5 = this.f20951b.f20953C0;
                k.c(c0Var5);
                if (((Boolean) obj).booleanValue()) {
                    i9 = 0;
                } else {
                    i9 = 4;
                }
                c0Var5.x.setVisibility(i9);
                return r.f2055a;
            default:
                DataPresensiToday dataPresensiToday = (DataPresensiToday) obj;
                y yVar3 = this.f20951b;
                if (dataPresensiToday == null) {
                    y g0 = yVar3.g0();
                    g0.getClass();
                    C0966w.q(Q.g(g0), (i) null, (C0965v) null, new s(g0, (d) null), 3);
                    C0986c0 c0Var6 = yVar3.f20953C0;
                    k.c(c0Var6);
                    c0Var6.f16552u.setBackground(e.e(yVar3.R(), R.drawable.bg_fail_rounded_bordered));
                    C0986c0 c0Var7 = yVar3.f20953C0;
                    k.c(c0Var7);
                    c0Var7.f16555y.setTextColor(e.c(yVar3.R(), R.color.colorError));
                    C0986c0 c0Var8 = yVar3.f20953C0;
                    k.c(c0Var8);
                    c0Var8.f16555y.setText(yVar3.r(R.string.info_belum_presensi));
                } else {
                    C0986c0 c0Var9 = yVar3.f20953C0;
                    k.c(c0Var9);
                    c0Var9.f16552u.setBackground(e.e(yVar3.R(), R.drawable.bg_success_rounded_bordered));
                    C0986c0 c0Var10 = yVar3.f20953C0;
                    k.c(c0Var10);
                    c0Var10.f16555y.setTextColor(e.c(yVar3.R(), R.color.colorSuccess));
                    C0986c0 c0Var11 = yVar3.f20953C0;
                    k.c(c0Var11);
                    c0Var11.f16555y.setText(yVar3.r(R.string.info_sudah_presensi));
                }
                return r.f2055a;
        }
    }
}
