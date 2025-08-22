package com.microsoft.clarity.g;

import V7.a;
import com.microsoft.clarity.models.SessionMetadata;
import kotlin.jvm.internal.l;

public final class Q extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ U f14772a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SessionMetadata f14773b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f14774c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f14775d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Q(U u9, SessionMetadata sessionMetadata, String str, boolean z9) {
        super(0);
        this.f14772a = u9;
        this.f14773b = sessionMetadata;
        this.f14774c = str;
        this.f14775d = z9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x01a1 A[Catch:{ Exception -> 0x0163 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01ed A[Catch:{ Exception -> 0x0163 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x017f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r19 = this;
            r1 = r19
            r2 = 1
            com.microsoft.clarity.g.U r0 = r1.f14772a
            com.microsoft.clarity.models.SessionMetadata r3 = r1.f14773b
            r0.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r3.getTimestamp()
            r0 = 259200000(0xf731400, float:1.1984677E-29)
            long r8 = (long) r0
            long r8 = r4 - r8
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x001f
        L_0x001c:
            r2 = r1
            goto L_0x0225
        L_0x001f:
            java.lang.Long r0 = r3.getLastUploadedPayloadTimestamp()
            if (r0 == 0) goto L_0x0035
            long r6 = r0.longValue()
            long r4 = r4 - r6
            r0 = 60000(0xea60, float:8.4078E-41)
            long r6 = (long) r0
            long r4 = r4 / r6
            r6 = 25
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L_0x001c
        L_0x0035:
            java.lang.Object r0 = com.microsoft.clarity.b.a.f14686a
            com.microsoft.clarity.g.U r0 = r1.f14772a
            android.content.Context r0 = r0.f14782a
            com.microsoft.clarity.models.SessionMetadata r3 = r1.f14773b
            int r3 = r3.getLocalStorageVersion()
            com.microsoft.clarity.n.b r0 = com.microsoft.clarity.b.a.b((android.content.Context) r0, (int) r3)
            java.lang.String r3 = r1.f14774c
            boolean r4 = r1.f14775d
            r5 = r0
            com.microsoft.clarity.n.f r5 = (com.microsoft.clarity.n.f) r5
            java.util.List r0 = r5.a((java.lang.String) r3, (boolean) r4)
            r3 = 0
        L_0x0051:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L_0x001c
            int r4 = r3 + 1
            int r6 = com.microsoft.clarity.g.U.f14781h
            if (r3 >= r6) goto L_0x001c
            com.microsoft.clarity.g.O r3 = new com.microsoft.clarity.g.O
            r3.<init>()
            com.microsoft.clarity.g.P r6 = new com.microsoft.clarity.g.P
            r6.<init>(r3)
            java.util.List r0 = I7.n.l0(r0, r6)
            com.microsoft.clarity.g.U r3 = r1.f14772a
            com.microsoft.clarity.models.SessionMetadata r6 = r1.f14773b
            r3.a((com.microsoft.clarity.models.SessionMetadata) r6, (com.microsoft.clarity.n.f) r5)
            java.util.Iterator r3 = r0.iterator()
        L_0x0076:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x0213
            java.lang.Object r0 = r3.next()
            com.microsoft.clarity.models.PayloadMetadata r0 = (com.microsoft.clarity.models.PayloadMetadata) r0
            com.microsoft.clarity.g.U r6 = r1.f14772a
            com.microsoft.clarity.models.SessionMetadata r7 = r1.f14773b
            r6.getClass()
            java.lang.String r8 = "Uploading payload failed "
            java.lang.String r9 = "Uploaded payload "
            java.lang.String r10 = "Rest of session "
            java.lang.String r11 = "Convert session "
            java.lang.String r12 = "Upload payload "
            java.lang.String r13 = "sessionMetadata"
            kotlin.jvm.internal.k.f(r7, r13)
            java.lang.String r13 = "payloadMetadata"
            kotlin.jvm.internal.k.f(r0, r13)
            com.microsoft.clarity.models.LogLevel r13 = com.microsoft.clarity.q.l.f15423a     // Catch:{ Exception -> 0x012a }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x012a }
            r13.<init>(r12)     // Catch:{ Exception -> 0x012a }
            r13.append(r0)     // Catch:{ Exception -> 0x012a }
            r12 = 46
            r13.append(r12)     // Catch:{ Exception -> 0x012a }
            java.lang.String r13 = r13.toString()     // Catch:{ Exception -> 0x012a }
            com.microsoft.clarity.q.l.b(r13)     // Catch:{ Exception -> 0x012a }
            boolean r13 = r7.getLeanSession()     // Catch:{ Exception -> 0x012a }
            java.lang.String r14 = "sessionId"
            if (r13 != 0) goto L_0x0187
            com.microsoft.clarity.g.F r13 = r6.f14783b     // Catch:{ Exception -> 0x012a }
            java.lang.Long r13 = r13.f14742a     // Catch:{ Exception -> 0x012a }
            if (r13 == 0) goto L_0x0187
            long r15 = r7.getTimestamp()     // Catch:{ Exception -> 0x012a }
            r13 = 86400000(0x5265c00, float:7.82218E-36)
            long r12 = (long) r13     // Catch:{ Exception -> 0x012a }
            long r15 = r15 / r12
            long r17 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x012a }
            long r17 = r17 / r12
            int r12 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r12 != 0) goto L_0x012f
            com.microsoft.clarity.g.F r12 = r6.f14783b     // Catch:{ Exception -> 0x012a }
            java.lang.Long r13 = r12.f14742a     // Catch:{ Exception -> 0x012a }
            if (r13 == 0) goto L_0x0187
            android.content.SharedPreferences r13 = r12.f14743b     // Catch:{ Exception -> 0x012a }
            java.lang.String r15 = r12.f14745d     // Catch:{ Exception -> 0x012a }
            java.lang.String r2 = ""
            java.lang.String r2 = r13.getString(r15, r2)     // Catch:{ Exception -> 0x012a }
            java.util.Locale r13 = java.util.Locale.UK     // Catch:{ Exception -> 0x012a }
            r15 = 3
            java.text.DateFormat r13 = java.text.DateFormat.getDateInstance(r15, r13)     // Catch:{ Exception -> 0x012a }
            java.util.Date r15 = new java.util.Date     // Catch:{ Exception -> 0x012a }
            r15.<init>()     // Catch:{ Exception -> 0x012a }
            java.lang.String r13 = r13.format(r15)     // Catch:{ Exception -> 0x012a }
            java.lang.String r15 = "getDateInstance(DateForm…Locale.UK).format(Date())"
            kotlin.jvm.internal.k.e(r13, r15)     // Catch:{ Exception -> 0x012a }
            boolean r2 = kotlin.jvm.internal.k.a(r2, r13)     // Catch:{ Exception -> 0x012a }
            r15 = r3
            r13 = r4
            r3 = 0
            if (r2 != 0) goto L_0x0106
            r17 = r13
            goto L_0x0110
        L_0x0106:
            android.content.SharedPreferences r2 = r12.f14743b     // Catch:{ Exception -> 0x0126 }
            r17 = r13
            java.lang.String r13 = r12.f14744c     // Catch:{ Exception -> 0x0122 }
            long r3 = r2.getLong(r13, r3)     // Catch:{ Exception -> 0x0122 }
        L_0x0110:
            r2 = 1048576(0x100000, float:1.469368E-39)
            long r1 = (long) r2     // Catch:{ Exception -> 0x0122 }
            long r3 = r3 / r1
            java.lang.Long r1 = r12.f14742a     // Catch:{ Exception -> 0x0122 }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ Exception -> 0x0122 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x0122 }
            int r12 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r12 < 0) goto L_0x018a
            goto L_0x0132
        L_0x0122:
            r0 = move-exception
        L_0x0123:
            r1 = 1
            goto L_0x0203
        L_0x0126:
            r0 = move-exception
            r17 = r13
            goto L_0x0123
        L_0x012a:
            r0 = move-exception
            r15 = r3
            r17 = r4
            goto L_0x0123
        L_0x012f:
            r15 = r3
            r17 = r4
        L_0x0132:
            boolean r1 = r0.isFirstPayload()     // Catch:{ Exception -> 0x0122 }
            if (r1 == 0) goto L_0x0166
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0122 }
            r1.<init>(r11)     // Catch:{ Exception -> 0x0122 }
            java.lang.String r2 = r0.getSessionId()     // Catch:{ Exception -> 0x0122 }
            r1.append(r2)     // Catch:{ Exception -> 0x0122 }
            java.lang.String r2 = " into lean as either maximum daily network usage limit has been reached or session did not get captured today."
            r1.append(r2)     // Catch:{ Exception -> 0x0122 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0122 }
            com.microsoft.clarity.q.l.e(r1)     // Catch:{ Exception -> 0x0122 }
            r1 = 1
            r7.setLeanSession(r1)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r2 = r0.getSessionId()     // Catch:{ Exception -> 0x0163 }
            kotlin.jvm.internal.k.f(r2, r14)     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.n.a r3 = r5.f15238a     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.n.c r3 = (com.microsoft.clarity.n.c) r3     // Catch:{ Exception -> 0x0163 }
            r3.a(r2, r7)     // Catch:{ Exception -> 0x0163 }
            goto L_0x018b
        L_0x0163:
            r0 = move-exception
            goto L_0x0203
        L_0x0166:
            r1 = 1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0163 }
            r2.<init>(r10)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r0 = r0.getSessionId()     // Catch:{ Exception -> 0x0163 }
            r2.append(r0)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r0 = " should be dropped as it is not lean and either maximum daily network usage limit has been reached or session did not get captured today."
            r2.append(r0)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.q.l.e(r0)     // Catch:{ Exception -> 0x0163 }
        L_0x017f:
            r2 = 1
            r1 = r19
            r3 = r15
            r4 = r17
            goto L_0x0076
        L_0x0187:
            r15 = r3
            r17 = r4
        L_0x018a:
            r1 = 1
        L_0x018b:
            boolean r2 = r7.getLeanSession()     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.models.ingest.SerializedSessionPayload r2 = r5.a((boolean) r2, (com.microsoft.clarity.models.PayloadMetadata) r0)     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.o.a r3 = r6.f14785d     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.o.e r3 = (com.microsoft.clarity.o.e) r3     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.models.ingest.PayloadUploadResponse r2 = r3.a((com.microsoft.clarity.models.SessionMetadata) r7, (com.microsoft.clarity.models.ingest.SerializedSessionPayload) r2)     // Catch:{ Exception -> 0x0163 }
            boolean r3 = r2.getSuccessful()     // Catch:{ Exception -> 0x0163 }
            if (r3 == 0) goto L_0x01ed
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0163 }
            r3.<init>(r9)     // Catch:{ Exception -> 0x0163 }
            r3.append(r0)     // Catch:{ Exception -> 0x0163 }
            r4 = 46
            r3.append(r4)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.q.l.b(r3)     // Catch:{ Exception -> 0x0163 }
            r5.a((com.microsoft.clarity.models.PayloadMetadata) r0)     // Catch:{ Exception -> 0x0163 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0163 }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x0163 }
            r7.setLastUploadedPayloadTimestamp(r0)     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.n.a r0 = r6.f14786e     // Catch:{ Exception -> 0x0163 }
            java.lang.String r3 = r7.getSessionId()     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.n.c r0 = (com.microsoft.clarity.n.c) r0     // Catch:{ Exception -> 0x0163 }
            r0.a(r3, r7)     // Catch:{ Exception -> 0x0163 }
            java.util.ArrayList r0 = com.microsoft.clarity.h.b.f14919a     // Catch:{ Exception -> 0x0163 }
            java.lang.String r0 = r7.getSessionId()     // Catch:{ Exception -> 0x0163 }
            kotlin.jvm.internal.k.f(r0, r14)     // Catch:{ Exception -> 0x0163 }
            java.util.ArrayList r3 = com.microsoft.clarity.h.b.f14919a     // Catch:{ Exception -> 0x0163 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x0163 }
        L_0x01dd:
            boolean r4 = r3.hasNext()     // Catch:{ Exception -> 0x0163 }
            if (r4 == 0) goto L_0x017f
            java.lang.Object r4 = r3.next()     // Catch:{ Exception -> 0x0163 }
            V7.p r4 = (V7.p) r4     // Catch:{ Exception -> 0x0163 }
            r4.invoke(r0, r2)     // Catch:{ Exception -> 0x0163 }
            goto L_0x01dd
        L_0x01ed:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0163 }
            r2.<init>(r8)     // Catch:{ Exception -> 0x0163 }
            r2.append(r0)     // Catch:{ Exception -> 0x0163 }
            r0 = 46
            r2.append(r0)     // Catch:{ Exception -> 0x0163 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0163 }
            com.microsoft.clarity.q.l.c(r0)     // Catch:{ Exception -> 0x0163 }
            goto L_0x017f
        L_0x0203:
            boolean r2 = r0 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L_0x0209
            goto L_0x017f
        L_0x0209:
            com.microsoft.clarity.g.b0 r2 = r6.f14784c
            com.microsoft.clarity.models.telemetry.ErrorType r3 = com.microsoft.clarity.models.telemetry.ErrorType.UploadSession
            r4 = 0
            r2.a(r0, r3, r4)
            goto L_0x017f
        L_0x0213:
            r2 = r1
            r17 = r4
            r1 = 1
            java.lang.String r0 = r2.f14774c
            boolean r3 = r2.f14775d
            java.util.List r0 = r5.a((java.lang.String) r0, (boolean) r3)
            r1 = r2
            r3 = r17
            r2 = 1
            goto L_0x0051
        L_0x0225:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.Q.invoke():java.lang.Object");
    }
}
