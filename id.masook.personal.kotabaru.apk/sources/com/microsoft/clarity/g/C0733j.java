package com.microsoft.clarity.g;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.j  reason: case insensitive filesystem */
public final class C0733j {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f14859a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f14860b = true;

    /* renamed from: c  reason: collision with root package name */
    public Rect f14861c;

    /* renamed from: d  reason: collision with root package name */
    public Rect f14862d;

    /* renamed from: e  reason: collision with root package name */
    public final ViewTreeObserver.OnDrawListener f14863e;

    /* renamed from: f  reason: collision with root package name */
    public long f14864f;

    public C0733j(WeakReference weakReference, Rect rect, Rect rect2, ViewTreeObserver.OnDrawListener onDrawListener) {
        k.f(weakReference, "ref");
        k.f(onDrawListener, "onDrawListener");
        this.f14859a = weakReference;
        this.f14861c = rect;
        this.f14862d = rect2;
        this.f14863e = onDrawListener;
        this.f14864f = 0;
    }
}
