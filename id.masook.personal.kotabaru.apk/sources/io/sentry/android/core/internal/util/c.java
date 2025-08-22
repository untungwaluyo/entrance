package io.sentry.android.core.internal.util;

import android.os.Process;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import io.sentry.android.ndk.SentryNdk;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18505a;

    public /* synthetic */ c(int i6) {
        this.f18505a = i6;
    }

    public final void run() {
        switch (this.f18505a) {
            case 0:
                d.f18507b = (long) Process.myTid();
                return;
            case 1:
                SentryNdk.lambda$static$0();
                return;
            default:
                int i6 = AlarmManagerSchedulerBroadcastReceiver.f13167a;
                return;
        }
    }
}
