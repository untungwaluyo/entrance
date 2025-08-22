package y3;

import H0.O;
import H0.o0;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.NavigationMenuItemView;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import o.C;
import o.m;

public final class k extends O {

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f24470d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public m f24471e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f24472f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ s f24473g;

    public k(s sVar) {
        this.f24473g = sVar;
        j();
    }

    public final int a() {
        return this.f24470d.size();
    }

    public final long b(int i6) {
        return (long) i6;
    }

    public final int c(int i6) {
        m mVar = (m) this.f24470d.get(i6);
        if (mVar instanceof n) {
            return 2;
        }
        if (mVar instanceof l) {
            return 3;
        }
        if (!(mVar instanceof o)) {
            throw new RuntimeException("Unknown item type.");
        } else if (((o) mVar).f24476a.hasSubMenu()) {
            return 1;
        } else {
            return 0;
        }
    }

    public final void e(o0 o0Var, int i6) {
        Drawable drawable;
        int c9 = c(i6);
        ArrayList arrayList = this.f24470d;
        s sVar = this.f24473g;
        View view = ((r) o0Var).f1737a;
        if (c9 == 0) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            navigationMenuItemView.setIconTintList(sVar.f24492l);
            navigationMenuItemView.setTextAppearance(sVar.f24490i);
            ColorStateList colorStateList = sVar.f24491k;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable2 = sVar.f24493m;
            if (drawable2 != null) {
                drawable = drawable2.getConstantState().newDrawable();
            } else {
                drawable = null;
            }
            ViewCompat.f0(navigationMenuItemView, drawable);
            RippleDrawable rippleDrawable = sVar.f24494n;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            o oVar = (o) arrayList.get(i6);
            navigationMenuItemView.setNeedsEmptyIcon(oVar.f24477b);
            int i9 = sVar.f24495o;
            int i10 = sVar.f24496p;
            navigationMenuItemView.setPadding(i9, i10, i9, i10);
            navigationMenuItemView.setIconPadding(sVar.f24497q);
            if (sVar.f24503w) {
                navigationMenuItemView.setIconSize(sVar.f24498r);
            }
            navigationMenuItemView.setMaxLines(sVar.f24504y);
            navigationMenuItemView.f14093y = sVar.j;
            navigationMenuItemView.a(oVar.f24476a);
            ViewCompat.b0(navigationMenuItemView, new j(this, i6, false));
        } else if (c9 == 1) {
            TextView textView = (TextView) view;
            textView.setText(((o) arrayList.get(i6)).f24476a.f21090e);
            Y.k.o(textView, sVar.f24488g);
            textView.setPadding(sVar.f24501u, textView.getPaddingTop(), sVar.f24502v, textView.getPaddingBottom());
            ColorStateList colorStateList2 = sVar.f24489h;
            if (colorStateList2 != null) {
                textView.setTextColor(colorStateList2);
            }
            ViewCompat.b0(textView, new j(this, i6, true));
        } else if (c9 == 2) {
            n nVar = (n) arrayList.get(i6);
            view.setPadding(sVar.f24499s, nVar.f24474a, sVar.f24500t, nVar.f24475b);
        }
    }

    public final o0 g(ViewGroup viewGroup, int i6) {
        o0 o0Var;
        s sVar = this.f24473g;
        if (i6 == 0) {
            LayoutInflater layoutInflater = sVar.f24487f;
            A3.k kVar = sVar.f24481C;
            View inflate = layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false);
            o0Var = new o0(inflate);
            inflate.setOnClickListener(kVar);
        } else if (i6 == 1) {
            o0Var = new o0(sVar.f24487f.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        } else if (i6 == 2) {
            o0Var = new o0(sVar.f24487f.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        } else if (i6 != 3) {
            return null;
        } else {
            return new o0(sVar.f24483b);
        }
        return o0Var;
    }

    public final void h(o0 o0Var) {
        r rVar = (r) o0Var;
        if (rVar instanceof q) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) rVar.f1737a;
            FrameLayout frameLayout = navigationMenuItemView.f14085A;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.f14094z.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void j() {
        if (!this.f24472f) {
            this.f24472f = true;
            ArrayList arrayList = this.f24470d;
            arrayList.clear();
            arrayList.add(new Object());
            s sVar = this.f24473g;
            int size = sVar.f24484c.l().size();
            boolean z9 = false;
            int i6 = -1;
            int i9 = 0;
            boolean z10 = false;
            int i10 = 0;
            while (i9 < size) {
                m mVar = (m) sVar.f24484c.l().get(i9);
                if (mVar.isChecked()) {
                    k(mVar);
                }
                if (mVar.isCheckable()) {
                    mVar.g(z9);
                }
                if (mVar.hasSubMenu()) {
                    C c9 = mVar.f21099o;
                    if (c9.hasVisibleItems()) {
                        if (i9 != 0) {
                            arrayList.add(new n(sVar.f24479A, z9 ? 1 : 0));
                        }
                        arrayList.add(new o(mVar));
                        int size2 = c9.f21063f.size();
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 < size2) {
                            m mVar2 = (m) c9.getItem(i11);
                            if (mVar2.isVisible()) {
                                if (!z11 && mVar2.getIcon() != null) {
                                    z11 = true;
                                }
                                if (mVar2.isCheckable()) {
                                    mVar2.g(z9);
                                }
                                if (mVar.isChecked()) {
                                    k(mVar);
                                }
                                arrayList.add(new o(mVar2));
                            }
                            i11++;
                            z9 = false;
                        }
                        if (z11) {
                            int size3 = arrayList.size();
                            for (int size4 = arrayList.size(); size4 < size3; size4++) {
                                ((o) arrayList.get(size4)).f24477b = true;
                            }
                        }
                    }
                } else {
                    int i12 = mVar.f21087b;
                    if (i12 != i6) {
                        i10 = arrayList.size();
                        if (mVar.getIcon() != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (i9 != 0) {
                            i10++;
                            int i13 = sVar.f24479A;
                            arrayList.add(new n(i13, i13));
                        }
                    } else if (!z10 && mVar.getIcon() != null) {
                        int size5 = arrayList.size();
                        for (int i14 = i10; i14 < size5; i14++) {
                            ((o) arrayList.get(i14)).f24477b = true;
                        }
                        z10 = true;
                        o oVar = new o(mVar);
                        oVar.f24477b = z10;
                        arrayList.add(oVar);
                        i6 = i12;
                    }
                    o oVar2 = new o(mVar);
                    oVar2.f24477b = z10;
                    arrayList.add(oVar2);
                    i6 = i12;
                }
                i9++;
                z9 = false;
            }
            this.f24472f = false;
        }
    }

    public final void k(m mVar) {
        if (this.f24471e != mVar && mVar.isCheckable()) {
            m mVar2 = this.f24471e;
            if (mVar2 != null) {
                mVar2.setChecked(false);
            }
            this.f24471e = mVar;
            mVar.setChecked(true);
        }
    }
}
