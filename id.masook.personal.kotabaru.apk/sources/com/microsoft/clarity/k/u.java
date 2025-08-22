package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.view.Window;
import com.microsoft.clarity.a.J;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import kotlin.jvm.internal.l;

public final class u extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f15143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScreenMetadata f15144b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Window f15145c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f15146d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w f15147e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(x xVar, ScreenMetadata screenMetadata, Window window, int i6, w wVar) {
        super(0);
        this.f15143a = xVar;
        this.f15144b = screenMetadata;
        this.f15145c = window;
        this.f15146d = i6;
        this.f15147e = wVar;
    }

    public final Object invoke() {
        int i6;
        this.f15143a.a(this.f15144b, this.f15145c);
        Integer num = (Integer) this.f15143a.f15158f.f15140c.get(Integer.valueOf(this.f15146d));
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = 0;
        }
        if (i6 > 5) {
            com.microsoft.clarity.q.l.e("Number of registrations exceeded the limit.");
        } else {
            this.f15143a.f15154b.postDelayed(this.f15147e, J.f14645b);
        }
        return r.f2055a;
    }
}
