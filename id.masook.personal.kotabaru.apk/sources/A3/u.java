package A3;

import G3.h;
import H0.O;
import I.C0036e;
import I.C0037f;
import I0.C;
import I0.S;
import I2.C0075g;
import I4.I;
import I4.w;
import K.e;
import K3.k;
import N6.m;
import P6.o;
import U3.a;
import U6.g;
import X0.l;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.FrameMetricsAggregator;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.ProcessLifecycleOwner;
import c0.d;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.kizitonwose.calendarview.ui.CalendarLayoutManager;
import com.microsoft.clarity.g.L;
import d.i;
import d5.C0850c;
import f8.C0965v;
import f8.C0966w;
import f8.X;
import g6.C0981a;
import g6.V;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.masookpersonal.util.alarm.AlarmBroadcastReceiver;
import id.masook.personal.kotabaru.R;
import io.sentry.C1245q;
import io.sentry.C1267x1;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.C1160a;
import io.sentry.android.core.C1167h;
import io.sentry.android.core.C1175p;
import io.sentry.android.core.NetworkBreadcrumbsIntegration;
import io.sentry.android.core.P;
import java.io.File;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import l1.C1393f;
import l3.C1397a;
import z3.b;
import z3.c;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f122a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f123b;

    public /* synthetic */ u(C1160a aVar, l lVar) {
        this.f122a = 25;
        this.f123b = aVar;
    }

    public final void run() {
        boolean z9;
        Application application;
        C0036e eVar;
        Handler handler;
        boolean z10;
        boolean z11;
        ILogger iLogger;
        switch (this.f122a) {
            case 0:
                V v9 = (V) this.f123b;
                c cVar = (c) v9.f16482b;
                if (cVar != null) {
                    cVar.b((b) v9.f16483c, (View) v9.f16484d, true);
                    return;
                }
                return;
            case 1:
                h hVar = (h) this.f123b;
                hVar.f1424b = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) hVar.f1427e;
                d dVar = sideSheetBehavior.f14120i;
                if (dVar != null && dVar.g()) {
                    hVar.b(hVar.f1425c);
                    return;
                } else if (sideSheetBehavior.f14119h == 2) {
                    sideSheetBehavior.w(hVar.f1425c);
                    return;
                } else {
                    return;
                }
            case 2:
                Activity activity = (Activity) this.f123b;
                if (!activity.isFinishing()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 28) {
                        Class cls = C0037f.f2089a;
                        activity.recreate();
                        return;
                    }
                    Class cls2 = C0037f.f2089a;
                    if (i6 == 26 || i6 == 27) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Method method = C0037f.f2094f;
                    if ((!z9 || method != null) && !(C0037f.f2093e == null && C0037f.f2092d == null)) {
                        try {
                            Object obj = C0037f.f2091c.get(activity);
                            if (obj != null) {
                                Object obj2 = C0037f.f2090b.get(activity);
                                if (obj2 != null) {
                                    application = activity.getApplication();
                                    eVar = new C0036e(activity);
                                    application.registerActivityLifecycleCallbacks(eVar);
                                    handler = C0037f.f2095g;
                                    handler.post(new a((Object) eVar, obj, 10));
                                    if (i6 == 26 || i6 == 27) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj2, new Object[]{obj, null, null, 0, bool, null, null, bool, bool});
                                    } else {
                                        activity.recreate();
                                    }
                                    handler.post(new a((Object) application, (Object) eVar, 11));
                                    return;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    activity.recreate();
                    return;
                }
                return;
            case 3:
                C c9 = (C) this.f123b;
                if (c9.f7560c > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c9.f2157p.compareAndSet(false, true) && z11) {
                    C0966w.q(c9.f2153l.i(), c9.f2160s, (C0965v) null, new S(c9, (L7.d) null), 2);
                    return;
                }
                return;
            case 4:
                D8.a aVar = (D8.a) this.f123b;
                synchronized (((ArrayDeque) aVar.f673e)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) aVar.f671c).edit();
                    String str = (String) aVar.f670b;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) aVar.f673e).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) aVar.f672d);
                    }
                    edit.putString(str, sb.toString()).commit();
                }
                return;
            case 5:
                I i9 = (I) this.f123b;
                i9.f2609a.getAction();
                i9.f2610b.c((Object) null);
                return;
            case 6:
                ((K3.d) this.f123b).t(true);
                return;
            case 7:
                k kVar = (k) this.f123b;
                boolean isPopupShowing = kVar.f3437h.isPopupShowing();
                kVar.t(isPopupShowing);
                kVar.f3441m = isPopupShowing;
                return;
            case 8:
                ((TextInputLayout) this.f123b).f14228d.requestLayout();
                return;
            case 9:
                PresensiRebuildActivity presensiRebuildActivity = (PresensiRebuildActivity) this.f123b;
                int i10 = presensiRebuildActivity.f17849Y;
                if (i10 > 0) {
                    presensiRebuildActivity.f17849Y = i10 - 1;
                    return;
                }
                Timer timer = presensiRebuildActivity.f17848X;
                if (timer != null) {
                    timer.cancel();
                }
                presensiRebuildActivity.f17847W.f0(presensiRebuildActivity.n(), M6.c.class.getSimpleName());
                return;
            case 10:
                m mVar = (m) this.f123b;
                LocalDate localDate = mVar.f4349w0;
                kotlin.jvm.internal.k.e(localDate, "today");
                mVar.b0(localDate);
                return;
            case 11:
                P6.b bVar = (P6.b) this.f123b;
                int i11 = bVar.f4602F0;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    bVar.f4602F0 = i12;
                    w wVar = bVar.f4599C0;
                    if (wVar != null) {
                        ((Button) wVar.f2684c).setText("(" + i12 + ") COBA PRESENSI ULANG (" + bVar.g0().p() + "/3)");
                        return;
                    }
                    return;
                }
                Dialog dialog = bVar.v0;
                if (dialog != null) {
                    dialog.dismiss();
                }
                L8.d.b().e(new Object());
                return;
            case 12:
                o oVar = (o) this.f123b;
                int i13 = oVar.f4642I0;
                if (i13 > 0) {
                    int i14 = i13 - 1;
                    oVar.f4642I0 = i14;
                    Button button = oVar.f4644K0;
                    if (button != null) {
                        button.setText("(" + i14 + ") Oke");
                        return;
                    }
                    kotlin.jvm.internal.k.m("btnOke");
                    throw null;
                }
                oVar.h0();
                return;
            case 13:
                g gVar = (g) this.f123b;
                gVar.getClass();
                try {
                    if (C1393f.v(gVar.P())) {
                        gVar.Z().t(C1393f.m(gVar.P()));
                        if (gVar.f5750y0) {
                            C0981a aVar2 = gVar.f5739X;
                            kotlin.jvm.internal.k.c(aVar2);
                            ((ConstraintLayout) aVar2.f16514b).setEnabled(true);
                            C0981a aVar3 = gVar.f5739X;
                            kotlin.jvm.internal.k.c(aVar3);
                            ((ConstraintLayout) aVar3.f16514b).setBackground(e.e(gVar.R(), R.drawable.bg_upload_manual_btn));
                            return;
                        }
                        C0981a aVar4 = gVar.f5739X;
                        kotlin.jvm.internal.k.c(aVar4);
                        ((ConstraintLayout) aVar4.f16514b).setEnabled(false);
                        C0981a aVar5 = gVar.f5739X;
                        kotlin.jvm.internal.k.c(aVar5);
                        ((ConstraintLayout) aVar5.f16514b).setBackground(e.e(gVar.R(), R.drawable.bg_disable_grey_rectangle_fill));
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 14:
                int i15 = AlarmBroadcastReceiver.f17948d;
                ((MediaPlayer) this.f123b).stop();
                return;
            case 15:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f123b;
                int i16 = processLifecycleOwner.f7582b;
                C0324x xVar = processLifecycleOwner.f7586f;
                if (i16 == 0) {
                    processLifecycleOwner.f7583c = true;
                    xVar.d(C0315n.ON_PAUSE);
                }
                if (processLifecycleOwner.f7581a == 0 && processLifecycleOwner.f7583c) {
                    xVar.d(C0315n.ON_STOP);
                    processLifecycleOwner.f7584d = true;
                    return;
                }
                return;
            case 16:
                X x = (X) this.f123b;
                if (x != null) {
                    x.a((CancellationException) null);
                    return;
                }
                return;
            case 17:
                EditText editText = (EditText) this.f123b;
                editText.requestFocus();
                editText.post(new C1397a(editText, 1));
                return;
            case 18:
                ((com.google.android.material.timepicker.e) this.f123b).m();
                return;
            case 19:
                i iVar = (i) this.f123b;
                Runnable runnable = iVar.f15484b;
                if (runnable != null) {
                    runnable.run();
                    iVar.f15484b = null;
                    return;
                }
                return;
            case 20:
                d.l.b((d.l) this.f123b);
                return;
            case 21:
                C0850c cVar2 = (C0850c) this.f123b;
                kotlin.jvm.internal.k.f(cVar2, "this$0");
                cVar2.k();
                return;
            case 22:
                O adapter = ((CalendarLayoutManager) this.f123b).f14620E.getAdapter();
                kotlin.jvm.internal.k.d(adapter, "null cannot be cast to non-null type com.kizitonwose.calendarview.ui.CalendarAdapter");
                ((C0850c) adapter).k();
                return;
            case 23:
                L.a((L) this.f123b);
                return;
            case 24:
                File[] listFiles = ((File) this.f123b).listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        if (file.lastModified() < C1267x1.f19540f - TimeUnit.MINUTES.toMillis(5)) {
                            com.bumptech.glide.d.h(file);
                        }
                    }
                    return;
                }
                return;
            case 25:
                C1160a aVar6 = (C1160a) this.f123b;
                aVar6.getClass();
                aVar6.f18399h = SystemClock.uptimeMillis();
                aVar6.f18400i.set(false);
                return;
            case 26:
                ((FrameMetricsAggregator) ((C0075g) this.f123b).f2499a).f7200a.q();
                return;
            case 27:
                ((C1167h) this.f123b).c(true);
                return;
            case 28:
                ((C1175p) this.f123b).a((List) null, true);
                return;
            default:
                NetworkBreadcrumbsIntegration networkBreadcrumbsIntegration = (NetworkBreadcrumbsIntegration) this.f123b;
                C1245q a3 = networkBreadcrumbsIntegration.f18312d.a();
                try {
                    if (networkBreadcrumbsIntegration.f18315g != null) {
                        Context context = networkBreadcrumbsIntegration.f18309a;
                        iLogger = networkBreadcrumbsIntegration.f18311c;
                        P p5 = networkBreadcrumbsIntegration.f18315g;
                        ConnectivityManager e10 = io.sentry.android.core.internal.util.a.e(context, iLogger);
                        if (e10 != null) {
                            e10.unregisterNetworkCallback(p5);
                        }
                        networkBreadcrumbsIntegration.f18311c.h(S1.DEBUG, "NetworkBreadcrumbsIntegration removed.", new Object[0]);
                    }
                } catch (Throwable th) {
                    Throwable th2 = th;
                    try {
                        a3.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
                networkBreadcrumbsIntegration.f18315g = null;
                a3.close();
                return;
        }
    }

    public /* synthetic */ u(Object obj, int i6) {
        this.f122a = i6;
        this.f123b = obj;
    }
}
