package k;

import B8.g;
import N.d;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: k.e  reason: case insensitive filesystem */
public final class C1316e extends C1317f implements d {

    /* renamed from: n  reason: collision with root package name */
    public C1313b f19834n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f19835o;

    /* renamed from: p  reason: collision with root package name */
    public C1313b f19836p;

    /* renamed from: q  reason: collision with root package name */
    public g f19837q;

    /* renamed from: r  reason: collision with root package name */
    public int f19838r = -1;

    /* renamed from: s  reason: collision with root package name */
    public int f19839s = -1;

    /* renamed from: t  reason: collision with root package name */
    public boolean f19840t;

    public C1316e(C1313b bVar, Resources resources) {
        this.f19846e = 255;
        this.f19848g = -1;
        d(new C1313b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: androidx.vectordrawable.graphics.drawable.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v19, resolved type: android.graphics.drawable.Drawable} */
    /* JADX WARNING: type inference failed for: r13v7, types: [android.graphics.drawable.Drawable] */
    /* JADX WARNING: type inference failed for: r13v16 */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x026e, code lost:
        return r4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k.C1316e e(android.content.Context r23, android.content.res.Resources r24, android.content.res.XmlResourceParser r25, android.util.AttributeSet r26, android.content.res.Resources.Theme r27) {
        /*
            r0 = r23
            r1 = r24
            r2 = r26
            r3 = r27
            java.lang.String r4 = r25.getName()
            java.lang.String r5 = "animated-selector"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x026f
            k.e r4 = new k.e
            r5 = 0
            r4.<init>(r5, r5)
            int[] r6 = l.C1381b.f20332a
            android.content.res.TypedArray r6 = L.b.g(r1, r3, r2, r6)
            r7 = 1
            boolean r8 = r6.getBoolean(r7, r7)
            r4.setVisible(r8, r7)
            k.b r8 = r4.f19836p
            int r9 = r8.f19808d
            int r10 = l.C1380a.b(r6)
            r9 = r9 | r10
            r8.f19808d = r9
            boolean r9 = r8.f19813i
            r10 = 2
            boolean r9 = r6.getBoolean(r10, r9)
            r8.f19813i = r9
            boolean r9 = r8.f19815l
            r11 = 3
            boolean r9 = r6.getBoolean(r11, r9)
            r8.f19815l = r9
            int r9 = r8.f19827y
            r12 = 4
            int r9 = r6.getInt(r12, r9)
            r8.f19827y = r9
            r9 = 5
            int r13 = r8.f19828z
            int r9 = r6.getInt(r9, r13)
            r8.f19828z = r9
            boolean r8 = r8.f19826w
            r9 = 0
            boolean r8 = r6.getBoolean(r9, r8)
            r4.setDither(r8)
            k.b r8 = r4.f19842a
            if (r1 == 0) goto L_0x007c
            r8.f19806b = r1
            android.util.DisplayMetrics r13 = r24.getDisplayMetrics()
            int r13 = r13.densityDpi
            if (r13 != 0) goto L_0x0071
            r13 = 160(0xa0, float:2.24E-43)
        L_0x0071:
            int r14 = r8.f19807c
            r8.f19807c = r13
            if (r14 == r13) goto L_0x007f
            r8.f19816m = r9
            r8.j = r9
            goto L_0x007f
        L_0x007c:
            r8.getClass()
        L_0x007f:
            r6.recycle()
            int r6 = r25.getDepth()
            int r6 = r6 + r7
        L_0x0087:
            int r8 = r25.next()
            if (r8 == r7) goto L_0x0267
            int r13 = r25.getDepth()
            if (r13 >= r6) goto L_0x0095
            if (r8 == r11) goto L_0x0267
        L_0x0095:
            if (r8 == r10) goto L_0x0098
            goto L_0x0087
        L_0x0098:
            if (r13 <= r6) goto L_0x009b
            goto L_0x0087
        L_0x009b:
            java.lang.String r8 = r25.getName()
            java.lang.String r13 = "item"
            boolean r8 = r8.equals(r13)
            r13 = -1
            if (r8 == 0) goto L_0x0172
            int[] r8 = l.C1381b.f20333b
            android.content.res.TypedArray r8 = L.b.g(r1, r3, r2, r8)
            int r14 = r8.getResourceId(r9, r9)
            int r13 = r8.getResourceId(r7, r13)
            if (r13 <= 0) goto L_0x00c1
            p.D0 r15 = p.D0.d()
            android.graphics.drawable.Drawable r13 = r15.f(r0, r13)
            goto L_0x00c2
        L_0x00c1:
            r13 = r5
        L_0x00c2:
            r8.recycle()
            int r8 = r26.getAttributeCount()
            int[] r15 = new int[r8]
            r5 = 0
            r11 = 0
        L_0x00cd:
            if (r5 >= r8) goto L_0x00f1
            int r7 = r2.getAttributeNameResource(r5)
            if (r7 == 0) goto L_0x00ec
            r10 = 16842960(0x10100d0, float:2.369414E-38)
            if (r7 == r10) goto L_0x00ec
            r10 = 16843161(0x1010199, float:2.3694704E-38)
            if (r7 == r10) goto L_0x00ec
            int r10 = r11 + 1
            boolean r17 = r2.getAttributeBooleanValue(r5, r9)
            if (r17 == 0) goto L_0x00e8
            goto L_0x00e9
        L_0x00e8:
            int r7 = -r7
        L_0x00e9:
            r15[r11] = r7
            r11 = r10
        L_0x00ec:
            int r5 = r5 + 1
            r7 = 1
            r10 = 2
            goto L_0x00cd
        L_0x00f1:
            int[] r5 = android.util.StateSet.trimStateSet(r15, r11)
            java.lang.String r7 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r13 != 0) goto L_0x013c
        L_0x00f9:
            int r8 = r25.next()
            if (r8 != r12) goto L_0x0100
            goto L_0x00f9
        L_0x0100:
            r10 = 2
            if (r8 != r10) goto L_0x0121
            java.lang.String r8 = r25.getName()
            java.lang.String r10 = "vector"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x011a
            androidx.vectordrawable.graphics.drawable.p r13 = new androidx.vectordrawable.graphics.drawable.p
            r13.<init>()
            r8 = r25
            r13.inflate(r1, r8, r2, r3)
            goto L_0x013e
        L_0x011a:
            r8 = r25
            android.graphics.drawable.Drawable r13 = l.C1380a.a(r24, r25, r26, r27)
            goto L_0x013e
        L_0x0121:
            r8 = r25
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x013c:
            r8 = r25
        L_0x013e:
            if (r13 == 0) goto L_0x0159
            k.b r7 = r4.f19836p
            int r10 = r7.a(r13)
            int[][] r11 = r7.f19802H
            r11[r10] = r5
            u.j r5 = r7.f19804J
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
            r5.d(r10, r7)
        L_0x0153:
            r5 = 0
            r7 = 1
            r10 = 2
            r11 = 3
            goto L_0x0087
        L_0x0159:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0172:
            r8 = r25
            java.lang.String r5 = r25.getName()
            java.lang.String r7 = "transition"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L_0x0153
            int[] r5 = l.C1381b.f20334c
            android.content.res.TypedArray r5 = L.b.g(r1, r3, r2, r5)
            r7 = 2
            int r10 = r5.getResourceId(r7, r13)
            r7 = 1
            int r11 = r5.getResourceId(r7, r13)
            int r14 = r5.getResourceId(r9, r13)
            if (r14 <= 0) goto L_0x01a0
            p.D0 r15 = p.D0.d()
            android.graphics.drawable.Drawable r14 = r15.f(r0, r14)
        L_0x019e:
            r15 = 3
            goto L_0x01a2
        L_0x01a0:
            r14 = 0
            goto L_0x019e
        L_0x01a2:
            boolean r16 = r5.getBoolean(r15, r9)
            r5.recycle()
            java.lang.String r5 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"
            if (r14 != 0) goto L_0x01e6
        L_0x01ad:
            int r14 = r25.next()
            if (r14 != r12) goto L_0x01b4
            goto L_0x01ad
        L_0x01b4:
            r7 = 2
            if (r14 != r7) goto L_0x01cd
            java.lang.String r14 = r25.getName()
            java.lang.String r7 = "animated-vector"
            boolean r7 = r14.equals(r7)
            if (r7 == 0) goto L_0x01c8
            androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat r14 = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.b(r23, r24, r25, r26, r27)
            goto L_0x01e6
        L_0x01c8:
            android.graphics.drawable.Drawable r14 = l.C1380a.a(r24, r25, r26, r27)
            goto L_0x01e6
        L_0x01cd:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01e6:
            if (r14 == 0) goto L_0x024e
            if (r10 == r13) goto L_0x0233
            if (r11 == r13) goto L_0x0233
            k.b r5 = r4.f19836p
            int r7 = r5.a(r14)
            long r13 = (long) r10
            r10 = 32
            long r17 = r13 << r10
            r19 = r13
            long r12 = (long) r11
            long r9 = r17 | r12
            if (r16 == 0) goto L_0x0204
            r17 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L_0x0206
        L_0x0204:
            r17 = 0
        L_0x0206:
            u.g r11 = r5.f19803I
            long r14 = (long) r7
            long r21 = r14 | r17
            java.lang.Long r7 = java.lang.Long.valueOf(r21)
            r11.a(r9, r7)
            if (r16 == 0) goto L_0x022b
            r7 = 32
            long r9 = r12 << r7
            long r9 = r9 | r19
            u.g r5 = r5.f19803I
            r11 = 4294967296(0x100000000, double:2.121995791E-314)
            long r11 = r11 | r14
            long r11 = r11 | r17
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
            r5.a(r9, r7)
        L_0x022b:
            r5 = 0
            r7 = 1
            r9 = 0
            r10 = 2
            r11 = 3
            r12 = 4
            goto L_0x0087
        L_0x0233:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <transition> tag requires 'fromId' & 'toId' attributes"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x024e:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0267:
            int[] r0 = r4.getState()
            r4.onStateChange(r0)
            return r4
        L_0x026f:
            r8 = r25
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r25.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid animated-selector tag "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C1316e.e(android.content.Context, android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, android.content.res.Resources$Theme):k.e");
    }

    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    public final void d(C1313b bVar) {
        this.f19842a = bVar;
        int i6 = this.f19848g;
        if (i6 >= 0) {
            Drawable d9 = bVar.d(i6);
            this.f19844c = d9;
            if (d9 != null) {
                b(d9);
            }
        }
        this.f19845d = null;
        this.f19834n = bVar;
        this.f19836p = bVar;
    }

    public final Drawable f() {
        if (!this.f19835o) {
            super.mutate();
            C1313b bVar = this.f19834n;
            bVar.f19803I = bVar.f19803I.clone();
            bVar.f19804J = bVar.f19804J.clone();
            this.f19835o = true;
        }
        return this;
    }

    public final boolean isStateful() {
        return true;
    }

    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f19837q;
        if (gVar != null) {
            gVar.w();
            this.f19837q = null;
            c(this.f19838r);
            this.f19838r = -1;
            this.f19839s = -1;
        }
    }

    public final Drawable mutate() {
        if (!this.f19840t) {
            f();
            C1313b bVar = this.f19836p;
            bVar.f19803I = bVar.f19803I.clone();
            bVar.f19804J = bVar.f19804J.clone();
            this.f19840t = true;
        }
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d1, code lost:
        if (c(r1) != false) goto L_0x00d3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onStateChange(int[] r14) {
        /*
            r13 = this;
            k.b r0 = r13.f19836p
            int r1 = r0.f(r14)
            if (r1 < 0) goto L_0x0009
            goto L_0x000f
        L_0x0009:
            int[] r1 = android.util.StateSet.WILD_CARD
            int r1 = r0.f(r1)
        L_0x000f:
            int r0 = r13.f19848g
            r2 = 0
            if (r1 == r0) goto L_0x00d4
            B8.g r3 = r13.f19837q
            r4 = 1
            if (r3 == 0) goto L_0x0039
            int r0 = r13.f19838r
            if (r1 != r0) goto L_0x001f
            goto L_0x00d3
        L_0x001f:
            int r0 = r13.f19839s
            if (r1 != r0) goto L_0x0034
            boolean r0 = r3.c()
            if (r0 == 0) goto L_0x0034
            r3.r()
            int r0 = r13.f19839s
            r13.f19838r = r0
            r13.f19839s = r1
            goto L_0x00d3
        L_0x0034:
            int r0 = r13.f19838r
            r3.w()
        L_0x0039:
            r3 = 0
            r13.f19837q = r3
            r3 = -1
            r13.f19839s = r3
            r13.f19838r = r3
            k.b r3 = r13.f19836p
            int r5 = r3.e(r0)
            int r6 = r3.e(r1)
            if (r6 == 0) goto L_0x00cd
            if (r5 != 0) goto L_0x0051
            goto L_0x00cd
        L_0x0051:
            long r7 = (long) r5
            r5 = 32
            long r7 = r7 << r5
            long r5 = (long) r6
            long r5 = r5 | r7
            u.g r7 = r3.f19803I
            java.lang.Object r7 = r7.e(r5)
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            int r8 = (int) r7
            if (r8 >= 0) goto L_0x0067
            goto L_0x00cd
        L_0x0067:
            u.g r7 = r3.f19803I
            java.lang.Object r7 = r7.e(r5)
            java.lang.Long r7 = (java.lang.Long) r7
            long r9 = r7.longValue()
            r11 = 8589934592(0x200000000, double:4.243991582E-314)
            long r9 = r9 & r11
            r11 = 0
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 == 0) goto L_0x0081
            r7 = 1
            goto L_0x0082
        L_0x0081:
            r7 = 0
        L_0x0082:
            r13.c(r8)
            android.graphics.drawable.Drawable r8 = r13.f19844c
            boolean r9 = r8 instanceof android.graphics.drawable.AnimationDrawable
            if (r9 == 0) goto L_0x00aa
            u.g r3 = r3.f19803I
            java.lang.Object r3 = r3.e(r5)
            java.lang.Long r3 = (java.lang.Long) r3
            long r5 = r3.longValue()
            r9 = 4294967296(0x100000000, double:2.121995791E-314)
            long r5 = r5 & r9
            int r3 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r3 == 0) goto L_0x00a2
            r2 = 1
        L_0x00a2:
            k.c r3 = new k.c
            android.graphics.drawable.AnimationDrawable r8 = (android.graphics.drawable.AnimationDrawable) r8
            r3.<init>(r8, r2, r7)
            goto L_0x00c3
        L_0x00aa:
            boolean r3 = r8 instanceof androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
            if (r3 == 0) goto L_0x00b7
            k.a r3 = new k.a
            androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat r8 = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) r8
            r2 = 1
            r3.<init>(r8, r2)
            goto L_0x00c3
        L_0x00b7:
            boolean r3 = r8 instanceof android.graphics.drawable.Animatable
            if (r3 == 0) goto L_0x00cd
            k.a r3 = new k.a
            android.graphics.drawable.Animatable r8 = (android.graphics.drawable.Animatable) r8
            r2 = 0
            r3.<init>(r8, r2)
        L_0x00c3:
            r3.v()
            r13.f19837q = r3
            r13.f19839s = r0
            r13.f19838r = r1
            goto L_0x00d3
        L_0x00cd:
            boolean r0 = r13.c(r1)
            if (r0 == 0) goto L_0x00d4
        L_0x00d3:
            r2 = 1
        L_0x00d4:
            android.graphics.drawable.Drawable r0 = r13.f19844c
            if (r0 == 0) goto L_0x00dd
            boolean r14 = r0.setState(r14)
            r2 = r2 | r14
        L_0x00dd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C1316e.onStateChange(int[]):boolean");
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        g gVar = this.f19837q;
        if (gVar != null && (visible || z10)) {
            if (z9) {
                gVar.v();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
