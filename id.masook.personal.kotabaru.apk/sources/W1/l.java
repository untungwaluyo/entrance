package W1;

import F3.e;
import Q1.x;
import V2.n;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0324x;
import com.bumptech.glide.b;
import com.bumptech.glide.m;
import d4.C0846b;
import io.sentry.hints.i;
import java.util.HashMap;
import s0.C1690F;
import z4.d;

public final class l implements Handler.Callback {

    /* renamed from: d  reason: collision with root package name */
    public static final C0846b f6167d = new C0846b(16);

    /* renamed from: a  reason: collision with root package name */
    public volatile m f6168a;

    /* renamed from: b  reason: collision with root package name */
    public final f f6169b;

    /* renamed from: c  reason: collision with root package name */
    public final n f6170c = new n(f6167d);

    public l() {
        f fVar;
        if (!x.f4735f || !x.f4734e) {
            fVar = new i(15);
        } else {
            fVar = new e();
        }
        this.f6169b = fVar;
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final m b(Context context) {
        boolean z9;
        if (context != null) {
            char[] cArr = d2.m.f15672a;
            if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    boolean z10 = false;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        return b(fragmentActivity.getApplicationContext());
                    }
                    if (!fragmentActivity.isDestroyed()) {
                        this.f6169b.m(fragmentActivity);
                        Activity a3 = a(fragmentActivity);
                        if (a3 == null || !a3.isFinishing()) {
                            z10 = true;
                        }
                        b a7 = b.a(fragmentActivity.getApplicationContext());
                        C1690F n5 = fragmentActivity.n();
                        n nVar = this.f6170c;
                        nVar.getClass();
                        d2.m.a();
                        C0324x xVar = fragmentActivity.f7199a;
                        d2.m.a();
                        m mVar = (m) ((HashMap) nVar.f5930b).get(xVar);
                        if (mVar != null) {
                            return mVar;
                        }
                        h hVar = new h(xVar);
                        e eVar = new e(nVar, n5);
                        ((C0846b) nVar.f5931c).getClass();
                        m mVar2 = new m(a7, hVar, eVar, fragmentActivity);
                        ((HashMap) nVar.f5930b).put(xVar, mVar2);
                        hVar.d(new j(nVar, xVar));
                        if (z10) {
                            mVar2.c();
                        }
                        return mVar2;
                    }
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                } else if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return b(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f6168a == null) {
                synchronized (this) {
                    try {
                        if (this.f6168a == null) {
                            this.f6168a = new m(b.a(context.getApplicationContext()), new e(15), new d(15), context.getApplicationContext());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f6168a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public final boolean handleMessage(Message message) {
        return false;
    }
}
