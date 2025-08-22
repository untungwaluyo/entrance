package com.microsoft.clarity.n;

import H7.g;
import I7.m;
import I7.n;
import I7.o;
import I7.w;
import V3.b;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PayloadMetadata;
import com.microsoft.clarity.models.ingest.SerializedSessionPayload;
import com.microsoft.clarity.models.ingest.analytics.Metric;
import com.microsoft.clarity.models.ingest.analytics.MetricEvent;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.p.c;
import com.microsoft.clarity.p.d;
import d8.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class f implements b {

    /* renamed from: g  reason: collision with root package name */
    public static final List f15236g = b.G(AssetType.Image, AssetType.Typeface, AssetType.Web);

    /* renamed from: h  reason: collision with root package name */
    public static final ConcurrentHashMap f15237h = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final a f15238a;

    /* renamed from: b  reason: collision with root package name */
    public final c f15239b;

    /* renamed from: c  reason: collision with root package name */
    public final c f15240c;

    /* renamed from: d  reason: collision with root package name */
    public final c f15241d;

    /* renamed from: e  reason: collision with root package name */
    public final c f15242e;

    /* renamed from: f  reason: collision with root package name */
    public final c f15243f;

    public f(a aVar, c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
        k.f(aVar, "metadataRepository");
        k.f(cVar, "frameStore");
        k.f(cVar2, "analyticsStore");
        k.f(cVar3, "imageStore");
        k.f(cVar4, "typefaceStore");
        k.f(cVar5, "webStore");
        this.f15238a = aVar;
        this.f15239b = cVar;
        this.f15240c = cVar2;
        this.f15241d = cVar3;
        this.f15242e = cVar4;
        this.f15243f = cVar5;
    }

    public static String b(PayloadMetadata payloadMetadata) {
        k.f(payloadMetadata, "payloadMetadata");
        return payloadMetadata.getSessionId() + '/' + payloadMetadata.getPageNum() + "_" + payloadMetadata.getSequence() + "_" + payloadMetadata.getPageTimestamp() + "_" + payloadMetadata.getStart();
    }

    public final SerializedSessionPayload a(boolean z9, PayloadMetadata payloadMetadata) {
        List arrayList;
        k.f(payloadMetadata, "payloadMetadata");
        if (!z9) {
            arrayList = a(this.f15239b, payloadMetadata);
        } else {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        List a3 = a(this.f15240c, payloadMetadata);
        if (payloadMetadata.getSequence() == 1) {
            a3.add(new MetricEvent(payloadMetadata.getPageTimestamp(), new ScreenMetadata("", "", 0), w.G(new g(Metric.Playback, Long.valueOf(!z9 ? 1 : 0)))).serialize(payloadMetadata.getPageTimestamp()));
        }
        return new SerializedSessionPayload(list, a3, payloadMetadata.getPageNum(), payloadMetadata.getSequence(), payloadMetadata.getStart());
    }

    public final List a(String str, boolean z9) {
        PayloadMetadata payloadMetadata;
        String str2 = str;
        k.f(str2, "sessionId");
        ArrayList g0 = n.g0(d.a(this.f15239b, str2.concat("/"), 0, 2), d.a(this.f15240c, str2.concat("/"), 0, 2));
        ArrayList arrayList = new ArrayList(o.L(g0));
        Iterator it = g0.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getName());
        }
        List<String> V8 = n.V(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : V8) {
            k.e(str3, "it");
            List X2 = l.X(str3, new String[]{"_"}, 6);
            if (X2.size() < 4) {
                payloadMetadata = null;
            } else {
                String str4 = str;
                payloadMetadata = new PayloadMetadata(str4, Integer.parseInt((String) X2.get(0)), Integer.parseInt((String) X2.get(1)), Long.parseLong((String) X2.get(3)), Long.parseLong((String) X2.get(2)), (Long) null, 32, (e) null);
            }
            if (payloadMetadata != null) {
                arrayList2.add(payloadMetadata);
            }
        }
        List p02 = n.p0(arrayList2);
        if (!z9) {
            return p02;
        }
        PayloadMetadata payloadMetadata2 = (PayloadMetadata) f15237h.get(str2);
        ArrayList arrayList3 = new ArrayList();
        for (Object next : p02) {
            PayloadMetadata payloadMetadata3 = (PayloadMetadata) next;
            if (payloadMetadata2 == null || payloadMetadata3.getPageNum() < payloadMetadata2.getPageNum() || (payloadMetadata3.getPageNum() == payloadMetadata2.getPageNum() && payloadMetadata3.getSequence() < payloadMetadata2.getSequence())) {
                arrayList3.add(next);
            }
        }
        return arrayList3;
    }

    public final void a(PayloadMetadata payloadMetadata) {
        k.f(payloadMetadata, "payloadMetadata");
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        com.microsoft.clarity.q.l.b("Delete session payload " + payloadMetadata + '.');
        String b9 = b(payloadMetadata);
        c cVar = this.f15239b;
        k.f(b9, "filename");
        d.a(cVar, b9, false, false, 6).delete();
        d.a(this.f15240c, b9, false, false, 6).delete();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: com.microsoft.clarity.models.repositories.TypefaceRepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: com.microsoft.clarity.models.repositories.ImageRepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: com.microsoft.clarity.models.repositories.RepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: com.microsoft.clarity.models.repositories.WebRepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: com.microsoft.clarity.models.repositories.WebRepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: com.microsoft.clarity.models.repositories.WebRepositoryAsset} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: com.microsoft.clarity.models.repositories.WebRepositoryAsset} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List a(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "sessionId"
            kotlin.jvm.internal.k.f(r1, r2)
            java.util.List r2 = f15236g
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = I7.o.L(r2)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0018:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00d0
            java.lang.Object r4 = r2.next()
            com.microsoft.clarity.models.AssetType r4 = (com.microsoft.clarity.models.AssetType) r4
            java.lang.String r5 = "type"
            kotlin.jvm.internal.k.f(r4, r5)
            com.microsoft.clarity.p.e r5 = r0.a((com.microsoft.clarity.models.AssetType) r4)
            java.lang.String r6 = "/"
            java.lang.String r7 = r1.concat(r6)
            r8 = 2
            java.util.List r5 = com.microsoft.clarity.p.d.a(r5, r7, r8)
            java.util.ArrayList r7 = new java.util.ArrayList
            int r9 = I7.o.L(r5)
            r7.<init>(r9)
            java.util.Iterator r5 = r5.iterator()
        L_0x0045:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x00cb
            java.lang.Object r9 = r5.next()
            java.io.File r9 = (java.io.File) r9
            java.lang.String r9 = r9.getPath()
            java.lang.String r10 = "file.path"
            kotlin.jvm.internal.k.e(r9, r10)
            java.lang.String r10 = r1.concat(r6)
            java.lang.String r12 = d8.l.a0(r9, r10)
            int[] r9 = com.microsoft.clarity.n.e.f15235a
            int r10 = r4.ordinal()
            r9 = r9[r10]
            r10 = 1
            if (r9 == r10) goto L_0x00b3
            if (r9 == r8) goto L_0x009f
            r10 = 3
            if (r9 == r10) goto L_0x0086
            com.microsoft.clarity.models.repositories.RepositoryAsset r9 = new com.microsoft.clarity.models.repositories.RepositoryAsset
            com.microsoft.clarity.p.e r10 = r0.a((com.microsoft.clarity.models.AssetType) r4)
            java.lang.String r11 = a((java.lang.String) r1, (java.lang.String) r12)
            com.microsoft.clarity.p.c r10 = (com.microsoft.clarity.p.c) r10
            java.lang.String r10 = r10.a((java.lang.String) r11)
            r9.<init>(r4, r12, r10)
            goto L_0x00c6
        L_0x0086:
            com.microsoft.clarity.models.repositories.WebRepositoryAsset r9 = new com.microsoft.clarity.models.repositories.WebRepositoryAsset
            com.microsoft.clarity.p.e r10 = r0.a((com.microsoft.clarity.models.AssetType) r4)
            java.lang.String r11 = a((java.lang.String) r1, (java.lang.String) r12)
            com.microsoft.clarity.p.c r10 = (com.microsoft.clarity.p.c) r10
            java.lang.String r13 = r10.a((java.lang.String) r11)
            r16 = 0
            r14 = 0
            r15 = 4
            r11 = r9
            r11.<init>(r12, r13, r14, r15, r16)
            goto L_0x00c6
        L_0x009f:
            com.microsoft.clarity.models.repositories.ImageRepositoryAsset r9 = new com.microsoft.clarity.models.repositories.ImageRepositoryAsset
            com.microsoft.clarity.p.e r10 = r0.a((com.microsoft.clarity.models.AssetType) r4)
            java.lang.String r11 = a((java.lang.String) r1, (java.lang.String) r12)
            com.microsoft.clarity.p.c r10 = (com.microsoft.clarity.p.c) r10
            java.lang.String r10 = r10.a((java.lang.String) r11)
            r9.<init>(r12, r10)
            goto L_0x00c6
        L_0x00b3:
            com.microsoft.clarity.models.repositories.TypefaceRepositoryAsset r9 = new com.microsoft.clarity.models.repositories.TypefaceRepositoryAsset
            com.microsoft.clarity.p.e r10 = r0.a((com.microsoft.clarity.models.AssetType) r4)
            java.lang.String r11 = a((java.lang.String) r1, (java.lang.String) r12)
            com.microsoft.clarity.p.c r10 = (com.microsoft.clarity.p.c) r10
            java.lang.String r10 = r10.a((java.lang.String) r11)
            r9.<init>(r12, r10)
        L_0x00c6:
            r7.add(r9)
            goto L_0x0045
        L_0x00cb:
            r3.add(r7)
            goto L_0x0018
        L_0x00d0:
            java.util.ArrayList r1 = I7.o.M(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.n.f.a(java.lang.String):java.util.List");
    }

    public static void a(c cVar, PayloadMetadata payloadMetadata, String str) {
        k.f(cVar, "eventStore");
        k.f(payloadMetadata, "payloadMetadata");
        k.f(str, "serializedEvent");
        cVar.a(b(payloadMetadata), str.concat("\n"), com.microsoft.clarity.p.f.APPEND);
    }

    public static List a(c cVar, PayloadMetadata payloadMetadata) {
        k.f(cVar, "store");
        k.f(payloadMetadata, "payloadMetadata");
        List X2 = l.X(cVar.b(b(payloadMetadata)), new String[]{"\n"}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object next : X2) {
            if (!k.a(l.e0((String) next).toString(), "")) {
                arrayList.add(next);
            }
        }
        return n.q0(arrayList);
    }

    public final com.microsoft.clarity.p.e a(AssetType assetType) {
        int i6 = e.f15235a[assetType.ordinal()];
        if (i6 == 1) {
            return this.f15242e;
        }
        if (i6 == 2) {
            return this.f15241d;
        }
        if (i6 == 3) {
            return this.f15243f;
        }
        if (i6 != 4) {
            throw new RuntimeException();
        }
        throw new IllegalArgumentException("Unexpected asset type");
    }

    public static String a(String str, String str2) {
        k.f(str, "sessionId");
        k.f(str2, "filename");
        return m.i0(String.valueOf(File.separatorChar), 62, new String[]{str, str2});
    }
}
