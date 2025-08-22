package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facetec.sdk.FaceTecSDK;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

abstract class ah {

    /* renamed from: a  reason: collision with root package name */
    static boolean f9633a = false;

    /* renamed from: b  reason: collision with root package name */
    static boolean f9634b = false;

    /* renamed from: c  reason: collision with root package name */
    protected static al f9635c = null;

    /* renamed from: d  reason: collision with root package name */
    static String f9636d = "";

    /* renamed from: e  reason: collision with root package name */
    static al f9637e = null;

    /* renamed from: f  reason: collision with root package name */
    static int f9638f = 0;

    /* renamed from: g  reason: collision with root package name */
    static float f9639g = -1.0f;

    /* renamed from: h  reason: collision with root package name */
    static float f9640h = -1.0f;

    /* renamed from: k  reason: collision with root package name */
    private static WeakReference<ah> f9641k = null;

    /* renamed from: l  reason: collision with root package name */
    static al f9642l = null;

    /* renamed from: m  reason: collision with root package name */
    private static al f9643m = null;

    /* renamed from: o  reason: collision with root package name */
    static boolean f9644o = true;

    /* renamed from: p  reason: collision with root package name */
    private static int f9645p = 0;

    /* renamed from: q  reason: collision with root package name */
    private static /* synthetic */ boolean f9646q = true;

    /* renamed from: s  reason: collision with root package name */
    private static c f9647s = c.NONE;

    /* renamed from: t  reason: collision with root package name */
    private static boolean f9648t = false;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f9649i = false;
    protected boolean j = true;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f9650n = false;

    public enum c {
        NONE,
        CONTEXT_SWITCH_BEFORE_CAMERA_INIT,
        CONTEXT_SWITCH_AFTER_CAMERA_INIT
    }

    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static int f9661a;

        /* renamed from: e  reason: collision with root package name */
        public static int f9662e;

        /* renamed from: com.facetec.sdk.ah$e$e  reason: collision with other inner class name */
        public static final class C0001e {

            /* renamed from: a  reason: collision with root package name */
            static final String[] f9663a = {"ZTE B2017G"};

            /* renamed from: b  reason: collision with root package name */
            static final String[] f9664b = {"Infinix X6515", "Nokia C2 Tennen"};

            /* renamed from: c  reason: collision with root package name */
            static final String[] f9665c = {"LM-X210", "LM-X410", "LG-K200", "Moto E (4)", "moto e5 play", "23026RN54G"};

            /* renamed from: d  reason: collision with root package name */
            static final String[] f9666d = {"SM-J", "SM-G570", "SM-G611", "SM-G615", "SM-G532", "SM-G610", "SM-S767VL", "SM-A23", "SM-S236DL", "SM-C710", "SM-A105", "SM-A115", "SM-A205", "SM-A207", "SM-A236", "SM-A260", "SM-A305", "SM-A325", "SM-A730", "LM-G900", "220333QAG", "PRA-LA1", "23026RN54G", "23028RN4DG", "220733SG", "220733SI", "220733SL", "220743FI", "220733SH", "23028RNCAG", "RMX3710", "RT112", "moto g85 5G", "moto g 5G - 2024", "moto g34 5G"};

            /* renamed from: e  reason: collision with root package name */
            static final String[] f9667e = {"Surface Duo 2", "2203129G"};

            /* renamed from: g  reason: collision with root package name */
            static final String[] f9668g = {"22111317PG", "LG-M250"};

            /* renamed from: i  reason: collision with root package name */
            static final String[] f9669i = {"RT112"};
        }

        public static int b() {
            int i6 = f9662e;
            int i9 = i6 % 7580676;
            f9662e = i6 + 1;
            if (i9 != 0) {
                return f9661a;
            }
            int i10 = (int) Runtime.getRuntime().totalMemory();
            f9661a = i10;
            return i10;
        }
    }

    public static synchronized void a(Context context) {
        synchronized (ah.class) {
            try {
                if (f9635c == null) {
                    C0497q.d(context, C0469c.CALCULATE_FRONT_CAMERA_SIZE_START, (String) null, (Throwable) null);
                    if (e(context).booleanValue()) {
                        f9635c = ae.h(context);
                    } else if (bh.e(context) == FaceTecSDK.CameraPermissionStatus.GRANTED) {
                        f9635c = ak.b(context);
                    }
                    if (f9635c != null) {
                        C0469c cVar = C0469c.SELECTED_FRONT_CAMERA_SIZE;
                        StringBuilder sb = new StringBuilder();
                        sb.append(f9635c.f9706b);
                        sb.append("x");
                        sb.append(f9635c.f9707c);
                        C0497q.d(context, cVar, sb.toString(), (Throwable) null);
                    }
                }
            } catch (Exception e9) {
                C0497q.d(context, C0469c.CALCULATE_FRONT_CAMERA_SIZE_EXCEPTION, (String) null, (Throwable) e9);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static synchronized void d(Context context) {
        synchronized (ah.class) {
            try {
                if (f9643m == null) {
                    f9643m = e(context).booleanValue() ? ae.g(context) : ak.n();
                }
            } catch (Exception e9) {
                C0497q.d(context, C0469c.CAMERA_ERROR, e9.toString(), (Throwable) e9);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static Boolean e(Context context) {
        if (ba.c(e.C0001e.f9666d)) {
            return Boolean.FALSE;
        }
        if (Build.VERSION.SDK_INT < 23) {
            return Boolean.FALSE;
        }
        if (!bd.f9994h) {
            return Boolean.valueOf(ae.c(context));
        }
        return Boolean.valueOf(ae.b(context));
    }

    public static float g() {
        al alVar = f9635c;
        if (alVar != null) {
            return ((float) alVar.f9706b) / ((float) alVar.f9707c);
        }
        return 1.7777778f;
    }

    public static synchronized al h() {
        al alVar;
        synchronized (ah.class) {
            alVar = f9643m;
        }
        return alVar;
    }

    public static void i() {
        f9648t = true;
    }

    public static synchronized al j() {
        al alVar;
        synchronized (ah.class) {
            alVar = f9635c;
        }
        return alVar;
    }

    private static Boolean k() {
        try {
            return Boolean.FALSE;
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    public static String l() {
        StringBuilder sb = new StringBuilder("CR: ");
        sb.append(f9648t);
        sb.append(" | CSB: ");
        sb.append(f9647s);
        sb.append(" | CSF: ");
        sb.append(f9644o);
        sb.append(" | CSC: ");
        sb.append(f9645p);
        return sb.toString();
    }

    public abstract View a();

    public abstract void a(Camera.PictureCallback pictureCallback);

    public abstract void a(boolean z9);

    public abstract void b();

    public abstract void b(ViewGroup viewGroup);

    public abstract void b(boolean z9);

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void e(boolean z9, ViewGroup viewGroup);

    public void f() {
    }

    public static ah b(ViewGroup viewGroup, Activity activity, boolean z9, boolean z10) {
        ah ahVar;
        f9634b = z10;
        f9633a = z9;
        d(activity);
        if (!z9) {
            bb.d(activity);
        }
        if (!bd.f9994h) {
            a((Context) activity);
            if (!f9646q && f9635c == null) {
                throw new AssertionError();
            }
        } else {
            d((Context) activity);
            if (!f9646q && f9643m == null) {
                throw new AssertionError();
            }
        }
        if (k().booleanValue()) {
            ahVar = new ag();
        } else if (f9634b) {
            ahVar = ak.b(activity);
        } else if (e((Context) activity).booleanValue()) {
            ae aeVar = new ae(activity);
            C0485k.f11942d = 2;
            ahVar = aeVar;
        } else {
            ahVar = ak.b(activity);
            C0485k.f11942d = 1;
        }
        View a3 = ahVar.a();
        viewGroup.addView(a3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        a3.setLayoutParams(layoutParams);
        if (Build.VERSION.SDK_INT < 24) {
            a3.setBackgroundColor(0);
        }
        f9641k = new WeakReference<>(ahVar);
        return ahVar;
    }

    public static void d(boolean z9) {
        if (f9644o != z9) {
            f9644o = z9;
            if (z9) {
                WeakReference<ah> weakReference = f9641k;
                if (weakReference != null && weakReference.get() != null) {
                    f9641k.get().b();
                    return;
                }
                return;
            }
            f9645p++;
            if (f9648t) {
                f9647s = c.CONTEXT_SWITCH_AFTER_CAMERA_INIT;
            } else {
                f9647s = c.CONTEXT_SWITCH_BEFORE_CAMERA_INIT;
            }
        }
    }

    public final void e(final Runnable runnable) {
        final Timer timer = new Timer();
        final Handler handler = new Handler(Looper.getMainLooper());
        AnonymousClass2 r82 = new TimerTask() {

            /* renamed from: b  reason: collision with root package name */
            public static int f9651b;

            /* renamed from: d  reason: collision with root package name */
            public static int f9652d;

            public static int c() {
                int i6 = f9651b;
                int i9 = i6 % 6399104;
                f9651b = i6 + 1;
                if (i9 != 0) {
                    return f9652d;
                }
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                f9652d = elapsedCpuTime;
                return elapsedCpuTime;
            }

            public final void run() {
                if (ah.this.f9649i) {
                    synchronized (timer) {
                        cancel();
                        handler.removeCallbacksAndMessages((Object) null);
                        handler.post(runnable);
                    }
                }
            }
        };
        timer.scheduleAtFixedRate(r82, 0, 100);
        handler.postDelayed(new G(timer, r82, runnable, 0), 8000);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Timer timer, TimerTask timerTask, Runnable runnable) {
        synchronized (timer) {
            timerTask.cancel();
            runnable.run();
        }
    }

    public static void d(Activity activity) {
        f9647s = c.NONE;
        f9648t = false;
        f9644o = activity.hasWindowFocus();
        f9645p = 0;
    }
}
