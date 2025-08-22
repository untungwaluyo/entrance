package I4;

import C4.g;
import E0.d;
import K4.c;
import M2.b;
import a.C0252a;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import f3.C0939p;
import java.util.concurrent.ExecutorService;
import u.i;

public final class k {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f2652c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static J f2653d;

    /* renamed from: a  reason: collision with root package name */
    public final Object f2654a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2655b;

    public k(ExecutorService executorService) {
        this.f2655b = new i(0);
        this.f2654a = executorService;
    }

    public static C0939p a(Context context, Intent intent, boolean z9) {
        J j;
        Log.isLoggable("FirebaseMessaging", 3);
        synchronized (f2652c) {
            try {
                if (f2653d == null) {
                    f2653d = new J(context);
                }
                j = f2653d;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!z9) {
            return j.b(intent).e(new d(0), new g(2));
        }
        if (w.k().n(context)) {
            G.c(context, j, intent);
        } else {
            j.b(intent);
        }
        return C0252a.q(-1);
    }

    public C0939p b(Intent intent) {
        boolean z9;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z10 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        boolean b9 = b.b();
        Context context = (Context) this.f2654a;
        if (!b9 || context.getApplicationInfo().targetSdkVersion < 26) {
            z9 = false;
        } else {
            z9 = true;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z10 = true;
        }
        if (z9 && !z10) {
            return a(context, intent, z10);
        }
        d dVar = (d) this.f2655b;
        return C0252a.g(dVar, new C0095i(context, intent, 0)).f(dVar, new C0096j(context, intent, z10));
    }

    public k(Context context) {
        this.f2654a = context;
        this.f2655b = new d(0);
    }

    public k(c cVar) {
        this.f2654a = cVar.E("gcm.n.title");
        cVar.B("gcm.n.title");
        Object[] A9 = cVar.A("gcm.n.title");
        if (A9 != null) {
            String[] strArr = new String[A9.length];
            for (int i6 = 0; i6 < A9.length; i6++) {
                strArr[i6] = String.valueOf(A9[i6]);
            }
        }
        this.f2655b = cVar.E("gcm.n.body");
        cVar.B("gcm.n.body");
        Object[] A10 = cVar.A("gcm.n.body");
        if (A10 != null) {
            String[] strArr2 = new String[A10.length];
            for (int i9 = 0; i9 < A10.length; i9++) {
                strArr2[i9] = String.valueOf(A10[i9]);
            }
        }
        cVar.E("gcm.n.icon");
        if (TextUtils.isEmpty(cVar.E("gcm.n.sound2"))) {
            cVar.E("gcm.n.sound");
        }
        cVar.E("gcm.n.tag");
        cVar.E("gcm.n.color");
        cVar.E("gcm.n.click_action");
        cVar.E("gcm.n.android_channel_id");
        String E9 = cVar.E("gcm.n.link_android");
        E9 = TextUtils.isEmpty(E9) ? cVar.E("gcm.n.link") : E9;
        if (!TextUtils.isEmpty(E9)) {
            Uri.parse(E9);
        }
        cVar.E("gcm.n.image");
        cVar.E("gcm.n.ticker");
        cVar.x("gcm.n.notification_priority");
        cVar.x("gcm.n.visibility");
        cVar.x("gcm.n.notification_count");
        cVar.w("gcm.n.sticky");
        cVar.w("gcm.n.local_only");
        cVar.w("gcm.n.default_sound");
        cVar.w("gcm.n.default_vibrate_timings");
        cVar.w("gcm.n.default_light_settings");
        String E10 = cVar.E("gcm.n.event_time");
        if (!TextUtils.isEmpty(E10)) {
            try {
                Long.parseLong(E10);
            } catch (NumberFormatException unused) {
                c.N("gcm.n.event_time");
            }
        }
        cVar.z();
        cVar.F();
    }
}
