package com.facetec.sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.Timer;

final class cb implements SensorEventListener {

    /* renamed from: a  reason: collision with root package name */
    private Sensor f10408a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<c> f10409b = new WeakReference<>((Object) null);

    /* renamed from: c  reason: collision with root package name */
    private Timer f10410c;

    /* renamed from: d  reason: collision with root package name */
    private Context f10411d;

    /* renamed from: e  reason: collision with root package name */
    private Timer f10412e;

    /* renamed from: f  reason: collision with root package name */
    private int f10413f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10414g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10415h;

    /* renamed from: i  reason: collision with root package name */
    private WeakReference<ch> f10416i = new WeakReference<>((Object) null);

    @FunctionalInterface
    public interface c {
        void onDarkLightDetected();
    }

    public cb(Context context) {
        this.f10411d = context.getApplicationContext();
        this.f10415h = false;
        this.f10414g = false;
        this.f10413f = 0;
        this.f10408a = b().getDefaultSensor(5);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: byte} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void f() {
        /*
            r8 = this;
            int r0 = r8.f10413f
            r1 = 1
            int r0 = r0 + r1
            r8.f10413f = r0
            java.lang.ref.WeakReference<com.facetec.sdk.ch> r0 = r8.f10416i
            java.lang.Object r0 = r0.get()
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0
            if (r0 == 0) goto L_0x005a
            boolean r2 = r8.f10414g
            if (r2 == 0) goto L_0x0018
            int r2 = r8.f10413f
            if (r2 <= r1) goto L_0x005a
        L_0x0018:
            com.facetec.sdk.ch$e r0 = r0.i()
            if (r0 == 0) goto L_0x005a
            byte[] r2 = r0.f10530a
            if (r2 == 0) goto L_0x005a
            int r3 = r0.f10531b
            int r0 = r0.f10532d
            int r3 = r3 * r0
            int r0 = r3 / 4
            r4 = 0
            r5 = 0
            r6 = 0
        L_0x002d:
            if (r1 > r3) goto L_0x0046
            int r7 = r1 + -1
            byte r7 = r2[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r6 = r6 + r7
            r7 = 8421504(0x808080, float:1.180104E-38)
            int r7 = r1 % r7
            if (r7 != 0) goto L_0x0043
            float r6 = (float) r6
            float r7 = (float) r0
            float r6 = r6 / r7
            float r6 = r6 + r5
            r5 = r6
            r6 = 0
        L_0x0043:
            int r1 = r1 + 4
            goto L_0x002d
        L_0x0046:
            float r1 = (float) r6
            float r0 = (float) r0
            float r1 = r1 / r0
            float r1 = r1 + r5
            int r0 = (int) r1
            long r0 = (long) r0
            float r0 = (float) r0
            r1 = 1117126656(0x42960000, float:75.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0057
            r8.d()
            return
        L_0x0057:
            r8.c()
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cb.f():void");
    }

    public final void e() {
        this.f10415h = true;
        Sensor sensor = this.f10408a;
        if (sensor != null) {
            this.f10408a = null;
            db.d(new D(this, sensor, 10));
        }
        c();
        Timer timer = this.f10410c;
        if (timer != null) {
            timer.cancel();
            this.f10410c = null;
        }
        this.f10409b.clear();
    }

    public final void onAccuracyChanged(Sensor sensor, int i6) {
    }

    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (!this.f10415h) {
            this.f10413f = 0;
            if (sensorEvent.values[0] < 3.0f) {
                d();
            } else {
                c();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(cb cbVar) {
        b().registerListener(cbVar, this.f10408a, 0);
    }

    private SensorManager b() {
        return (SensorManager) this.f10411d.getSystemService("sensor");
    }

    private void c() {
        Timer timer = this.f10412e;
        if (timer != null) {
            timer.cancel();
            this.f10412e = null;
        }
    }

    public final synchronized void d(c cVar, ch chVar) {
        try {
            this.f10409b = new WeakReference<>(cVar);
            this.f10416i = new WeakReference<>(chVar);
            if (this.f10408a != null) {
                new Handler().postDelayed(new D(this, this, 9), 50);
                this.f10414g = true;
            }
            dk dkVar = new dk(new Q0(this, 0));
            Timer timer = new Timer();
            this.f10410c = timer;
            try {
                timer.scheduleAtFixedRate(dkVar, 500, 1000);
            } catch (IllegalStateException unused) {
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Sensor sensor) {
        b().unregisterListener(this, sensor);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        c cVar = this.f10409b.get();
        if (cVar != null) {
            cVar.onDarkLightDetected();
            e();
        }
    }

    private synchronized void d() {
        if (this.f10412e == null) {
            Timer timer = new Timer();
            this.f10412e = timer;
            try {
                timer.schedule(new dk(new Q0(this, 1)), 200);
            } catch (IllegalStateException unused) {
            }
        }
    }
}
