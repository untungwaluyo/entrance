package com.microsoft.clarity.k;

import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.observers.WebViewStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

public final class z {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f15159a;

    /* renamed from: b  reason: collision with root package name */
    public final ScreenMetadata f15160b;

    /* renamed from: c  reason: collision with root package name */
    public WebViewStatus f15161c;

    public z(WeakReference weakReference, ScreenMetadata screenMetadata) {
        k.f(weakReference, "webViewRef");
        k.f(screenMetadata, "screenMetadata");
        this.f15159a = weakReference;
        this.f15160b = screenMetadata;
    }
}
