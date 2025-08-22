package o1;

import I4.w;
import I7.n;
import O3.b;
import android.os.Build;
import android.support.v4.media.session.h;
import c1.G;
import g6.V;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import l1.C1394g;
import l1.C1395h;
import l1.q;
import l1.v;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f21167a = 0;

    static {
        k.e(G.c("DiagnosticsWrkr"), "tagWithPrefix(\"DiagnosticsWrkr\")");
    }

    public static final void a(l1.l lVar, v vVar, C1395h hVar, ArrayList arrayList) {
        String str;
        Integer num;
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 23) {
            str = "Job Id";
        } else {
            str = "Alarm Id";
        }
        sb.append("\n Id \t Class Name\t " + str + "\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            C1394g l5 = ((w) hVar).l(b.l(qVar));
            if (l5 != null) {
                num = Integer.valueOf(l5.f20359c);
            } else {
                num = null;
            }
            String str2 = qVar.f20384a;
            String b02 = n.b0(((C1219j1) lVar).getNamesForWorkSpecId(str2), ",", (String) null, (String) null, (V7.l) null, 62);
            String b03 = n.b0(((V) vVar).getTagsForWorkSpecId(str2), ",", (String) null, (String) null, (V7.l) null, 62);
            StringBuilder s3 = h.s("\n", str2, "\t ");
            s3.append(qVar.f20386c);
            s3.append("\t ");
            s3.append(num);
            s3.append("\t ");
            s3.append(qVar.f20385b.name());
            s3.append("\t ");
            s3.append(b02);
            s3.append("\t ");
            s3.append(b03);
            s3.append(9);
            sb.append(s3.toString());
        }
        k.e(sb.toString(), "StringBuilder().apply(builderAction).toString()");
    }
}
