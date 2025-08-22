package e8;

import java.util.concurrent.TimeUnit;

/* renamed from: e8.c  reason: case insensitive filesystem */
public enum C0881c {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);
    

    /* renamed from: a  reason: collision with root package name */
    public final TimeUnit f15913a;

    /* access modifiers changed from: public */
    C0881c(TimeUnit timeUnit) {
        this.f15913a = timeUnit;
    }
}
