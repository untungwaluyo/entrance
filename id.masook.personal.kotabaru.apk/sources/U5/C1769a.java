package u5;

import E2.r;
import I6.B;
import a1.C0254a;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import v5.C1799a;

/* renamed from: u5.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1769a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23462a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1772d f23463b;

    public /* synthetic */ C1769a(C1772d dVar, int i6) {
        this.f23462a = i6;
        this.f23463b = dVar;
    }

    public final void run() {
        int i6;
        ArrayList arrayList;
        switch (this.f23462a) {
            case 0:
                C1772d dVar = this.f23463b;
                k.f(dVar, "this$0");
                dVar.b();
                return;
            case 1:
                C1772d dVar2 = this.f23463b;
                k.f(dVar2, "this$0");
                ArrayList arrayList2 = dVar2.f23473a;
                int size = arrayList2.size();
                C1770b bVar = dVar2.f23479g;
                k.c(bVar);
                boolean z9 = true;
                if (size < ((C1219j1) bVar).F()) {
                    C1770b bVar2 = dVar2.f23479g;
                    k.c(bVar2);
                    dVar2.a(((C1219j1) bVar2).F() - arrayList2.size());
                } else {
                    int size2 = arrayList2.size();
                    C1770b bVar3 = dVar2.f23479g;
                    k.c(bVar3);
                    if (size2 > ((C1219j1) bVar3).F()) {
                        int size3 = arrayList2.size();
                        C1770b bVar4 = dVar2.f23479g;
                        k.c(bVar4);
                        int F4 = size3 - ((C1219j1) bVar4).F();
                        for (int i9 = 0; i9 < F4; i9++) {
                            WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) dVar2;
                            LinearLayout linearLayout = wormDotsIndicator.f15467o;
                            linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
                            ArrayList arrayList3 = wormDotsIndicator.f23473a;
                            arrayList3.remove(arrayList3.size() - 1);
                        }
                    }
                }
                dVar2.c();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ImageView imageView = (ImageView) it.next();
                    k.f(imageView, "<this>");
                    imageView.getLayoutParams().width = (int) dVar2.f23476d;
                    imageView.requestLayout();
                }
                C1770b bVar5 = dVar2.f23479g;
                k.c(bVar5);
                ViewPager viewPager = (ViewPager) ((C1219j1) bVar5).f19016c;
                k.f(viewPager, "<this>");
                C0254a adapter = viewPager.getAdapter();
                if (adapter != null) {
                    i6 = ((B) adapter).f2703g.size();
                } else {
                    i6 = 0;
                }
                if (i6 <= 0) {
                    z9 = false;
                }
                if (z9) {
                    C1770b bVar6 = dVar2.f23479g;
                    k.c(bVar6);
                    C1219j1 j1Var = (C1219j1) bVar6;
                    C1799a aVar = (C1799a) j1Var.f19015b;
                    if (!(aVar == null || (arrayList = ((ViewPager) j1Var.f19016c).f7919S) == null)) {
                        arrayList.remove(aVar);
                    }
                    r rVar = new r((WormDotsIndicator) dVar2);
                    C1770b bVar7 = dVar2.f23479g;
                    k.c(bVar7);
                    C1219j1 j1Var2 = (C1219j1) bVar7;
                    C1799a aVar2 = new C1799a(rVar);
                    j1Var2.f19015b = aVar2;
                    ((ViewPager) j1Var2.f19016c).b(aVar2);
                    C1770b bVar8 = dVar2.f23479g;
                    k.c(bVar8);
                    rVar.a(((ViewPager) ((C1219j1) bVar8).f19016c).getCurrentItem(), 0.0f);
                    return;
                }
                return;
            case 2:
                C1772d dVar3 = this.f23463b;
                k.f(dVar3, "this$0");
                dVar3.b();
                return;
            default:
                C1772d dVar4 = this.f23463b;
                k.f(dVar4, "$baseDotsIndicator");
                dVar4.b();
                return;
        }
    }
}
