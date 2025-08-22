package o;

import O.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import i.C1093t;
import java.lang.reflect.Method;

public final class r extends C1093t implements MenuItem {

    /* renamed from: c  reason: collision with root package name */
    public final a f21118c;

    /* renamed from: d  reason: collision with root package name */
    public Method f21119d;

    public r(Context context, a aVar) {
        super(context);
        if (aVar != null) {
            this.f21118c = aVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final boolean collapseActionView() {
        return this.f21118c.collapseActionView();
    }

    public final boolean expandActionView() {
        return this.f21118c.expandActionView();
    }

    public final ActionProvider getActionProvider() {
        n a3 = this.f21118c.a();
        if (a3 instanceof n) {
            return a3.f21111b;
        }
        return null;
    }

    public final View getActionView() {
        View actionView = this.f21118c.getActionView();
        if (actionView instanceof o) {
            return (View) ((o) actionView).f21113a;
        }
        return actionView;
    }

    public final int getAlphabeticModifiers() {
        return this.f21118c.getAlphabeticModifiers();
    }

    public final char getAlphabeticShortcut() {
        return this.f21118c.getAlphabeticShortcut();
    }

    public final CharSequence getContentDescription() {
        return this.f21118c.getContentDescription();
    }

    public final int getGroupId() {
        return this.f21118c.getGroupId();
    }

    public final Drawable getIcon() {
        return this.f21118c.getIcon();
    }

    public final ColorStateList getIconTintList() {
        return this.f21118c.getIconTintList();
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f21118c.getIconTintMode();
    }

    public final Intent getIntent() {
        return this.f21118c.getIntent();
    }

    public final int getItemId() {
        return this.f21118c.getItemId();
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f21118c.getMenuInfo();
    }

    public final int getNumericModifiers() {
        return this.f21118c.getNumericModifiers();
    }

    public final char getNumericShortcut() {
        return this.f21118c.getNumericShortcut();
    }

    public final int getOrder() {
        return this.f21118c.getOrder();
    }

    public final SubMenu getSubMenu() {
        return this.f21118c.getSubMenu();
    }

    public final CharSequence getTitle() {
        return this.f21118c.getTitle();
    }

    public final CharSequence getTitleCondensed() {
        return this.f21118c.getTitleCondensed();
    }

    public final CharSequence getTooltipText() {
        return this.f21118c.getTooltipText();
    }

    public final boolean hasSubMenu() {
        return this.f21118c.hasSubMenu();
    }

    public final boolean isActionViewExpanded() {
        return this.f21118c.isActionViewExpanded();
    }

    public final boolean isCheckable() {
        return this.f21118c.isCheckable();
    }

    public final boolean isChecked() {
        return this.f21118c.isChecked();
    }

    public final boolean isEnabled() {
        return this.f21118c.isEnabled();
    }

    public final boolean isVisible() {
        return this.f21118c.isVisible();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        n nVar = new n(this, actionProvider);
        if (actionProvider == null) {
            nVar = null;
        }
        this.f21118c.b(nVar);
        return this;
    }

    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new o(view);
        }
        this.f21118c.setActionView(view);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c9) {
        this.f21118c.setAlphabeticShortcut(c9);
        return this;
    }

    public final MenuItem setCheckable(boolean z9) {
        this.f21118c.setCheckable(z9);
        return this;
    }

    public final MenuItem setChecked(boolean z9) {
        this.f21118c.setChecked(z9);
        return this;
    }

    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f21118c.setContentDescription(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z9) {
        this.f21118c.setEnabled(z9);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f21118c.setIcon(drawable);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f21118c.setIconTintList(colorStateList);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f21118c.setIconTintMode(mode);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f21118c.setIntent(intent);
        return this;
    }

    public final MenuItem setNumericShortcut(char c9) {
        this.f21118c.setNumericShortcut(c9);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        p pVar;
        if (onActionExpandListener != null) {
            pVar = new p(this, onActionExpandListener);
        } else {
            pVar = null;
        }
        this.f21118c.setOnActionExpandListener(pVar);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        q qVar;
        if (onMenuItemClickListener != null) {
            qVar = new q(this, onMenuItemClickListener);
        } else {
            qVar = null;
        }
        this.f21118c.setOnMenuItemClickListener(qVar);
        return this;
    }

    public final MenuItem setShortcut(char c9, char c10) {
        this.f21118c.setShortcut(c9, c10);
        return this;
    }

    public final void setShowAsAction(int i6) {
        this.f21118c.setShowAsAction(i6);
    }

    public final MenuItem setShowAsActionFlags(int i6) {
        this.f21118c.setShowAsActionFlags(i6);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f21118c.setTitle(charSequence);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f21118c.setTitleCondensed(charSequence);
        return this;
    }

    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f21118c.setTooltipText(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z9) {
        return this.f21118c.setVisible(z9);
    }

    public final MenuItem setAlphabeticShortcut(char c9, int i6) {
        this.f21118c.setAlphabeticShortcut(c9, i6);
        return this;
    }

    public final MenuItem setIcon(int i6) {
        this.f21118c.setIcon(i6);
        return this;
    }

    public final MenuItem setNumericShortcut(char c9, int i6) {
        this.f21118c.setNumericShortcut(c9, i6);
        return this;
    }

    public final MenuItem setShortcut(char c9, char c10, int i6, int i9) {
        this.f21118c.setShortcut(c9, c10, i6, i9);
        return this;
    }

    public final MenuItem setTitle(int i6) {
        this.f21118c.setTitle(i6);
        return this;
    }

    public final MenuItem setActionView(int i6) {
        a aVar = this.f21118c;
        aVar.setActionView(i6);
        View actionView = aVar.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            aVar.setActionView(new o(actionView));
        }
        return this;
    }
}
