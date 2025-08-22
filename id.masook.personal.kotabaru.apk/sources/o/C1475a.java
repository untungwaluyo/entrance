package o;

import K.e;
import O.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.bumptech.glide.d;

/* renamed from: o.a  reason: case insensitive filesystem */
public final class C1475a implements a {

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f21001a;

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f21002b;

    /* renamed from: c  reason: collision with root package name */
    public Intent f21003c;

    /* renamed from: d  reason: collision with root package name */
    public char f21004d;

    /* renamed from: e  reason: collision with root package name */
    public int f21005e;

    /* renamed from: f  reason: collision with root package name */
    public char f21006f;

    /* renamed from: g  reason: collision with root package name */
    public int f21007g;

    /* renamed from: h  reason: collision with root package name */
    public Drawable f21008h;

    /* renamed from: i  reason: collision with root package name */
    public Context f21009i;
    public CharSequence j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f21010k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f21011l;

    /* renamed from: m  reason: collision with root package name */
    public PorterDuff.Mode f21012m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f21013n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f21014o;

    /* renamed from: p  reason: collision with root package name */
    public int f21015p;

    public final n a() {
        return null;
    }

    public final a b(n nVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f21008h;
        if (drawable == null) {
            return;
        }
        if (this.f21013n || this.f21014o) {
            Drawable H8 = d.H(drawable);
            this.f21008h = H8;
            Drawable mutate = H8.mutate();
            this.f21008h = mutate;
            if (this.f21013n) {
                mutate.setTintList(this.f21011l);
            }
            if (this.f21014o) {
                this.f21008h.setTintMode(this.f21012m);
            }
        }
    }

    public final boolean collapseActionView() {
        return false;
    }

    public final boolean expandActionView() {
        return false;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    public final View getActionView() {
        return null;
    }

    public final int getAlphabeticModifiers() {
        return this.f21007g;
    }

    public final char getAlphabeticShortcut() {
        return this.f21006f;
    }

    public final CharSequence getContentDescription() {
        return this.j;
    }

    public final int getGroupId() {
        return 0;
    }

    public final Drawable getIcon() {
        return this.f21008h;
    }

    public final ColorStateList getIconTintList() {
        return this.f21011l;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f21012m;
    }

    public final Intent getIntent() {
        return this.f21003c;
    }

    public final int getItemId() {
        return 16908332;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public final int getNumericModifiers() {
        return this.f21005e;
    }

    public final char getNumericShortcut() {
        return this.f21004d;
    }

    public final int getOrder() {
        return 0;
    }

    public final SubMenu getSubMenu() {
        return null;
    }

    public final CharSequence getTitle() {
        return this.f21001a;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f21002b;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f21001a;
    }

    public final CharSequence getTooltipText() {
        return this.f21010k;
    }

    public final boolean hasSubMenu() {
        return false;
    }

    public final boolean isActionViewExpanded() {
        return false;
    }

    public final boolean isCheckable() {
        if ((this.f21015p & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isChecked() {
        if ((this.f21015p & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if ((this.f21015p & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isVisible() {
        if ((this.f21015p & 8) == 0) {
            return true;
        }
        return false;
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c9) {
        this.f21006f = Character.toLowerCase(c9);
        return this;
    }

    public final MenuItem setCheckable(boolean z9) {
        this.f21015p = z9 | (this.f21015p & true) ? 1 : 0;
        return this;
    }

    public final MenuItem setChecked(boolean z9) {
        int i6;
        int i9 = this.f21015p & -3;
        if (z9) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        this.f21015p = i6 | i9;
        return this;
    }

    public final a setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    public final MenuItem setEnabled(boolean z9) {
        int i6;
        int i9 = this.f21015p & -17;
        if (z9) {
            i6 = 16;
        } else {
            i6 = 0;
        }
        this.f21015p = i6 | i9;
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f21008h = drawable;
        c();
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f21011l = colorStateList;
        this.f21013n = true;
        c();
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f21012m = mode;
        this.f21014o = true;
        c();
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f21003c = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c9) {
        this.f21004d = c9;
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setShortcut(char c9, char c10) {
        this.f21004d = c9;
        this.f21006f = Character.toLowerCase(c10);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f21001a = charSequence;
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f21002b = charSequence;
        return this;
    }

    public final a setTooltipText(CharSequence charSequence) {
        this.f21010k = charSequence;
        return this;
    }

    public final MenuItem setVisible(boolean z9) {
        int i6 = 8;
        int i9 = this.f21015p & 8;
        if (z9) {
            i6 = 0;
        }
        this.f21015p = i9 | i6;
        return this;
    }

    public final MenuItem setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c9, int i6) {
        this.f21006f = Character.toLowerCase(c9);
        this.f21007g = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    /* renamed from: setContentDescription  reason: collision with other method in class */
    public final MenuItem m25setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    public final MenuItem setNumericShortcut(char c9, int i6) {
        this.f21004d = c9;
        this.f21005e = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    public final MenuItem setTitle(int i6) {
        this.f21001a = this.f21009i.getResources().getString(i6);
        return this;
    }

    /* renamed from: setTooltipText  reason: collision with other method in class */
    public final MenuItem m26setTooltipText(CharSequence charSequence) {
        this.f21010k = charSequence;
        return this;
    }

    public final MenuItem setIcon(int i6) {
        this.f21008h = e.e(this.f21009i, i6);
        c();
        return this;
    }

    public final MenuItem setShortcut(char c9, char c10, int i6, int i9) {
        this.f21004d = c9;
        this.f21005e = KeyEvent.normalizeMetaState(i6);
        this.f21006f = Character.toLowerCase(c10);
        this.f21007g = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    public final void setShowAsAction(int i6) {
    }

    public final MenuItem setShowAsActionFlags(int i6) {
        return this;
    }
}
