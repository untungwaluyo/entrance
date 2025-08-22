package androidx.work.impl.background.systemjob;

import A1.c;
import I4.C0094h;
import I4.w;
import K.b;
import L8.h;
import N.a;
import V2.n;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import c1.G;
import d1.C0834a;
import d1.C0836c;
import d1.i;
import d1.r;
import java.util.Arrays;
import java.util.HashMap;
import l1.j;

public class SystemJobService extends JobService implements C0834a {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f7966e = 0;

    /* renamed from: a  reason: collision with root package name */
    public r f7967a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f7968b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final h f7969c = new h((byte) 0, 26);

    /* renamed from: d  reason: collision with root package name */
    public n f7970d;

    static {
        G.c("SystemJobService");
    }

    public static void b(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(c.k("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static j c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void a(j jVar, boolean z9) {
        b("onExecuted");
        G b9 = G.b();
        String str = jVar.f20361a;
        b9.getClass();
        JobParameters jobParameters = (JobParameters) this.f7968b.remove(jVar);
        this.f7969c.B(jVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z9);
        }
    }

    public final void onCreate() {
        super.onCreate();
        try {
            r F4 = r.F(getApplicationContext());
            this.f7967a = F4;
            C0836c cVar = F4.f15638h;
            this.f7970d = new n(cVar, F4.f15636f);
            cVar.a(this);
        } catch (IllegalStateException e9) {
            if (Application.class.equals(getApplication().getClass())) {
                G.b().getClass();
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e9);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        r rVar = this.f7967a;
        if (rVar != null) {
            rVar.f15638h.g(this);
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        n nVar;
        b("onStartJob");
        if (this.f7967a == null) {
            G.b().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        j c9 = c(jobParameters);
        if (c9 == null) {
            G.b().getClass();
            return false;
        }
        HashMap hashMap = this.f7968b;
        if (hashMap.containsKey(c9)) {
            G b9 = G.b();
            c9.toString();
            b9.getClass();
            return false;
        }
        G b10 = G.b();
        c9.toString();
        b10.getClass();
        hashMap.put(c9, jobParameters);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            nVar = new n(11);
            if (b.h(jobParameters) != null) {
                nVar.f5931c = Arrays.asList(b.h(jobParameters));
            }
            if (b.g(jobParameters) != null) {
                nVar.f5930b = Arrays.asList(b.g(jobParameters));
            }
            if (i6 >= 28) {
                a.d(jobParameters);
            }
        } else {
            nVar = null;
        }
        n nVar2 = this.f7970d;
        i F4 = this.f7969c.F(c9);
        nVar2.getClass();
        ((w) nVar2.f5931c).i(new C0094h(nVar2, F4, nVar, 6));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        int i6;
        b("onStopJob");
        if (this.f7967a == null) {
            G.b().getClass();
            return true;
        }
        j c9 = c(jobParameters);
        if (c9 == null) {
            G.b().getClass();
            return false;
        }
        G b9 = G.b();
        c9.toString();
        b9.getClass();
        this.f7968b.remove(c9);
        i B9 = this.f7969c.B(c9);
        if (B9 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                i6 = P.a.a(jobParameters);
            } else {
                i6 = -512;
            }
            n nVar = this.f7970d;
            nVar.getClass();
            nVar.A(B9, i6);
        }
        C0836c cVar = this.f7967a.f15638h;
        String str = c9.f20361a;
        synchronized (cVar.f15597k) {
            contains = cVar.f15596i.contains(str);
        }
        return !contains;
    }
}
