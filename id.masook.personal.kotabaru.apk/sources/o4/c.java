package o4;

import D8.a;
import V2.n;
import android.os.SystemClock;
import android.util.Log;
import f3.C0933j;
import h4.C1045a;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m2.C1406a;
import m2.C1407b;
import m2.C1409d;
import p4.C1586a;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final double f21299a;

    /* renamed from: b  reason: collision with root package name */
    public final double f21300b;

    /* renamed from: c  reason: collision with root package name */
    public final long f21301c;

    /* renamed from: d  reason: collision with root package name */
    public final long f21302d = SystemClock.elapsedRealtime();

    /* renamed from: e  reason: collision with root package name */
    public final int f21303e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayBlockingQueue f21304f;

    /* renamed from: g  reason: collision with root package name */
    public final ThreadPoolExecutor f21305g;

    /* renamed from: h  reason: collision with root package name */
    public final a f21306h;

    /* renamed from: i  reason: collision with root package name */
    public final n f21307i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public long f21308k;

    public c(a aVar, C1586a aVar2, n nVar) {
        double d9 = aVar2.f22193d;
        this.f21299a = d9;
        this.f21300b = aVar2.f22194e;
        this.f21301c = ((long) aVar2.f22195f) * 1000;
        this.f21306h = aVar;
        this.f21307i = nVar;
        int i6 = (int) d9;
        this.f21303e = i6;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i6);
        this.f21304f = arrayBlockingQueue;
        this.f21305g = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.f21308k = 0;
    }

    public final int a() {
        int i6;
        if (this.f21308k == 0) {
            this.f21308k = System.currentTimeMillis();
        }
        int currentTimeMillis = (int) ((System.currentTimeMillis() - this.f21308k) / this.f21301c);
        if (this.f21304f.size() == this.f21303e) {
            i6 = Math.min(100, this.j + currentTimeMillis);
        } else {
            i6 = Math.max(0, this.j - currentTimeMillis);
        }
        if (this.j != i6) {
            this.j = i6;
            this.f21308k = System.currentTimeMillis();
        }
        return i6;
    }

    public final void b(C1045a aVar, C0933j jVar) {
        boolean z9;
        Log.isLoggable("FirebaseCrashlytics", 3);
        if (SystemClock.elapsedRealtime() - this.f21302d < 2000) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f21306h.v(new C1406a(aVar.f16931a, C1409d.f20552c, (C1407b) null), new b(this, jVar, z9, aVar));
    }
}
