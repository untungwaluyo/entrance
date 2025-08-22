package U6;

import H7.r;
import L7.d;
import L7.i;
import U8.a;
import V7.l;
import android.content.Context;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import g6.C0981a;
import id.masook.personal.kotabaru.R;
import java.util.List;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final /* synthetic */ class f implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5731a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f5732b;

    public /* synthetic */ f(g gVar, int i6) {
        this.f5731a = i6;
        this.f5732b = gVar;
    }

    public final Object invoke(Object obj) {
        switch (this.f5731a) {
            case 0:
                this.f5732b.f5746t0 = (List) obj;
                return r.f2055a;
            case 1:
                List list = (List) obj;
                int size = list.size();
                g gVar = this.f5732b;
                gVar.getClass();
                if (size == 0) {
                    gVar.f5734B0 = true;
                }
                gVar.f5747u0 = list;
                return r.f2055a;
            case 2:
                List list2 = (List) obj;
                int size2 = list2.size();
                g gVar2 = this.f5732b;
                gVar2.getClass();
                if (size2 == 0) {
                    gVar2.f5735C0 = true;
                }
                gVar2.v0 = list2;
                if (gVar2.f5734B0 && gVar2.f5735C0) {
                    gVar2.f0();
                }
                c cVar = gVar2.f5745s0;
                if (cVar != null) {
                    cVar.k(gVar2.v0);
                    return r.f2055a;
                }
                k.m("uploadAdapter");
                throw null;
            case 3:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                g gVar3 = this.f5732b;
                if (booleanValue) {
                    C0981a aVar = gVar3.f5739X;
                    k.c(aVar);
                    ((ProgressBar) aVar.f16521i).setVisibility(4);
                    C0981a aVar2 = gVar3.f5739X;
                    k.c(aVar2);
                    ((ImageView) aVar2.f16517e).setVisibility(0);
                    C0981a aVar3 = gVar3.f5739X;
                    k.c(aVar3);
                    ((TextView) aVar3.f16513a).setText(gVar3.r(R.string.upload));
                    a.f5785a.getClass();
                    C1868e.g(new Object[0]);
                    gVar3.a0().e();
                    gVar3.b0().e();
                    o a02 = gVar3.a0();
                    a02.getClass();
                    C0966w.q(Q.g(a02), (i) null, (C0965v) null, new l(a02, (d) null), 3);
                } else {
                    C0981a aVar4 = gVar3.f5739X;
                    k.c(aVar4);
                    ((ProgressBar) aVar4.f16521i).setVisibility(4);
                    C0981a aVar5 = gVar3.f5739X;
                    k.c(aVar5);
                    ((ImageView) aVar5.f16517e).setVisibility(0);
                    C0981a aVar6 = gVar3.f5739X;
                    k.c(aVar6);
                    ((TextView) aVar6.f16513a).setText(gVar3.r(R.string.upload));
                }
                return r.f2055a;
            case 4:
                int intValue = ((Integer) obj).intValue();
                g gVar4 = this.f5732b;
                gVar4.f5736D0 = intValue;
                Context R4 = gVar4.R();
                int i6 = gVar4.f5736D0;
                W6.a.i(R4, "Berhasil mengupload data presensi sebanyak " + i6);
                a.f5785a.getClass();
                C1868e.g(new Object[0]);
                return r.f2055a;
            case 5:
                String str = (String) obj;
                g gVar5 = this.f5732b;
                C0981a aVar7 = gVar5.f5739X;
                k.c(aVar7);
                ((ProgressBar) aVar7.f16521i).setVisibility(4);
                C0981a aVar8 = gVar5.f5739X;
                k.c(aVar8);
                ((ImageView) aVar8.f16517e).setVisibility(0);
                C0981a aVar9 = gVar5.f5739X;
                k.c(aVar9);
                ((TextView) aVar9.f16513a).setText(gVar5.r(R.string.upload));
                gVar5.a0().e();
                gVar5.b0().e();
                k.c(str);
                if (str.length() > 0) {
                    W6.a.g(gVar5.R(), str);
                }
                return r.f2055a;
            default:
                List list3 = (List) obj;
                g gVar6 = this.f5732b;
                gVar6.f5749x0 = list3;
                if (list3.size() == 0) {
                    gVar6.f0();
                }
                c cVar2 = gVar6.f5748w0;
                if (cVar2 != null) {
                    cVar2.k(gVar6.f5749x0);
                    return r.f2055a;
                }
                k.m("uploadPresensiNonBiometrikAdapter");
                throw null;
        }
    }
}
