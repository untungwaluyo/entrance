package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import android.app.Application;
import android.content.Context;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.ingest.IngestConfigs;
import com.microsoft.clarity.o.b;
import com.microsoft.clarity.o.e;
import com.microsoft.clarity.q.s;
import com.microsoft.clarity.q.t;
import com.microsoft.clarity.q.v;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.h  reason: case insensitive filesystem */
public final class C0721h extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f14663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14664b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0721h(Application application, ClarityConfig clarityConfig) {
        super(0);
        this.f14663a = application;
        this.f14664b = clarityConfig;
    }

    public final Object invoke() {
        Application application = this.f14663a;
        String projectId = this.f14664b.getProjectId();
        k.f(application, "context");
        k.f(projectId, "projectId");
        IngestConfigs ingestConfigs = null;
        e eVar = (e) com.microsoft.clarity.b.a.a(application, com.microsoft.clarity.b.a.b((Context) application, projectId), (F) null);
        eVar.getClass();
        s a3 = v.a(new b(eVar, projectId));
        if (a3 instanceof t) {
            ingestConfigs = ((t) a3).f15432a;
        }
        if (ingestConfigs != null) {
            DynamicConfig.Companion.updateSharedPreferences(application, ingestConfigs);
        }
        return r.f2055a;
    }
}
