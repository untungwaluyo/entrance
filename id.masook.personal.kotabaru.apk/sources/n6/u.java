package n6;

import A6.b;
import H0.H;
import H0.o0;
import L5.g;
import W6.e;
import android.support.v4.media.session.i;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import d0.C0829c;
import g6.s0;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.format.a;

public final class u extends H {

    /* renamed from: e  reason: collision with root package name */
    public static final b f20947e = new b(11);

    public final void e(o0 o0Var, int i6) {
        String str;
        String str2;
        String str3;
        float f9;
        String str4;
        String str5;
        String str6;
        t tVar = (t) o0Var;
        g gVar = (g) j(i6);
        s0 s0Var = tVar.f20946u;
        s0Var.getClass();
        LocalDate localDate = new LocalDate(e.d((String) null, "Asia/Jakarta"));
        Integer num = null;
        if (gVar != null) {
            str = gVar.f3767b;
        } else {
            str = null;
        }
        int c9 = Days.e(localDate, a.a("yyyy-MM-dd HH:mm:ss").a(str).l()).c();
        TextView textView = s0Var.x;
        if (c9 <= 0) {
            textView.setText("Berakhir Hari ini");
        } else {
            textView.setText(c9 + " hari lagi");
        }
        if (gVar != null) {
            str2 = gVar.f3771f;
        } else {
            str2 = null;
        }
        boolean a3 = k.a(str2, "100.0");
        CircularProgressBar circularProgressBar = s0Var.f16739t;
        if (a3) {
            circularProgressBar.setProgressBarColor(K.e.c(tVar.f1737a.getContext(), R.color.colorGreen));
        }
        String str7 = "";
        if (gVar == null || (str3 = gVar.f3770e) == null) {
            str3 = str7;
        }
        s0Var.f16741v.setText(str3);
        if (!(gVar == null || (str6 = gVar.f3769d) == null)) {
            str7 = str6;
        }
        s0Var.f16743y.setText(str7);
        if (!(gVar == null || (str5 = gVar.f3771f) == null)) {
            num = Integer.valueOf(i.A(Float.parseFloat(str5)));
        }
        s0Var.f16742w.setText(num + "%");
        circularProgressBar.setProgressMax(100.0f);
        if (gVar == null || (str4 = gVar.f3771f) == null) {
            f9 = 0.0f;
        } else {
            f9 = Float.parseFloat(str4);
        }
        circularProgressBar.setProgress(f9);
        CircularProgressBar.h(circularProgressBar, circularProgressBar.getProgress(), 1000L, 12);
        circularProgressBar.setProgressBarWidth(5.0f);
        circularProgressBar.setBackgroundProgressBarWidth(5.0f);
        circularProgressBar.setBackgroundColor(circularProgressBar.getResources().getColor(R.color.colorGrey));
        s0Var.f16740u.setOnClickListener(new B6.a(gVar, 19));
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [H0.o0, n6.t] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        k.f(viewGroup.getContext(), "<set-?>");
        d0.g b9 = C0829c.b(LayoutInflater.from(viewGroup.getContext()), R.layout.item_list_kuesioners, viewGroup, false);
        k.e(b9, "inflate(...)");
        s0 s0Var = (s0) b9;
        ? o0Var = new o0(s0Var.f15545i);
        o0Var.f20946u = s0Var;
        return o0Var;
    }
}
