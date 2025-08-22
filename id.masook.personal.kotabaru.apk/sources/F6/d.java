package F6;

import H7.r;
import V7.l;
import W6.e;
import android.text.SpannableStringBuilder;
import g6.O;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.format.a;

public final /* synthetic */ class d implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f1340b;

    public /* synthetic */ d(e eVar, int i6) {
        this.f1339a = i6;
        this.f1340b = eVar;
    }

    public final Object invoke(Object obj) {
        String str;
        String str2;
        switch (this.f1339a) {
            case 0:
                Integer num = (Integer) obj;
                e eVar = this.f1340b;
                if (num != null && num.intValue() == 1) {
                    O o5 = eVar.f1342C0;
                    k.c(o5);
                    o5.f16458y.setChecked(true);
                } else if (num != null && num.intValue() == 2) {
                    O o9 = eVar.f1342C0;
                    k.c(o9);
                    o9.f16459z.setChecked(true);
                } else {
                    O o10 = eVar.f1342C0;
                    k.c(o10);
                    o10.f16451A.setChecked(true);
                }
                eVar.f1346G0 = num.intValue();
                return r.f2055a;
            case 1:
                String str3 = (String) obj;
                e eVar2 = this.f1340b;
                O o11 = eVar2.f1342C0;
                k.c(o11);
                if (str3 == null || d8.l.N(str3)) {
                    str = "";
                } else {
                    str = e.r(DateTime.m(str3, a.a("yyyy-MM-dd")));
                }
                o11.f16456v.setText(new SpannableStringBuilder(str));
                eVar2.f1347H0 = str3;
                return r.f2055a;
            default:
                String str4 = (String) obj;
                e eVar3 = this.f1340b;
                O o12 = eVar3.f1342C0;
                k.c(o12);
                if (str4 == null || d8.l.N(str4)) {
                    str2 = "";
                } else {
                    str2 = e.r(DateTime.m(str4, a.a("yyyy-MM-dd")));
                }
                o12.f16455u.setText(new SpannableStringBuilder(str2));
                eVar3.f1348I0 = str4;
                return r.f2055a;
        }
    }
}
