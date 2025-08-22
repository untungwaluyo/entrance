package p;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import n.C1425b;
import o.C;
import o.k;
import o.m;
import o.w;

public final class Y0 implements w {

    /* renamed from: a  reason: collision with root package name */
    public k f21751a;

    /* renamed from: b  reason: collision with root package name */
    public m f21752b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Toolbar f21753c;

    public Y0(Toolbar toolbar) {
        this.f21753c = toolbar;
    }

    public final void e(boolean z9) {
        if (this.f21752b != null) {
            k kVar = this.f21751a;
            if (kVar != null) {
                int size = kVar.f21063f.size();
                int i6 = 0;
                while (i6 < size) {
                    if (this.f21751a.getItem(i6) != this.f21752b) {
                        i6++;
                    } else {
                        return;
                    }
                }
            }
            m(this.f21752b);
        }
    }

    public final boolean g(m mVar) {
        Toolbar toolbar = this.f21753c;
        toolbar.c();
        ViewParent parent = toolbar.f7131h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f7131h);
            }
            toolbar.addView(toolbar.f7131h);
        }
        View actionView = mVar.getActionView();
        toolbar.f7132i = actionView;
        this.f21752b = mVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f7132i);
            }
            Z0 h5 = Toolbar.h();
            h5.f21754a = (toolbar.f7136n & 112) | 8388611;
            h5.f21755b = 2;
            toolbar.f7132i.setLayoutParams(h5);
            toolbar.addView(toolbar.f7132i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (!(((Z0) childAt.getLayoutParams()).f21755b == 2 || childAt == toolbar.f7124a)) {
                toolbar.removeViewAt(childCount);
                toolbar.f7109E.add(childAt);
            }
        }
        toolbar.requestLayout();
        mVar.f21085C = true;
        mVar.f21098n.p(false);
        View view = toolbar.f7132i;
        if (view instanceof C1425b) {
            ((C1425b) view).b();
        }
        toolbar.w();
        return true;
    }

    public final int getId() {
        return 0;
    }

    public final void i(Context context, k kVar) {
        m mVar;
        k kVar2 = this.f21751a;
        if (!(kVar2 == null || (mVar = this.f21752b) == null)) {
            kVar2.d(mVar);
        }
        this.f21751a = kVar;
    }

    public final boolean j() {
        return false;
    }

    public final Parcelable k() {
        return null;
    }

    public final boolean l(C c9) {
        return false;
    }

    public final boolean m(m mVar) {
        Toolbar toolbar = this.f21753c;
        View view = toolbar.f7132i;
        if (view instanceof C1425b) {
            ((C1425b) view).e();
        }
        toolbar.removeView(toolbar.f7132i);
        toolbar.removeView(toolbar.f7131h);
        toolbar.f7132i = null;
        ArrayList arrayList = toolbar.f7109E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f21752b = null;
        toolbar.requestLayout();
        mVar.f21085C = false;
        mVar.f21098n.p(false);
        toolbar.w();
        return true;
    }

    public final void d(Parcelable parcelable) {
    }

    public final void b(k kVar, boolean z9) {
    }
}
