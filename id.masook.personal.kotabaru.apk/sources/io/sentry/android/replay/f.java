package io.sentry.android.replay;

import V7.a;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.protocol.t;
import java.io.File;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class f extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18731h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ i f18732i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(i iVar, int i6) {
        super(0);
        this.f18731h = i6;
        this.f18732i = iVar;
    }

    public final Object invoke() {
        switch (this.f18731h) {
            case 0:
                i iVar = this.f18732i;
                if (iVar.b() == null) {
                    return null;
                }
                File file = new File(iVar.b(), ".ongoing_segment");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            default:
                i iVar2 = this.f18732i;
                m2 m2Var = iVar2.f18744a;
                k.f(m2Var, "options");
                t tVar = iVar2.f18745b;
                k.f(tVar, "replayId");
                String cacheDirPath = m2Var.getCacheDirPath();
                if (cacheDirPath == null || cacheDirPath.length() == 0) {
                    m2Var.getLogger().h(S1.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                    return null;
                }
                String cacheDirPath2 = m2Var.getCacheDirPath();
                k.c(cacheDirPath2);
                File file2 = new File(cacheDirPath2, "replay_" + tVar);
                file2.mkdirs();
                return file2;
        }
    }
}
