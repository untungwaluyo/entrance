package com.airbnb.lottie;

import B1.g;
import D8.a;
import I4.C0095i;
import K.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import h4.o;
import id.masook.personal.kotabaru.R;
import io.sentry.android.core.Z;
import io.sentry.internal.debugmeta.c;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import m1.C1405d;
import p1.C1570B;
import p1.C1571C;
import p1.C1572a;
import p1.C1573b;
import p1.C1574c;
import p1.C1575d;
import p1.C1576e;
import p1.C1577f;
import p1.C1578g;
import p1.D;
import p1.E;
import p1.F;
import p1.G;
import p1.h;
import p1.i;
import p1.k;
import p1.l;
import p1.p;
import p1.t;
import p1.u;
import p1.v;
import p1.x;
import p1.y;
import p1.z;
import u1.C1755e;

public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: q  reason: collision with root package name */
    public static final C1575d f9201q = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final C1578g f9202d = new C1578g(this, 1);

    /* renamed from: e  reason: collision with root package name */
    public final C1578g f9203e = new C1578g(this, 0);

    /* renamed from: f  reason: collision with root package name */
    public x f9204f;

    /* renamed from: g  reason: collision with root package name */
    public int f9205g = 0;

    /* renamed from: h  reason: collision with root package name */
    public final u f9206h;

    /* renamed from: i  reason: collision with root package name */
    public String f9207i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f9208k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f9209l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f9210m;

    /* renamed from: n  reason: collision with root package name */
    public final HashSet f9211n;

    /* renamed from: o  reason: collision with root package name */
    public final HashSet f9212o;

    /* renamed from: p  reason: collision with root package name */
    public C1570B f9213p;

    /* JADX WARNING: type inference failed for: r2v7, types: [android.graphics.PorterDuffColorFilter, p1.F] */
    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z9;
        String string;
        u uVar = new u();
        this.f9206h = uVar;
        this.f9208k = false;
        this.f9209l = false;
        this.f9210m = true;
        HashSet hashSet = new HashSet();
        this.f9211n = hashSet;
        this.f9212o = new HashSet();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, D.f21973a, R.attr.lottieAnimationViewStyle, 0);
        this.f9210m = obtainStyledAttributes.getBoolean(4, true);
        boolean hasValue = obtainStyledAttributes.hasValue(16);
        boolean hasValue2 = obtainStyledAttributes.hasValue(11);
        boolean hasValue3 = obtainStyledAttributes.hasValue(21);
        if (!hasValue || !hasValue2) {
            if (hasValue) {
                int resourceId = obtainStyledAttributes.getResourceId(16, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (hasValue2) {
                String string2 = obtainStyledAttributes.getString(11);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (hasValue3 && (string = obtainStyledAttributes.getString(21)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(obtainStyledAttributes.getResourceId(10, 0));
            if (obtainStyledAttributes.getBoolean(3, false)) {
                this.f9209l = true;
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                uVar.f22068b.setRepeatCount(-1);
            }
            if (obtainStyledAttributes.hasValue(19)) {
                setRepeatMode(obtainStyledAttributes.getInt(19, 1));
            }
            if (obtainStyledAttributes.hasValue(18)) {
                setRepeatCount(obtainStyledAttributes.getInt(18, -1));
            }
            if (obtainStyledAttributes.hasValue(20)) {
                setSpeed(obtainStyledAttributes.getFloat(20, 1.0f));
            }
            if (obtainStyledAttributes.hasValue(6)) {
                setClipToCompositionBounds(obtainStyledAttributes.getBoolean(6, true));
            }
            if (obtainStyledAttributes.hasValue(5)) {
                setClipTextToBoundingBox(obtainStyledAttributes.getBoolean(5, false));
            }
            if (obtainStyledAttributes.hasValue(8)) {
                setDefaultFontFileExtension(obtainStyledAttributes.getString(8));
            }
            setImageAssetsFolder(obtainStyledAttributes.getString(13));
            boolean hasValue4 = obtainStyledAttributes.hasValue(15);
            float f9 = obtainStyledAttributes.getFloat(15, 0.0f);
            if (hasValue4) {
                hashSet.add(C1577f.f21989b);
            }
            uVar.s(f9);
            boolean z10 = obtainStyledAttributes.getBoolean(9, false);
            v vVar = v.f22091a;
            HashSet hashSet2 = (HashSet) uVar.f22077l.f16763a;
            if (z10) {
                z9 = hashSet2.add(vVar);
            } else {
                z9 = hashSet2.remove(vVar);
            }
            if (uVar.f22067a != null && z9) {
                uVar.c();
            }
            setApplyingOpacityToLayersEnabled(obtainStyledAttributes.getBoolean(0, false));
            setApplyingShadowToLayersEnabled(obtainStyledAttributes.getBoolean(1, true));
            if (obtainStyledAttributes.hasValue(7)) {
                uVar.a(new C1755e("**"), y.f22104F, new c((F) new PorterDuffColorFilter(e.d(getContext(), obtainStyledAttributes.getResourceId(7, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
            }
            if (obtainStyledAttributes.hasValue(17)) {
                int i6 = obtainStyledAttributes.getInt(17, 0);
                setRenderMode(E.values()[i6 >= E.values().length ? 0 : i6]);
            }
            if (obtainStyledAttributes.hasValue(2)) {
                int i9 = obtainStyledAttributes.getInt(2, 0);
                setAsyncUpdates(C1572a.values()[i9 >= E.values().length ? 0 : i9]);
            }
            setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(12, false));
            if (obtainStyledAttributes.hasValue(22)) {
                setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(22, false));
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
    }

    private void setCompositionTask(C1570B b9) {
        z zVar = b9.f21969d;
        u uVar = this.f9206h;
        if (zVar == null || uVar != getDrawable() || uVar.f22067a != zVar.f22134a) {
            this.f9211n.add(C1577f.f21988a);
            this.f9206h.d();
            a();
            b9.b(this.f9202d);
            b9.a(this.f9203e);
            this.f9213p = b9;
        }
    }

    public final void a() {
        C1570B b9 = this.f9213p;
        if (b9 != null) {
            C1578g gVar = this.f9202d;
            synchronized (b9) {
                b9.f21966a.remove(gVar);
            }
            this.f9213p.e(this.f9203e);
        }
    }

    public C1572a getAsyncUpdates() {
        C1572a aVar = this.f9206h.f22061L;
        if (aVar != null) {
            return aVar;
        }
        return C1572a.f21978a;
    }

    public boolean getAsyncUpdatesEnabled() {
        C1572a aVar = this.f9206h.f22061L;
        if (aVar == null) {
            aVar = C1572a.f21978a;
        }
        if (aVar == C1572a.f21979b) {
            return true;
        }
        return false;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f9206h.f22086u;
    }

    public boolean getClipToCompositionBounds() {
        return this.f9206h.f22079n;
    }

    public h getComposition() {
        Drawable drawable = getDrawable();
        u uVar = this.f9206h;
        if (drawable == uVar) {
            return uVar.f22067a;
        }
        return null;
    }

    public long getDuration() {
        h composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0;
    }

    public int getFrame() {
        return (int) this.f9206h.f22068b.f351h;
    }

    public String getImageAssetsFolder() {
        return this.f9206h.f22074h;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f9206h.f22078m;
    }

    public float getMaxFrame() {
        return this.f9206h.f22068b.b();
    }

    public float getMinFrame() {
        return this.f9206h.f22068b.c();
    }

    public C1571C getPerformanceTracker() {
        h hVar = this.f9206h.f22067a;
        if (hVar != null) {
            return hVar.f21997a;
        }
        return null;
    }

    public float getProgress() {
        return this.f9206h.f22068b.a();
    }

    public E getRenderMode() {
        if (this.f9206h.f22088w) {
            return E.f21976c;
        }
        return E.f21975b;
    }

    public int getRepeatCount() {
        return this.f9206h.f22068b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f9206h.f22068b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f9206h.f22068b.f347d;
    }

    public final void invalidate() {
        E e9;
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof u) {
            boolean z9 = ((u) drawable).f22088w;
            E e10 = E.f21976c;
            if (z9) {
                e9 = e10;
            } else {
                e9 = E.f21975b;
            }
            if (e9 == e10) {
                this.f9206h.invalidateSelf();
            }
        }
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        u uVar = this.f9206h;
        if (drawable2 == uVar) {
            super.invalidateDrawable(uVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.f9209l) {
            this.f9206h.j();
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i6;
        if (!(parcelable instanceof C1576e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1576e eVar = (C1576e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        this.f9207i = eVar.f21981a;
        HashSet hashSet = this.f9211n;
        C1577f fVar = C1577f.f21988a;
        if (!hashSet.contains(fVar) && !TextUtils.isEmpty(this.f9207i)) {
            setAnimation(this.f9207i);
        }
        this.j = eVar.f21982b;
        if (!hashSet.contains(fVar) && (i6 = this.j) != 0) {
            setAnimation(i6);
        }
        boolean contains = hashSet.contains(C1577f.f21989b);
        u uVar = this.f9206h;
        if (!contains) {
            uVar.s(eVar.f21983c);
        }
        C1577f fVar2 = C1577f.f21993f;
        if (!hashSet.contains(fVar2) && eVar.f21984d) {
            hashSet.add(fVar2);
            uVar.j();
        }
        if (!hashSet.contains(C1577f.f21992e)) {
            setImageAssetsFolder(eVar.f21985e);
        }
        if (!hashSet.contains(C1577f.f21990c)) {
            setRepeatMode(eVar.f21986f);
        }
        if (!hashSet.contains(C1577f.f21991d)) {
            setRepeatCount(eVar.f21987g);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, p1.e] */
    public final Parcelable onSaveInstanceState() {
        boolean z9;
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f21981a = this.f9207i;
        baseSavedState.f21982b = this.j;
        u uVar = this.f9206h;
        baseSavedState.f21983c = uVar.f22068b.a();
        boolean isVisible = uVar.isVisible();
        B1.e eVar = uVar.f22068b;
        if (isVisible) {
            z9 = eVar.f355m;
        } else {
            int i6 = uVar.f22066R;
            if (i6 == 2 || i6 == 3) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        baseSavedState.f21984d = z9;
        baseSavedState.f21985e = uVar.f22074h;
        baseSavedState.f21986f = eVar.getRepeatMode();
        baseSavedState.f21987g = eVar.getRepeatCount();
        return baseSavedState;
    }

    public void setAnimation(int i6) {
        C1570B b9;
        C1570B a3;
        this.j = i6;
        this.f9207i = null;
        if (isInEditMode()) {
            b9 = new C1570B(new C1405d(this, i6, 1), true);
        } else {
            if (this.f9210m) {
                Context context = getContext();
                String k2 = l.k(context, i6);
                a3 = l.a(k2, new k(new WeakReference(context), context.getApplicationContext(), i6, k2), (Z) null);
            } else {
                Context context2 = getContext();
                HashMap hashMap = l.f22023a;
                a3 = l.a((String) null, new k(new WeakReference(context2), context2.getApplicationContext(), i6, (String) null), (Z) null);
            }
            b9 = a3;
        }
        setCompositionTask(b9);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(l.a((String) null, new o(byteArrayInputStream, 3), new Z(byteArrayInputStream, 15)));
    }

    public void setAnimationFromUrl(String str) {
        C1570B b9;
        if (this.f9210m) {
            Context context = getContext();
            HashMap hashMap = l.f22023a;
            String j5 = A1.c.j("url_", str);
            b9 = l.a(j5, new i(context, str, j5, 0), (Z) null);
        } else {
            b9 = l.a((String) null, new i(getContext(), str, (String) null, 0), (Z) null);
        }
        setCompositionTask(b9);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z9) {
        this.f9206h.f22084s = z9;
    }

    public void setApplyingShadowToLayersEnabled(boolean z9) {
        this.f9206h.f22085t = z9;
    }

    public void setAsyncUpdates(C1572a aVar) {
        this.f9206h.f22061L = aVar;
    }

    public void setCacheComposition(boolean z9) {
        this.f9210m = z9;
    }

    public void setClipTextToBoundingBox(boolean z9) {
        u uVar = this.f9206h;
        if (z9 != uVar.f22086u) {
            uVar.f22086u = z9;
            uVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z9) {
        u uVar = this.f9206h;
        if (z9 != uVar.f22079n) {
            uVar.f22079n = z9;
            x1.c cVar = uVar.f22080o;
            if (cVar != null) {
                cVar.f23995L = z9;
            }
            uVar.invalidateSelf();
        }
    }

    public void setComposition(h hVar) {
        boolean z9;
        u uVar = this.f9206h;
        uVar.setCallback(this);
        boolean z10 = true;
        this.f9208k = true;
        h hVar2 = uVar.f22067a;
        boolean z11 = false;
        B1.e eVar = uVar.f22068b;
        if (hVar2 == hVar) {
            z10 = false;
        } else {
            uVar.f22060K = true;
            uVar.d();
            uVar.f22067a = hVar;
            uVar.c();
            if (eVar.f354l == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            eVar.f354l = hVar;
            if (z9) {
                eVar.i(Math.max(eVar.j, hVar.f22007l), Math.min(eVar.f353k, hVar.f22008m));
            } else {
                eVar.i((float) ((int) hVar.f22007l), (float) ((int) hVar.f22008m));
            }
            float f9 = eVar.f351h;
            eVar.f351h = 0.0f;
            eVar.f350g = 0.0f;
            eVar.h((float) ((int) f9));
            eVar.f();
            uVar.s(eVar.getAnimatedFraction());
            ArrayList arrayList = uVar.f22072f;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                t tVar = (t) it.next();
                if (tVar != null) {
                    tVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            hVar.f21997a.f21970a = uVar.f22082q;
            uVar.e();
            Drawable.Callback callback = uVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable((Drawable) null);
                imageView.setImageDrawable(uVar);
            }
        }
        if (this.f9209l) {
            uVar.j();
        }
        this.f9208k = false;
        if (getDrawable() != uVar || z10) {
            if (!z10) {
                if (eVar != null) {
                    z11 = eVar.f355m;
                }
                setImageDrawable((Drawable) null);
                setImageDrawable(uVar);
                if (z11) {
                    uVar.l();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f9212o.iterator();
            if (it2.hasNext()) {
                throw A1.c.f(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        u uVar = this.f9206h;
        uVar.f22076k = str;
        a h5 = uVar.h();
        if (h5 != null) {
            h5.f670b = str;
        }
    }

    public void setFailureListener(x xVar) {
        this.f9204f = xVar;
    }

    public void setFallbackResource(int i6) {
        this.f9205g = i6;
    }

    public void setFontAssetDelegate(C1573b bVar) {
        a aVar = this.f9206h.f22075i;
    }

    public void setFontMap(Map<String, Typeface> map) {
        u uVar = this.f9206h;
        if (map != uVar.j) {
            uVar.j = map;
            uVar.invalidateSelf();
        }
    }

    public void setFrame(int i6) {
        this.f9206h.m(i6);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z9) {
        this.f9206h.f22070d = z9;
    }

    public void setImageAssetDelegate(C1574c cVar) {
        t1.a aVar = this.f9206h.f22073g;
    }

    public void setImageAssetsFolder(String str) {
        this.f9206h.f22074h = str;
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.j = 0;
        this.f9207i = null;
        a();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        this.j = 0;
        this.f9207i = null;
        a();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i6) {
        this.j = 0;
        this.f9207i = null;
        a();
        super.setImageResource(i6);
    }

    public void setMaintainOriginalImageBounds(boolean z9) {
        this.f9206h.f22078m = z9;
    }

    public void setMaxFrame(int i6) {
        this.f9206h.n(i6);
    }

    public void setMaxProgress(float f9) {
        u uVar = this.f9206h;
        h hVar = uVar.f22067a;
        if (hVar == null) {
            uVar.f22072f.add(new p(uVar, f9, 0));
            return;
        }
        float f10 = g.f(hVar.f22007l, hVar.f22008m, f9);
        B1.e eVar = uVar.f22068b;
        eVar.i(eVar.j, f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f9206h.p(str);
    }

    public void setMinFrame(int i6) {
        this.f9206h.q(i6);
    }

    public void setMinProgress(float f9) {
        u uVar = this.f9206h;
        h hVar = uVar.f22067a;
        if (hVar == null) {
            uVar.f22072f.add(new p(uVar, f9, 1));
        } else {
            uVar.q((int) g.f(hVar.f22007l, hVar.f22008m, f9));
        }
    }

    public void setOutlineMasksAndMattes(boolean z9) {
        u uVar = this.f9206h;
        if (uVar.f22083r != z9) {
            uVar.f22083r = z9;
            x1.c cVar = uVar.f22080o;
            if (cVar != null) {
                cVar.q(z9);
            }
        }
    }

    public void setPerformanceTrackingEnabled(boolean z9) {
        u uVar = this.f9206h;
        uVar.f22082q = z9;
        h hVar = uVar.f22067a;
        if (hVar != null) {
            hVar.f21997a.f21970a = z9;
        }
    }

    public void setProgress(float f9) {
        this.f9211n.add(C1577f.f21989b);
        this.f9206h.s(f9);
    }

    public void setRenderMode(E e9) {
        u uVar = this.f9206h;
        uVar.f22087v = e9;
        uVar.e();
    }

    public void setRepeatCount(int i6) {
        this.f9211n.add(C1577f.f21991d);
        this.f9206h.f22068b.setRepeatCount(i6);
    }

    public void setRepeatMode(int i6) {
        this.f9211n.add(C1577f.f21990c);
        this.f9206h.f22068b.setRepeatMode(i6);
    }

    public void setSafeMode(boolean z9) {
        this.f9206h.f22071e = z9;
    }

    public void setSpeed(float f9) {
        this.f9206h.f22068b.f347d = f9;
    }

    public void setTextDelegate(G g5) {
        this.f9206h.getClass();
    }

    public void setUseCompositionFrameRate(boolean z9) {
        this.f9206h.f22068b.f356n = z9;
    }

    public final void unscheduleDrawable(Drawable drawable) {
        u uVar;
        boolean z9;
        boolean z10 = this.f9208k;
        boolean z11 = false;
        if (!z10 && drawable == (uVar = this.f9206h)) {
            B1.e eVar = uVar.f22068b;
            if (eVar == null) {
                z9 = false;
            } else {
                z9 = eVar.f355m;
            }
            if (z9) {
                this.f9209l = false;
                uVar.i();
                super.unscheduleDrawable(drawable);
            }
        }
        if (!z10 && (drawable instanceof u)) {
            u uVar2 = (u) drawable;
            B1.e eVar2 = uVar2.f22068b;
            if (eVar2 != null) {
                z11 = eVar2.f355m;
            }
            if (z11) {
                uVar2.i();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f9206h.o(str);
    }

    public void setMinFrame(String str) {
        this.f9206h.r(str);
    }

    public void setAnimation(String str) {
        C1570B b9;
        C1570B a3;
        this.f9207i = str;
        this.j = 0;
        if (isInEditMode()) {
            b9 = new C1570B(new C0095i(this, str, 8), true);
        } else {
            if (this.f9210m) {
                Context context = getContext();
                HashMap hashMap = l.f22023a;
                String j5 = A1.c.j("asset_", str);
                a3 = l.a(j5, new i(context.getApplicationContext(), str, j5, 1), (Z) null);
            } else {
                Context context2 = getContext();
                HashMap hashMap2 = l.f22023a;
                a3 = l.a((String) null, new i(context2.getApplicationContext(), str, (String) null, 1), (Z) null);
            }
            b9 = a3;
        }
        setCompositionTask(b9);
    }
}
