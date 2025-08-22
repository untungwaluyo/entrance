package u5;

import J3.e;
import U6.a;
import a1.C0254a;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import b1.C0331a;
import b3.B;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import h1.C1037l;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* renamed from: u5.d  reason: case insensitive filesystem */
public abstract class C1772d extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f23473a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f23474b = true;

    /* renamed from: c  reason: collision with root package name */
    public int f23475c = -16711681;

    /* renamed from: d  reason: collision with root package name */
    public float f23476d;

    /* renamed from: e  reason: collision with root package name */
    public float f23477e;

    /* renamed from: f  reason: collision with root package name */
    public float f23478f;

    /* renamed from: g  reason: collision with root package name */
    public C1770b f23479g;

    public C1772d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        getType().getClass();
        float f9 = getContext().getResources().getDisplayMetrics().density * 16.0f;
        this.f23476d = f9;
        this.f23477e = f9 / 2.0f;
        this.f23478f = getContext().getResources().getDisplayMetrics().density * getType().f23466a;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, getType().f23467b);
            k.e(obtainStyledAttributes, "obtainStyledAttributes(...)");
            setDotsColor(obtainStyledAttributes.getColor(getType().f23468c, -16711681));
            this.f23476d = obtainStyledAttributes.getDimension(getType().f23469d, this.f23476d);
            this.f23477e = obtainStyledAttributes.getDimension(getType().f23471f, this.f23477e);
            this.f23478f = obtainStyledAttributes.getDimension(getType().f23470e, this.f23478f);
            this.f23474b = obtainStyledAttributes.getBoolean(getType().f23472g, true);
            obtainStyledAttributes.recycle();
        }
    }

    public final void a(int i6) {
        for (int i9 = 0; i9 < i6; i9++) {
            WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) this;
            ViewGroup d9 = wormDotsIndicator.d(true);
            d9.setOnClickListener(new a(wormDotsIndicator, i9, 1));
            ArrayList arrayList = wormDotsIndicator.f23473a;
            View findViewById = d9.findViewById(R.id.worm_dot);
            k.d(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
            arrayList.add((ImageView) findViewById);
            wormDotsIndicator.f15467o.addView(d9);
        }
    }

    public final void b() {
        if (this.f23479g != null) {
            post(new C1769a(this, 1));
        }
    }

    public final void c() {
        int size = this.f23473a.size();
        for (int i6 = 0; i6 < size; i6++) {
            WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) this;
            Object obj = wormDotsIndicator.f23473a.get(i6);
            k.e(obj, "get(...)");
            wormDotsIndicator.e((View) obj, true);
        }
    }

    public final boolean getDotsClickable() {
        return this.f23474b;
    }

    public final int getDotsColor() {
        return this.f23475c;
    }

    public final float getDotsCornerRadius() {
        return this.f23477e;
    }

    public final float getDotsSize() {
        return this.f23476d;
    }

    public final float getDotsSpacing() {
        return this.f23478f;
    }

    public final C1770b getPager() {
        return this.f23479g;
    }

    public abstract C1771c getType();

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new C1769a(this, 0));
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        if (getLayoutDirection() == 1) {
            setLayoutDirection(0);
            setRotation(180.0f);
            requestLayout();
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new C1769a(this, 2));
    }

    public final void setDotsClickable(boolean z9) {
        this.f23474b = z9;
    }

    public final void setDotsColor(int i6) {
        this.f23475c = i6;
        c();
    }

    public final void setDotsCornerRadius(float f9) {
        this.f23477e = f9;
    }

    public final void setDotsSize(float f9) {
        this.f23476d = f9;
    }

    public final void setDotsSpacing(float f9) {
        this.f23478f = f9;
    }

    public final void setPager(C1770b bVar) {
        this.f23479g = bVar;
    }

    public final void setPointsColor(int i6) {
        setDotsColor(i6);
        c();
    }

    public final void setViewPager(ViewPager viewPager) {
        k.f(viewPager, "viewPager");
        new B(29);
        k.f(viewPager, "attachable");
        C0254a adapter = viewPager.getAdapter();
        if (adapter != null) {
            C1037l lVar = new C1037l(this, 3);
            k.f(viewPager, "attachable");
            adapter.f6675a.registerObserver(new e(lVar, 4));
            k.f(viewPager, "attachable");
            setPager(new C1219j1((Object) viewPager, 24));
            b();
            return;
        }
        throw new IllegalStateException("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
    }

    public final void setViewPager2(C0331a aVar) {
        k.f(aVar, "viewPager2");
        throw null;
    }
}
