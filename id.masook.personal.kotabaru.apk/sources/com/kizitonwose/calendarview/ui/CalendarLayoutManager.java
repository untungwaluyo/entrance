package com.kizitonwose.calendarview.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.kizitonwose.calendarview.CalendarView;
import kotlin.jvm.internal.k;

public final class CalendarLayoutManager extends LinearLayoutManager {

    /* renamed from: E  reason: collision with root package name */
    public final CalendarView f14620E;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CalendarLayoutManager(CalendarView calendarView, int i6) {
        super(i6);
        k.f(calendarView, "calView");
        calendarView.getContext();
        this.f14620E = calendarView;
    }
}
