package com.microsoft.clarity.k;

import V7.a;
import V7.l;
import android.view.Window;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.g;

public final class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f15149a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScreenMetadata f15150b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Window f15151c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f15152d;

    public w(x xVar, ScreenMetadata screenMetadata, Window window, int i6) {
        this.f15149a = xVar;
        this.f15150b = screenMetadata;
        this.f15151c = window;
        this.f15152d = i6;
    }

    public final void run() {
        g.a((a) new u(this.f15149a, this.f15150b, this.f15151c, this.f15152d, this), (l) new v(this.f15149a), (p) null, 26);
    }
}
