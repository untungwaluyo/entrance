package com.facetec.sdk;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.h;

abstract class aq extends Fragment {

    public class c implements Runnable {

        /* renamed from: d  reason: collision with root package name */
        public static int f9762d;

        /* renamed from: e  reason: collision with root package name */
        public static int f9763e;

        /* renamed from: b  reason: collision with root package name */
        private final Runnable f9764b;

        public c(Runnable runnable) {
            this.f9764b = runnable;
        }

        public static int c() {
            int i6 = f9762d;
            int i9 = i6 % 8400414;
            f9762d = i6 + 1;
            if (i9 != 0) {
                return f9763e;
            }
            int h5 = h.h();
            f9763e = h5;
            return h5;
        }

        public final void run() {
            Activity activity;
            aq aqVar = aq.this;
            if (aqVar != null && aqVar.isAdded() && (activity = aqVar.getActivity()) != null && !activity.isFinishing()) {
                this.f9764b.run();
            }
        }
    }

    public final void a(Runnable runnable) {
        if (getActivity() != null) {
            new Handler(Looper.getMainLooper()).post(new c(runnable));
        }
    }

    public final boolean c() {
        if (!isAdded() || isRemoving()) {
            return false;
        }
        return true;
    }

    public final void d(Runnable runnable, long j) {
        new Handler().postDelayed(new c(runnable), j);
    }

    public final void e(Runnable runnable, long j) {
        e(new c(runnable), j);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public static void e(c cVar, long j) {
        new Handler(Looper.getMainLooper()).postDelayed(cVar, j);
    }
}
