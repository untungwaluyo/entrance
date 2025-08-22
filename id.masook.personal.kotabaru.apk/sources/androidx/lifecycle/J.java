package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.k;

public final class J extends C0309h {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    public static final class a extends C0309h {
        final /* synthetic */ ProcessLifecycleOwner this$0;

        public a(ProcessLifecycleOwner processLifecycleOwner) {
            this.this$0 = processLifecycleOwner;
        }

        public void onActivityPostResumed(Activity activity) {
            k.f(activity, "activity");
            this.this$0.b();
        }

        public void onActivityPostStarted(Activity activity) {
            k.f(activity, "activity");
            ProcessLifecycleOwner processLifecycleOwner = this.this$0;
            int i6 = processLifecycleOwner.f7581a + 1;
            processLifecycleOwner.f7581a = i6;
            if (i6 == 1 && processLifecycleOwner.f7584d) {
                processLifecycleOwner.f7586f.d(C0315n.ON_START);
                processLifecycleOwner.f7584d = false;
            }
        }
    }

    public J(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i6 = M.f7572b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            k.d(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((M) findFragmentByTag).f7573a = this.this$0.f7588h;
        }
    }

    public void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i6 = processLifecycleOwner.f7582b - 1;
        processLifecycleOwner.f7582b = i6;
        if (i6 == 0) {
            Handler handler = processLifecycleOwner.f7585e;
            k.c(handler);
            handler.postDelayed(processLifecycleOwner.f7587g, 700);
        }
    }

    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
        I.a(activity, new a(this.this$0));
    }

    public void onActivityStopped(Activity activity) {
        k.f(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i6 = processLifecycleOwner.f7581a - 1;
        processLifecycleOwner.f7581a = i6;
        if (i6 == 0 && processLifecycleOwner.f7583c) {
            processLifecycleOwner.f7586f.d(C0315n.ON_STOP);
            processLifecycleOwner.f7584d = true;
        }
    }
}
