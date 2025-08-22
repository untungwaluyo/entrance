package com.microsoft.clarity.k;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.ClickEvent;
import com.microsoft.clarity.models.ingest.analytics.DoubleClickEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.l;
import kotlin.jvm.internal.k;

public final class o extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final ScreenMetadata f15121a;

    /* renamed from: b  reason: collision with root package name */
    public final long f15122b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x f15123c;

    public o(x xVar, ScreenMetadata screenMetadata, long j) {
        k.f(screenMetadata, "screenMetadata");
        this.f15123c = xVar;
        this.f15121a = screenMetadata;
        this.f15122b = j;
    }

    public final boolean onDoubleTap(MotionEvent motionEvent) {
        k.f(motionEvent, "e");
        long currentTimeMillis = System.currentTimeMillis();
        DoubleClickEvent doubleClickEvent = new DoubleClickEvent(currentTimeMillis, this.f15121a, motionEvent.getPointerId(motionEvent.getActionIndex()), motionEvent.getRawX(), motionEvent.getRawY());
        ClickEvent clickEvent = new ClickEvent(currentTimeMillis, this.f15121a, motionEvent.getRawX(), motionEvent.getRawY(), this.f15122b);
        this.f15123c.a((AnalyticsEvent) doubleClickEvent);
        this.f15123c.a((AnalyticsEvent) clickEvent);
        LogLevel logLevel = l.f15423a;
        l.d("Double click event watched (" + doubleClickEvent + ") (" + clickEvent + ").");
        return false;
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        k.f(motionEvent, "e");
        ClickEvent clickEvent = new ClickEvent(System.currentTimeMillis(), this.f15121a, motionEvent.getRawX(), motionEvent.getRawY(), this.f15122b);
        this.f15123c.a((AnalyticsEvent) clickEvent);
        LogLevel logLevel = l.f15423a;
        l.d("Click event watched (" + clickEvent + ").");
        return false;
    }
}
