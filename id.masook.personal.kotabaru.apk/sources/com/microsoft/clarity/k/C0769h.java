package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.app.Activity;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.LogLevel;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.k.h  reason: case insensitive filesystem */
public final class C0769h extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f15105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f15106b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0769h(n nVar, Activity activity) {
        super(0);
        this.f15105a = nVar;
        this.f15106b = activity;
    }

    public final Object invoke() {
        this.f15105a.f15116c.remove(Integer.valueOf(this.f15106b.hashCode()));
        if (this.f15105a.f15120g) {
            LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
            com.microsoft.clarity.q.l.d(this.f15106b + " is destroyed.");
            Iterator it = this.f15105a.f15115b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onActivityDestroyed(this.f15106b);
            }
        }
        return r.f2055a;
    }
}
