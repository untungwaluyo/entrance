package com.microsoft.clarity.k;

import android.webkit.WebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class C extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebView f15057a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C(WebView webView) {
        super(1);
        this.f15057a = webView;
    }

    public final Object invoke(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        k.f(weakReference, "it");
        return Boolean.valueOf(k.a(weakReference.get(), this.f15057a));
    }
}
