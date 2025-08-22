package f1;

import H2.m;
import I.C0032a;
import I4.w;
import V2.n;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.C0433b;
import c1.G;
import d1.C0834a;
import d1.C0836c;
import d1.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import l1.j;
import m1.s;

public final class h implements C0834a {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f16138k = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16139a;

    /* renamed from: b  reason: collision with root package name */
    public final w f16140b;

    /* renamed from: c  reason: collision with root package name */
    public final s f16141c;

    /* renamed from: d  reason: collision with root package name */
    public final C0836c f16142d;

    /* renamed from: e  reason: collision with root package name */
    public final r f16143e;

    /* renamed from: f  reason: collision with root package name */
    public final C0920b f16144f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f16145g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public Intent f16146h = null;

    /* renamed from: i  reason: collision with root package name */
    public SystemAlarmService f16147i;
    public final n j;

    static {
        G.c("SystemAlarmDispatcher");
    }

    public h(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f16139a = applicationContext;
        n nVar = new n(new L8.h((byte) 0, 26));
        r F4 = r.F(systemAlarmService);
        this.f16143e = F4;
        C0433b bVar = F4.f15634d;
        this.f16144f = new C0920b(applicationContext, bVar.f9006d, nVar);
        this.f16141c = new s(bVar.f9009g);
        C0836c cVar = F4.f15638h;
        this.f16142d = cVar;
        w wVar = F4.f15636f;
        this.f16140b = wVar;
        this.j = new n(cVar, wVar);
        cVar.a(this);
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(j jVar, boolean z9) {
        int i6 = C0920b.f16110f;
        Intent intent = new Intent(this.f16139a, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z9);
        C0920b.e(intent, jVar);
        ((m) this.f16140b.f2686e).execute(new C0032a(0, 1, this, intent));
    }

    public final void b(Intent intent, int i6) {
        G b9 = G.b();
        Objects.toString(intent);
        b9.getClass();
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            G.b().getClass();
        } else if (!"ACTION_CONSTRAINTS_CHANGED".equals(action) || !d()) {
            intent.putExtra("KEY_START_ID", i6);
            synchronized (this.f16145g) {
                try {
                    boolean isEmpty = this.f16145g.isEmpty();
                    this.f16145g.add(intent);
                    if (isEmpty) {
                        e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean d() {
        c();
        synchronized (this.f16145g) {
            try {
                Iterator it = this.f16145g.iterator();
                while (it.hasNext()) {
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        c();
        PowerManager.WakeLock a3 = m1.j.a(this.f16139a, "ProcessCommand");
        try {
            a3.acquire();
            this.f16143e.f15636f.i(new g(this, 0));
        } finally {
            a3.release();
        }
    }
}
