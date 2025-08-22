package n;

import K.c;
import O.a;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.support.v4.media.session.h;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import o.m;
import o.n;
import o.r;

/* renamed from: n.g  reason: case insensitive filesystem */
public final class C1430g {

    /* renamed from: A  reason: collision with root package name */
    public CharSequence f20692A;

    /* renamed from: B  reason: collision with root package name */
    public CharSequence f20693B;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f20694C = null;

    /* renamed from: D  reason: collision with root package name */
    public PorterDuff.Mode f20695D = null;

    /* renamed from: E  reason: collision with root package name */
    public final /* synthetic */ h f20696E;

    /* renamed from: a  reason: collision with root package name */
    public final Menu f20697a;

    /* renamed from: b  reason: collision with root package name */
    public int f20698b;

    /* renamed from: c  reason: collision with root package name */
    public int f20699c;

    /* renamed from: d  reason: collision with root package name */
    public int f20700d;

    /* renamed from: e  reason: collision with root package name */
    public int f20701e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f20702f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f20703g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f20704h;

    /* renamed from: i  reason: collision with root package name */
    public int f20705i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f20706k;

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f20707l;

    /* renamed from: m  reason: collision with root package name */
    public int f20708m;

    /* renamed from: n  reason: collision with root package name */
    public char f20709n;

    /* renamed from: o  reason: collision with root package name */
    public int f20710o;

    /* renamed from: p  reason: collision with root package name */
    public char f20711p;

    /* renamed from: q  reason: collision with root package name */
    public int f20712q;

    /* renamed from: r  reason: collision with root package name */
    public int f20713r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f20714s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f20715t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f20716u;

    /* renamed from: v  reason: collision with root package name */
    public int f20717v;

    /* renamed from: w  reason: collision with root package name */
    public int f20718w;
    public String x;

    /* renamed from: y  reason: collision with root package name */
    public String f20719y;

    /* renamed from: z  reason: collision with root package name */
    public n f20720z;

    public C1430g(h hVar, Menu menu) {
        this.f20696E = hVar;
        this.f20697a = menu;
        this.f20698b = 0;
        this.f20699c = 0;
        this.f20700d = 0;
        this.f20701e = 0;
        this.f20702f = true;
        this.f20703g = true;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f20696E.f20725c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v30, types: [android.view.MenuItem$OnMenuItemClickListener, n.f, java.lang.Object] */
    public final void b(MenuItem menuItem) {
        boolean z9;
        MenuItem enabled = menuItem.setChecked(this.f20714s).setVisible(this.f20715t).setEnabled(this.f20716u);
        boolean z10 = false;
        if (this.f20713r >= 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        enabled.setCheckable(z9).setTitleCondensed(this.f20707l).setIcon(this.f20708m);
        int i6 = this.f20717v;
        if (i6 >= 0) {
            menuItem.setShowAsAction(i6);
        }
        String str = this.f20719y;
        h hVar = this.f20696E;
        if (str != null) {
            if (!hVar.f20725c.isRestricted()) {
                if (hVar.f20726d == null) {
                    hVar.f20726d = h.a(hVar.f20725c);
                }
                Object obj = hVar.f20726d;
                String str2 = this.f20719y;
                ? obj2 = new Object();
                obj2.f20690a = obj;
                Class<?> cls = obj.getClass();
                try {
                    obj2.f20691b = cls.getMethod(str2, C1429f.f20689c);
                    menuItem.setOnMenuItemClickListener(obj2);
                } catch (Exception e9) {
                    StringBuilder s3 = h.s("Couldn't resolve menu item onClick handler ", str2, " in class ");
                    s3.append(cls.getName());
                    InflateException inflateException = new InflateException(s3.toString());
                    inflateException.initCause(e9);
                    throw inflateException;
                }
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.f20713r >= 2) {
            if (menuItem instanceof m) {
                ((m) menuItem).g(true);
            } else if (menuItem instanceof r) {
                r rVar = (r) menuItem;
                try {
                    Method method = rVar.f21119d;
                    a aVar = rVar.f21118c;
                    if (method == null) {
                        rVar.f21119d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
                    }
                    rVar.f21119d.invoke(aVar, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, h.f20721e, hVar.f20723a));
            z10 = true;
        }
        int i9 = this.f20718w;
        if (i9 > 0 && !z10) {
            menuItem.setActionView(i9);
        }
        n nVar = this.f20720z;
        if (nVar != null && (menuItem instanceof a)) {
            ((a) menuItem).b(nVar);
        }
        CharSequence charSequence = this.f20692A;
        boolean z11 = menuItem instanceof a;
        if (z11) {
            ((a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c.o(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f20693B;
        if (z11) {
            ((a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c.s(menuItem, charSequence2);
        }
        char c9 = this.f20709n;
        int i10 = this.f20710o;
        if (z11) {
            ((a) menuItem).setAlphabeticShortcut(c9, i10);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c.l(menuItem, c9, i10);
        }
        char c10 = this.f20711p;
        int i11 = this.f20712q;
        if (z11) {
            ((a) menuItem).setNumericShortcut(c10, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c.r(menuItem, c10, i11);
        }
        PorterDuff.Mode mode = this.f20695D;
        if (mode != null) {
            if (z11) {
                ((a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                c.q(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f20694C;
        if (colorStateList == null) {
            return;
        }
        if (z11) {
            ((a) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            c.p(menuItem, colorStateList);
        }
    }
}
