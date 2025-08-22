package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.app.Activity;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.LogLevel;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.k.j  reason: case insensitive filesystem */
public final class C0771j extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f15108a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f15109b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0771j(n nVar, Activity activity) {
        super(0);
        this.f15108a = nVar;
        this.f15109b = activity;
    }

    public final Object invoke() {
        this.f15108a.f15116c.put(Integer.valueOf(this.f15109b.hashCode()), C0768g.ON_PAUSE);
        if (this.f15108a.f15120g) {
            LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
            com.microsoft.clarity.q.l.d(this.f15109b + " is paused.");
            Iterator it = this.f15108a.f15115b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onActivityPaused(this.f15109b);
            }
        }
        return r.f2055a;
    }
}
