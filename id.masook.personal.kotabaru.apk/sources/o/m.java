package o;

import O.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.LinearLayout;
import com.bumptech.glide.d;
import io.sentry.C1261v1;
import java.util.ArrayList;
import w.C1807a;

public final class m implements a {

    /* renamed from: A  reason: collision with root package name */
    public n f21083A;

    /* renamed from: B  reason: collision with root package name */
    public MenuItem.OnActionExpandListener f21084B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f21085C = false;

    /* renamed from: a  reason: collision with root package name */
    public final int f21086a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21087b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21088c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21089d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f21090e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f21091f;

    /* renamed from: g  reason: collision with root package name */
    public Intent f21092g;

    /* renamed from: h  reason: collision with root package name */
    public char f21093h;

    /* renamed from: i  reason: collision with root package name */
    public int f21094i = 4096;
    public char j;

    /* renamed from: k  reason: collision with root package name */
    public int f21095k = 4096;

    /* renamed from: l  reason: collision with root package name */
    public Drawable f21096l;

    /* renamed from: m  reason: collision with root package name */
    public int f21097m = 0;

    /* renamed from: n  reason: collision with root package name */
    public final k f21098n;

    /* renamed from: o  reason: collision with root package name */
    public C f21099o;

    /* renamed from: p  reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f21100p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f21101q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f21102r;

    /* renamed from: s  reason: collision with root package name */
    public ColorStateList f21103s = null;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuff.Mode f21104t = null;

    /* renamed from: u  reason: collision with root package name */
    public boolean f21105u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f21106v = false;

    /* renamed from: w  reason: collision with root package name */
    public boolean f21107w = false;
    public int x = 16;

    /* renamed from: y  reason: collision with root package name */
    public int f21108y;

    /* renamed from: z  reason: collision with root package name */
    public View f21109z;

    public m(k kVar, int i6, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f21098n = kVar;
        this.f21086a = i9;
        this.f21087b = i6;
        this.f21088c = i10;
        this.f21089d = i11;
        this.f21090e = charSequence;
        this.f21108y = i12;
    }

    public static void c(int i6, int i9, String str, StringBuilder sb) {
        if ((i6 & i9) == i9) {
            sb.append(str);
        }
    }

    public final n a() {
        return this.f21083A;
    }

    public final a b(n nVar) {
        this.f21109z = null;
        this.f21083A = nVar;
        this.f21098n.p(true);
        n nVar2 = this.f21083A;
        if (nVar2 != null) {
            nVar2.f21110a = new C1261v1((Object) this);
            nVar2.f21111b.setVisibilityListener(nVar2);
        }
        return this;
    }

    public final boolean collapseActionView() {
        if ((this.f21108y & 8) == 0) {
            return false;
        }
        if (this.f21109z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f21084B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f21098n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f21107w && (this.f21105u || this.f21106v)) {
            drawable = d.H(drawable).mutate();
            if (this.f21105u) {
                drawable.setTintList(this.f21103s);
            }
            if (this.f21106v) {
                drawable.setTintMode(this.f21104t);
            }
            this.f21107w = false;
        }
        return drawable;
    }

    public final boolean e() {
        n nVar;
        if ((this.f21108y & 8) == 0) {
            return false;
        }
        if (this.f21109z == null && (nVar = this.f21083A) != null) {
            this.f21109z = nVar.f21111b.onCreateActionView(this);
        }
        if (this.f21109z != null) {
            return true;
        }
        return false;
    }

    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f21084B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f21098n.f(this);
        }
        return false;
    }

    public final boolean f() {
        if ((this.x & 32) == 32) {
            return true;
        }
        return false;
    }

    public final void g(boolean z9) {
        int i6;
        int i9 = this.x & -5;
        if (z9) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        this.x = i6 | i9;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public final View getActionView() {
        View view = this.f21109z;
        if (view != null) {
            return view;
        }
        n nVar = this.f21083A;
        if (nVar == null) {
            return null;
        }
        View onCreateActionView = nVar.f21111b.onCreateActionView(this);
        this.f21109z = onCreateActionView;
        return onCreateActionView;
    }

    public final int getAlphabeticModifiers() {
        return this.f21095k;
    }

    public final char getAlphabeticShortcut() {
        return this.j;
    }

    public final CharSequence getContentDescription() {
        return this.f21101q;
    }

    public final int getGroupId() {
        return this.f21087b;
    }

    public final Drawable getIcon() {
        Drawable drawable = this.f21096l;
        if (drawable != null) {
            return d(drawable);
        }
        int i6 = this.f21097m;
        if (i6 == 0) {
            return null;
        }
        Drawable n5 = C1807a.n(this.f21098n.f21058a, i6);
        this.f21097m = 0;
        this.f21096l = n5;
        return d(n5);
    }

    public final ColorStateList getIconTintList() {
        return this.f21103s;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f21104t;
    }

    public final Intent getIntent() {
        return this.f21092g;
    }

    public final int getItemId() {
        return this.f21086a;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public final int getNumericModifiers() {
        return this.f21094i;
    }

    public final char getNumericShortcut() {
        return this.f21093h;
    }

    public final int getOrder() {
        return this.f21088c;
    }

    public final SubMenu getSubMenu() {
        return this.f21099o;
    }

    public final CharSequence getTitle() {
        return this.f21090e;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f21091f;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f21090e;
    }

    public final CharSequence getTooltipText() {
        return this.f21102r;
    }

    public final void h(boolean z9) {
        if (z9) {
            this.x |= 32;
        } else {
            this.x &= -33;
        }
    }

    public final boolean hasSubMenu() {
        if (this.f21099o != null) {
            return true;
        }
        return false;
    }

    public final boolean isActionViewExpanded() {
        return this.f21085C;
    }

    public final boolean isCheckable() {
        if ((this.x & 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean isChecked() {
        if ((this.x & 2) == 2) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if ((this.x & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isVisible() {
        n nVar = this.f21083A;
        if (nVar == null || !nVar.f21111b.overridesItemVisibility()) {
            if ((this.x & 8) == 0) {
                return true;
            }
            return false;
        } else if ((this.x & 8) != 0 || !this.f21083A.f21111b.isVisible()) {
            return false;
        } else {
            return true;
        }
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final MenuItem setActionView(View view) {
        int i6;
        this.f21109z = view;
        this.f21083A = null;
        if (view != null && view.getId() == -1 && (i6 = this.f21086a) > 0) {
            view.setId(i6);
        }
        k kVar = this.f21098n;
        kVar.f21067k = true;
        kVar.p(true);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c9) {
        if (this.j == c9) {
            return this;
        }
        this.j = Character.toLowerCase(c9);
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setCheckable(boolean z9) {
        int i6 = this.x;
        boolean z10 = z9 | (i6 & true);
        this.x = z10 ? 1 : 0;
        if (i6 != z10) {
            this.f21098n.p(false);
        }
        return this;
    }

    public final MenuItem setChecked(boolean z9) {
        boolean z10;
        int i6;
        int i9 = this.x;
        int i10 = 2;
        if ((i9 & 4) != 0) {
            k kVar = this.f21098n;
            kVar.getClass();
            ArrayList arrayList = kVar.f21063f;
            int size = arrayList.size();
            kVar.y();
            for (int i11 = 0; i11 < size; i11++) {
                m mVar = (m) arrayList.get(i11);
                if (mVar.f21087b == this.f21087b && (mVar.x & 4) != 0 && mVar.isCheckable()) {
                    if (mVar == this) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i12 = mVar.x;
                    int i13 = i12 & -3;
                    if (z10) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i14 = i6 | i13;
                    mVar.x = i14;
                    if (i12 != i14) {
                        mVar.f21098n.p(false);
                    }
                }
            }
            kVar.x();
        } else {
            int i15 = i9 & -3;
            if (!z9) {
                i10 = 0;
            }
            int i16 = i15 | i10;
            this.x = i16;
            if (i9 != i16) {
                this.f21098n.p(false);
            }
        }
        return this;
    }

    public final MenuItem setEnabled(boolean z9) {
        if (z9) {
            this.x |= 16;
        } else {
            this.x &= -17;
        }
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f21097m = 0;
        this.f21096l = drawable;
        this.f21107w = true;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f21103s = colorStateList;
        this.f21105u = true;
        this.f21107w = true;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f21104t = mode;
        this.f21106v = true;
        this.f21107w = true;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f21092g = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c9) {
        if (this.f21093h == c9) {
            return this;
        }
        this.f21093h = c9;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f21084B = onActionExpandListener;
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f21100p = onMenuItemClickListener;
        return this;
    }

    public final MenuItem setShortcut(char c9, char c10) {
        this.f21093h = c9;
        this.j = Character.toLowerCase(c10);
        this.f21098n.p(false);
        return this;
    }

    public final void setShowAsAction(int i6) {
        int i9 = i6 & 3;
        if (i9 == 0 || i9 == 1 || i9 == 2) {
            this.f21108y = i6;
            k kVar = this.f21098n;
            kVar.f21067k = true;
            kVar.p(true);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public final MenuItem setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f21090e = charSequence;
        this.f21098n.p(false);
        C c9 = this.f21099o;
        if (c9 != null) {
            c9.setHeaderTitle(charSequence);
        }
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f21091f = charSequence;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setVisible(boolean z9) {
        int i6;
        int i9 = this.x;
        int i10 = i9 & -9;
        if (z9) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        int i11 = i6 | i10;
        this.x = i11;
        if (i9 != i11) {
            k kVar = this.f21098n;
            kVar.f21065h = true;
            kVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f21090e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final a setContentDescription(CharSequence charSequence) {
        this.f21101q = charSequence;
        this.f21098n.p(false);
        return this;
    }

    public final a setTooltipText(CharSequence charSequence) {
        this.f21102r = charSequence;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c9, int i6) {
        if (this.j == c9 && this.f21095k == i6) {
            return this;
        }
        this.j = Character.toLowerCase(c9);
        this.f21095k = KeyEvent.normalizeMetaState(i6);
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setNumericShortcut(char c9, int i6) {
        if (this.f21093h == c9 && this.f21094i == i6) {
            return this;
        }
        this.f21093h = c9;
        this.f21094i = KeyEvent.normalizeMetaState(i6);
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setShortcut(char c9, char c10, int i6, int i9) {
        this.f21093h = c9;
        this.f21094i = KeyEvent.normalizeMetaState(i6);
        this.j = Character.toLowerCase(c10);
        this.f21095k = KeyEvent.normalizeMetaState(i9);
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setIcon(int i6) {
        this.f21096l = null;
        this.f21097m = i6;
        this.f21107w = true;
        this.f21098n.p(false);
        return this;
    }

    public final MenuItem setTitle(int i6) {
        setTitle((CharSequence) this.f21098n.f21058a.getString(i6));
        return this;
    }

    public final MenuItem setActionView(int i6) {
        int i9;
        Context context = this.f21098n.f21058a;
        View inflate = LayoutInflater.from(context).inflate(i6, new LinearLayout(context), false);
        this.f21109z = inflate;
        this.f21083A = null;
        if (inflate != null && inflate.getId() == -1 && (i9 = this.f21086a) > 0) {
            inflate.setId(i9);
        }
        k kVar = this.f21098n;
        kVar.f21067k = true;
        kVar.p(true);
        return this;
    }
}
