package R6;

import H0.O;
import H0.o0;
import K.e;
import L5.h;
import L8.d;
import M5.b;
import android.content.Context;
import android.support.v4.media.session.i;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class f extends O {

    /* renamed from: d  reason: collision with root package name */
    public final List f5070d;

    /* renamed from: e  reason: collision with root package name */
    public final d f5071e;

    /* renamed from: f  reason: collision with root package name */
    public final long f5072f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f5073g;

    /* renamed from: h  reason: collision with root package name */
    public Context f5074h;

    public f(List list, d dVar, b bVar, long j, ArrayList arrayList) {
        k.f(list, "listLokasi");
        k.f(dVar, "listener");
        this.f5070d = list;
        this.f5071e = dVar;
        this.f5072f = j;
        this.f5073g = arrayList;
    }

    public final int a() {
        return this.f5070d.size();
    }

    public final void e(o0 o0Var, int i6) {
        e eVar = (e) o0Var;
        List list = this.f5070d;
        try {
            Long l5 = ((h) list.get(i6)).f3776b;
            long j = this.f5072f;
            LinearLayout linearLayout = eVar.f5067w;
            TextView textView = eVar.f5066v;
            TextView textView2 = eVar.f5065u;
            if (l5 != null) {
                if (l5.longValue() == j) {
                    l(eVar, i6);
                    textView2.setText(((h) list.get(i6)).f3777c);
                    textView.setText(((h) list.get(i6)).f3778d);
                    linearLayout.setOnClickListener(new c(this, i6, 0));
                    eVar.x.setVisibility(0);
                }
            }
            k(eVar, i6);
            textView2.setText(((h) list.get(i6)).f3777c);
            textView.setText(((h) list.get(i6)).f3778d);
            linearLayout.setOnClickListener(new c(this, i6, 1));
            eVar.x.setVisibility(0);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final o0 g(ViewGroup viewGroup, int i6) {
        k.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        k.f(context, "<set-?>");
        this.f5074h = context;
        View inflate = LayoutInflater.from(j()).inflate(R.layout.item_select_location, viewGroup, false);
        k.c(inflate);
        return new e(inflate);
    }

    public final Context j() {
        Context context = this.f5074h;
        if (context != null) {
            return context;
        }
        k.m("context");
        throw null;
    }

    public final void k(e eVar, int i6) {
        eVar.f5068y.setBackgroundResource(R.drawable.ic_diluar_jangkauan);
        String string = j().getResources().getString(R.string.diluar_jangkuan);
        TextView textView = eVar.f5069z;
        textView.setText(string);
        textView.setTextColor(e.c(j(), R.color.colorRedWarning));
        eVar.f5064C.setBackgroundResource(R.drawable.bg_circle_rb);
        eVar.f5062A.setBackgroundResource(R.drawable.ic_diluar_jangkauan);
        int c9 = e.c(j(), R.color.colorRedWarning);
        TextView textView2 = eVar.f5063B;
        textView2.setTextColor(c9);
        ArrayList arrayList = this.f5073g;
        if (((Number) arrayList.get(i6)).intValue() > 1000) {
            String string2 = j().getResources().getString(R.string.jarak);
            int z9 = i.z(((double) ((float) ((Number) arrayList.get(i6)).intValue())) * 0.001d);
            textView2.setText(string2 + " " + z9 + " KM");
            return;
        }
        String string3 = j().getResources().getString(R.string.jarak);
        Object obj = arrayList.get(i6);
        textView2.setText(string3 + " " + obj + " M");
    }

    /* JADX WARNING: type inference failed for: r0v11, types: [java.lang.Object, M6.a] */
    public final void l(e eVar, int i6) {
        eVar.f5068y.setBackgroundResource(R.drawable.ic_jangkauan);
        String string = j().getResources().getString(R.string.lokasi_saat_ini);
        TextView textView = eVar.f5069z;
        textView.setText(string);
        textView.setTextColor(e.c(j(), R.color.colorGreen));
        eVar.f5064C.setBackgroundResource(R.drawable.bg_circle_rb_option);
        eVar.f5062A.setBackgroundResource(R.drawable.ic_jangkauan);
        int c9 = e.c(j(), R.color.colorGreen);
        TextView textView2 = eVar.f5063B;
        textView2.setTextColor(c9);
        ArrayList arrayList = this.f5073g;
        if (((Number) arrayList.get(i6)).intValue() > 1000) {
            String string2 = j().getResources().getString(R.string.jarak);
            int z9 = i.z(((double) ((float) ((Number) arrayList.get(i6)).intValue())) * 0.001d);
            textView2.setText(string2 + " " + z9 + " KM");
        } else {
            String string3 = j().getResources().getString(R.string.jarak);
            Object obj = arrayList.get(i6);
            textView2.setText(string3 + " " + obj + " M");
        }
        d b9 = d.b();
        h hVar = (h) this.f5070d.get(i6);
        k.f(hVar, "lokasi");
        ? obj2 = new Object();
        obj2.f4135a = hVar;
        b9.e(obj2);
    }
}
