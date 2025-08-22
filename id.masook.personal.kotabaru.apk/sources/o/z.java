package o;

import O.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import i.C1093t;
import u.i;

public class z extends C1093t implements Menu {

    /* renamed from: c  reason: collision with root package name */
    public final k f21132c;

    public z(Context context, k kVar) {
        super(context);
        if (kVar != null) {
            this.f21132c = kVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final MenuItem add(CharSequence charSequence) {
        return g(this.f21132c.a(0, 0, 0, charSequence));
    }

    public final int addIntentOptions(int i6, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2;
        MenuItem[] menuItemArr3 = menuItemArr;
        if (menuItemArr3 != null) {
            menuItemArr2 = new MenuItem[menuItemArr3.length];
        } else {
            menuItemArr2 = null;
        }
        int addIntentOptions = this.f21132c.addIntentOptions(i6, i9, i10, componentName, intentArr, intent, i11, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i12 = 0; i12 < length; i12++) {
                menuItemArr3[i12] = g(menuItemArr2[i12]);
            }
        }
        return addIntentOptions;
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f21132c.addSubMenu(0, 0, 0, charSequence);
    }

    public final void clear() {
        i iVar = (i) this.f17341b;
        if (iVar != null) {
            iVar.clear();
        }
        this.f21132c.clear();
    }

    public final void close() {
        this.f21132c.close();
    }

    public final MenuItem findItem(int i6) {
        return g(this.f21132c.findItem(i6));
    }

    public final MenuItem getItem(int i6) {
        return g(this.f21132c.getItem(i6));
    }

    public final boolean hasVisibleItems() {
        return this.f21132c.hasVisibleItems();
    }

    public final boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return this.f21132c.isShortcutKey(i6, keyEvent);
    }

    public final boolean performIdentifierAction(int i6, int i9) {
        return this.f21132c.performIdentifierAction(i6, i9);
    }

    public final boolean performShortcut(int i6, KeyEvent keyEvent, int i9) {
        return this.f21132c.performShortcut(i6, keyEvent, i9);
    }

    public final void removeGroup(int i6) {
        if (((i) this.f17341b) != null) {
            int i9 = 0;
            while (true) {
                i iVar = (i) this.f17341b;
                if (i9 >= iVar.f23408c) {
                    break;
                }
                if (((a) iVar.f(i9)).getGroupId() == i6) {
                    ((i) this.f17341b).h(i9);
                    i9--;
                }
                i9++;
            }
        }
        this.f21132c.removeGroup(i6);
    }

    public final void removeItem(int i6) {
        if (((i) this.f17341b) != null) {
            int i9 = 0;
            while (true) {
                i iVar = (i) this.f17341b;
                if (i9 >= iVar.f23408c) {
                    break;
                } else if (((a) iVar.f(i9)).getItemId() == i6) {
                    ((i) this.f17341b).h(i9);
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.f21132c.removeItem(i6);
    }

    public final void setGroupCheckable(int i6, boolean z9, boolean z10) {
        this.f21132c.setGroupCheckable(i6, z9, z10);
    }

    public final void setGroupEnabled(int i6, boolean z9) {
        this.f21132c.setGroupEnabled(i6, z9);
    }

    public final void setGroupVisible(int i6, boolean z9) {
        this.f21132c.setGroupVisible(i6, z9);
    }

    public final void setQwertyMode(boolean z9) {
        this.f21132c.setQwertyMode(z9);
    }

    public final int size() {
        return this.f21132c.size();
    }

    public final SubMenu addSubMenu(int i6) {
        return this.f21132c.addSubMenu(i6);
    }

    public final MenuItem add(int i6) {
        return g(this.f21132c.add(i6));
    }

    public final SubMenu addSubMenu(int i6, int i9, int i10, CharSequence charSequence) {
        return this.f21132c.addSubMenu(i6, i9, i10, charSequence);
    }

    public final MenuItem add(int i6, int i9, int i10, CharSequence charSequence) {
        return g(this.f21132c.a(i6, i9, i10, charSequence));
    }

    public final SubMenu addSubMenu(int i6, int i9, int i10, int i11) {
        return this.f21132c.addSubMenu(i6, i9, i10, i11);
    }

    public final MenuItem add(int i6, int i9, int i10, int i11) {
        return g(this.f21132c.add(i6, i9, i10, i11));
    }
}
