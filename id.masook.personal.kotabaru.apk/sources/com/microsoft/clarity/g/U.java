package com.microsoft.clarity.g;

import H7.r;
import I7.n;
import I7.o;
import android.content.Context;
import com.google.android.gms.internal.measurement.C1;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.ingest.AssetCheck;
import com.microsoft.clarity.models.repositories.RepositoryAsset;
import com.microsoft.clarity.models.repositories.WebRepositoryAsset;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.n.b;
import com.microsoft.clarity.n.c;
import com.microsoft.clarity.n.f;
import com.microsoft.clarity.o.a;
import com.microsoft.clarity.o.e;
import com.microsoft.clarity.p.d;
import com.microsoft.clarity.q.l;
import com.microsoft.clarity.q.s;
import com.microsoft.clarity.q.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.k;

public final class U {

    /* renamed from: g  reason: collision with root package name */
    public static final ConcurrentHashMap f14780g = new ConcurrentHashMap();

    /* renamed from: h  reason: collision with root package name */
    public static final int f14781h = 5;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14782a;

    /* renamed from: b  reason: collision with root package name */
    public final F f14783b;

    /* renamed from: c  reason: collision with root package name */
    public final b0 f14784c;

    /* renamed from: d  reason: collision with root package name */
    public final a f14785d;

    /* renamed from: e  reason: collision with root package name */
    public final com.microsoft.clarity.n.a f14786e;

    /* renamed from: f  reason: collision with root package name */
    public final DynamicConfig f14787f = com.microsoft.clarity.b.a.f14695k;

    public U(Context context, F f9, String str) {
        k.f(context, "context");
        k.f(f9, "networkUsageTracker");
        k.f(str, "projectId");
        this.f14782a = context;
        this.f14783b = f9;
        b0 b9 = com.microsoft.clarity.b.a.b(context, str);
        this.f14784c = b9;
        this.f14785d = com.microsoft.clarity.b.a.a(context, b9, f9);
        this.f14786e = com.microsoft.clarity.b.a.b(context);
    }

    public final void a(boolean z9) {
        List p02;
        c cVar = (c) this.f14786e;
        cVar.getClass();
        synchronized (c.f15232b) {
            try {
                List<File> a3 = d.a(cVar.f15233a, (String) null, System.currentTimeMillis() - ((long) 259200000), 1);
                ArrayList arrayList = new ArrayList(o.L(a3));
                for (File a7 : a3) {
                    arrayList.add(cVar.f15233a.a(a7));
                }
                ArrayList arrayList2 = new ArrayList(o.L(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(SessionMetadata.Companion.fromJson((String) it.next()));
                }
                p02 = n.p0(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (SessionMetadata sessionMetadata : n.l0(p02, new N())) {
            try {
                String sessionId = sessionMetadata.getSessionId();
                a(sessionId, new Q(this, sessionMetadata, sessionId, z9));
            } catch (Exception e9) {
                if (!(e9 instanceof FileNotFoundException)) {
                    this.f14784c.a(e9, ErrorType.UploadSession, (PageMetadata) null);
                }
            }
        }
    }

    public final void a(SessionMetadata sessionMetadata, f fVar) {
        r rVar;
        AssetCheck assetCheck;
        k.f(sessionMetadata, "sessionMetadata");
        k.f(fVar, "sessionRepository");
        try {
            if (!sessionMetadata.getLeanSession()) {
                if (this.f14783b.f14742a != null) {
                    long j = (long) 86400000;
                    if (sessionMetadata.getTimestamp() / j == System.currentTimeMillis() / j) {
                        F f9 = this.f14783b;
                        if (f9.f14742a != null) {
                            String string = f9.f14743b.getString(f9.f14745d, "");
                            String format = DateFormat.getDateInstance(3, Locale.UK).format(new Date());
                            k.e(format, "getDateInstance(DateForm…Locale.UK).format(Date())");
                            boolean a3 = k.a(string, format);
                            long j5 = 0;
                            if (a3) {
                                j5 = f9.f14743b.getLong(f9.f14744c, 0);
                            }
                            Long l5 = f9.f14742a;
                            k.c(l5);
                            if (j5 / ((long) 1048576) >= l5.longValue()) {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
                List a7 = fVar.a(sessionMetadata.getSessionId());
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object next : a7) {
                    if (hashSet.add(((RepositoryAsset) next).getId())) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(o.L(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    RepositoryAsset repositoryAsset = (RepositoryAsset) it.next();
                    if (repositoryAsset instanceof WebRepositoryAsset) {
                        assetCheck = new AssetCheck((String) null, repositoryAsset.getId(), ((WebRepositoryAsset) repositoryAsset).getVersion(), repositoryAsset.getType().ordinal());
                    } else {
                        assetCheck = new AssetCheck(repositoryAsset.getId(), (String) null, (String) null, repositoryAsset.getType().ordinal());
                    }
                    arrayList2.add(assetCheck);
                }
                Map a9 = ((e) this.f14785d).a(sessionMetadata, arrayList2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : a9.entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object next2 : a7) {
                    if (!linkedHashMap.containsKey(((RepositoryAsset) next2).getId())) {
                        arrayList3.add(next2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(o.L(arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    rVar = r.f2055a;
                    if (!hasNext) {
                        break;
                    }
                    RepositoryAsset repositoryAsset2 = (RepositoryAsset) it2.next();
                    String sessionId = sessionMetadata.getSessionId();
                    AssetType type = repositoryAsset2.getType();
                    String id2 = repositoryAsset2.getId();
                    k.f(sessionId, "sessionId");
                    k.f(type, "type");
                    k.f(id2, "identifier");
                    com.microsoft.clarity.p.e a10 = fVar.a(type);
                    String a11 = f.a(sessionId, id2);
                    LogLevel logLevel = l.f15423a;
                    l.b("Deleting Asset " + a11 + " from session " + sessionId + " repository");
                    k.f(a11, "filename");
                    d.a((com.microsoft.clarity.p.c) a10, a11, false, false, 6).delete();
                    arrayList4.add(rVar);
                }
                Semaphore semaphore = new Semaphore(5);
                ArrayList arrayList5 = new ArrayList();
                for (Object next3 : a7) {
                    if (linkedHashMap.containsKey(((RepositoryAsset) next3).getId())) {
                        arrayList5.add(next3);
                    }
                }
                ArrayList arrayList6 = new ArrayList(o.L(arrayList5));
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(CompletableFuture.supplyAsync(new i5.a(semaphore, fVar, sessionMetadata, (RepositoryAsset) it3.next(), this)));
                }
                ArrayList arrayList7 = new ArrayList(o.L(arrayList6));
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    C1.n(it4.next()).get();
                    arrayList7.add(rVar);
                }
            }
        } catch (Exception e9) {
            l.c("Assets upload failed for session " + sessionMetadata.getSessionId() + " with Error: " + e9 + '.');
        }
    }

    /* JADX INFO: finally extract failed */
    public static final r a(Semaphore semaphore, b bVar, SessionMetadata sessionMetadata, RepositoryAsset repositoryAsset, U u9) {
        k.f(semaphore, "$semaphore");
        k.f(bVar, "$sessionRepository");
        k.f(sessionMetadata, "$sessionMetadata");
        k.f(repositoryAsset, "$asset");
        k.f(u9, "this$0");
        try {
            semaphore.acquire();
            if (v.a(new S(repositoryAsset, u9, sessionMetadata)) instanceof s) {
                String sessionId = sessionMetadata.getSessionId();
                AssetType type = repositoryAsset.getType();
                String id2 = repositoryAsset.getId();
                k.f(sessionId, "sessionId");
                k.f(type, "type");
                k.f(id2, "identifier");
                com.microsoft.clarity.p.e a3 = ((f) bVar).a(type);
                String a7 = f.a(sessionId, id2);
                LogLevel logLevel = l.f15423a;
                l.b("Deleting Asset " + a7 + " from session " + sessionId + " repository");
                k.f(a7, "filename");
                d.a((com.microsoft.clarity.p.c) a3, a7, false, false, 6).delete();
            } else {
                l.c("Asset '" + repositoryAsset.getId() + "' upload failed for session " + sessionMetadata.getSessionId() + '.');
            }
            semaphore.release();
            return r.f2055a;
        } catch (Throwable th) {
            semaphore.release();
            throw th;
        }
    }

    public static final Object a(V7.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return lVar.invoke(obj);
    }

    public static void a(String str, Q q5) {
        Object i6 = f14780g.computeIfAbsent(str, new i5.b(T.f14779a));
        k.e(i6, "sessionLocks.computeIfAbsent(key) { Object() }");
        synchronized (i6) {
            q5.invoke();
        }
    }
}
