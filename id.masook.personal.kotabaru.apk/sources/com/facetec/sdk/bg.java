package com.facetec.sdk;

import K.e;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.app.ActivityCompat;
import java.util.concurrent.atomic.AtomicBoolean;

abstract class bg extends Activity {

    /* renamed from: a  reason: collision with root package name */
    Handler f10049a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f10050b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    ch f10051c;

    /* renamed from: d  reason: collision with root package name */
    RelativeLayout f10052d;

    /* renamed from: e  reason: collision with root package name */
    View f10053e;

    public enum d {
        NOT_GRANTED,
        DENIED_ALWAYS,
        GRANTED
    }

    private synchronized void s() {
        if (!c() && !isFinishing()) {
            c(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() {
        if (!hasWindowFocus()) {
            C0497q.d((Context) this, C0469c.FACETEC_SDK_ACTIVITY_CONTEXT_SWITCH_TRIGGERED, (String) null, (Throwable) null);
            s();
        }
    }

    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public abstract void b();

    public abstract void b(String str);

    public abstract void c(boolean z9);

    public final boolean c() {
        return this.f10050b.get();
    }

    public abstract void d();

    public final void e() {
        ActivityCompat.s(this, new String[]{"android.permission.CAMERA"}, 0);
        a(true);
    }

    public abstract void e(String str);

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public abstract void i();

    public abstract void j();

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public abstract void o();

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (bh.c(configuration)) {
            r();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.f10049a;
        if (handler != null) {
            handler.removeCallbacks((Runnable) null);
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        try {
            super.onResume();
            ah.d(true);
            this.f10049a.postDelayed(new M(this, 4), 1000);
        } catch (Throwable th) {
            C0497q.d((Context) this, C0469c.ON_RESUME_ERROR, "Error detected in onResume(). Ending the session.", th);
            e(as.x);
        }
    }

    public void onStart() {
        super.onStart();
    }

    public abstract void p();

    public abstract void r();

    public abstract void t();

    public final d a() {
        if (Build.VERSION.SDK_INT < 23) {
            return d.GRANTED;
        }
        if (e.a(this, "android.permission.CAMERA") == 0) {
            return d.GRANTED;
        }
        if (!bh.j((Context) this).getBoolean("cameraPermissionsShown", false) || ActivityCompat.t(this, "android.permission.CAMERA")) {
            return d.NOT_GRANTED;
        }
        return d.DENIED_ALWAYS;
    }

    public final void a(boolean z9) {
        this.f10050b.set(z9);
    }
}
