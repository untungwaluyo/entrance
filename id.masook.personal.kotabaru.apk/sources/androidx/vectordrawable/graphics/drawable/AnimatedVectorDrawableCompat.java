package androidx.vectordrawable.graphics.drawable;

import G3.f;
import U1.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class AnimatedVectorDrawableCompat extends g implements Animatable {

    /* renamed from: b  reason: collision with root package name */
    public final d f7814b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f7815c;

    /* renamed from: d  reason: collision with root package name */
    public f f7816d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f7817e;

    /* renamed from: f  reason: collision with root package name */
    public final c f7818f;

    /* JADX WARNING: type inference failed for: r2v1, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.d] */
    public AnimatedVectorDrawableCompat(Context context) {
        this.f7816d = null;
        this.f7817e = null;
        this.f7818f = new c(this);
        this.f7815c = context;
        this.f7814b = new Drawable.ConstantState();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045 A[Catch:{ IOException | XmlPullParserException -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0052 A[Catch:{ IOException | XmlPullParserException -> 0x005a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat a(android.content.Context r4, int r5) {
        /*
            r0 = 1
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 24
            if (r1 < r2) goto L_0x002d
            androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat r1 = new androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
            r1.<init>(r4)
            android.content.res.Resources r2 = r4.getResources()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            java.lang.ThreadLocal r3 = L.l.f3655a
            android.graphics.drawable.Drawable r4 = r2.getDrawable(r5, r4)
            r1.f7839a = r4
            androidx.vectordrawable.graphics.drawable.c r5 = r1.f7818f
            r4.setCallback(r5)
            U1.b r4 = new U1.b
            android.graphics.drawable.Drawable r5 = r1.f7839a
            android.graphics.drawable.Drawable$ConstantState r5 = r5.getConstantState()
            r4.<init>(r5, r0)
            return r1
        L_0x002d:
            android.content.res.Resources r1 = r4.getResources()
            android.content.res.XmlResourceParser r5 = r1.getXml(r5)     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r5)     // Catch:{ IOException | XmlPullParserException -> 0x005a }
        L_0x0039:
            int r2 = r5.next()     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            r3 = 2
            if (r2 == r3) goto L_0x0043
            if (r2 == r0) goto L_0x0043
            goto L_0x0039
        L_0x0043:
            if (r2 != r3) goto L_0x0052
            android.content.res.Resources r0 = r4.getResources()     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            android.content.res.Resources$Theme r2 = r4.getTheme()     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat r4 = b(r4, r0, r5, r1, r2)     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            return r4
        L_0x0052:
            org.xmlpull.v1.XmlPullParserException r4 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            java.lang.String r5 = "No start tag found"
            r4.<init>(r5)     // Catch:{ IOException | XmlPullParserException -> 0x005a }
            throw r4     // Catch:{ IOException | XmlPullParserException -> 0x005a }
        L_0x005a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.a(android.content.Context, int):androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
    }

    public static AnimatedVectorDrawableCompat b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    public void c(Animatable2Compat$AnimationCallback animatable2Compat$AnimationCallback) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).registerAnimationCallback(animatable2Compat$AnimationCallback.getPlatformCallback());
        } else if (animatable2Compat$AnimationCallback != null) {
            if (this.f7817e == null) {
                this.f7817e = new ArrayList();
            }
            if (!this.f7817e.contains(animatable2Compat$AnimationCallback)) {
                this.f7817e.add(animatable2Compat$AnimationCallback);
                if (this.f7816d == null) {
                    this.f7816d = new f((Object) this, 7);
                }
                this.f7814b.f7833b.addListener(this.f7816d);
            }
        }
    }

    public boolean canApplyTheme() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public boolean d(Animatable2Compat$AnimationCallback animatable2Compat$AnimationCallback) {
        f fVar;
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            boolean unused = ((AnimatedVectorDrawable) drawable).unregisterAnimationCallback(animatable2Compat$AnimationCallback.getPlatformCallback());
        }
        ArrayList arrayList = this.f7817e;
        if (arrayList == null || animatable2Compat$AnimationCallback == null) {
            return false;
        }
        boolean remove = arrayList.remove(animatable2Compat$AnimationCallback);
        if (this.f7817e.size() == 0 && (fVar = this.f7816d) != null) {
            this.f7814b.f7833b.removeListener(fVar);
            this.f7816d = null;
        }
        return remove;
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f7814b;
        dVar.f7832a.draw(canvas);
        if (dVar.f7833b.isStarted()) {
            invalidateSelf();
        }
    }

    public int getAlpha() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f7814b.f7832a.getAlpha();
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f7814b.getClass();
        return changingConfigurations;
    }

    public ColorFilter getColorFilter() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.f7814b.f7832a.getColorFilter();
    }

    public Drawable.ConstantState getConstantState() {
        if (this.f7839a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new b(this.f7839a.getConstantState(), 1);
    }

    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f7814b.f7832a.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f7814b.f7832a.getIntrinsicWidth();
    }

    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    public int getOpacity() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f7814b.f7832a.getOpacity();
    }

    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX WARNING: type inference failed for: r13v0, types: [android.graphics.drawable.Drawable$Callback, android.content.res.XmlResourceParser] */
    /* JADX WARNING: type inference failed for: r12v8, types: [u.i, u.e] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007c A[Catch:{ IOException | XmlPullParserException -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0085 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void inflate(android.content.res.Resources r22, org.xmlpull.v1.XmlPullParser r23, android.util.AttributeSet r24, android.content.res.Resources.Theme r25) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r24
            r3 = r25
            android.graphics.drawable.Drawable r4 = r1.f7839a
            if (r4 == 0) goto L_0x0012
            r5 = r23
            r4.inflate(r0, r5, r2, r3)
            return
        L_0x0012:
            r5 = r23
            int r4 = r23.getEventType()
            int r6 = r23.getDepth()
            r7 = 1
            int r6 = r6 + r7
        L_0x001e:
            androidx.vectordrawable.graphics.drawable.d r8 = r1.f7814b
            if (r4 == r7) goto L_0x0163
            int r9 = r23.getDepth()
            if (r9 >= r6) goto L_0x002b
            r9 = 3
            if (r4 == r9) goto L_0x0163
        L_0x002b:
            r9 = 2
            if (r4 != r9) goto L_0x015d
            java.lang.String r4 = r23.getName()
            java.lang.String r10 = "animated-vector"
            boolean r10 = r10.equals(r4)
            r11 = 0
            r12 = 24
            r13 = 0
            if (r10 == 0) goto L_0x00a3
            int[] r4 = androidx.vectordrawable.graphics.drawable.a.f7823e
            android.content.res.TypedArray r4 = L.b.g(r0, r3, r2, r4)
            int r10 = r4.getResourceId(r11, r11)
            if (r10 == 0) goto L_0x009e
            android.graphics.PorterDuff$Mode r14 = androidx.vectordrawable.graphics.drawable.p.j
            int r14 = android.os.Build.VERSION.SDK_INT
            if (r14 < r12) goto L_0x0069
            androidx.vectordrawable.graphics.drawable.p r9 = new androidx.vectordrawable.graphics.drawable.p
            r9.<init>()
            java.lang.ThreadLocal r12 = L.l.f3655a
            android.graphics.drawable.Drawable r10 = r0.getDrawable(r10, r3)
            r9.f7839a = r10
            androidx.vectordrawable.graphics.drawable.o r10 = new androidx.vectordrawable.graphics.drawable.o
            android.graphics.drawable.Drawable r12 = r9.f7839a
            android.graphics.drawable.Drawable$ConstantState r12 = r12.getConstantState()
            r10.<init>(r12)
            goto L_0x008e
        L_0x0069:
            android.content.res.XmlResourceParser r10 = r0.getXml(r10)     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            android.util.AttributeSet r12 = android.util.Xml.asAttributeSet(r10)     // Catch:{ IOException | XmlPullParserException -> 0x008d }
        L_0x0071:
            int r14 = r10.next()     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            if (r14 == r9) goto L_0x007a
            if (r14 == r7) goto L_0x007a
            goto L_0x0071
        L_0x007a:
            if (r14 != r9) goto L_0x0085
            androidx.vectordrawable.graphics.drawable.p r9 = new androidx.vectordrawable.graphics.drawable.p     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            r9.<init>()     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            r9.inflate(r0, r10, r12, r3)     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            goto L_0x008e
        L_0x0085:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            java.lang.String r10 = "No start tag found"
            r9.<init>(r10)     // Catch:{ IOException | XmlPullParserException -> 0x008d }
            throw r9     // Catch:{ IOException | XmlPullParserException -> 0x008d }
        L_0x008d:
            r9 = r13
        L_0x008e:
            r9.f7894f = r11
            androidx.vectordrawable.graphics.drawable.c r10 = r1.f7818f
            r9.setCallback(r10)
            androidx.vectordrawable.graphics.drawable.p r10 = r8.f7832a
            if (r10 == 0) goto L_0x009c
            r10.setCallback(r13)
        L_0x009c:
            r8.f7832a = r9
        L_0x009e:
            r4.recycle()
            goto L_0x015d
        L_0x00a3:
            java.lang.String r9 = "target"
            boolean r4 = r9.equals(r4)
            if (r4 == 0) goto L_0x015d
            int[] r4 = androidx.vectordrawable.graphics.drawable.a.f7824f
            android.content.res.TypedArray r4 = r0.obtainAttributes(r2, r4)
            java.lang.String r9 = r4.getString(r11)
            int r10 = r4.getResourceId(r7, r11)
            if (r10 == 0) goto L_0x015a
            android.content.Context r14 = r1.f7815c
            if (r14 == 0) goto L_0x014f
            int r15 = android.os.Build.VERSION.SDK_INT
            if (r15 < r12) goto L_0x00c8
            android.animation.Animator r10 = android.animation.AnimatorInflater.loadAnimator(r14, r10)
            goto L_0x00e7
        L_0x00c8:
            android.content.res.Resources r15 = r14.getResources()
            android.content.res.Resources$Theme r16 = r14.getTheme()
            java.lang.String r12 = "Can't load animation resource ID #0x"
            android.content.res.XmlResourceParser r13 = r15.getAnimation(r10)     // Catch:{ XmlPullParserException -> 0x012f, IOException -> 0x0115 }
            android.util.AttributeSet r18 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x012f, IOException -> 0x0115 }
            r19 = 0
            r20 = 0
            r17 = r13
            android.animation.Animator r10 = androidx.vectordrawable.graphics.drawable.a.a(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ XmlPullParserException -> 0x012f, IOException -> 0x0115 }
            r13.close()
        L_0x00e7:
            androidx.vectordrawable.graphics.drawable.p r12 = r8.f7832a
            androidx.vectordrawable.graphics.drawable.n r12 = r12.f7890b
            androidx.vectordrawable.graphics.drawable.m r12 = r12.f7879b
            u.e r12 = r12.f7877o
            java.lang.Object r12 = r12.get(r9)
            r10.setTarget(r12)
            java.util.ArrayList r12 = r8.f7834c
            if (r12 != 0) goto L_0x0108
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r8.f7834c = r12
            u.e r12 = new u.e
            r12.<init>(r11)
            r8.f7835d = r12
        L_0x0108:
            java.util.ArrayList r11 = r8.f7834c
            r11.add(r10)
            u.e r8 = r8.f7835d
            r8.put(r10, r9)
            goto L_0x015a
        L_0x0113:
            r0 = move-exception
            goto L_0x0149
        L_0x0115:
            r0 = move-exception
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException     // Catch:{ all -> 0x0113 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0113 }
            r3.<init>(r12)     // Catch:{ all -> 0x0113 }
            java.lang.String r4 = java.lang.Integer.toHexString(r10)     // Catch:{ all -> 0x0113 }
            r3.append(r4)     // Catch:{ all -> 0x0113 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0113 }
            r2.<init>(r3)     // Catch:{ all -> 0x0113 }
            r2.initCause(r0)     // Catch:{ all -> 0x0113 }
            throw r2     // Catch:{ all -> 0x0113 }
        L_0x012f:
            r0 = move-exception
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException     // Catch:{ all -> 0x0113 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0113 }
            r3.<init>(r12)     // Catch:{ all -> 0x0113 }
            java.lang.String r4 = java.lang.Integer.toHexString(r10)     // Catch:{ all -> 0x0113 }
            r3.append(r4)     // Catch:{ all -> 0x0113 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0113 }
            r2.<init>(r3)     // Catch:{ all -> 0x0113 }
            r2.initCause(r0)     // Catch:{ all -> 0x0113 }
            throw r2     // Catch:{ all -> 0x0113 }
        L_0x0149:
            if (r13 == 0) goto L_0x014e
            r13.close()
        L_0x014e:
            throw r0
        L_0x014f:
            r4.recycle()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Context can't be null when inflating animators"
            r0.<init>(r2)
            throw r0
        L_0x015a:
            r4.recycle()
        L_0x015d:
            int r4 = r23.next()
            goto L_0x001e
        L_0x0163:
            android.animation.AnimatorSet r0 = r8.f7833b
            if (r0 != 0) goto L_0x016e
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r8.f7833b = r0
        L_0x016e:
            android.animation.AnimatorSet r0 = r8.f7833b
            java.util.ArrayList r2 = r8.f7834c
            r0.playTogether(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    public boolean isAutoMirrored() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f7814b.f7832a.isAutoMirrored();
    }

    public boolean isRunning() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f7814b.f7833b.isRunning();
    }

    public boolean isStateful() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f7814b.f7832a.isStateful();
    }

    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    public Drawable mutate() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f7814b.f7832a.setBounds(rect);
        }
    }

    public boolean onLevelChange(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        return this.f7814b.f7832a.setLevel(i6);
    }

    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f7814b.f7832a.setState(iArr);
    }

    public void setAlpha(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else {
            this.f7814b.f7832a.setAlpha(i6);
        }
    }

    public void setAutoMirrored(boolean z9) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setAutoMirrored(z9);
        } else {
            this.f7814b.f7832a.setAutoMirrored(z9);
        }
    }

    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i6) {
        super.setChangingConfigurations(i6);
    }

    public /* bridge */ /* synthetic */ void setColorFilter(int i6, PorterDuff.Mode mode) {
        super.setColorFilter(i6, mode);
    }

    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z9) {
        super.setFilterBitmap(z9);
    }

    public /* bridge */ /* synthetic */ void setHotspot(float f9, float f10) {
        super.setHotspot(f9, f10);
    }

    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i9, int i10, int i11) {
        super.setHotspotBounds(i6, i9, i10, i11);
    }

    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    public void setTint(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTint(i6);
        } else {
            this.f7814b.f7832a.setTint(i6);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f7814b.f7832a.setTintList(colorStateList);
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f7814b.f7832a.setTintMode(mode);
        }
    }

    public boolean setVisible(boolean z9, boolean z10) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setVisible(z9, z10);
        }
        this.f7814b.f7832a.setVisible(z9, z10);
        return super.setVisible(z9, z10);
    }

    public void start() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f7814b;
        if (!dVar.f7833b.isStarted()) {
            dVar.f7833b.start();
            invalidateSelf();
        }
    }

    public void stop() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f7814b.f7833b.end();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7814b.f7832a.setColorFilter(colorFilter);
        }
    }

    public AnimatedVectorDrawableCompat() {
        this((Context) null);
    }

    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
    }
}
