package com.microsoft.clarity.i;

import V7.a;
import V7.l;
import android.app.Activity;
import com.microsoft.clarity.a.J;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.g;

public final class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15009a = true;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f15010b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f15011c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f15012d;

    public q(r rVar, int i6, Activity activity) {
        this.f15010b = rVar;
        this.f15011c = i6;
        this.f15012d = activity;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.internal.s, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v0, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final void run() {
        ? obj = new Object();
        obj.f20329a = J.f14644a;
        ? obj2 = new Object();
        obj2.f20330a = new ScreenMetadata("", "", 0);
        g.a((a) new n(this.f15010b, this.f15011c, obj2, this.f15012d, obj, this), (l) new o(this.f15010b, obj2), new p(this.f15010b, this, obj), 18);
    }
}
