package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.view.KeyEvent;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.BackGestureEvent;
import kotlin.jvm.internal.l;

public final class p extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ KeyEvent f15124a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f15125b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f15126c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(KeyEvent keyEvent, x xVar, s sVar) {
        super(0);
        this.f15124a = keyEvent;
        this.f15125b = xVar;
        this.f15126c = sVar;
    }

    public final Object invoke() {
        KeyEvent keyEvent = this.f15124a;
        if (keyEvent != null && 4 == keyEvent.getKeyCode() && this.f15124a.getAction() == 0) {
            this.f15125b.a((AnalyticsEvent) new BackGestureEvent(System.currentTimeMillis(), this.f15126c.f15131a));
        }
        return r.f2055a;
    }
}
