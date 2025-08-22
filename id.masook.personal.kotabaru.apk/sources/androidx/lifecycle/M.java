package androidx.lifecycle;

import L8.h;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.k;

public class M extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f7572b = 0;

    /* renamed from: a  reason: collision with root package name */
    public h f7573a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final L Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            k.f(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            k.f(activity, "activity");
        }

        public void onActivityDestroyed(Activity activity) {
            k.f(activity, "activity");
        }

        public void onActivityPaused(Activity activity) {
            k.f(activity, "activity");
        }

        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_CREATE);
        }

        public void onActivityPostResumed(Activity activity) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_RESUME);
        }

        public void onActivityPostStarted(Activity activity) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_START);
        }

        public void onActivityPreDestroyed(Activity activity) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_DESTROY);
        }

        public void onActivityPrePaused(Activity activity) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_PAUSE);
        }

        public void onActivityPreStopped(Activity activity) {
            k.f(activity, "activity");
            int i6 = M.f7572b;
            K.a(activity, C0315n.ON_STOP);
        }

        public void onActivityResumed(Activity activity) {
            k.f(activity, "activity");
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            k.f(activity, "activity");
            k.f(bundle, "bundle");
        }

        public void onActivityStarted(Activity activity) {
            k.f(activity, "activity");
        }

        public void onActivityStopped(Activity activity) {
            k.f(activity, "activity");
        }
    }

    public final void a(C0315n nVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            k.e(activity, "getActivity(...)");
            K.a(activity, nVar);
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(C0315n.ON_CREATE);
    }

    public final void onDestroy() {
        super.onDestroy();
        a(C0315n.ON_DESTROY);
        this.f7573a = null;
    }

    public final void onPause() {
        super.onPause();
        a(C0315n.ON_PAUSE);
    }

    public final void onResume() {
        super.onResume();
        h hVar = this.f7573a;
        if (hVar != null) {
            ((ProcessLifecycleOwner) hVar.f3856b).b();
        }
        a(C0315n.ON_RESUME);
    }

    public final void onStart() {
        super.onStart();
        h hVar = this.f7573a;
        if (hVar != null) {
            ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) hVar.f3856b;
            int i6 = processLifecycleOwner.f7581a + 1;
            processLifecycleOwner.f7581a = i6;
            if (i6 == 1 && processLifecycleOwner.f7584d) {
                processLifecycleOwner.f7586f.d(C0315n.ON_START);
                processLifecycleOwner.f7584d = false;
            }
        }
        a(C0315n.ON_START);
    }

    public final void onStop() {
        super.onStop();
        a(C0315n.ON_STOP);
    }
}
