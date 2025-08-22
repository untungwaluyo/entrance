package b5;

import com.kizitonwose.calendarview.CalendarView;

/* renamed from: b5.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0407a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8886a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CalendarView f8887b;

    public /* synthetic */ C0407a(CalendarView calendarView, int i6) {
        this.f8886a = i6;
        this.f8887b = calendarView;
    }

    public final void run() {
        switch (this.f8886a) {
            case 0:
                CalendarView.m0(this.f8887b);
                return;
            default:
                CalendarView.l0(this.f8887b);
                return;
        }
    }
}
