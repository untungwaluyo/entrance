package com.microsoft.clarity.g;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.u  reason: case insensitive filesystem */
public final class C0743u {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f14904a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f14905b;

    /* renamed from: c  reason: collision with root package name */
    public long f14906c;

    public C0743u(Bitmap bitmap, WeakReference weakReference, long j) {
        k.f(bitmap, "bitmap");
        k.f(weakReference, "hwBitmapRef");
        this.f14904a = bitmap;
        this.f14905b = weakReference;
        this.f14906c = j;
    }
}
