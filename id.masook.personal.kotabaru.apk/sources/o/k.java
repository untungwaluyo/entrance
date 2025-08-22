package o;

import K.e;
import N.a;
import V.L;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class k implements Menu {

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f21057y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a  reason: collision with root package name */
    public final Context f21058a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f21059b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21060c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f21061d;

    /* renamed from: e  reason: collision with root package name */
    public i f21062e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f21063f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f21064g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f21065h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f21066i;
    public final ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f21067k;

    /* renamed from: l  reason: collision with root package name */
    public int f21068l = 0;

    /* renamed from: m  reason: collision with root package name */
    public CharSequence f21069m;

    /* renamed from: n  reason: collision with root package name */
    public Drawable f21070n;

    /* renamed from: o  reason: collision with root package name */
    public View f21071o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f21072p = false;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21073q = false;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21074r = false;

    /* renamed from: s  reason: collision with root package name */
    public boolean f21075s = false;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f21076t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public final CopyOnWriteArrayList f21077u = new CopyOnWriteArrayList();

    /* renamed from: v  reason: collision with root package name */
    public m f21078v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f21079w = false;
    public boolean x;

    public k(Context context) {
        boolean z9;
        boolean z10 = false;
        this.f21058a = context;
        Resources resources = context.getResources();
        this.f21059b = resources;
        this.f21063f = new ArrayList();
        this.f21064g = new ArrayList();
        this.f21065h = true;
        this.f21066i = new ArrayList();
        this.j = new ArrayList();
        this.f21067k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = L.f5792a;
            if (Build.VERSION.SDK_INT >= 28) {
                z9 = a.p(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                if (identifier == 0 || !resources2.getBoolean(identifier)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (z9) {
                z10 = true;
            }
        }
        this.f21061d = z10;
    }

    public m a(int i6, int i9, int i10, CharSequence charSequence) {
        int i11;
        int i12 = (-65536 & i10) >> 16;
        if (i12 < 0 || i12 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i13 = (f21057y[i12] << 16) | (65535 & i10);
        m mVar = new m(this, i6, i9, i10, i13, charSequence, this.f21068l);
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i11 = 0;
                break;
            } else if (((m) arrayList.get(size)).f21089d <= i13) {
                i11 = size + 1;
                break;
            } else {
                size--;
            }
        }
        arrayList.add(i11, mVar);
        p(true);
        return mVar;
    }

    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    /* JADX WARNING: type inference failed for: r15v0, types: [android.view.MenuItem[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int addIntentOptions(int r8, int r9, int r10, android.content.ComponentName r11, android.content.Intent[] r12, android.content.Intent r13, int r14, android.view.MenuItem[] r15) {
        /*
            r7 = this;
            android.content.Context r0 = r7.f21058a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            java.util.List r11 = r0.queryIntentActivityOptions(r11, r12, r13, r1)
            if (r11 == 0) goto L_0x0012
            int r2 = r11.size()
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            r14 = r14 & 1
            if (r14 != 0) goto L_0x001a
            r7.removeGroup(r8)
        L_0x001a:
            if (r1 >= r2) goto L_0x005b
            java.lang.Object r14 = r11.get(r1)
            android.content.pm.ResolveInfo r14 = (android.content.pm.ResolveInfo) r14
            android.content.Intent r3 = new android.content.Intent
            int r4 = r14.specificIndex
            if (r4 >= 0) goto L_0x002a
            r4 = r13
            goto L_0x002c
        L_0x002a:
            r4 = r12[r4]
        L_0x002c:
            r3.<init>(r4)
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.pm.ActivityInfo r5 = r14.activityInfo
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo
            java.lang.String r6 = r6.packageName
            java.lang.String r5 = r5.name
            r4.<init>(r6, r5)
            r3.setComponent(r4)
            java.lang.CharSequence r4 = r14.loadLabel(r0)
            o.m r4 = r7.a(r8, r9, r10, r4)
            android.graphics.drawable.Drawable r5 = r14.loadIcon(r0)
            r4.setIcon((android.graphics.drawable.Drawable) r5)
            r4.f21092g = r3
            if (r15 == 0) goto L_0x0058
            int r14 = r14.specificIndex
            if (r14 < 0) goto L_0x0058
            r15[r14] = r4
        L_0x0058:
            int r1 = r1 + 1
            goto L_0x001a
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.k.addIntentOptions(int, int, int, android.content.ComponentName, android.content.Intent[], android.content.Intent, int, android.view.MenuItem[]):int");
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(w wVar, Context context) {
        this.f21077u.add(new WeakReference(wVar));
        wVar.i(context, this);
        this.f21067k = true;
    }

    public final void c(boolean z9) {
        if (!this.f21075s) {
            this.f21075s = true;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    wVar.b(this, z9);
                }
            }
            this.f21075s = false;
        }
    }

    public final void clear() {
        m mVar = this.f21078v;
        if (mVar != null) {
            d(mVar);
        }
        this.f21063f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f21070n = null;
        this.f21069m = null;
        this.f21071o = null;
        p(false);
    }

    public final void close() {
        c(true);
    }

    public boolean d(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
        boolean z9 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f21078v == mVar) {
            y();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z9 = wVar.m(mVar);
                    if (z9) {
                        break;
                    }
                }
            }
            x();
            if (z9) {
                this.f21078v = null;
            }
        }
        return z9;
    }

    public boolean e(k kVar, MenuItem menuItem) {
        i iVar = this.f21062e;
        if (iVar == null || !iVar.n(kVar, menuItem)) {
            return false;
        }
        return true;
    }

    public boolean f(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
        boolean z9 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        y();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z9 = wVar.g(mVar);
                if (z9) {
                    break;
                }
            }
        }
        x();
        if (z9) {
            this.f21078v = mVar;
        }
        return z9;
    }

    public final MenuItem findItem(int i6) {
        MenuItem findItem;
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) arrayList.get(i9);
            if (mVar.f21086a == i6) {
                return mVar;
            }
            if (mVar.hasSubMenu() && (findItem = mVar.f21099o.findItem(i6)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final m g(int i6, KeyEvent keyEvent) {
        char c9;
        ArrayList arrayList = this.f21076t;
        arrayList.clear();
        h(arrayList, i6, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (m) arrayList.get(0);
        }
        boolean n5 = n();
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) arrayList.get(i9);
            if (n5) {
                c9 = mVar.j;
            } else {
                c9 = mVar.f21093h;
            }
            char[] cArr = keyData.meta;
            if ((c9 == cArr[0] && (metaState & 2) == 0) || ((c9 == cArr[2] && (metaState & 2) != 0) || (n5 && c9 == 8 && i6 == 67))) {
                return mVar;
            }
        }
        return null;
    }

    public final MenuItem getItem(int i6) {
        return (MenuItem) this.f21063f.get(i6);
    }

    public final void h(ArrayList arrayList, int i6, KeyEvent keyEvent) {
        char c9;
        int i9;
        ArrayList arrayList2 = arrayList;
        int i10 = i6;
        KeyEvent keyEvent2 = keyEvent;
        boolean n5 = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent2.getKeyData(keyData) || i10 == 67) {
            ArrayList arrayList3 = this.f21063f;
            int size = arrayList3.size();
            for (int i11 = 0; i11 < size; i11++) {
                m mVar = (m) arrayList3.get(i11);
                if (mVar.hasSubMenu()) {
                    mVar.f21099o.h(arrayList2, i10, keyEvent2);
                }
                if (n5) {
                    c9 = mVar.j;
                } else {
                    c9 = mVar.f21093h;
                }
                if (n5) {
                    i9 = mVar.f21095k;
                } else {
                    i9 = mVar.f21094i;
                }
                if ((modifiers & 69647) == (i9 & 69647) && c9 != 0) {
                    char[] cArr = keyData.meta;
                    if (c9 != cArr[0] && c9 != cArr[2]) {
                        if (n5 && c9 == 8) {
                            if (i10 != 67) {
                            }
                        }
                    }
                    if (mVar.isEnabled()) {
                        arrayList2.add(mVar);
                    }
                }
            }
        }
    }

    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((m) arrayList.get(i6)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList l5 = l();
        if (this.f21067k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z9 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z9 |= wVar.j();
                }
            }
            ArrayList arrayList = this.f21066i;
            ArrayList arrayList2 = this.j;
            if (z9) {
                arrayList.clear();
                arrayList2.clear();
                int size = l5.size();
                for (int i6 = 0; i6 < size; i6++) {
                    m mVar = (m) l5.get(i6);
                    if (mVar.f()) {
                        arrayList.add(mVar);
                    } else {
                        arrayList2.add(mVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f21067k = false;
        }
    }

    public final boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        if (g(i6, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z9 = this.f21065h;
        ArrayList arrayList = this.f21064g;
        if (!z9) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f21063f;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList2.get(i6);
            if (mVar.isVisible()) {
                arrayList.add(mVar);
            }
        }
        this.f21065h = false;
        this.f21067k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f21079w;
    }

    public boolean n() {
        return this.f21060c;
    }

    public boolean o() {
        return this.f21061d;
    }

    public void p(boolean z9) {
        if (!this.f21072p) {
            if (z9) {
                this.f21065h = true;
                this.f21067k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
            if (!copyOnWriteArrayList.isEmpty()) {
                y();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    w wVar = (w) weakReference.get();
                    if (wVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        wVar.e(z9);
                    }
                }
                x();
                return;
            }
            return;
        }
        this.f21073q = true;
        if (z9) {
            this.f21074r = true;
        }
    }

    public final boolean performIdentifierAction(int i6, int i9) {
        return q(findItem(i6), (w) null, i9);
    }

    public final boolean performShortcut(int i6, KeyEvent keyEvent, int i9) {
        boolean z9;
        m g5 = g(i6, keyEvent);
        if (g5 != null) {
            z9 = q(g5, (w) null, i9);
        } else {
            z9 = false;
        }
        if ((i9 & 2) != 0) {
            c(true);
        }
        return z9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(android.view.MenuItem r7, o.w r8, int r9) {
        /*
            r6 = this;
            o.m r7 = (o.m) r7
            r0 = 0
            if (r7 == 0) goto L_0x00cd
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000d
            goto L_0x00cd
        L_0x000d:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.f21100p
            r2 = 1
            if (r1 == 0) goto L_0x001a
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L_0x001a
        L_0x0018:
            r1 = 1
            goto L_0x003c
        L_0x001a:
            o.k r1 = r7.f21098n
            boolean r3 = r1.e(r1, r7)
            if (r3 == 0) goto L_0x0023
            goto L_0x0018
        L_0x0023:
            android.content.Intent r3 = r7.f21092g
            if (r3 == 0) goto L_0x002e
            android.content.Context r1 = r1.f21058a     // Catch:{ ActivityNotFoundException -> 0x002d }
            r1.startActivity(r3)     // Catch:{ ActivityNotFoundException -> 0x002d }
            goto L_0x0018
        L_0x002d:
        L_0x002e:
            o.n r1 = r7.f21083A
            if (r1 == 0) goto L_0x003b
            android.view.ActionProvider r1 = r1.f21111b
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L_0x003b
            goto L_0x0018
        L_0x003b:
            r1 = 0
        L_0x003c:
            o.n r3 = r7.f21083A
            if (r3 == 0) goto L_0x004a
            android.view.ActionProvider r4 = r3.f21111b
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L_0x004a
            r4 = 1
            goto L_0x004b
        L_0x004a:
            r4 = 0
        L_0x004b:
            boolean r5 = r7.e()
            if (r5 == 0) goto L_0x005d
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x00cc
            r6.c(r2)
            goto L_0x00cc
        L_0x005d:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x006e
            if (r4 == 0) goto L_0x0066
            goto L_0x006e
        L_0x0066:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x00cc
            r6.c(r2)
            goto L_0x00cc
        L_0x006e:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x0075
            r6.c(r0)
        L_0x0075:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x0089
            o.C r9 = new o.C
            android.content.Context r5 = r6.f21058a
            r9.<init>(r5, r6, r7)
            r7.f21099o = r9
            java.lang.CharSequence r5 = r7.f21090e
            r9.setHeaderTitle((java.lang.CharSequence) r5)
        L_0x0089:
            o.C r7 = r7.f21099o
            if (r4 == 0) goto L_0x0094
            o.r r9 = r3.f21112c
            android.view.ActionProvider r9 = r3.f21111b
            r9.onPrepareSubMenu(r7)
        L_0x0094:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f21077u
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L_0x009d
            goto L_0x00c6
        L_0x009d:
            if (r8 == 0) goto L_0x00a3
            boolean r0 = r8.l(r7)
        L_0x00a3:
            java.util.Iterator r8 = r9.iterator()
        L_0x00a7:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L_0x00c6
            java.lang.Object r3 = r8.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            o.w r4 = (o.w) r4
            if (r4 != 0) goto L_0x00bf
            r9.remove(r3)
            goto L_0x00a7
        L_0x00bf:
            if (r0 != 0) goto L_0x00a7
            boolean r0 = r4.l(r7)
            goto L_0x00a7
        L_0x00c6:
            r1 = r1 | r0
            if (r1 != 0) goto L_0x00cc
            r6.c(r2)
        L_0x00cc:
            return r1
        L_0x00cd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.k.q(android.view.MenuItem, o.w, int):boolean");
    }

    public final void r(w wVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar2 = (w) weakReference.get();
            if (wVar2 == null || wVar2 == wVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public final void removeGroup(int i6) {
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((m) arrayList.get(i10)).f21087b == i6) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            int size2 = arrayList.size() - i10;
            while (true) {
                int i11 = i9 + 1;
                if (i9 >= size2 || ((m) arrayList.get(i10)).f21087b != i6) {
                    p(true);
                } else {
                    if (i10 >= 0) {
                        ArrayList arrayList2 = this.f21063f;
                        if (i10 < arrayList2.size()) {
                            arrayList2.remove(i10);
                        }
                    }
                    i9 = i11;
                }
            }
            p(true);
        }
    }

    public final void removeItem(int i6) {
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (((m) arrayList.get(i9)).f21086a == i6) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            ArrayList arrayList2 = this.f21063f;
            if (i9 < arrayList2.size()) {
                arrayList2.remove(i9);
                p(true);
            }
        }
    }

    public final void s(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(j());
            int size = this.f21063f.size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItem item = getItem(i6);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((C) item.getSubMenu()).s(bundle);
                }
            }
            int i9 = bundle.getInt("android:menu:expandedactionview");
            if (i9 > 0 && (findItem = findItem(i9)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public final void setGroupCheckable(int i6, boolean z9, boolean z10) {
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) arrayList.get(i9);
            if (mVar.f21087b == i6) {
                mVar.g(z10);
                mVar.setCheckable(z9);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z9) {
        this.f21079w = z9;
    }

    public final void setGroupEnabled(int i6, boolean z9) {
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) arrayList.get(i9);
            if (mVar.f21087b == i6) {
                mVar.setEnabled(z9);
            }
        }
    }

    public final void setGroupVisible(int i6, boolean z9) {
        int i9;
        ArrayList arrayList = this.f21063f;
        int size = arrayList.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = (m) arrayList.get(i10);
            if (mVar.f21087b == i6) {
                int i11 = mVar.x;
                int i12 = i11 & -9;
                if (z9) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                int i13 = i12 | i9;
                mVar.x = i13;
                if (i11 != i13) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            p(true);
        }
    }

    public void setQwertyMode(boolean z9) {
        this.f21060c = z9;
        p(false);
    }

    public final int size() {
        return this.f21063f.size();
    }

    public final void t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
            if (!copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    w wVar = (w) weakReference.get();
                    if (wVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        int id2 = wVar.getId();
                        if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                            wVar.d(parcelable);
                        }
                    }
                }
            }
        }
    }

    public final void u(Bundle bundle) {
        int size = this.f21063f.size();
        SparseArray sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((C) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void v(Bundle bundle) {
        Parcelable k2;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21077u;
        if (!copyOnWriteArrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id2 = wVar.getId();
                    if (id2 > 0 && (k2 = wVar.k()) != null) {
                        sparseArray.put(id2, k2);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
    }

    public final void w(int i6, CharSequence charSequence, int i9, Drawable drawable, View view) {
        if (view != null) {
            this.f21071o = view;
            this.f21069m = null;
            this.f21070n = null;
        } else {
            if (i6 > 0) {
                this.f21069m = this.f21059b.getText(i6);
            } else if (charSequence != null) {
                this.f21069m = charSequence;
            }
            if (i9 > 0) {
                this.f21070n = e.e(this.f21058a, i9);
            } else if (drawable != null) {
                this.f21070n = drawable;
            }
            this.f21071o = null;
        }
        p(false);
    }

    public final void x() {
        this.f21072p = false;
        if (this.f21073q) {
            this.f21073q = false;
            p(this.f21074r);
        }
    }

    public final void y() {
        if (!this.f21072p) {
            this.f21072p = true;
            this.f21073q = false;
            this.f21074r = false;
        }
    }

    public final MenuItem add(int i6) {
        return a(0, 0, 0, this.f21059b.getString(i6));
    }

    public final SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, (CharSequence) this.f21059b.getString(i6));
    }

    public final MenuItem add(int i6, int i9, int i10, CharSequence charSequence) {
        return a(i6, i9, i10, charSequence);
    }

    public SubMenu addSubMenu(int i6, int i9, int i10, CharSequence charSequence) {
        m a3 = a(i6, i9, i10, charSequence);
        C c9 = new C(this.f21058a, this, a3);
        a3.f21099o = c9;
        c9.setHeaderTitle(a3.f21090e);
        return c9;
    }

    public final MenuItem add(int i6, int i9, int i10, int i11) {
        return a(i6, i9, i10, this.f21059b.getString(i11));
    }

    public final SubMenu addSubMenu(int i6, int i9, int i10, int i11) {
        return addSubMenu(i6, i9, i10, (CharSequence) this.f21059b.getString(i11));
    }

    public k k() {
        return this;
    }
}
