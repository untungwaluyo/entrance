package I6;

import K.e;
import L8.d;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import g6.q0;
import id.masook.masookpersonal.data.remote.models.KuesionerItems;
import id.masook.masookpersonal.data.remote.models.PilihanJawaban;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import p6.C1598j;
import p6.C1599k;
import u6.C1775a;
import u6.C1776b;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2734b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2735c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2736d;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i6) {
        this.f2733a = i6;
        this.f2734b = obj;
        this.f2735c = obj2;
        this.f2736d = obj3;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [p6.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v9, types: [u6.d, java.lang.Object] */
    public final void onClick(View view) {
        int i6;
        switch (this.f2733a) {
            case 0:
                m mVar = (m) this.f2734b;
                ConstraintLayout constraintLayout = mVar.f2737u.f16700c;
                k.e(constraintLayout, "clBodyCardRiwayatCuti");
                int visibility = constraintLayout.getVisibility();
                q0 q0Var = mVar.f2737u;
                if (visibility == 0) {
                    q0Var.f16700c.setVisibility(8);
                    q0Var.f16700c.startAnimation((Animation) this.f2735c);
                    q0Var.f16710n.setVisibility(0);
                    q0Var.f16711o.setVisibility(8);
                    return;
                }
                q0Var.f16700c.setVisibility(0);
                q0Var.f16700c.startAnimation((Animation) this.f2736d);
                q0Var.f16710n.setVisibility(8);
                q0Var.f16711o.setVisibility(0);
                return;
            case 1:
                C1599k kVar = (C1599k) this.f2734b;
                TextView textView = kVar.f22238g;
                if (textView != null) {
                    Context context = kVar.f22237f;
                    if (context != null) {
                        textView.setTextColor(e.c(context, R.color.colorDarkerGrey));
                    } else {
                        k.m("context");
                        throw null;
                    }
                }
                TextView textView2 = ((C1598j) this.f2735c).f22234u.f16750v;
                kVar.f22238g = textView2;
                PilihanJawaban pilihanJawaban = (PilihanJawaban) this.f2736d;
                if (textView2 != null) {
                    String color = pilihanJawaban.getColor();
                    if (color == null || d8.l.N(color)) {
                        Context context2 = kVar.f22237f;
                        if (context2 != null) {
                            i6 = e.c(context2, R.color.colorBlack);
                        } else {
                            k.m("context");
                            throw null;
                        }
                    } else {
                        i6 = Color.parseColor(pilihanJawaban.getColor());
                    }
                    textView2.setTextColor(i6);
                }
                d b9 = d.b();
                k.c(pilihanJawaban);
                KuesionerItems kuesionerItems = kVar.f22236e;
                k.f(kuesionerItems, "pertanyaan");
                ? obj = new Object();
                obj.f22232a = kuesionerItems;
                obj.f22233b = pilihanJawaban;
                b9.e(obj);
                return;
            default:
                C1776b bVar = (C1776b) this.f2734b;
                ConstraintLayout constraintLayout2 = bVar.f23488g;
                if (constraintLayout2 != null) {
                    constraintLayout2.setSelected(false);
                }
                ConstraintLayout constraintLayout3 = ((C1775a) this.f2735c).f23484u.f16765t;
                bVar.f23488g = constraintLayout3;
                if (constraintLayout3 != null) {
                    constraintLayout3.setSelected(true);
                }
                TipePresensi tipePresensi = (TipePresensi) this.f2736d;
                tipePresensi.getKey();
                d b10 = d.b();
                ? obj2 = new Object();
                obj2.f23495a = tipePresensi;
                b10.e(obj2);
                return;
        }
    }
}
