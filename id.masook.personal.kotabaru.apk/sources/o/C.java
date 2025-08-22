package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import kotlin.jvm.internal.j;

public class C extends k implements SubMenu {

    /* renamed from: A  reason: collision with root package name */
    public final m f20999A;

    /* renamed from: z  reason: collision with root package name */
    public final k f21000z;

    public C(Context context, k kVar, m mVar) {
        super(context);
        this.f21000z = kVar;
        this.f20999A = mVar;
    }

    public final boolean d(m mVar) {
        return this.f21000z.d(mVar);
    }

    public final boolean e(k kVar, MenuItem menuItem) {
        if (super.e(kVar, menuItem) || this.f21000z.e(kVar, menuItem)) {
            return true;
        }
        return false;
    }

    public final boolean f(m mVar) {
        return this.f21000z.f(mVar);
    }

    public final MenuItem getItem() {
        return this.f20999A;
    }

    public final String j() {
        int i6;
        m mVar = this.f20999A;
        if (mVar != null) {
            i6 = mVar.f21086a;
        } else {
            i6 = 0;
        }
        if (i6 == 0) {
            return null;
        }
        return j.e(i6, "android:menu:actionviewstates:");
    }

    public final k k() {
        return this.f21000z.k();
    }

    public final boolean m() {
        return this.f21000z.m();
    }

    public final boolean n() {
        return this.f21000z.n();
    }

    public final boolean o() {
        return this.f21000z.o();
    }

    public final void setGroupDividerEnabled(boolean z9) {
        this.f21000z.setGroupDividerEnabled(z9);
    }

    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderView(View view) {
        w(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public final SubMenu setIcon(Drawable drawable) {
        this.f20999A.setIcon(drawable);
        return this;
    }

    public final void setQwertyMode(boolean z9) {
        this.f21000z.setQwertyMode(z9);
    }

    public final SubMenu setHeaderIcon(int i6) {
        w(0, (CharSequence) null, i6, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(int i6) {
        w(i6, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setIcon(int i6) {
        this.f20999A.setIcon(i6);
        return this;
    }
}
