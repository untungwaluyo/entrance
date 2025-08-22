package id.masook.masookpersonal.ui.onboarding;

import I4.w;
import I6.B;
import J3.e;
import J6.a;
import J6.d;
import M5.b;
import a1.C0254a;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import dagger.android.support.DaggerAppCompatActivity;
import h1.C1037l;
import io.sentry.C1219j1;
import kotlin.jvm.internal.k;
import l1.C1393f;
import s0.C1690F;

public final class OnBoardingActivity extends DaggerAppCompatActivity {

    /* renamed from: F  reason: collision with root package name */
    public static final /* synthetic */ int f17817F = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17818B;

    /* renamed from: C  reason: collision with root package name */
    public w f17819C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f17820D;

    /* renamed from: E  reason: collision with root package name */
    public B f17821E;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17818B;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    w o5 = w.o(getLayoutInflater());
                    this.f17819C = o5;
                    setContentView((View) (ConstraintLayout) o5.f2683b);
                    C1690F n5 = n();
                    k.e(n5, "getSupportFragmentManager(...)");
                    B b9 = new B(n5);
                    this.f17821E = b9;
                    b9.e(new a(), "");
                    B b10 = this.f17821E;
                    if (b10 != null) {
                        b10.e(new J6.b(), "");
                        B b11 = this.f17821E;
                        if (b11 != null) {
                            b11.e(new d(), "");
                            w wVar = this.f17819C;
                            if (wVar != null) {
                                ViewPager viewPager = (ViewPager) wVar.f2684c;
                                B b12 = this.f17821E;
                                if (b12 != null) {
                                    viewPager.setAdapter(b12);
                                    w wVar2 = this.f17819C;
                                    if (wVar2 != null) {
                                        WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) wVar2.f2686e;
                                        ViewPager viewPager2 = (ViewPager) wVar2.f2684c;
                                        C0254a adapter = viewPager2.getAdapter();
                                        if (adapter != null) {
                                            adapter.f6675a.registerObserver(new e(new C1037l(wormDotsIndicator, 3), 4));
                                            wormDotsIndicator.setPager(new C1219j1((Object) viewPager2, 24));
                                            wormDotsIndicator.b();
                                            w wVar3 = this.f17819C;
                                            if (wVar3 != null) {
                                                ((TextView) wVar3.f2685d).setOnClickListener(new B6.a(this, 7));
                                            } else {
                                                k.m("binding");
                                                throw null;
                                            }
                                        } else {
                                            throw new IllegalStateException("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("viewPagerAdapter");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("viewPagerAdapter");
                            throw null;
                        }
                    } else {
                        k.m("viewPagerAdapter");
                        throw null;
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
