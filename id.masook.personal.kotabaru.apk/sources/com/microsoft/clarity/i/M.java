package com.microsoft.clarity.i;

import I7.n;
import android.content.Context;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.g.B;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.g.m0;
import com.microsoft.clarity.h.a;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.PayloadMetadata;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.display.IDisplayFrame;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.ingest.BaseWebViewEvent;
import com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent;
import com.microsoft.clarity.models.ingest.WebViewMutationEvent;
import com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent;
import com.microsoft.clarity.models.ingest.analytics.BaselineEvent;
import com.microsoft.clarity.models.ingest.analytics.FragmentVisibilityEvent;
import com.microsoft.clarity.models.ingest.analytics.ScriptErrorEvent;
import com.microsoft.clarity.models.ingest.analytics.VisibilityEvent;
import com.microsoft.clarity.models.observers.ErrorDisplayFrame;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.n.b;
import com.microsoft.clarity.n.f;
import com.microsoft.clarity.p.c;
import com.microsoft.clarity.p.e;
import com.microsoft.clarity.q.d;
import com.microsoft.clarity.q.g;
import com.microsoft.clarity.q.l;
import io.sentry.android.core.Z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.k;

public final class M implements v {

    /* renamed from: A  reason: collision with root package name */
    public VisibilityEvent f14949A;

    /* renamed from: B  reason: collision with root package name */
    public final LinkedHashMap f14950B;

    /* renamed from: C  reason: collision with root package name */
    public final ArrayList f14951C;

    /* renamed from: D  reason: collision with root package name */
    public final LinkedBlockingDeque f14952D;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14953a;

    /* renamed from: b  reason: collision with root package name */
    public final ClarityConfig f14954b;

    /* renamed from: c  reason: collision with root package name */
    public final DynamicConfig f14955c;

    /* renamed from: d  reason: collision with root package name */
    public final a f14956d;

    /* renamed from: e  reason: collision with root package name */
    public final b f14957e;

    /* renamed from: f  reason: collision with root package name */
    public final F f14958f;

    /* renamed from: g  reason: collision with root package name */
    public final B f14959g;

    /* renamed from: h  reason: collision with root package name */
    public final b0 f14960h;

    /* renamed from: i  reason: collision with root package name */
    public final long f14961i = ((long) d.f15411a.availableProcessors());
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public SessionStartedCallback f14962k;

    /* renamed from: l  reason: collision with root package name */
    public String f14963l;

    /* renamed from: m  reason: collision with root package name */
    public String f14964m;

    /* renamed from: n  reason: collision with root package name */
    public String f14965n;

    /* renamed from: o  reason: collision with root package name */
    public SessionMetadata f14966o;

    /* renamed from: p  reason: collision with root package name */
    public int f14967p;

    /* renamed from: q  reason: collision with root package name */
    public long f14968q;

    /* renamed from: r  reason: collision with root package name */
    public PayloadMetadata f14969r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f14970s;

    /* renamed from: t  reason: collision with root package name */
    public LinkedHashSet f14971t;

    /* renamed from: u  reason: collision with root package name */
    public ScreenMetadata f14972u;

    /* renamed from: v  reason: collision with root package name */
    public Set f14973v;

    /* renamed from: w  reason: collision with root package name */
    public final LinkedHashMap f14974w;
    public final List x;

    /* renamed from: y  reason: collision with root package name */
    public final m0 f14975y;

    /* renamed from: z  reason: collision with root package name */
    public final com.microsoft.clarity.n.d f14976z;

    public M(Context context, ClarityConfig clarityConfig, DynamicConfig dynamicConfig, a aVar, b bVar, F f9, B b9, b0 b0Var) {
        k.f(context, "context");
        k.f(clarityConfig, "config");
        k.f(dynamicConfig, "dynamicConfig");
        k.f(aVar, "jobScheduler");
        k.f(bVar, "sessionRepository");
        k.f(f9, "networkUsageTracker");
        k.f(b9, "installReferrerHelper");
        k.f(b0Var, "telemetryTracker");
        this.f14953a = context;
        this.f14954b = clarityConfig;
        this.f14955c = dynamicConfig;
        this.f14956d = aVar;
        this.f14957e = bVar;
        this.f14958f = f9;
        this.f14959g = b9;
        this.f14960h = b0Var;
        this.j = (long) d.a(context);
        this.f14963l = "";
        this.f14970s = true;
        this.f14971t = new LinkedHashSet();
        this.f14974w = new LinkedHashMap();
        this.x = Collections.synchronizedList(new ArrayList());
        this.f14975y = new m0(context, clarityConfig, new L(this));
        this.f14976z = new com.microsoft.clarity.n.d(context);
        this.f14950B = new LinkedHashMap();
        this.f14951C = new ArrayList();
        this.f14952D = new LinkedBlockingDeque();
        c();
        ArrayList arrayList = com.microsoft.clarity.h.b.f14919a;
        com.microsoft.clarity.h.b.f14919a.add(new w(this));
    }

    public final void a(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        this.f14952D.addFirst(new I(this, str, str2));
    }

    public final boolean b(String str) {
        k.f(str, "customSessionId");
        this.f14952D.addFirst(new H(this, str));
        return true;
    }

    public final boolean c(String str) {
        k.f(str, "customUserId");
        this.f14952D.addFirst(new J(this, str));
        return true;
    }

    public final void d() {
        this.f14952D.add(new K(this));
    }

    public final boolean e() {
        boolean z9;
        if (this.f14970s) {
            PayloadMetadata payloadMetadata = this.f14969r;
            k.c(payloadMetadata);
            if (payloadMetadata.getSequence() <= 100) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f14970s = z9;
            if (!z9) {
                LogLevel logLevel = l.f15423a;
                l.b("Stopping page tracking as tracking payload sequence limit has been exceeded. PageNum: " + this.f14967p + " at Timestamp:" + this.f14968q);
            }
        }
        return !this.f14970s;
    }

    public final void a(String str) {
        k.f(str, "value");
        this.f14952D.add(new G(this, str));
    }

    public final void b() {
        this.f14960h.a("Clarity_LowDeviceMemory_WebViewEventQueueSize", (double) this.x.size());
        this.f14960h.a("Clarity_LowDeviceMemory_SessionManagerTaskQueueSize", (double) this.f14952D.size());
        this.x.clear();
        this.f14952D.clear();
        this.f14951C.clear();
    }

    public final void c() {
        new Thread(new Z(this, 9)).start();
    }

    public final void a(IDisplayFrame iDisplayFrame) {
        k.f(iDisplayFrame, "frame");
        LogLevel logLevel = l.f15423a;
        l.b("Enqueuing display frame task for screen " + iDisplayFrame.getScreenMetadata().getName() + '#' + iDisplayFrame.getScreenMetadata().getActivityHashCode() + '.');
        this.f14952D.add(new A(iDisplayFrame, this));
    }

    public final void a(AnalyticsEvent analyticsEvent) {
        k.f(analyticsEvent, "event");
        if (analyticsEvent instanceof ScriptErrorEvent) {
            PayloadMetadata payloadMetadata = this.f14969r;
            k.c(payloadMetadata);
            payloadMetadata.updateDuration(analyticsEvent.getTimestamp());
            b bVar = this.f14957e;
            PayloadMetadata payloadMetadata2 = this.f14969r;
            k.c(payloadMetadata2);
            f fVar = (f) bVar;
            fVar.getClass();
            f.a(fVar.f15240c, payloadMetadata2, analyticsEvent.serialize(payloadMetadata2.getPageTimestamp()));
            return;
        }
        LogLevel logLevel = l.f15423a;
        l.b("Enqueuing analytics event " + analyticsEvent.getType() + " task received for screen " + analyticsEvent.getScreenMetadata().getName() + '#' + analyticsEvent.getScreenMetadata().getActivityHashCode() + '.');
        this.f14952D.add(new z(analyticsEvent, this));
    }

    public final void b(AnalyticsEvent analyticsEvent) {
        if ((analyticsEvent instanceof VisibilityEvent) && !(analyticsEvent instanceof FragmentVisibilityEvent)) {
            ScreenMetadata screenMetadata = analyticsEvent.getScreenMetadata();
            VisibilityEvent visibilityEvent = this.f14949A;
            String str = null;
            if (k.a(screenMetadata, visibilityEvent != null ? visibilityEvent.getScreenMetadata() : null)) {
                String state = ((VisibilityEvent) analyticsEvent).getState();
                VisibilityEvent visibilityEvent2 = this.f14949A;
                if (visibilityEvent2 != null) {
                    str = visibilityEvent2.getState();
                }
                if (k.a(state, str)) {
                    l.b("Skipping duplicate visibility event.");
                    return;
                }
            }
            this.f14949A = (VisibilityEvent) analyticsEvent;
        }
        a(analyticsEvent.getTimestamp(), analyticsEvent.getScreenMetadata());
        PayloadMetadata payloadMetadata = this.f14969r;
        k.c(payloadMetadata);
        payloadMetadata.updateDuration(analyticsEvent.getTimestamp());
        b bVar = this.f14957e;
        PayloadMetadata payloadMetadata2 = this.f14969r;
        k.c(payloadMetadata2);
        f fVar = (f) bVar;
        fVar.getClass();
        f.a(fVar.f15240c, payloadMetadata2, analyticsEvent.serialize(payloadMetadata2.getPageTimestamp()));
    }

    public final void a(ErrorDisplayFrame errorDisplayFrame) {
        k.f(errorDisplayFrame, "errorDisplayFrame");
        LogLevel logLevel = l.f15423a;
        l.b("Enqueuing error frame task for screen " + errorDisplayFrame.getScreenMetadata().getName() + '#' + errorDisplayFrame.getScreenMetadata().getActivityHashCode() + '.');
        this.f14952D.add(new B(this, errorDisplayFrame));
    }

    public final void a(WebViewMutationEvent webViewMutationEvent) {
        k.f(webViewMutationEvent, "event");
        LogLevel logLevel = l.f15423a;
        l.b("Enqueuing webview mutation task for screen " + webViewMutationEvent.getScreenMetadata().getName() + '#' + webViewMutationEvent.getScreenMetadata().getName() + '.');
        this.f14952D.add(new D(webViewMutationEvent, this));
    }

    public final void a(WebViewAnalyticsEvent webViewAnalyticsEvent) {
        k.f(webViewAnalyticsEvent, "event");
        LogLevel logLevel = l.f15423a;
        l.b("Enqueuing webview analytics task for screen " + webViewAnalyticsEvent.getScreenMetadata().getName() + '#' + webViewAnalyticsEvent.getScreenMetadata().getActivityHashCode() + '.');
        this.f14952D.add(new C(webViewAnalyticsEvent, this));
    }

    public final PageMetadata a() {
        if (this.f14966o == null) {
            return null;
        }
        SessionMetadata sessionMetadata = this.f14966o;
        k.c(sessionMetadata);
        return new PageMetadata(sessionMetadata, this.f14967p);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0145, code lost:
        if (kotlin.jvm.internal.k.a(r5, r6 != null ? r6.getUserId() : null) != false) goto L_0x0147;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x019a, code lost:
        if (r5.getLeanSession() == false) goto L_0x01a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0394  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x04e5  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x04e7  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0570  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x058c  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x05ad  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x05c1  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x05e0  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x06d6 A[LOOP:0: B:145:0x06d0->B:147:0x06d6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02e6  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x030a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.models.display.DisplayFrame r31) {
        /*
            r30 = this;
            r8 = r30
            r11 = 10
            r15 = 3
            r7 = 0
            java.lang.String r0 = "frame"
            r6 = r31
            kotlin.jvm.internal.k.f(r6, r0)
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = r8.f14972u
            com.microsoft.clarity.models.observers.ScreenMetadata r1 = r31.getScreenMetadata()
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            if (r0 == 0) goto L_0x001f
            boolean r0 = r31.isForceStartNewSessionFirstFrame()
            if (r0 == 0) goto L_0x0729
        L_0x001f:
            com.microsoft.clarity.models.SessionMetadata r0 = r8.f14966o
            java.lang.String r1 = "CLARITY_PAGE_NUM"
            java.lang.String r2 = "CLARITY_SESSION_ID"
            java.lang.String r3 = "CLARITY_USER_ID"
            r4 = 46
            r9 = 0
            if (r0 != 0) goto L_0x00d8
            com.microsoft.clarity.n.d r0 = r8.f14976z
            android.content.SharedPreferences r0 = r0.f15234a
            java.lang.String r0 = r0.getString(r3, r9)
            com.microsoft.clarity.n.d r12 = r8.f14976z
            android.content.SharedPreferences r12 = r12.f15234a
            java.lang.String r12 = r12.getString(r2, r9)
            com.microsoft.clarity.models.LogLevel r16 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Loaded cached SessionId: "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r14 = " and cached UserId: "
            r13.append(r14)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            com.microsoft.clarity.q.l.b(r13)
            if (r12 == 0) goto L_0x00d0
            if (r0 != 0) goto L_0x005d
            goto L_0x00d0
        L_0x005d:
            com.microsoft.clarity.n.d r0 = r8.f14976z
            android.content.SharedPreferences r0 = r0.f15234a
            r13 = -1
            int r0 = r0.getInt(r1, r13)
            r8.f14967p = r0
            com.microsoft.clarity.n.b r0 = r8.f14957e     // Catch:{ Exception -> 0x00ba }
            com.microsoft.clarity.n.f r0 = (com.microsoft.clarity.n.f) r0     // Catch:{ Exception -> 0x00ba }
            r0.getClass()     // Catch:{ Exception -> 0x00ba }
            com.microsoft.clarity.n.a r0 = r0.f15238a     // Catch:{ Exception -> 0x00ba }
            com.microsoft.clarity.n.c r0 = (com.microsoft.clarity.n.c) r0     // Catch:{ Exception -> 0x00ba }
            com.microsoft.clarity.models.SessionMetadata r0 = r0.a(r12)     // Catch:{ Exception -> 0x00ba }
            r8.f14966o = r0     // Catch:{ Exception -> 0x00ba }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r12 = "Loading Cached Session Metadata with SessionTimestamp: "
            r0.<init>(r12)
            com.microsoft.clarity.models.SessionMetadata r12 = r8.f14966o
            if (r12 == 0) goto L_0x008d
            long r12 = r12.getTimestamp()
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            goto L_0x008e
        L_0x008d:
            r12 = r9
        L_0x008e:
            r0.append(r12)
            java.lang.String r12 = ", PageNumber: "
            r0.append(r12)
            int r12 = r8.f14967p
            r0.append(r12)
            java.lang.String r12 = " and App Version: "
            r0.append(r12)
            com.microsoft.clarity.models.SessionMetadata r12 = r8.f14966o
            if (r12 == 0) goto L_0x00a9
            java.lang.String r12 = r12.getVersion()
            goto L_0x00aa
        L_0x00a9:
            r12 = r9
        L_0x00aa:
            r0.append(r12)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
            com.microsoft.clarity.models.SessionMetadata r0 = r8.f14966o
            goto L_0x00d6
        L_0x00ba:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r13 = "Failed to load cached session metadata for "
            r0.<init>(r13)
            r0.append(r12)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.c(r0)
        L_0x00ce:
            r0 = r9
            goto L_0x00d6
        L_0x00d0:
            java.lang.String r0 = "No cached session to resume upon."
            com.microsoft.clarity.q.l.b(r0)
            goto L_0x00ce
        L_0x00d6:
            r8.f14966o = r0
        L_0x00d8:
            com.microsoft.clarity.g.F r0 = r8.f14958f
            java.lang.Long r12 = r0.f14742a
            java.lang.String r13 = ""
            if (r12 == 0) goto L_0x0120
            android.content.SharedPreferences r12 = r0.f14743b
            java.lang.String r14 = r0.f14745d
            java.lang.String r12 = r12.getString(r14, r13)
            java.util.Locale r14 = java.util.Locale.UK
            java.text.DateFormat r14 = java.text.DateFormat.getDateInstance(r15, r14)
            java.util.Date r15 = new java.util.Date
            r15.<init>()
            java.lang.String r14 = r14.format(r15)
            java.lang.String r15 = "getDateInstance(DateForm…Locale.UK).format(Date())"
            kotlin.jvm.internal.k.e(r14, r15)
            boolean r12 = kotlin.jvm.internal.k.a(r12, r14)
            r14 = 0
            if (r12 != 0) goto L_0x0105
            goto L_0x010d
        L_0x0105:
            android.content.SharedPreferences r12 = r0.f14743b
            java.lang.String r10 = r0.f14744c
            long r14 = r12.getLong(r10, r14)
        L_0x010d:
            r10 = 1048576(0x100000, float:1.469368E-39)
            long r5 = (long) r10
            long r14 = r14 / r5
            java.lang.Long r0 = r0.f14742a
            kotlin.jvm.internal.k.c(r0)
            long r5 = r0.longValue()
            int r0 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x0120
            r0 = 1
            goto L_0x0121
        L_0x0120:
            r0 = 0
        L_0x0121:
            com.microsoft.clarity.models.SessionMetadata r5 = r8.f14966o
            java.lang.String r10 = "3.4.1"
            java.lang.String r14 = "sessionId"
            if (r5 == 0) goto L_0x01a3
            com.microsoft.clarity.ClarityConfig r5 = r8.f14954b
            boolean r5 = r5.isValidUserId$sdk_prodRelease()
            if (r5 == 0) goto L_0x0147
            com.microsoft.clarity.ClarityConfig r5 = r8.f14954b
            java.lang.String r5 = r5.getUserId()
            com.microsoft.clarity.models.SessionMetadata r6 = r8.f14966o
            if (r6 == 0) goto L_0x0140
            java.lang.String r6 = r6.getUserId()
            goto L_0x0141
        L_0x0140:
            r6 = r9
        L_0x0141:
            boolean r5 = kotlin.jvm.internal.k.a(r5, r6)
            if (r5 == 0) goto L_0x01a3
        L_0x0147:
            com.microsoft.clarity.ClarityConfig r5 = r8.f14954b
            java.lang.String r5 = r5.getProjectId()
            com.microsoft.clarity.models.SessionMetadata r6 = r8.f14966o
            if (r6 == 0) goto L_0x0156
            java.lang.String r6 = r6.getProjectId()
            goto L_0x0157
        L_0x0156:
            r6 = r9
        L_0x0157:
            boolean r5 = kotlin.jvm.internal.k.a(r5, r6)
            if (r5 == 0) goto L_0x01a3
            boolean r5 = r31.isForceStartNewSessionFirstFrame()
            if (r5 != 0) goto L_0x01a3
            com.microsoft.clarity.models.SessionMetadata r5 = r8.f14966o
            kotlin.jvm.internal.k.c(r5)
            long r5 = r5.getTimestamp()
            long r17 = r31.getTimestamp()
            long r17 = r17 - r5
            r5 = 60000(0xea60, float:8.4078E-41)
            long r5 = (long) r5
            long r17 = r17 / r5
            r5 = 30
            int r15 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r15 < 0) goto L_0x017f
            goto L_0x01a3
        L_0x017f:
            com.microsoft.clarity.models.SessionMetadata r5 = r8.f14966o
            if (r5 == 0) goto L_0x0188
            java.lang.String r5 = r5.getVersion()
            goto L_0x0189
        L_0x0188:
            r5 = r9
        L_0x0189:
            boolean r5 = kotlin.jvm.internal.k.a(r5, r10)
            if (r5 == 0) goto L_0x01a3
            if (r0 == 0) goto L_0x019d
            com.microsoft.clarity.models.SessionMetadata r5 = r8.f14966o
            kotlin.jvm.internal.k.c(r5)
            boolean r5 = r5.getLeanSession()
            if (r5 != 0) goto L_0x019d
            goto L_0x01a3
        L_0x019d:
            b((com.microsoft.clarity.i.M) r30)
            r15 = r13
            goto L_0x0385
        L_0x01a3:
            java.lang.String r5 = "New session is about to start."
            com.microsoft.clarity.q.l.b(r5)
            com.microsoft.clarity.models.SessionMetadata r5 = r8.f14966o
            if (r5 == 0) goto L_0x01b2
            java.lang.String r5 = r5.getUserId()
            if (r5 != 0) goto L_0x01ba
        L_0x01b2:
            com.microsoft.clarity.n.d r5 = r8.f14976z
            android.content.SharedPreferences r5 = r5.f15234a
            java.lang.String r5 = r5.getString(r3, r9)
        L_0x01ba:
            com.microsoft.clarity.models.SessionMetadata r3 = new com.microsoft.clarity.models.SessionMetadata
            com.microsoft.clarity.ClarityConfig r6 = r8.f14954b
            java.lang.String r19 = r6.getProjectId()
            com.microsoft.clarity.ClarityConfig r6 = r8.f14954b
            boolean r6 = r6.isValidUserId$sdk_prodRelease()
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r15 = 36
            r20 = 32
            if (r6 == 0) goto L_0x01e3
            com.microsoft.clarity.ClarityConfig r6 = r8.f14954b
            java.lang.String r6 = r6.getUserId()
            boolean r6 = kotlin.jvm.internal.k.a(r5, r6)
            if (r6 == 0) goto L_0x01e3
            kotlin.jvm.internal.k.c(r5)
            goto L_0x020d
        L_0x01e3:
            com.microsoft.clarity.ClarityConfig r6 = r8.f14954b
            boolean r6 = r6.isValidUserId$sdk_prodRelease()
            if (r6 == 0) goto L_0x020f
            com.microsoft.clarity.ClarityConfig r5 = r8.f14954b
            java.lang.String r5 = r5.getUserId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r12 = "Updating cached User ID with configured user Id: "
            r6.<init>(r12)
            r6.append(r5)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.microsoft.clarity.q.l.b(r6)
            com.microsoft.clarity.n.d r6 = r8.f14976z
            kotlin.jvm.internal.k.c(r5)
            r6.a(r5)
        L_0x020d:
            r9 = r5
            goto L_0x0246
        L_0x020f:
            if (r5 != 0) goto L_0x020d
            long r5 = java.lang.System.currentTimeMillis()
            Y7.e r12 = new Y7.e
            int r9 = (int) r5
            long r5 = r5 >> r20
            int r6 = (int) r5
            r12.<init>(r9, r6)
            int r5 = r12.b()
            v7.C1806a.a(r15)
            long r5 = (long) r5
            long r5 = r5 & r17
            java.lang.String r5 = com.bumptech.glide.d.G(r15, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r9 = "Updating cached User ID with generated user Id: "
            r6.<init>(r9)
            r6.append(r5)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.microsoft.clarity.q.l.b(r6)
            com.microsoft.clarity.n.d r6 = r8.f14976z
            r6.a(r5)
            goto L_0x020d
        L_0x0246:
            long r4 = java.lang.System.currentTimeMillis()
            Y7.e r12 = new Y7.e
            int r6 = (int) r4
            long r4 = r4 >> r20
            int r5 = (int) r4
            r12.<init>(r6, r5)
            int r4 = r12.b()
            v7.C1806a.a(r15)
            long r4 = (long) r4
            long r4 = r4 & r17
            java.lang.String r21 = com.bumptech.glide.d.G(r15, r4)
            long r4 = r31.getTimestamp()
            r15 = r13
            long r12 = (long) r11
            long r22 = r4 - r12
            com.microsoft.clarity.n.b r4 = r8.f14957e
            r4.getClass()
            com.microsoft.clarity.models.DynamicConfig r4 = r8.f14955c
            boolean r4 = r4.getLeanMode()
            if (r4 != 0) goto L_0x027c
            if (r0 == 0) goto L_0x0279
            goto L_0x027c
        L_0x0279:
            r25 = 0
            goto L_0x027e
        L_0x027c:
            r25 = 1
        L_0x027e:
            com.microsoft.clarity.models.DynamicConfig r0 = r8.f14955c
            java.lang.String r26 = r0.getIngestUrl()
            r24 = 1
            r27 = 0
            java.lang.String r18 = "3.4.1"
            r28 = 256(0x100, float:3.59E-43)
            r29 = 0
            r17 = r3
            r20 = r9
            r17.<init>(r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            r8.f14966o = r3
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r8.f14971t = r0
            r8.f14967p = r7
            com.microsoft.clarity.n.b r0 = r8.f14957e
            com.microsoft.clarity.models.SessionMetadata r3 = r8.f14966o
            kotlin.jvm.internal.k.c(r3)
            com.microsoft.clarity.n.f r0 = (com.microsoft.clarity.n.f) r0
            r0.getClass()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Create session "
            r4.<init>(r5)
            java.lang.String r5 = r3.getSessionId()
            r4.append(r5)
            r5 = 46
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.microsoft.clarity.q.l.b(r4)
            java.lang.String r4 = r3.getSessionId()
            kotlin.jvm.internal.k.f(r4, r14)
            com.microsoft.clarity.n.a r0 = r0.f15238a
            com.microsoft.clarity.n.c r0 = (com.microsoft.clarity.n.c) r0
            r0.a(r4, r3)
            com.microsoft.clarity.g.m0 r0 = r8.f14975y
            java.util.LinkedHashMap r0 = r0.f14885i
            r0.clear()
            r3 = 0
            r8.f14972u = r3
            r8.f14973v = r3
            boolean r0 = r31.isForceStartNewSessionFirstFrame()
            if (r0 == 0) goto L_0x02fd
            java.util.List r0 = r8.x
            r0.clear()
            V7.l r0 = r31.getForceStartNewSessionCallback()
            if (r0 == 0) goto L_0x02fd
            com.microsoft.clarity.models.SessionMetadata r3 = r8.f14966o
            kotlin.jvm.internal.k.c(r3)
            java.lang.String r3 = r3.getSessionId()
            r0.invoke(r3)
        L_0x02fd:
            com.microsoft.clarity.g.B r0 = r8.f14959g
            android.content.SharedPreferences r0 = r0.f14733b
            java.lang.String r3 = "INSTALL_REFERRER_DETAILS_RETRIEVED"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L_0x030a
            goto L_0x0333
        L_0x030a:
            com.microsoft.clarity.g.B r3 = r8.f14959g
            com.microsoft.clarity.i.F r0 = new com.microsoft.clarity.i.F
            r0.<init>(r8)
            D1.a r4 = r3.f14734c     // Catch:{ Exception -> 0x032a }
            com.microsoft.clarity.g.A r5 = new com.microsoft.clarity.g.A     // Catch:{ Exception -> 0x032a }
            java.lang.String r9 = "referrerClient"
            kotlin.jvm.internal.k.e(r4, r9)     // Catch:{ Exception -> 0x032a }
            android.content.SharedPreferences r9 = r3.f14733b     // Catch:{ Exception -> 0x032a }
            java.lang.String r12 = "preferences"
            kotlin.jvm.internal.k.e(r9, r12)     // Catch:{ Exception -> 0x032a }
            com.microsoft.clarity.g.b0 r12 = r3.f14732a     // Catch:{ Exception -> 0x032a }
            r5.<init>(r4, r9, r0, r12)     // Catch:{ Exception -> 0x032a }
            r4.a(r5)     // Catch:{ Exception -> 0x032a }
            goto L_0x0333
        L_0x032a:
            r0 = move-exception
            com.microsoft.clarity.g.b0 r3 = r3.f14732a
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.RetrievingAppInstallReferrer
            r5 = 0
            r3.a(r0, r4, r5)
        L_0x0333:
            com.microsoft.clarity.n.d r0 = r8.f14976z
            com.microsoft.clarity.models.SessionMetadata r3 = r8.f14966o
            kotlin.jvm.internal.k.c(r3)
            java.lang.String r3 = r3.getSessionId()
            r0.getClass()
            kotlin.jvm.internal.k.f(r3, r14)
            android.content.SharedPreferences r0 = r0.f15234a
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putString(r2, r3)
            r0.apply()
            com.microsoft.clarity.models.LogLevel r0 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "New session started with id "
            r0.<init>(r2)
            com.microsoft.clarity.models.SessionMetadata r2 = r8.f14966o
            kotlin.jvm.internal.k.c(r2)
            java.lang.String r2 = r2.getSessionId()
            r0.append(r2)
            java.lang.String r2 = " and timestamp "
            r0.append(r2)
            com.microsoft.clarity.models.SessionMetadata r2 = r8.f14966o
            kotlin.jvm.internal.k.c(r2)
            long r2 = r2.getTimestamp()
            r0.append(r2)
            r2 = 46
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
            b((com.microsoft.clarity.i.M) r30)
        L_0x0385:
            java.lang.String r0 = "New page is about to start."
            com.microsoft.clarity.q.l.b(r0)
            long r2 = r31.getTimestamp()
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = r8.f14972u
            if (r0 != 0) goto L_0x0394
        L_0x0392:
            r5 = 1
            goto L_0x03a2
        L_0x0394:
            com.microsoft.clarity.models.ingest.analytics.VisibilityEvent r4 = new com.microsoft.clarity.models.ingest.analytics.VisibilityEvent
            r5 = 1
            long r2 = r2 - r5
            java.lang.String r5 = "hidden"
            r4.<init>(r2, r0, r5)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r4)
            goto L_0x0392
        L_0x03a2:
            r8.f14970s = r5
            int r0 = r8.f14967p
            int r0 = r0 + r5
            r8.f14967p = r0
            com.microsoft.clarity.n.d r2 = r8.f14976z
            android.content.SharedPreferences r2 = r2.f15234a
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r2.putInt(r1, r0)
            r2.apply()
            long r0 = r31.getTimestamp()
            long r2 = (long) r11
            long r12 = r0 - r2
            r8.f14968q = r12
            com.microsoft.clarity.models.observers.ScreenMetadata r0 = r31.getScreenMetadata()
            r2 = 1
            r3 = 0
            r1 = r30
            r9 = 1
            r5 = r12
            r12 = 0
            r7 = r0
            r1.a(r2, r3, r5, r7)
            java.util.LinkedHashMap r0 = r8.f14974w
            r0.clear()
            java.util.List r0 = r8.x
            int r0 = r0.size()
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 <= r1) goto L_0x03f2
            com.microsoft.clarity.g.b0 r0 = r8.f14960h
            java.lang.String r2 = "Clarity_ForceClearingWebViewEvents"
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0.a(r2, r3)
            java.util.List r0 = r8.x
            r0.clear()
            java.lang.String r0 = "Had to force clear web view events queue!"
            com.microsoft.clarity.q.l.e(r0)
        L_0x03f2:
            com.microsoft.clarity.models.ingest.analytics.Dimension r2 = com.microsoft.clarity.models.ingest.analytics.Dimension.UserAgent
            android.content.Context r0 = r8.f14953a     // Catch:{ Exception -> 0x0400 }
            java.lang.String r0 = android.webkit.WebSettings.getDefaultUserAgent(r0)     // Catch:{ Exception -> 0x0400 }
            java.lang.String r3 = "{\n            WebSetting…rAgent(context)\n        }"
            kotlin.jvm.internal.k.e(r0, r3)     // Catch:{ Exception -> 0x0400 }
            goto L_0x0413
        L_0x0400:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Retrieving user agent failed: "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.microsoft.clarity.q.l.c(r0)
            r0 = r15
        L_0x0413:
            H7.g r3 = new H7.g
            r3.<init>(r2, r0)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.Platform
            H7.g r2 = new H7.g
            java.lang.String r4 = "1"
            r2.<init>(r0, r4)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.PlatformVersion
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            H7.g r5 = new H7.g
            r5.<init>(r0, r4)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.Model
            java.lang.String r4 = android.os.Build.BRAND
            H7.g r6 = new H7.g
            r6.<init>(r0, r4)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.PageTitle
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r31.getScreenMetadata()
            java.lang.String r4 = r4.getName()
            H7.g r7 = new H7.g
            r7.<init>(r0, r4)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.TimeZone
            java.lang.String r4 = com.microsoft.clarity.q.h.f15416a
            H7.g r13 = new H7.g
            r13.<init>(r0, r4)
            com.microsoft.clarity.models.ingest.analytics.Dimension r0 = com.microsoft.clarity.models.ingest.analytics.Dimension.TimeZoneOffset
            int r4 = com.microsoft.clarity.q.h.f15417b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            H7.g r11 = new H7.g
            r11.<init>(r0, r4)
            r4 = 7
            H7.g[] r0 = new H7.g[r4]
            r0[r12] = r3
            r0[r9] = r2
            r2 = 2
            r0[r2] = r5
            r2 = 3
            r0[r2] = r6
            r2 = 4
            r0[r2] = r7
            r2 = 5
            r0[r2] = r13
            r2 = 6
            r0[r2] = r11
            java.util.HashMap r0 = I7.w.G(r0)
            com.microsoft.clarity.models.ingest.analytics.Metric r2 = com.microsoft.clarity.models.ingest.analytics.Metric.ClientTimestamp
            long r3 = r8.f14968q
            long r5 = (long) r1
            long r3 = r3 / r5
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            H7.g r3 = new H7.g
            r3.<init>(r2, r1)
            com.microsoft.clarity.models.ingest.analytics.Metric r1 = com.microsoft.clarity.models.ingest.analytics.Metric.ScreenWidth
            int r2 = r31.getScreenWidth()
            long r4 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            H7.g r4 = new H7.g
            r4.<init>(r1, r2)
            com.microsoft.clarity.models.ingest.analytics.Metric r1 = com.microsoft.clarity.models.ingest.analytics.Metric.ScreenHeight
            int r2 = r31.getScreenHeight()
            long r5 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            H7.g r5 = new H7.g
            r5.<init>(r1, r2)
            com.microsoft.clarity.models.ingest.analytics.Metric r1 = com.microsoft.clarity.models.ingest.analytics.Metric.HardwareConcurrency
            long r6 = r8.f14961i
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            H7.g r6 = new H7.g
            r6.<init>(r1, r2)
            com.microsoft.clarity.models.ingest.analytics.Metric r1 = com.microsoft.clarity.models.ingest.analytics.Metric.DeviceMemory
            r2 = r10
            long r9 = r8.j
            java.lang.Long r7 = java.lang.Long.valueOf(r9)
            H7.g r9 = new H7.g
            r9.<init>(r1, r7)
            r1 = 5
            H7.g[] r7 = new H7.g[r1]
            r7[r12] = r3
            r1 = 1
            r7[r1] = r4
            r1 = 2
            r7[r1] = r5
            r1 = 3
            r7[r1] = r6
            r1 = 4
            r7[r1] = r9
            java.util.HashMap r1 = I7.w.G(r7)
            android.content.Context r3 = r8.f14953a
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.Context r4 = r8.f14953a
            java.lang.String r4 = r4.getPackageName()
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r12)
            java.lang.String r3 = r3.versionName
            if (r3 != 0) goto L_0x04e7
            r13 = r15
            goto L_0x04e8
        L_0x04e7:
            r13 = r3
        L_0x04e8:
            H7.g r3 = new H7.g
            java.lang.String r4 = "Application Version"
            r3.<init>(r4, r13)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            com.microsoft.clarity.ClarityConfig r5 = r8.f14954b
            com.microsoft.clarity.models.ApplicationFramework r5 = r5.getApplicationFramework()
            java.lang.String r5 = r5.name()
            r4.append(r5)
            java.lang.String r5 = " Android"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            H7.g r5 = new H7.g
            java.lang.String r6 = "Application Framework"
            r5.<init>(r6, r4)
            H7.g r4 = new H7.g
            java.lang.String r6 = "Clarity Version"
            r4.<init>(r6, r2)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.String r2 = java.lang.String.valueOf(r2)
            H7.g r6 = new H7.g
            java.lang.String r7 = "Compose Enabled"
            r6.<init>(r7, r2)
            android.content.Context r2 = r8.f14953a
            java.lang.String r2 = r2.getPackageName()
            H7.g r7 = new H7.g
            java.lang.String r9 = "Package Name"
            r7.<init>(r9, r2)
            com.microsoft.clarity.models.observers.ScreenMetadata r2 = r31.getScreenMetadata()
            java.lang.String r2 = r2.getActivityName()
            H7.g r9 = new H7.g
            java.lang.String r10 = "Activity"
            r9.<init>(r10, r2)
            java.lang.String r2 = android.os.Build.BOARD
            H7.g r10 = new H7.g
            java.lang.String r11 = "<!>BuildBoard"
            r10.<init>(r11, r2)
            java.lang.String r2 = android.os.Build.DEVICE
            H7.g r11 = new H7.g
            java.lang.String r13 = "<!>BuildDevice"
            r11.<init>(r13, r2)
            java.lang.String r2 = android.os.Build.HARDWARE
            H7.g r13 = new H7.g
            java.lang.String r15 = "<!>BuildHardware"
            r13.<init>(r15, r2)
            java.lang.String r2 = android.os.Build.MODEL
            H7.g r15 = new H7.g
            java.lang.String r12 = "<!>BuildModel"
            r15.<init>(r12, r2)
            android.content.Context r2 = r8.f14953a
            java.lang.String r12 = "context"
            kotlin.jvm.internal.k.f(r2, r12)
            java.lang.Boolean r19 = com.microsoft.clarity.q.h.f15418c
            if (r19 != 0) goto L_0x058c
            android.content.ContentResolver r2 = r2.getContentResolver()
            r19 = r1
            java.lang.String r1 = "adb_enabled"
            r20 = r14
            r14 = 0
            int r1 = android.provider.Settings.Global.getInt(r2, r1, r14)
            r2 = 1
            if (r1 != r2) goto L_0x0584
            r1 = 1
            goto L_0x0585
        L_0x0584:
            r1 = 0
        L_0x0585:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.microsoft.clarity.q.h.f15418c = r1
            goto L_0x0590
        L_0x058c:
            r19 = r1
            r20 = r14
        L_0x0590:
            java.lang.Boolean r1 = com.microsoft.clarity.q.h.f15418c
            kotlin.jvm.internal.k.c(r1)
            boolean r1 = r1.booleanValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            H7.g r2 = new H7.g
            java.lang.String r14 = "<!>SettingsGlobalADBEnabled"
            r2.<init>(r14, r1)
            android.content.Context r1 = r8.f14953a
            kotlin.jvm.internal.k.f(r1, r12)
            java.lang.Integer r14 = com.microsoft.clarity.q.h.f15419d
            if (r14 != 0) goto L_0x05c1
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r14 = "boot_count"
            r21 = r2
            r2 = 0
            int r1 = android.provider.Settings.Global.getInt(r1, r14, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.microsoft.clarity.q.h.f15419d = r1
            goto L_0x05c3
        L_0x05c1:
            r21 = r2
        L_0x05c3:
            java.lang.Integer r1 = com.microsoft.clarity.q.h.f15419d
            kotlin.jvm.internal.k.c(r1)
            int r1 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            H7.g r2 = new H7.g
            java.lang.String r14 = "<!>SettingsGlobalBootCount"
            r2.<init>(r14, r1)
            android.content.Context r1 = r8.f14953a
            kotlin.jvm.internal.k.f(r1, r12)
            java.lang.Boolean r12 = com.microsoft.clarity.q.h.f15420e
            if (r12 != 0) goto L_0x05f7
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r12 = "development_settings_enabled"
            r14 = 0
            int r1 = android.provider.Settings.Global.getInt(r1, r12, r14)
            r12 = 1
            if (r1 != r12) goto L_0x05f0
            r1 = 1
            goto L_0x05f1
        L_0x05f0:
            r1 = 0
        L_0x05f1:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.microsoft.clarity.q.h.f15420e = r1
        L_0x05f7:
            java.lang.Boolean r1 = com.microsoft.clarity.q.h.f15420e
            kotlin.jvm.internal.k.c(r1)
            boolean r1 = r1.booleanValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            H7.g r12 = new H7.g
            java.lang.String r14 = "<!>SettingsGlobalDevelopmentSettingsEnabled"
            r12.<init>(r14, r1)
            android.content.Context r1 = r8.f14953a
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            java.lang.String r1 = java.lang.String.valueOf(r1)
            H7.g r14 = new H7.g
            r22 = r0
            java.lang.String r0 = "<!>DisplayMetricsDensityDpi"
            r14.<init>(r0, r1)
            r0 = 14
            H7.g[] r0 = new H7.g[r0]
            r1 = 0
            r0[r1] = r3
            r1 = 1
            r0[r1] = r5
            r1 = 2
            r0[r1] = r4
            r1 = 3
            r0[r1] = r6
            r1 = 4
            r0[r1] = r7
            r1 = 5
            r0[r1] = r9
            r1 = 6
            r0[r1] = r10
            r1 = 7
            r0[r1] = r11
            r1 = 8
            r0[r1] = r13
            r1 = 9
            r0[r1] = r15
            r1 = 10
            r0[r1] = r21
            r1 = 11
            r0[r1] = r2
            r1 = 12
            r0[r1] = r12
            r1 = 13
            r0[r1] = r14
            java.util.HashMap r0 = I7.w.G(r0)
            java.lang.String r1 = r8.f14964m
            if (r1 == 0) goto L_0x066e
            boolean r1 = d8.l.N(r1)
            if (r1 == 0) goto L_0x0667
            goto L_0x066e
        L_0x0667:
            java.lang.String r1 = r8.f14964m
            java.lang.String r2 = "userId"
            r0.put(r2, r1)
        L_0x066e:
            java.lang.String r1 = r8.f14965n
            if (r1 == 0) goto L_0x0680
            boolean r1 = d8.l.N(r1)
            if (r1 == 0) goto L_0x0679
            goto L_0x0680
        L_0x0679:
            java.lang.String r1 = r8.f14965n
            r2 = r20
            r0.put(r2, r1)
        L_0x0680:
            java.util.LinkedHashMap r1 = r8.f14950B
            r0.putAll(r1)
            com.microsoft.clarity.models.ingest.analytics.ResizeEvent r1 = new com.microsoft.clarity.models.ingest.analytics.ResizeEvent
            long r3 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r5 = r31.getScreenMetadata()
            int r6 = r31.getScreenWidth()
            int r7 = r31.getScreenHeight()
            r2 = r1
            r2.<init>(r3, r5, r6, r7)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r1)
            com.microsoft.clarity.models.ingest.analytics.DimensionEvent r1 = new com.microsoft.clarity.models.ingest.analytics.DimensionEvent
            long r2 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r31.getScreenMetadata()
            r5 = r22
            r1.<init>(r2, r4, r5)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r1)
            com.microsoft.clarity.models.ingest.analytics.MetricEvent r1 = new com.microsoft.clarity.models.ingest.analytics.MetricEvent
            long r2 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r31.getScreenMetadata()
            r5 = r19
            r1.<init>(r2, r4, r5)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r1)
            com.microsoft.clarity.models.ingest.analytics.VariableEvent r1 = new com.microsoft.clarity.models.ingest.analytics.VariableEvent
            long r2 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r31.getScreenMetadata()
            r1.<init>(r2, r4, r0)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r1)
            java.util.ArrayList r0 = r8.f14951C
            java.util.Iterator r0 = r0.iterator()
        L_0x06d0:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x06eb
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.microsoft.clarity.models.ingest.analytics.CustomEvent r2 = new com.microsoft.clarity.models.ingest.analytics.CustomEvent
            long r3 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r5 = r31.getScreenMetadata()
            r2.<init>(r3, r5, r1)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r2)
            goto L_0x06d0
        L_0x06eb:
            java.util.ArrayList r0 = r8.f14951C
            r0.clear()
            com.microsoft.clarity.models.ingest.analytics.VisibilityEvent r0 = new com.microsoft.clarity.models.ingest.analytics.VisibilityEvent
            long r1 = r8.f14968q
            com.microsoft.clarity.models.observers.ScreenMetadata r3 = r31.getScreenMetadata()
            java.lang.String r4 = "visible"
            r0.<init>(r1, r3, r4)
            r8.b((com.microsoft.clarity.models.ingest.analytics.AnalyticsEvent) r0)
            com.microsoft.clarity.models.LogLevel r0 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Started new page with number "
            r0.<init>(r1)
            int r1 = r8.f14967p
            r0.append(r1)
            java.lang.String r1 = ", timestamp "
            r0.append(r1)
            long r1 = r8.f14968q
            r0.append(r1)
            java.lang.String r1 = ", payload "
            r0.append(r1)
            com.microsoft.clarity.models.PayloadMetadata r1 = r8.f14969r
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
        L_0x0729:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.i.M.a(com.microsoft.clarity.models.display.DisplayFrame):void");
    }

    public static final void b(M m4) {
        SessionMetadata sessionMetadata;
        String sessionId;
        synchronized (m4.f14963l) {
            try {
                if (m4.f14962k != null) {
                    SessionMetadata sessionMetadata2 = m4.f14966o;
                    if (!(k.a(sessionMetadata2 != null ? sessionMetadata2.getSessionId() : null, m4.f14963l) || (sessionMetadata = m4.f14966o) == null || (sessionId = sessionMetadata.getSessionId()) == null)) {
                        SessionStartedCallback sessionStartedCallback = m4.f14962k;
                        if (sessionStartedCallback != null) {
                            sessionStartedCallback.invoke(sessionId);
                        }
                        m4.f14963l = sessionId;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(long j5, ScreenMetadata screenMetadata) {
        PayloadMetadata payloadMetadata = this.f14969r;
        k.c(payloadMetadata);
        if (!payloadMetadata.canIncludeEvent(j5)) {
            PayloadMetadata payloadMetadata2 = this.f14969r;
            k.c(payloadMetadata2);
            int sequence = payloadMetadata2.getSequence() + 1;
            PayloadMetadata payloadMetadata3 = this.f14969r;
            k.c(payloadMetadata3);
            long start = payloadMetadata3.getStart();
            PayloadMetadata payloadMetadata4 = this.f14969r;
            k.c(payloadMetadata4);
            Long duration = payloadMetadata4.getDuration();
            k.c(duration);
            a(sequence, duration.longValue() + start, j5, screenMetadata);
        }
    }

    public final void a(int i6, long j5, long j9, ScreenMetadata screenMetadata) {
        if (this.f14969r != null) {
            a aVar = this.f14956d;
            String projectId = this.f14954b.getProjectId();
            PayloadMetadata payloadMetadata = this.f14969r;
            k.c(payloadMetadata);
            aVar.b(projectId, payloadMetadata.getSessionId());
        }
        SessionMetadata sessionMetadata = this.f14966o;
        k.c(sessionMetadata);
        this.f14969r = new PayloadMetadata(sessionMetadata.getSessionId(), this.f14967p, i6, j5, this.f14968q, Long.valueOf(j9));
        LogLevel logLevel = l.f15423a;
        StringBuilder sb = new StringBuilder("Starting new payload with sequence ");
        PayloadMetadata payloadMetadata2 = this.f14969r;
        k.c(payloadMetadata2);
        sb.append(payloadMetadata2.getSequence());
        sb.append(", start ");
        PayloadMetadata payloadMetadata3 = this.f14969r;
        k.c(payloadMetadata3);
        sb.append(payloadMetadata3.getStart());
        sb.append(", first event timestamp ");
        PayloadMetadata payloadMetadata4 = this.f14969r;
        k.c(payloadMetadata4);
        sb.append(payloadMetadata4.getFirstNonBaselineEventTimestamp());
        sb.append(" and max duration ");
        PayloadMetadata payloadMetadata5 = this.f14969r;
        k.c(payloadMetadata5);
        sb.append(payloadMetadata5.getMaxPayloadDuration());
        l.b(sb.toString());
        b bVar = this.f14957e;
        SessionMetadata sessionMetadata2 = this.f14966o;
        k.c(sessionMetadata2);
        String sessionId = sessionMetadata2.getSessionId();
        PayloadMetadata payloadMetadata6 = this.f14969r;
        k.c(payloadMetadata6);
        f fVar = (f) bVar;
        fVar.getClass();
        k.f(sessionId, "sessionId");
        l.b("Create session " + sessionId + ", page " + payloadMetadata6.getPageNum() + ", sequence " + payloadMetadata6.getSequence() + ", start " + payloadMetadata6.getStart() + '.');
        String b9 = f.b(payloadMetadata6);
        c cVar = fVar.f15239b;
        com.microsoft.clarity.p.f fVar2 = com.microsoft.clarity.p.f.OVERWRITE;
        cVar.a(b9, "", fVar2);
        fVar.f15240c.a(b9, "", fVar2);
        f.f15237h.put(sessionId, payloadMetadata6);
        long j10 = this.f14968q + j5;
        VisibilityEvent visibilityEvent = this.f14949A;
        b((AnalyticsEvent) new BaselineEvent(j10, screenMetadata, k.a(visibilityEvent != null ? visibilityEvent.getState() : null, "visible")));
        a aVar2 = this.f14956d;
        String projectId2 = this.f14954b.getProjectId();
        PayloadMetadata payloadMetadata7 = this.f14969r;
        k.c(payloadMetadata7);
        aVar2.a(projectId2, payloadMetadata7.getSessionId());
    }

    public static final void a(M m4, BaseWebViewEvent baseWebViewEvent) {
        if (m4.f14966o == null || !k.a(m4.f14972u, baseWebViewEvent.getScreenMetadata())) {
            l.b("Skipping residual webview event from another page.");
        } else if (m4.e()) {
            l.b("Dropping WebView Event because current page payload count has been exceeded");
        } else if (m4.f14974w.containsKey(Integer.valueOf(baseWebViewEvent.getWebViewHashCode()))) {
            Object obj = m4.f14974w.get(Integer.valueOf(baseWebViewEvent.getWebViewHashCode()));
            k.c(obj);
            long longValue = ((Number) obj).longValue();
            if (baseWebViewEvent.getTimestamp() < m4.f14968q || baseWebViewEvent.getTimestamp() < longValue) {
                baseWebViewEvent = baseWebViewEvent.copyWithNewTimestamp(longValue + 1);
            }
            m4.a(baseWebViewEvent);
        } else {
            LogLevel logLevel = l.f15423a;
            l.b("Enqueuing web view event " + baseWebViewEvent.getType() + '.');
            m4.x.add(baseWebViewEvent);
        }
    }

    public static final void a(M m4, Image image) {
        String dataHash;
        if (image.getData() != null && (dataHash = image.getDataHash()) != null && dataHash.length() != 0 && !n.U(m4.f14971t, image.getDataHash())) {
            b bVar = m4.f14957e;
            SessionMetadata sessionMetadata = m4.f14966o;
            k.c(sessionMetadata);
            String sessionId = sessionMetadata.getSessionId();
            String dataHash2 = image.getDataHash();
            k.c(dataHash2);
            AssetType type = image.getType();
            byte[] data = image.getData();
            f fVar = (f) bVar;
            fVar.getClass();
            k.f(sessionId, "sessionId");
            k.f(type, "type");
            k.f(data, "data");
            LogLevel logLevel = l.f15423a;
            l.b("Save session " + sessionId + " asset " + dataHash2);
            e a3 = fVar.a(type);
            String a7 = f.a(sessionId, dataHash2);
            c cVar = (c) a3;
            k.f(a7, "filename");
            if (!com.microsoft.clarity.p.d.a(cVar, a7, false, false, 6).exists()) {
                com.microsoft.clarity.p.f fVar2 = com.microsoft.clarity.p.f.OVERWRITE;
                k.f(fVar2, "mode");
                cVar.a(a7, data, data.length, fVar2);
            }
            LinkedHashSet linkedHashSet = m4.f14971t;
            String dataHash3 = image.getDataHash();
            k.c(dataHash3);
            linkedHashSet.add(dataHash3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.models.ingest.BaseWebViewEvent r22) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            com.microsoft.clarity.models.LogLevel r2 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Appending web view event "
            r2.<init>(r3)
            com.microsoft.clarity.models.ingest.EventType r3 = r22.getType()
            r2.append(r3)
            r3 = 46
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.microsoft.clarity.q.l.b(r2)
            long r2 = r22.getTimestamp()
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r22.getScreenMetadata()
            r1.a((long) r2, (com.microsoft.clarity.models.observers.ScreenMetadata) r4)
            com.microsoft.clarity.models.PayloadMetadata r2 = r1.f14969r
            kotlin.jvm.internal.k.c(r2)
            long r3 = r22.getTimestamp()
            r2.updateDuration(r3)
            boolean r2 = r0 instanceof com.microsoft.clarity.models.ingest.WebViewMutationEvent
            if (r2 == 0) goto L_0x01d8
            com.microsoft.clarity.n.b r2 = r1.f14957e
            com.microsoft.clarity.models.PayloadMetadata r3 = r1.f14969r
            kotlin.jvm.internal.k.c(r3)
            com.microsoft.clarity.g.m0 r11 = r1.f14975y
            r12 = r0
            com.microsoft.clarity.models.ingest.WebViewMutationEvent r12 = (com.microsoft.clarity.models.ingest.WebViewMutationEvent) r12
            r11.getClass()
            r4 = 0
            com.microsoft.clarity.g.k0 r0 = new com.microsoft.clarity.g.k0     // Catch:{ Exception -> 0x0181 }
            r0.<init>(r12)     // Catch:{ Exception -> 0x0181 }
            java.lang.Object r0 = r0.invoke()     // Catch:{ Exception -> 0x0055 }
            goto L_0x0056
        L_0x0055:
            r0 = r4
        L_0x0056:
            java.net.URL r0 = (java.net.URL) r0     // Catch:{ Exception -> 0x0181 }
            if (r0 != 0) goto L_0x005b
            goto L_0x0061
        L_0x005b:
            boolean r5 = r11.a((java.net.URL) r0)     // Catch:{ Exception -> 0x0181 }
            if (r5 != 0) goto L_0x0066
        L_0x0061:
            r12.getData()
            goto L_0x01b4
        L_0x0066:
            r13 = 1
            java.lang.String r5 = r11.a(r0, r13)     // Catch:{ Exception -> 0x0181 }
            java.lang.String r14 = d8.l.c0(r5)     // Catch:{ Exception -> 0x0181 }
            boolean r0 = r11.b((java.net.URL) r0)     // Catch:{ Exception -> 0x0181 }
            d8.k r5 = r11.f14881e     // Catch:{ Exception -> 0x0181 }
            java.lang.String r6 = r12.getData()     // Catch:{ Exception -> 0x0181 }
            S7.g r5 = d8.k.b(r5, r6)     // Catch:{ Exception -> 0x0181 }
            d8.k r6 = r11.f14882f     // Catch:{ Exception -> 0x0181 }
            java.lang.String r7 = r12.getData()     // Catch:{ Exception -> 0x0181 }
            S7.g r15 = d8.k.b(r6, r7)     // Catch:{ Exception -> 0x0181 }
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ Exception -> 0x0181 }
            r10.<init>()     // Catch:{ Exception -> 0x0181 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0181 }
            java.lang.String r6 = r12.getData()     // Catch:{ Exception -> 0x0181 }
            r9.<init>(r6)     // Catch:{ Exception -> 0x0181 }
            c8.e r8 = new c8.e     // Catch:{ Exception -> 0x017c, all -> 0x0179 }
            r8.<init>(r5)     // Catch:{ Exception -> 0x017c, all -> 0x0179 }
        L_0x009a:
            boolean r4 = r8.hasNext()     // Catch:{ Exception -> 0x017c, all -> 0x0179 }
            if (r4 == 0) goto L_0x00f6
            java.lang.Object r4 = r8.next()     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            d8.h r4 = (d8.h) r4     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            d8.g r4 = r4.f15797c     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            d8.e r4 = r4.b(r13)     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            if (r4 != 0) goto L_0x00af
            goto L_0x009a
        L_0x00af:
            java.lang.String r5 = r4.f15791a     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            java.lang.String r5 = r5.getPath()     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            if (r5 != 0) goto L_0x00bc
            goto L_0x009a
        L_0x00bc:
            a8.c r4 = r4.f15792b     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            int r7 = r4.f6748a     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            int r4 = r5.length()     // Catch:{ Exception -> 0x00f2, all -> 0x00ee }
            int r4 = r4 + r7
            int r16 = r4 + -1
            r17 = 0
            r4 = r11
            r6 = r14
            r18 = r7
            r7 = r0
            r19 = r8
            r8 = r18
            r20 = r9
            r9 = r16
            r13 = r10
            r10 = r17
            com.microsoft.clarity.g.g0 r4 = r4.a(r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            if (r4 != 0) goto L_0x00e6
        L_0x00df:
            r10 = r13
            r8 = r19
            r9 = r20
            r13 = 1
            goto L_0x009a
        L_0x00e6:
            r13.add(r4)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            goto L_0x00df
        L_0x00ea:
            r0 = move-exception
            goto L_0x0141
        L_0x00ec:
            r0 = move-exception
            goto L_0x0145
        L_0x00ee:
            r0 = move-exception
            r20 = r9
            goto L_0x0141
        L_0x00f2:
            r0 = move-exception
            r20 = r9
            goto L_0x0145
        L_0x00f6:
            r20 = r9
            r13 = r10
            c8.e r10 = new c8.e     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            r10.<init>(r15)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
        L_0x00fe:
            boolean r4 = r10.hasNext()     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            if (r4 == 0) goto L_0x0130
            java.lang.Object r4 = r10.next()     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            d8.h r4 = (d8.h) r4     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            java.util.List r5 = r4.a()     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            d8.f r5 = (d8.f) r5     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            r6 = 1
            java.lang.Object r5 = r5.get(r6)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            d8.g r4 = r4.f15797c     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            d8.e r4 = r4.b(r6)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            kotlin.jvm.internal.k.c(r4)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            a8.c r4 = r4.f15792b     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            int r8 = r4.f6748a     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            r9 = 0
            r4 = r11
            r6 = r14
            r7 = r0
            java.util.ArrayList r4 = r4.a((java.lang.String) r5, (java.lang.String) r6, (boolean) r7, (int) r8, (int) r9)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            r13.addAll(r4)     // Catch:{ Exception -> 0x00ec, all -> 0x00ea }
            goto L_0x00fe
        L_0x0130:
            int r0 = r13.size()     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            r4 = 1
            if (r0 <= r4) goto L_0x0148
            com.microsoft.clarity.g.j0 r0 = new com.microsoft.clarity.g.j0     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            r0.<init>()     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            I7.q.O(r13, r0)     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            goto L_0x0148
        L_0x0140:
            r0 = move-exception
        L_0x0141:
            r8 = r20
            goto L_0x0175
        L_0x0144:
            r0 = move-exception
        L_0x0145:
            r8 = r20
            goto L_0x0177
        L_0x0148:
            java.util.Iterator r0 = r13.iterator()     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
        L_0x014c:
            boolean r4 = r0.hasNext()     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            if (r4 == 0) goto L_0x016c
            java.lang.Object r4 = r0.next()     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            com.microsoft.clarity.g.g0 r4 = (com.microsoft.clarity.g.g0) r4     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            int r5 = r4.f14836a     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            int r6 = r4.f14837b     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            r7 = 1
            int r6 = r6 + r7
            java.lang.String r4 = r4.f14839d     // Catch:{ Exception -> 0x0144, all -> 0x0140 }
            r8 = r20
            r8.replace(r5, r6, r4)     // Catch:{ Exception -> 0x016a, all -> 0x0168 }
            r20 = r8
            goto L_0x014c
        L_0x0168:
            r0 = move-exception
            goto L_0x0175
        L_0x016a:
            r0 = move-exception
            goto L_0x0177
        L_0x016c:
            r8 = r20
            d8.k r0 = r11.f14880d
            java.lang.String r0 = r0.d(r8)
            goto L_0x01ac
        L_0x0175:
            r4 = r8
            goto L_0x01cc
        L_0x0177:
            r4 = r8
            goto L_0x0182
        L_0x0179:
            r0 = move-exception
            r8 = r9
            goto L_0x0175
        L_0x017c:
            r0 = move-exception
            r8 = r9
            goto L_0x0177
        L_0x017f:
            r0 = move-exception
            goto L_0x01cc
        L_0x0181:
            r0 = move-exception
        L_0x0182:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x017f }
            r5.<init>()     // Catch:{ all -> 0x017f }
            java.lang.String r6 = "Failed to process webview mutation event, "
            r5.append(r6)     // Catch:{ all -> 0x017f }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x017f }
            r5.append(r0)     // Catch:{ all -> 0x017f }
            r0 = 33
            r5.append(r0)     // Catch:{ all -> 0x017f }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x017f }
            com.microsoft.clarity.q.l.c(r0)     // Catch:{ all -> 0x017f }
            if (r4 == 0) goto L_0x01a8
            d8.k r0 = r11.f14880d
            java.lang.String r0 = r0.d(r4)
            goto L_0x01ac
        L_0x01a8:
            java.lang.String r0 = r12.getData()
        L_0x01ac:
            long r4 = r12.getTimestamp()
            com.microsoft.clarity.models.ingest.WebViewMutationEvent r12 = r12.copyWithNewData(r4, r0)
        L_0x01b4:
            com.microsoft.clarity.n.f r2 = (com.microsoft.clarity.n.f) r2
            r2.getClass()
            java.lang.String r0 = "event"
            kotlin.jvm.internal.k.f(r12, r0)
            com.microsoft.clarity.p.c r0 = r2.f15239b
            long r4 = r3.getPageTimestamp()
            java.lang.String r2 = r12.serialize(r4)
            com.microsoft.clarity.n.f.a(r0, r3, r2)
            goto L_0x01f7
        L_0x01cc:
            if (r4 == 0) goto L_0x01d4
            d8.k r2 = r11.f14880d
            r2.d(r4)
            goto L_0x01d7
        L_0x01d4:
            r12.getData()
        L_0x01d7:
            throw r0
        L_0x01d8:
            boolean r2 = r0 instanceof com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent
            if (r2 == 0) goto L_0x01f7
            com.microsoft.clarity.n.b r2 = r1.f14957e
            com.microsoft.clarity.models.PayloadMetadata r3 = r1.f14969r
            kotlin.jvm.internal.k.c(r3)
            com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent r0 = (com.microsoft.clarity.models.ingest.WebViewAnalyticsEvent) r0
            com.microsoft.clarity.n.f r2 = (com.microsoft.clarity.n.f) r2
            r2.getClass()
            com.microsoft.clarity.p.c r2 = r2.f15240c
            long r4 = r3.getPageTimestamp()
            java.lang.String r0 = r0.serialize(r4)
            com.microsoft.clarity.n.f.a(r2, r3, r0)
        L_0x01f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.i.M.a(com.microsoft.clarity.models.ingest.BaseWebViewEvent):void");
    }

    public static final void a(M m4) {
        k.f(m4, "this$0");
        while (true) {
            g.a((V7.a) new x(m4), (V7.l) new y(m4), (V7.a) null, 10);
        }
    }
}
