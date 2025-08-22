package H2;

import F2.b;
import I2.D;
import S2.e;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import u.f;

public final class l implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1924a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f1925b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f1926c = new AtomicReference((Object) null);

    /* renamed from: d  reason: collision with root package name */
    public final e f1927d = new e(Looper.getMainLooper(), 0);

    /* renamed from: e  reason: collision with root package name */
    public final F2.e f1928e;

    /* renamed from: f  reason: collision with root package name */
    public final f f1929f;

    /* renamed from: g  reason: collision with root package name */
    public final e f1930g;

    public l(f fVar, e eVar) {
        F2.e eVar2 = F2.e.f1142d;
        this.f1924a = fVar;
        this.f1928e = eVar2;
        this.f1929f = new f(0);
        this.f1930g = eVar;
        fVar.c(this);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H2.f, java.lang.Object] */
    public final Activity a() {
        Activity g5 = this.f1924a.g();
        D.g(g5);
        return g5;
    }

    public final void b(Bundle bundle) {
        B b9;
        if (bundle != null) {
            AtomicReference atomicReference = this.f1926c;
            if (bundle.getBoolean("resolving_error", false)) {
                b9 = new B(new b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                b9 = null;
            }
            atomicReference.set(b9);
        }
    }

    public final void c() {
        this.f1925b = false;
        e eVar = this.f1930g;
        eVar.getClass();
        synchronized (e.f1903r) {
            try {
                if (eVar.f1914k == this) {
                    eVar.f1914k = null;
                    eVar.f1915l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (!this.f1929f.isEmpty()) {
            this.f1930g.a(this);
        }
    }

    public final void onCancel(DialogInterface dialogInterface) {
        int i6;
        b bVar = new b(13, (PendingIntent) null);
        AtomicReference atomicReference = this.f1926c;
        B b9 = (B) atomicReference.get();
        if (b9 == null) {
            i6 = -1;
        } else {
            i6 = b9.f1886a;
        }
        atomicReference.set((Object) null);
        this.f1930g.h(bVar, i6);
    }
}
