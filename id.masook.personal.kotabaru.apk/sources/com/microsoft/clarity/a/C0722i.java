package com.microsoft.clarity.a;

import H7.r;
import I7.m;
import I7.o;
import S7.g;
import S7.h;
import V7.a;
import android.app.Application;
import android.content.Context;
import android.view.View;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.ingest.IngestConfigs;
import com.microsoft.clarity.o.b;
import com.microsoft.clarity.o.e;
import com.microsoft.clarity.p.c;
import com.microsoft.clarity.q.d;
import com.microsoft.clarity.q.s;
import com.microsoft.clarity.q.v;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.i  reason: case insensitive filesystem */
public final class C0722i extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f14665a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14666b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0767f f14667c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0722i(Application application, ClarityConfig clarityConfig, C0767f fVar) {
        super(0);
        this.f14665a = application;
        this.f14666b = clarityConfig;
        this.f14667c = fVar;
    }

    public final Object invoke() {
        boolean z9;
        t tVar;
        r rVar;
        r rVar2;
        t tVar2;
        t tVar3;
        r rVar3;
        t tVar4;
        r rVar4;
        t tVar5;
        DynamicConfig.Companion companion = DynamicConfig.Companion;
        if (!companion.isFetched(this.f14665a)) {
            try {
                new C0721h(this.f14665a, this.f14666b).invoke();
            } catch (Exception unused) {
            }
            z9 = false;
        } else {
            z9 = true;
        }
        t tVar6 = G.f14627a;
        Application application = this.f14665a;
        ClarityConfig clarityConfig = this.f14666b;
        C0767f fVar = this.f14667c;
        IngestConfigs ingestConfigs = null;
        if (!companion.isFetched(application)) {
            com.microsoft.clarity.q.l.c("Clarity failed to fetch project configuration from the servers, please check your network.");
            ((n) fVar).a();
            G.f14628b = false;
        } else {
            com.microsoft.clarity.q.l.d("Clarity server config has been fetched.");
            DynamicConfig a3 = com.microsoft.clarity.b.a.a(application);
            k.c(a3);
            if (a3.getDisableForLowEndDevices() && d.a(application) < 4) {
                com.microsoft.clarity.q.l.d("Low-end device detected - Clarity is disabled on low-end devices (dynamicConfig.disableForLowEndDevices=true).");
                ((n) fVar).a();
                G.f14628b = false;
            } else if (a3.getNetworkMaxDailyDataInMB() != null && a3.getNetworkMaxDailyDataInMB().longValue() <= 0) {
                com.microsoft.clarity.q.l.c("Maximum Daily Network Usage should be either null or positive value (dynamicConfig.networkMaxDailyDataInMB=" + a3.getNetworkMaxDailyDataInMB() + ").");
                ((n) fVar).a();
                G.f14628b = false;
            } else if (a3.isClarityActivated()) {
                synchronized (G.f14640o) {
                    try {
                        G.f14627a = com.microsoft.clarity.b.a.a((Context) application, clarityConfig);
                        if (clarityConfig.getUserId() != null && !clarityConfig.isValidUserId$sdk_prodRelease()) {
                            com.microsoft.clarity.q.l.c("Invalid user id. It cannot be a blank string, it must be a base36 string that is smaller than 1z141z4 and without any uppercase letters. Clarity will generate a random user id and the provided id will be stored as the custom user id, if you would like to override the custom user id, please use Clarity.setCustomUserId(...).");
                            String userId = clarityConfig.getUserId();
                            k.c(userId);
                            G.a(userId);
                        }
                        ArrayList arrayList = G.f14630d;
                        ArrayList arrayList2 = new ArrayList(o.L(arrayList));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            View view = (View) ((WeakReference) it.next()).get();
                            if (view == null || (tVar5 = G.f14627a) == null) {
                                rVar4 = null;
                            } else {
                                tVar5.a(view);
                                rVar4 = r.f2055a;
                            }
                            arrayList2.add(rVar4);
                        }
                        ArrayList arrayList3 = G.f14631e;
                        ArrayList arrayList4 = new ArrayList(o.L(arrayList3));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            View view2 = (View) ((WeakReference) it2.next()).get();
                            if (view2 == null || (tVar4 = G.f14627a) == null) {
                                rVar3 = null;
                            } else {
                                tVar4.b(view2);
                                rVar3 = r.f2055a;
                            }
                            arrayList4.add(rVar3);
                        }
                        SessionStartedCallback sessionStartedCallback = G.f14636k;
                        if (sessionStartedCallback != null) {
                            t tVar7 = G.f14627a;
                            if (tVar7 != null) {
                                tVar7.a(sessionStartedCallback);
                            }
                            G.f14636k = null;
                        }
                        if (G.f14637l) {
                            t tVar8 = G.f14627a;
                            if (tVar8 != null) {
                                tVar8.f15042a.a((V7.l) G.f14638m);
                            }
                            G.f14637l = false;
                            G.f14638m = null;
                        }
                        String str = G.f14632f;
                        if (!(str == null || (tVar3 = G.f14627a) == null)) {
                            tVar3.f15043b.c(str);
                        }
                        String str2 = G.f14633g;
                        if (!(str2 == null || (tVar2 = G.f14627a) == null)) {
                            tVar2.f15043b.b(str2);
                        }
                        String str3 = G.j;
                        t tVar9 = G.f14627a;
                        if (tVar9 != null) {
                            tVar9.f15042a.f15040z = str3;
                        }
                        LinkedHashMap linkedHashMap = G.f14634h;
                        ArrayList arrayList5 = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            t tVar10 = G.f14627a;
                            if (tVar10 != null) {
                                String str4 = (String) entry.getKey();
                                String str5 = (String) entry.getValue();
                                k.f(str4, "key");
                                k.f(str5, "value");
                                tVar10.f15043b.a(str4, str5);
                                rVar2 = r.f2055a;
                            } else {
                                rVar2 = null;
                            }
                            arrayList5.add(rVar2);
                        }
                        ArrayList arrayList6 = G.f14635i;
                        ArrayList arrayList7 = new ArrayList(o.L(arrayList6));
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            String str6 = (String) it3.next();
                            t tVar11 = G.f14627a;
                            if (tVar11 != null) {
                                k.f(str6, "value");
                                tVar11.f15043b.a(str6);
                                rVar = r.f2055a;
                            } else {
                                rVar = null;
                            }
                            arrayList7.add(rVar);
                        }
                        if (G.f14639n && (tVar = G.f14627a) != null) {
                            com.microsoft.clarity.i.r rVar5 = tVar.f15042a;
                            rVar5.f15036u = true;
                            rVar5.b();
                        }
                        G.f14630d.clear();
                        G.f14631e.clear();
                        G.f14632f = null;
                        G.f14633g = null;
                        G.j = null;
                        G.f14634h.clear();
                        G.f14635i.clear();
                        ((n) fVar).a(a3);
                    } finally {
                    }
                }
                com.microsoft.clarity.q.l.d("Clarity started.");
                com.microsoft.clarity.h.a a7 = com.microsoft.clarity.b.a.a((Context) application, a3);
                a7.a(clarityConfig.getProjectId());
                k.f(application, "context");
                com.microsoft.clarity.q.l.d("Cleanup helper started.");
                long currentTimeMillis = System.currentTimeMillis() - ((long) 172800000);
                com.microsoft.clarity.q.l.b("Cancelling jobs before " + currentTimeMillis + '.');
                a7.a(currentTimeMillis);
                c a9 = com.microsoft.clarity.b.a.a((Context) application, "");
                long currentTimeMillis2 = System.currentTimeMillis() - ((long) 259200000);
                com.microsoft.clarity.q.l.b("Deleting files before " + currentTimeMillis2 + '.');
                List a10 = com.microsoft.clarity.p.d.a(a9, (String) null, 3);
                ArrayList arrayList8 = new ArrayList();
                for (Object next : a10) {
                    if (((File) next).lastModified() < currentTimeMillis2) {
                        arrayList8.add(next);
                    }
                }
                Iterator it4 = arrayList8.iterator();
                while (it4.hasNext()) {
                    ((File) it4.next()).delete();
                }
                g gVar = new g(new File(m.i0(String.valueOf(File.separatorChar), 62, new String[]{a9.f15260a})), h.f5390a, 0);
                com.microsoft.clarity.p.a aVar = com.microsoft.clarity.p.a.f15258a;
                k.f(aVar, "predicate");
                c8.c cVar = new c8.c(new g(gVar, aVar));
                while (cVar.hasNext()) {
                    ((File) cVar.next()).delete();
                }
            } else {
                com.microsoft.clarity.q.l.e("Clarity is deactivated.");
                ((n) fVar).a();
            }
        }
        if (z9) {
            Application application2 = this.f14665a;
            String projectId = this.f14666b.getProjectId();
            k.f(application2, "context");
            k.f(projectId, "projectId");
            e eVar = (e) com.microsoft.clarity.b.a.a(application2, com.microsoft.clarity.b.a.b((Context) application2, projectId), (F) null);
            eVar.getClass();
            s a11 = v.a(new b(eVar, projectId));
            if (a11 instanceof com.microsoft.clarity.q.t) {
                ingestConfigs = ((com.microsoft.clarity.q.t) a11).f15432a;
            }
            if (ingestConfigs != null) {
                DynamicConfig.Companion.updateSharedPreferences(application2, ingestConfigs);
            }
        }
        return r.f2055a;
    }
}
