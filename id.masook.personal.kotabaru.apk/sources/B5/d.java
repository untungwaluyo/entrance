package B5;

import B4.a;
import B4.b;
import I0.Y;
import I4.r;
import K4.c;
import L8.h;
import V7.l;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.os.Process;
import android.os.StrictMode;
import android.view.Choreographer;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import b4.m;
import b4.n;
import c4.C0448a;
import c4.C0456i;
import com.google.android.material.datepicker.C;
import com.google.android.material.datepicker.y;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.FirebaseMessaging;
import d.g;
import d1.C0834a;
import d1.C0836c;
import d1.i;
import f3.C0933j;
import f8.C0952h;
import id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.masookpersonal.util.alarm.AlarmBroadcastReceiver;
import id.masook.personal.kotabaru.R;
import io.sentry.C1157a0;
import io.sentry.C1198e;
import io.sentry.C1219j1;
import io.sentry.C1235p;
import io.sentry.C1245q;
import io.sentry.C1252s1;
import io.sentry.S1;
import io.sentry.SpotlightIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.C1176q;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SystemEventsBreadcrumbsIntegration;
import io.sentry.android.core.internal.util.o;
import io.sentry.android.replay.u;
import io.sentry.m2;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.E;
import io.sentry.t2;
import io.sentry.util.f;
import io.sentry.x2;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPOutputStream;
import k4.u0;
import kotlin.jvm.internal.k;
import l1.j;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f416a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f417b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f418c;

    public /* synthetic */ d(Context context, Intent intent) {
        this.f416a = 8;
        this.f418c = context;
        this.f417b = intent;
    }

    private final void a() {
        m mVar = (m) this.f417b;
        b bVar = (b) this.f418c;
        synchronized (mVar) {
            try {
                if (mVar.f8879b == null) {
                    mVar.f8878a.add(bVar);
                } else {
                    mVar.f8879b.add(bVar.get());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    private final void b() {
        C0836c cVar = (C0836c) this.f417b;
        j jVar = (j) this.f418c;
        synchronized (cVar.f15597k) {
            try {
                Iterator it = cVar.j.iterator();
                while (it.hasNext()) {
                    ((C0834a) it.next()).a(jVar, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r7v17, types: [H7.d, java.lang.Object] */
    public final void run() {
        a aVar;
        String str;
        OutputStream outputStream;
        GZIPOutputStream gZIPOutputStream;
        String str2;
        String str3 = null;
        switch (this.f416a) {
            case 0:
                l lVar = (l) this.f417b;
                k.f(lVar, "$f");
                Context context = (Context) this.f418c;
                k.f(context, "$this_runOnUiThread");
                lVar.invoke(context);
                return;
            case 1:
                TextView textView = ((EnrollUserActivity) this.f417b).f17816J;
                if (textView != null) {
                    textView.setText((String) this.f418c);
                    return;
                } else {
                    k.m("infoText");
                    throw null;
                }
            case 2:
                Runnable runnable = (Runnable) this.f417b;
                Y y8 = (Y) this.f418c;
                try {
                    runnable.run();
                    return;
                } finally {
                    y8.d();
                }
            case 3:
                ((I4.l) this.f417b).a((Intent) this.f418c);
                return;
            case 4:
                C0933j jVar = (C0933j) this.f418c;
                h hVar = FirebaseMessaging.f14325k;
                try {
                    jVar.a(((FirebaseMessaging) this.f417b).a());
                    return;
                } catch (Exception e9) {
                    jVar.f16151a.l(e9);
                    return;
                }
            case 5:
                C0933j jVar2 = (C0933j) this.f418c;
                try {
                    jVar2.a(((r) this.f417b).b());
                    return;
                } catch (Exception e10) {
                    jVar2.f16151a.l(e10);
                    return;
                }
            case 6:
                ((L.b) this.f417b).i((Typeface) this.f418c);
                return;
            case 7:
                TextView textView2 = ((ScanAbsenUserActivity) this.f417b).f17887M;
                if (textView2 != null) {
                    textView2.setText((String) this.f418c);
                    return;
                } else {
                    k.m("infoText");
                    throw null;
                }
            case 8:
                int i6 = AlarmBroadcastReceiver.f17948d;
                Context context2 = (Context) this.f418c;
                if (context2 != null) {
                    context2.startForegroundService((Intent) this.f417b);
                    return;
                }
                return;
            case 9:
                n nVar = (n) this.f417b;
                b bVar = (b) this.f418c;
                if (nVar.f8883b == n.f8881d) {
                    synchronized (nVar) {
                        aVar = nVar.f8882a;
                        nVar.f8882a = null;
                        nVar.f8883b = bVar;
                    }
                    aVar.f(bVar);
                    return;
                }
                throw new IllegalStateException("provide() can be called only once.");
            case 10:
                a();
                return;
            case 11:
                C0448a aVar2 = (C0448a) this.f417b;
                Process.setThreadPriority(aVar2.f9072c);
                StrictMode.ThreadPolicy threadPolicy = aVar2.f9073d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f418c).run();
                return;
            case 12:
                Callable callable = (Callable) this.f417b;
                C0456i iVar = (C0456i) ((c) this.f418c).f3545b;
                try {
                    iVar.j(callable.call());
                    return;
                } catch (Exception e11) {
                    iVar.k(e11);
                    return;
                }
            case 13:
                y yVar = (y) this.f417b;
                TextInputLayout textInputLayout = yVar.f14047a;
                Context context3 = textInputLayout.getContext();
                textInputLayout.setError(context3.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context3.getString(R.string.mtrl_picker_invalid_format_use), new Object[]{((String) this.f418c).replace(' ', 160)}) + "\n" + String.format(context3.getString(R.string.mtrl_picker_invalid_format_example), new Object[]{yVar.f14049c.format(new Date(C.f().getTimeInMillis())).replace(' ', 160)}));
                yVar.a();
                return;
            case 14:
                ComponentActivity componentActivity = (ComponentActivity) this.f417b;
                int i9 = ComponentActivity.f6824s;
                componentActivity.f7199a.a(new g((d.y) this.f418c, componentActivity));
                return;
            case 15:
                b();
                return;
            case 16:
                ((V2.n) ((L1.c) this.f417b).f3690c).A((i) this.f418c, 3);
                return;
            case 17:
                ((C0952h) this.f417b).D((g8.d) this.f418c);
                return;
            case 18:
                ((h4.m) this.f417b).c((String) this.f418c, Boolean.FALSE);
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.f418c;
                Y y9 = (Y) this.f417b;
                y9.getClass();
                try {
                    runnable2.run();
                    return;
                } finally {
                    y9.d();
                }
            case 20:
                ((C1235p) this.f417b).e((t2) this.f418c);
                return;
            case 21:
                ((C1157a0) this.f418c).i(((C1252s1) this.f417b).h().getShutdownTimeoutMillis());
                return;
            case 22:
                C1219j1 j1Var = (C1219j1) this.f418c;
                SpotlightIntegration spotlightIntegration = (SpotlightIntegration) this.f417b;
                try {
                    m2 m2Var = spotlightIntegration.f18151a;
                    if (m2Var != null) {
                        if (m2Var.getSpotlightConnectionUrl() != null) {
                            str = spotlightIntegration.f18151a.getSpotlightConnectionUrl();
                        } else if (f.f19463a) {
                            str = "http://10.0.2.2:8969/stream";
                        } else {
                            str = "http://localhost:8969/stream";
                        }
                        HttpURLConnection b9 = SpotlightIntegration.b(str);
                        try {
                            outputStream = b9.getOutputStream();
                            gZIPOutputStream = new GZIPOutputStream(outputStream);
                            spotlightIntegration.f18151a.getSerializer().b(j1Var, gZIPOutputStream);
                            gZIPOutputStream.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            spotlightIntegration.f18152b.h(S1.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(b9.getResponseCode()));
                        } catch (Throwable th) {
                            spotlightIntegration.f18152b.h(S1.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(b9.getResponseCode()));
                            SpotlightIntegration.a(b9);
                            throw th;
                        }
                        SpotlightIntegration.a(b9);
                        return;
                    }
                    throw new IllegalArgumentException("SentryOptions are required to send envelopes.");
                } catch (Exception e12) {
                    spotlightIntegration.f18152b.q(S1.ERROR, "An exception occurred while creating the connection to spotlight.", e12);
                    return;
                }
            case 23:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f418c;
                AnrIntegration anrIntegration = (AnrIntegration) this.f417b;
                C1245q a3 = anrIntegration.f18241c.a();
                try {
                    if (!anrIntegration.f18240b) {
                        anrIntegration.a(sentryAndroidOptions);
                    }
                    a3.close();
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    break;
                }
            case 24:
                ((SystemEventsBreadcrumbsIntegration) this.f417b).a((SentryAndroidOptions) this.f418c);
                return;
            case 25:
                o oVar = (o) this.f417b;
                oVar.getClass();
                try {
                    oVar.j = Choreographer.getInstance();
                    return;
                } catch (Throwable th3) {
                    ((C1176q) this.f418c).q(S1.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th3);
                    return;
                }
            case 26:
                io.sentry.android.ndk.b bVar2 = (io.sentry.android.ndk.b) this.f417b;
                SentryAndroidOptions sentryAndroidOptions2 = bVar2.f18633a;
                C1198e eVar = (C1198e) this.f418c;
                S1 s12 = eVar.f18936i;
                if (s12 != null) {
                    str2 = s12.name().toLowerCase(Locale.ROOT);
                } else {
                    str2 = null;
                }
                String l5 = u0.l(eVar.a());
                try {
                    ConcurrentHashMap concurrentHashMap = eVar.f18933f;
                    if (!concurrentHashMap.isEmpty()) {
                        str3 = sentryAndroidOptions2.getSerializer().c(concurrentHashMap);
                    }
                } catch (Throwable th4) {
                    sentryAndroidOptions2.getLogger().m(S1.ERROR, th4, "Breadcrumb data is not serializable.", new Object[0]);
                }
                String str4 = str3;
                String str5 = eVar.f18931d;
                String str6 = eVar.f18934g;
                String str7 = eVar.f18932e;
                bVar2.f18634b.getClass();
                NativeScope.nativeAddBreadcrumb(str2, str5, str6, str7, l5, str4);
                return;
            case 27:
                NativeScope nativeScope = ((io.sentry.android.ndk.b) this.f417b).f18634b;
                E e13 = (E) this.f418c;
                if (e13 == null) {
                    nativeScope.getClass();
                    NativeScope.nativeRemoveUser();
                    return;
                }
                String str8 = e13.f19095b;
                String str9 = e13.f19094a;
                String str10 = e13.f19097d;
                String str11 = e13.f19096c;
                nativeScope.getClass();
                NativeScope.nativeSetUser(str8, str9, str10, str11);
                return;
            case 28:
                io.sentry.android.ndk.b bVar3 = (io.sentry.android.ndk.b) this.f417b;
                bVar3.getClass();
                x2 x2Var = (x2) this.f418c;
                String tVar = x2Var.f19542a.toString();
                String z2Var = x2Var.f19543b.toString();
                bVar3.f18634b.getClass();
                NativeScope.nativeSetTrace(tVar, z2Var);
                return;
            default:
                u uVar = (u) this.f417b;
                k.f(uVar, "this$0");
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap = uVar.f18778i;
                Canvas canvas = new Canvas(bitmap);
                canvas.setMatrix((Matrix) uVar.f18779k.getValue());
                ((io.sentry.android.replay.viewhierarchy.f) this.f418c).a(new C0.b(uVar, arrayList, canvas));
                uVar.f18771b.getReplayController().getClass();
                uVar.f18774e.u(bitmap);
                uVar.f18782n.set(true);
                uVar.f18780l.set(false);
                return;
        }
        throw th;
        throw th;
        throw th;
    }

    public /* synthetic */ d(u uVar, io.sentry.android.replay.viewhierarchy.f fVar, View view) {
        this.f416a = 29;
        this.f417b = uVar;
        this.f418c = fVar;
    }

    public /* synthetic */ d(Object obj, Object obj2, int i6) {
        this.f416a = i6;
        this.f417b = obj;
        this.f418c = obj2;
    }
}
