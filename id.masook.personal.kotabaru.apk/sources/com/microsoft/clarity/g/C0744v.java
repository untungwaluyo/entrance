package com.microsoft.clarity.g;

import H7.r;
import V7.a;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.g.v  reason: case insensitive filesystem */
public final class C0744v extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f14907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0746x f14908b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f14909c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0744v(Bitmap bitmap, C0746x xVar, int i6) {
        super(0);
        this.f14907a = bitmap;
        this.f14908b = xVar;
        this.f14909c = i6;
    }

    public final Object invoke() {
        r rVar;
        Bitmap copy = this.f14907a.copy(Bitmap.Config.ARGB_8888, false);
        C0746x xVar = this.f14908b;
        Object obj = xVar.f14912c;
        int i6 = this.f14909c;
        Bitmap bitmap = this.f14907a;
        synchronized (obj) {
            Integer valueOf = Integer.valueOf(i6);
            LinkedHashMap linkedHashMap = xVar.f14911b;
            k.e(copy, "bitmapCopy");
            linkedHashMap.put(valueOf, new C0743u(copy, new WeakReference(bitmap), System.currentTimeMillis()));
            rVar = r.f2055a;
        }
        return rVar;
    }
}
