package p;

import H0.w0;
import I2.C0075g;
import K.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.vectordrawable.graphics.drawable.p;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import u.g;
import u.i;
import u.j;

public final class D0 {

    /* renamed from: h  reason: collision with root package name */
    public static final PorterDuff.Mode f21657h = PorterDuff.Mode.SRC_IN;

    /* renamed from: i  reason: collision with root package name */
    public static D0 f21658i;
    public static final B0 j = new w0(6);

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f21659a;

    /* renamed from: b  reason: collision with root package name */
    public i f21660b;

    /* renamed from: c  reason: collision with root package name */
    public j f21661c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakHashMap f21662d = new WeakHashMap(0);

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f21663e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21664f;

    /* renamed from: g  reason: collision with root package name */
    public C0075g f21665g;

    public static synchronized D0 d() {
        D0 d02;
        synchronized (D0.class) {
            try {
                if (f21658i == null) {
                    D0 d03 = new D0();
                    f21658i = d03;
                    j(d03);
                }
                d02 = f21658i;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return d02;
    }

    public static synchronized PorterDuffColorFilter h(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (D0.class) {
            B0 b02 = j;
            b02.getClass();
            int i9 = (31 + i6) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) b02.g(Integer.valueOf(mode.hashCode() + i9));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i6, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) b02.k(Integer.valueOf(mode.hashCode() + i9), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(D0 d02) {
        if (Build.VERSION.SDK_INT < 24) {
            d02.a("vector", new C0(3));
            d02.a("animated-vector", new C0(2));
            d02.a("animated-selector", new C0(1));
            d02.a("drawable", new C0(0));
        }
    }

    public final void a(String str, C0 c02) {
        if (this.f21660b == null) {
            this.f21660b = new i(0);
        }
        this.f21660b.put(str, c02);
    }

    public final synchronized void b(Context context, long j5, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                g gVar = (g) this.f21662d.get(context);
                if (gVar == null) {
                    gVar = new g();
                    this.f21662d.put(context, gVar);
                }
                gVar.h(j5, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final Drawable c(Context context, int i6) {
        if (this.f21663e == null) {
            this.f21663e = new TypedValue();
        }
        TypedValue typedValue = this.f21663e;
        context.getResources().getValue(i6, typedValue, true);
        long j5 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable e9 = e(context, j5);
        if (e9 != null) {
            return e9;
        }
        LayerDrawable layerDrawable = null;
        if (this.f21665g != null) {
            if (i6 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, 2131165266)});
            } else if (i6 == R.drawable.abc_ratingbar_material) {
                layerDrawable = C0075g.k(this, context, R.dimen.abc_star_big);
            } else if (i6 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C0075g.k(this, context, R.dimen.abc_star_medium);
            } else if (i6 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C0075g.k(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j5, layerDrawable);
        }
        return layerDrawable;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        r5 = r0.f23402c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.drawable.Drawable e(android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap r0 = r3.f21662d     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0028 }
            u.g r0 = (u.g) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.d(r5)     // Catch:{ all -> 0x0028 }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0041
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002a
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable r4 = r2.newDrawable(r4)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)
            return r4
        L_0x0028:
            r4 = move-exception
            goto L_0x0043
        L_0x002a:
            long[] r4 = r0.f23401b     // Catch:{ all -> 0x0028 }
            int r2 = r0.f23403d     // Catch:{ all -> 0x0028 }
            int r4 = v.C1781a.b(r4, r2, r5)     // Catch:{ all -> 0x0028 }
            if (r4 < 0) goto L_0x0041
            java.lang.Object[] r5 = r0.f23402c     // Catch:{ all -> 0x0028 }
            r6 = r5[r4]     // Catch:{ all -> 0x0028 }
            java.lang.Object r2 = u.h.f23404a     // Catch:{ all -> 0x0028 }
            if (r6 == r2) goto L_0x0041
            r5[r4] = r2     // Catch:{ all -> 0x0028 }
            r4 = 1
            r0.f23400a = r4     // Catch:{ all -> 0x0028 }
        L_0x0041:
            monitor-exit(r3)
            return r1
        L_0x0043:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p.D0.e(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable f(Context context, int i6) {
        return g(context, i6, false);
    }

    public final synchronized Drawable g(Context context, int i6, boolean z9) {
        Drawable k2;
        try {
            if (!this.f21664f) {
                this.f21664f = true;
                Drawable f9 = f(context, R.drawable.abc_vector_test);
                if (f9 == null || (!(f9 instanceof p) && !"android.graphics.drawable.VectorDrawable".equals(f9.getClass().getName()))) {
                    this.f21664f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            k2 = k(context, i6);
            if (k2 == null) {
                k2 = c(context, i6);
            }
            if (k2 == null) {
                k2 = e.e(context, i6);
            }
            if (k2 != null) {
                k2 = n(context, i6, z9, k2);
            }
            if (k2 != null) {
                C1524f0.a(k2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k2;
    }

    public final synchronized ColorStateList i(Context context, int i6) {
        ColorStateList colorStateList;
        j jVar;
        WeakHashMap weakHashMap = this.f21659a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap == null || (jVar = (j) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            colorStateList = (ColorStateList) jVar.c(i6);
        }
        if (colorStateList == null) {
            C0075g gVar = this.f21665g;
            if (gVar != null) {
                colorStateList2 = gVar.m(context, i6);
            }
            if (colorStateList2 != null) {
                if (this.f21659a == null) {
                    this.f21659a = new WeakHashMap();
                }
                j jVar2 = (j) this.f21659a.get(context);
                if (jVar2 == null) {
                    jVar2 = new j();
                    this.f21659a.put(context, jVar2);
                }
                jVar2.a(i6, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079 A[Catch:{ Exception -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a2 A[Catch:{ Exception -> 0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable k(android.content.Context r11, int r12) {
        /*
            r10 = this;
            u.i r0 = r10.f21660b
            r1 = 0
            if (r0 == 0) goto L_0x00b2
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00b2
            u.j r0 = r10.f21661c
            java.lang.String r2 = "appcompat_skip_skip"
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r0.c(r12)
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L_0x0027
            if (r0 == 0) goto L_0x002f
            u.i r3 = r10.f21660b
            java.lang.Object r0 = r3.get(r0)
            if (r0 != 0) goto L_0x002f
        L_0x0027:
            return r1
        L_0x0028:
            u.j r0 = new u.j
            r0.<init>()
            r10.f21661c = r0
        L_0x002f:
            android.util.TypedValue r0 = r10.f21663e
            if (r0 != 0) goto L_0x003a
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r10.f21663e = r0
        L_0x003a:
            android.util.TypedValue r0 = r10.f21663e
            android.content.res.Resources r1 = r11.getResources()
            r3 = 1
            r1.getValue(r12, r0, r3)
            int r4 = r0.assetCookie
            long r4 = (long) r4
            r6 = 32
            long r4 = r4 << r6
            int r6 = r0.data
            long r6 = (long) r6
            long r4 = r4 | r6
            android.graphics.drawable.Drawable r6 = r10.e(r11, r4)
            if (r6 == 0) goto L_0x0055
            return r6
        L_0x0055:
            java.lang.CharSequence r7 = r0.string
            if (r7 == 0) goto L_0x00aa
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = ".xml"
            boolean r7 = r7.endsWith(r8)
            if (r7 == 0) goto L_0x00aa
            android.content.res.XmlResourceParser r1 = r1.getXml(r12)     // Catch:{ Exception -> 0x0095 }
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r1)     // Catch:{ Exception -> 0x0095 }
        L_0x006d:
            int r8 = r1.next()     // Catch:{ Exception -> 0x0095 }
            r9 = 2
            if (r8 == r9) goto L_0x0077
            if (r8 == r3) goto L_0x0077
            goto L_0x006d
        L_0x0077:
            if (r8 != r9) goto L_0x00a2
            java.lang.String r3 = r1.getName()     // Catch:{ Exception -> 0x0095 }
            u.j r8 = r10.f21661c     // Catch:{ Exception -> 0x0095 }
            r8.a(r12, r3)     // Catch:{ Exception -> 0x0095 }
            u.i r8 = r10.f21660b     // Catch:{ Exception -> 0x0095 }
            java.lang.Object r3 = r8.get(r3)     // Catch:{ Exception -> 0x0095 }
            p.C0 r3 = (p.C0) r3     // Catch:{ Exception -> 0x0095 }
            if (r3 == 0) goto L_0x0097
            android.content.res.Resources$Theme r8 = r11.getTheme()     // Catch:{ Exception -> 0x0095 }
            android.graphics.drawable.Drawable r6 = r3.a(r11, r1, r7, r8)     // Catch:{ Exception -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            goto L_0x00aa
        L_0x0097:
            if (r6 == 0) goto L_0x00aa
            int r0 = r0.changingConfigurations     // Catch:{ Exception -> 0x0095 }
            r6.setChangingConfigurations(r0)     // Catch:{ Exception -> 0x0095 }
            r10.b(r11, r4, r6)     // Catch:{ Exception -> 0x0095 }
            goto L_0x00aa
        L_0x00a2:
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0095 }
            java.lang.String r0 = "No start tag found"
            r11.<init>(r0)     // Catch:{ Exception -> 0x0095 }
            throw r11     // Catch:{ Exception -> 0x0095 }
        L_0x00aa:
            if (r6 != 0) goto L_0x00b1
            u.j r11 = r10.f21661c
            r11.a(r12, r2)
        L_0x00b1:
            return r6
        L_0x00b2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p.D0.k(android.content.Context, int):android.graphics.drawable.Drawable");
    }

    public final synchronized void l(Context context) {
        g gVar = (g) this.f21662d.get(context);
        if (gVar != null) {
            gVar.b();
        }
    }

    public final synchronized void m(C0075g gVar) {
        this.f21665g = gVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable n(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
        /*
            r7 = this;
            android.content.res.ColorStateList r0 = r7.i(r8, r9)
            r1 = 0
            if (r0 == 0) goto L_0x0025
            android.graphics.drawable.Drawable r8 = r11.mutate()
            android.graphics.drawable.Drawable r11 = com.bumptech.glide.d.H(r8)
            r11.setTintList(r0)
            I2.g r8 = r7.f21665g
            if (r8 != 0) goto L_0x0017
            goto L_0x001e
        L_0x0017:
            r8 = 2131165314(0x7f070082, float:1.7944842E38)
            if (r9 != r8) goto L_0x001e
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x001e:
            if (r1 == 0) goto L_0x010e
            r11.setTintMode(r1)
            goto L_0x010e
        L_0x0025:
            I2.g r0 = r7.f21665g
            if (r0 == 0) goto L_0x009b
            r0 = 2131165309(0x7f07007d, float:1.7944831E38)
            r2 = 16908301(0x102000d, float:2.3877265E-38)
            r3 = 16908303(0x102000f, float:2.387727E-38)
            r4 = 16908288(0x1020000, float:2.387723E-38)
            r5 = 2130903312(0x7f030110, float:1.7413438E38)
            r6 = 2130903314(0x7f030112, float:1.7413442E38)
            if (r9 != r0) goto L_0x0064
            r9 = r11
            android.graphics.drawable.LayerDrawable r9 = (android.graphics.drawable.LayerDrawable) r9
            android.graphics.drawable.Drawable r10 = r9.findDrawableByLayerId(r4)
            int r0 = p.S0.c(r8, r6)
            android.graphics.PorterDuff$Mode r1 = p.r.f21892b
            I2.C0075g.s(r10, r0, r1)
            android.graphics.drawable.Drawable r10 = r9.findDrawableByLayerId(r3)
            int r0 = p.S0.c(r8, r6)
            I2.C0075g.s(r10, r0, r1)
            android.graphics.drawable.Drawable r9 = r9.findDrawableByLayerId(r2)
            int r8 = p.S0.c(r8, r5)
            I2.C0075g.s(r9, r8, r1)
            goto L_0x010e
        L_0x0064:
            r0 = 2131165300(0x7f070074, float:1.7944813E38)
            if (r9 == r0) goto L_0x0073
            r0 = 2131165299(0x7f070073, float:1.7944811E38)
            if (r9 == r0) goto L_0x0073
            r0 = 2131165301(0x7f070075, float:1.7944815E38)
            if (r9 != r0) goto L_0x009b
        L_0x0073:
            r9 = r11
            android.graphics.drawable.LayerDrawable r9 = (android.graphics.drawable.LayerDrawable) r9
            android.graphics.drawable.Drawable r10 = r9.findDrawableByLayerId(r4)
            int r0 = p.S0.b(r8, r6)
            android.graphics.PorterDuff$Mode r1 = p.r.f21892b
            I2.C0075g.s(r10, r0, r1)
            android.graphics.drawable.Drawable r10 = r9.findDrawableByLayerId(r3)
            int r0 = p.S0.c(r8, r5)
            I2.C0075g.s(r10, r0, r1)
            android.graphics.drawable.Drawable r9 = r9.findDrawableByLayerId(r2)
            int r8 = p.S0.c(r8, r5)
            I2.C0075g.s(r9, r8, r1)
            goto L_0x010e
        L_0x009b:
            I2.g r0 = r7.f21665g
            r2 = 0
            if (r0 == 0) goto L_0x0109
            android.graphics.PorterDuff$Mode r3 = p.r.f21892b
            java.lang.Object r4 = r0.f2499a
            int[] r4 = (int[]) r4
            boolean r4 = I2.C0075g.d(r4, r9)
            r5 = 1
            r6 = -1
            if (r4 == 0) goto L_0x00b4
            r9 = 2130903314(0x7f030112, float:1.7413442E38)
        L_0x00b1:
            r0 = -1
        L_0x00b2:
            r4 = 1
            goto L_0x00f2
        L_0x00b4:
            java.lang.Object r4 = r0.f2501c
            int[] r4 = (int[]) r4
            boolean r4 = I2.C0075g.d(r4, r9)
            if (r4 == 0) goto L_0x00c2
            r9 = 2130903312(0x7f030110, float:1.7413438E38)
            goto L_0x00b1
        L_0x00c2:
            java.lang.Object r0 = r0.f2502d
            int[] r0 = (int[]) r0
            boolean r0 = I2.C0075g.d(r0, r9)
            r4 = 16842801(0x1010031, float:2.3693695E-38)
            if (r0 == 0) goto L_0x00d5
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x00d1:
            r9 = 16842801(0x1010031, float:2.3693695E-38)
            goto L_0x00b1
        L_0x00d5:
            r0 = 2131165286(0x7f070066, float:1.7944785E38)
            if (r9 != r0) goto L_0x00e9
            r9 = 1109603123(0x42233333, float:40.8)
            int r9 = java.lang.Math.round(r9)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            r0 = r9
            r9 = 16842800(0x1010030, float:2.3693693E-38)
            goto L_0x00b2
        L_0x00e9:
            r0 = 2131165268(0x7f070054, float:1.7944748E38)
            if (r9 != r0) goto L_0x00ef
            goto L_0x00d1
        L_0x00ef:
            r9 = 0
            r0 = -1
            r4 = 0
        L_0x00f2:
            if (r4 == 0) goto L_0x0109
            android.graphics.drawable.Drawable r2 = r11.mutate()
            int r8 = p.S0.c(r8, r9)
            android.graphics.PorterDuffColorFilter r8 = p.r.c(r8, r3)
            r2.setColorFilter(r8)
            if (r0 == r6) goto L_0x0108
            r2.setAlpha(r0)
        L_0x0108:
            r2 = 1
        L_0x0109:
            if (r2 != 0) goto L_0x010e
            if (r10 == 0) goto L_0x010e
            r11 = r1
        L_0x010e:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p.D0.n(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
