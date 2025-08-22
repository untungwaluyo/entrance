package io.sentry;

import D8.a;
import com.bumptech.glide.d;
import io.sentry.cache.e;
import io.sentry.cache.tape.f;
import io.sentry.protocol.C;
import io.sentry.protocol.r;
import io.sentry.util.h;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Iterator;

/* renamed from: io.sentry.w1  reason: case insensitive filesystem */
public final /* synthetic */ class C1264w1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19518a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m2 f19519b;

    public /* synthetic */ C1264w1(m2 m2Var, int i6) {
        this.f19518a = i6;
        this.f19519b = m2Var;
    }

    public final void run() {
        a aVar;
        FileOutputStream fileOutputStream;
        BufferedWriter bufferedWriter;
        switch (this.f19518a) {
            case 0:
                this.f19519b.loadLazyFields();
                return;
            case 1:
                m2 m2Var = this.f19519b;
                String cacheDirPathWithoutDsn = m2Var.getCacheDirPathWithoutDsn();
                if (cacheDirPathWithoutDsn != null) {
                    File file = new File(cacheDirPathWithoutDsn, "app_start_profiling_config");
                    try {
                        d.h(file);
                        if (!m2Var.isEnableAppStartProfiling() && !m2Var.isStartProfilerOnAppStart()) {
                            return;
                        }
                        if (!m2Var.isStartProfilerOnAppStart() && !m2Var.isTracingEnabled()) {
                            m2Var.getLogger().h(S1.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                            return;
                        } else if (file.createNewFile()) {
                            if (m2Var.isEnableAppStartProfiling()) {
                                aVar = m2Var.getInternalTracesSampler().a(new C1219j1(new E2("app.launch", C.CUSTOM, "profile", (a) null), Double.valueOf(h.a().c())));
                            } else {
                                aVar = new a(Boolean.FALSE, (Double) null);
                            }
                            C1270y1 y1Var = new C1270y1(m2Var, aVar);
                            fileOutputStream = new FileOutputStream(file);
                            bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, C1267x1.f19539e));
                            m2Var.getSerializer().e(y1Var, bufferedWriter);
                            bufferedWriter.close();
                            fileOutputStream.close();
                            return;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        m2Var.getLogger().q(S1.ERROR, "Unable to create app start profiling config file. ", th);
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                m2 m2Var2 = this.f19519b;
                Iterator<Q> it = m2Var2.getOptionsObservers().iterator();
                while (it.hasNext()) {
                    String release = m2Var2.getRelease();
                    io.sentry.cache.d dVar = (io.sentry.cache.d) it.next();
                    if (release == null) {
                        dVar.a("release.json");
                    } else {
                        dVar.b(release, "release.json");
                    }
                    String proguardUuid = m2Var2.getProguardUuid();
                    if (proguardUuid == null) {
                        dVar.a("proguard-uuid.json");
                    } else {
                        dVar.b(proguardUuid, "proguard-uuid.json");
                    }
                    r sdkVersion = m2Var2.getSdkVersion();
                    if (sdkVersion == null) {
                        dVar.a("sdk-version.json");
                    } else {
                        dVar.b(sdkVersion, "sdk-version.json");
                    }
                    String dist = m2Var2.getDist();
                    if (dist == null) {
                        dVar.a("dist.json");
                    } else {
                        dVar.b(dist, "dist.json");
                    }
                    String environment = m2Var2.getEnvironment();
                    if (environment == null) {
                        dVar.a("environment.json");
                    } else {
                        dVar.b(environment, "environment.json");
                    }
                    dVar.b(m2Var2.getTags(), "tags.json");
                    Double d9 = m2Var2.getSessionReplay().f19308b;
                    if (d9 == null) {
                        dVar.a("replay-error-sample-rate.json");
                    } else {
                        dVar.b(d9.toString(), "replay-error-sample-rate.json");
                    }
                }
                e findPersistingScopeObserver = m2Var2.findPersistingScopeObserver();
                if (findPersistingScopeObserver != null) {
                    try {
                        ((f) findPersistingScopeObserver.f18864b.a()).clear();
                    } catch (IOException e9) {
                        findPersistingScopeObserver.f18863a.getLogger().q(S1.ERROR, "Failed to clear breadcrumbs from file queue", e9);
                    }
                    findPersistingScopeObserver.h("user.json");
                    findPersistingScopeObserver.h("level.json");
                    findPersistingScopeObserver.h("request.json");
                    findPersistingScopeObserver.h("fingerprint.json");
                    findPersistingScopeObserver.h("contexts.json");
                    findPersistingScopeObserver.h("extras.json");
                    findPersistingScopeObserver.h("tags.json");
                    findPersistingScopeObserver.h("trace.json");
                    findPersistingScopeObserver.h("transaction.json");
                    return;
                }
                return;
            default:
                C1255t1.f19396a.k(this.f19519b.getFlushTimeoutMillis());
                return;
        }
        throw th;
        throw th;
    }
}
