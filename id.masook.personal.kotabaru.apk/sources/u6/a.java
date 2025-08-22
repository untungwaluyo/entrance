package U6;

import N6.s;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.internal.measurement.A1;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import io.sentry.C1219j1;
import kotlin.jvm.internal.k;
import s0.C1690F;
import s0.C1693a;
import u5.C1770b;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5717a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5718b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5719c;

    public /* synthetic */ a(Object obj, int i6, int i9) {
        this.f5717a = i9;
        this.f5719c = obj;
        this.f5718b = i6;
    }

    public final void onClick(View view) {
        int i6;
        int i9 = this.f5718b;
        Object obj = this.f5719c;
        switch (this.f5717a) {
            case 0:
                c cVar = (c) obj;
                Context context = cVar.f5726g;
                if (context != null) {
                    ((AppCompatActivity) context).getWindow().clearFlags(16);
                    Context context2 = cVar.f5726g;
                    if (context2 != null) {
                        C1690F n5 = ((AppCompatActivity) context2).n();
                        n5.getClass();
                        C1693a aVar = new C1693a(n5);
                        Long l5 = ((AktivitasPresensiManual) cVar.j(i9)).getPresensiManual().f3784a;
                        if (l5 != null) {
                            A1.s(((AktivitasPresensiManual) cVar.j(i9)).getPresensiManual().f3786c, "0", String.valueOf(l5.longValue()), "1", (String) null).e0(aVar, s.class.getSimpleName());
                            return;
                        }
                        return;
                    }
                    k.m("context");
                    throw null;
                }
                k.m("context");
                throw null;
            default:
                int i10 = WormDotsIndicator.f15460p;
                WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) obj;
                if (wormDotsIndicator.getDotsClickable()) {
                    C1770b pager = wormDotsIndicator.getPager();
                    if (pager != null) {
                        i6 = ((C1219j1) pager).F();
                    } else {
                        i6 = 0;
                    }
                    if (i9 < i6) {
                        C1770b pager2 = wormDotsIndicator.getPager();
                        k.c(pager2);
                        ViewPager viewPager = (ViewPager) ((C1219j1) pager2).f19016c;
                        viewPager.f7943u = false;
                        viewPager.y(i9, 0, true, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
