package E2;

import I4.l;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import b3.C0376n1;
import b3.C0395v;
import b3.R0;
import b3.R1;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f963a = 3;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f964b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f965c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f966d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f967e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f968f;

    public /* synthetic */ k(CloudMessagingReceiver cloudMessagingReceiver, Intent intent, Context context, boolean z9, BroadcastReceiver.PendingResult pendingResult) {
        this.f965c = cloudMessagingReceiver;
        this.f966d = intent;
        this.f967e = context;
        this.f964b = z9;
        this.f968f = pendingResult;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: b3.v} */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:113|(2:115|116)|117|118|(1:120)(1:121)|122|(1:124)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:117:0x0288 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x028e A[Catch:{ all -> 0x02ca, all -> 0x0273 }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0292 A[Catch:{ all -> 0x02ca, all -> 0x0273 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02a3 A[Catch:{ all -> 0x02ca, all -> 0x0273 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0103 A[SYNTHETIC, Splitter:B:54:0x0103] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x014a A[Catch:{ RuntimeException -> 0x00dd }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x014c A[Catch:{ RuntimeException -> 0x00dd }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r21 = this;
            r1 = r21
            int r0 = r1.f963a
            switch(r0) {
                case 0: goto L_0x0253;
                case 1: goto L_0x0222;
                case 2: goto L_0x01ef;
                case 3: goto L_0x0054;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f968f
            b3.n1 r0 = (b3.C0376n1) r0
            b3.K r2 = r0.f8662e
            java.lang.Object r3 = r0.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            java.lang.String r4 = "Failed to send default event parameters to service"
            if (r2 != 0) goto L_0x0020
            b3.Y r0 = r3.f8737f
            b3.C0389s0.l(r0)
            b3.W r0 = r0.f8421g
            r0.a(r4)
            goto L_0x0053
        L_0x0020:
            b3.g r5 = r3.f8735d
            b3.G r6 = b3.H.f8159d1
            r7 = 0
            boolean r5 = r5.w(r7, r6)
            java.lang.Object r6 = r1.f965c
            b3.R1 r6 = (b3.R1) r6
            if (r5 == 0) goto L_0x003d
            boolean r3 = r1.f964b
            if (r3 == 0) goto L_0x0034
            goto L_0x0039
        L_0x0034:
            java.lang.Object r3 = r1.f966d
            r7 = r3
            b3.v r7 = (b3.C0395v) r7
        L_0x0039:
            r0.E(r2, r7, r6)
            goto L_0x0053
        L_0x003d:
            java.lang.Object r5 = r1.f967e     // Catch:{ RemoteException -> 0x0048 }
            android.os.Bundle r5 = (android.os.Bundle) r5     // Catch:{ RemoteException -> 0x0048 }
            r2.k(r5, r6)     // Catch:{ RemoteException -> 0x0048 }
            r0.z()     // Catch:{ RemoteException -> 0x0048 }
            goto L_0x0053
        L_0x0048:
            r0 = move-exception
            b3.Y r2 = r3.f8737f
            b3.C0389s0.l(r2)
            b3.W r2 = r2.f8421g
            r2.b(r0, r4)
        L_0x0053:
            return
        L_0x0054:
            java.lang.String r0 = "gclid="
            java.lang.Object r2 = r1.f968f
            I4.l r2 = (I4.l) r2
            java.lang.Object r3 = r2.f2657b
            r4 = r3
            b3.R0 r4 = (b3.R0) r4
            r4.m()
            java.lang.Object r3 = r4.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            java.lang.Object r5 = r1.f967e
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r1.f965c
            android.net.Uri r5 = (android.net.Uri) r5
            b3.P1 r6 = r3.f8740i     // Catch:{ RuntimeException -> 0x01d5 }
            b3.Y r8 = r3.f8737f
            b3.C0389s0.j(r6)     // Catch:{ RuntimeException -> 0x01d5 }
            java.lang.String r9 = "https://google.com/search?"
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x01d1 }
            java.lang.String r11 = "_cis"
            java.lang.String r12 = "Activity created with data 'referrer' without required params"
            java.lang.String r13 = "utm_medium"
            java.lang.String r14 = "utm_source"
            java.lang.String r15 = "utm_campaign"
            r16 = r2
            java.lang.String r2 = "gclid"
            if (r10 == 0) goto L_0x008e
        L_0x008c:
            r6 = 0
            goto L_0x00f5
        L_0x008e:
            boolean r10 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.String r10 = "gbraid"
            boolean r10 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            boolean r10 = r7.contains(r15)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            boolean r10 = r7.contains(r14)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            boolean r10 = r7.contains(r13)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.String r10 = "utm_id"
            boolean r10 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.String r10 = "dclid"
            boolean r10 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.String r10 = "srsltid"
            boolean r10 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.String r10 = "sfmc_id"
            boolean r10 = r7.contains(r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x00e2
            java.lang.Object r6 = r6.f2148b     // Catch:{ RuntimeException -> 0x00dd }
            b3.s0 r6 = (b3.C0389s0) r6     // Catch:{ RuntimeException -> 0x00dd }
            b3.Y r6 = r6.f8737f     // Catch:{ RuntimeException -> 0x00dd }
            b3.C0389s0.l(r6)     // Catch:{ RuntimeException -> 0x00dd }
            b3.W r6 = r6.f8427n     // Catch:{ RuntimeException -> 0x00dd }
            r6.a(r12)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x008c
        L_0x00dd:
            r0 = move-exception
        L_0x00de:
            r2 = r16
            goto L_0x01da
        L_0x00e2:
            java.lang.String r9 = r9.concat(r7)     // Catch:{ RuntimeException -> 0x00dd }
            android.net.Uri r9 = android.net.Uri.parse(r9)     // Catch:{ RuntimeException -> 0x00dd }
            android.os.Bundle r6 = r6.m0(r9)     // Catch:{ RuntimeException -> 0x00dd }
            if (r6 == 0) goto L_0x00f5
            java.lang.String r9 = "referrer"
            r6.putString(r11, r9)     // Catch:{ RuntimeException -> 0x00dd }
        L_0x00f5:
            java.lang.Object r9 = r1.f966d
            java.lang.String r9 = (java.lang.String) r9
            boolean r10 = r1.f964b
            java.lang.String r1 = "_cmp"
            r18 = r12
            b3.r0 r12 = r4.f8342s
            if (r10 == 0) goto L_0x0142
            b3.P1 r10 = r3.f8740i     // Catch:{ RuntimeException -> 0x00dd }
            b3.C0389s0.j(r10)     // Catch:{ RuntimeException -> 0x00dd }
            android.os.Bundle r5 = r10.m0(r5)     // Catch:{ RuntimeException -> 0x00dd }
            if (r5 == 0) goto L_0x0142
            java.lang.String r10 = "intent"
            r5.putString(r11, r10)     // Catch:{ RuntimeException -> 0x00dd }
            boolean r10 = r5.containsKey(r2)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 != 0) goto L_0x0139
            if (r6 == 0) goto L_0x0139
            boolean r10 = r6.containsKey(r2)     // Catch:{ RuntimeException -> 0x00dd }
            if (r10 == 0) goto L_0x0139
            java.lang.String r10 = "_cer"
            java.lang.String r11 = r6.getString(r2)     // Catch:{ RuntimeException -> 0x00dd }
            r19 = r13
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x00dd }
            r13.<init>(r0)     // Catch:{ RuntimeException -> 0x00dd }
            r13.append(r11)     // Catch:{ RuntimeException -> 0x00dd }
            java.lang.String r0 = r13.toString()     // Catch:{ RuntimeException -> 0x00dd }
            r5.putString(r10, r0)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x013b
        L_0x0139:
            r19 = r13
        L_0x013b:
            r4.t(r9, r1, r5)     // Catch:{ RuntimeException -> 0x00dd }
            r12.a(r9, r5)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x0144
        L_0x0142:
            r19 = r13
        L_0x0144:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x00dd }
            if (r0 == 0) goto L_0x014c
            goto L_0x01ee
        L_0x014c:
            b3.C0389s0.l(r8)     // Catch:{ RuntimeException -> 0x00dd }
            b3.W r0 = r8.f8427n
            java.lang.String r5 = "Activity created with referrer"
            r0.b(r7, r5)     // Catch:{ RuntimeException -> 0x00dd }
            b3.g r5 = r3.f8735d     // Catch:{ RuntimeException -> 0x00dd }
            b3.G r10 = b3.H.f8113H0     // Catch:{ RuntimeException -> 0x00dd }
            r11 = 0
            boolean r5 = r5.w(r11, r10)     // Catch:{ RuntimeException -> 0x00dd }
            if (r5 == 0) goto L_0x0186
            if (r6 == 0) goto L_0x016a
            r4.t(r9, r1, r6)     // Catch:{ RuntimeException -> 0x00dd }
            r12.a(r9, r6)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x0172
        L_0x016a:
            b3.C0389s0.l(r8)     // Catch:{ RuntimeException -> 0x00dd }
            java.lang.String r1 = "Referrer does not contain valid parameters"
            r0.b(r7, r1)     // Catch:{ RuntimeException -> 0x00dd }
        L_0x0172:
            M2.a r0 = r3.f8741k     // Catch:{ RuntimeException -> 0x00dd }
            r0.getClass()     // Catch:{ RuntimeException -> 0x00dd }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ RuntimeException -> 0x00dd }
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_ldl"
            r8 = 1
            r0 = 0
            r7 = r0
            r4.w(r5, r6, r7, r8, r9)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x01ee
        L_0x0186:
            boolean r1 = r7.contains(r2)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 == 0) goto L_0x01c8
            boolean r1 = r7.contains(r15)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 != 0) goto L_0x01b0
            boolean r1 = r7.contains(r14)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 != 0) goto L_0x01b0
            r1 = r19
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 != 0) goto L_0x01b0
            java.lang.String r1 = "utm_term"
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 != 0) goto L_0x01b0
            java.lang.String r1 = "utm_content"
            boolean r1 = r7.contains(r1)     // Catch:{ RuntimeException -> 0x00dd }
            if (r1 == 0) goto L_0x01c8
        L_0x01b0:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ RuntimeException -> 0x00dd }
            if (r0 != 0) goto L_0x01ee
            M2.a r0 = r3.f8741k     // Catch:{ RuntimeException -> 0x00dd }
            r0.getClass()     // Catch:{ RuntimeException -> 0x00dd }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ RuntimeException -> 0x00dd }
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_ldl"
            r8 = 1
            r4.w(r5, r6, r7, r8, r9)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x01ee
        L_0x01c8:
            b3.C0389s0.l(r8)     // Catch:{ RuntimeException -> 0x00dd }
            r1 = r18
            r0.a(r1)     // Catch:{ RuntimeException -> 0x00dd }
            goto L_0x01ee
        L_0x01d1:
            r0 = move-exception
            r16 = r2
            goto L_0x01da
        L_0x01d5:
            r0 = move-exception
            r16 = r2
            goto L_0x00de
        L_0x01da:
            java.lang.Object r1 = r2.f2657b
            b3.R0 r1 = (b3.R0) r1
            java.lang.Object r1 = r1.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r2 = "Throwable caught in handleReferrerForOnActivityCreated"
            b3.W r1 = r1.f8421g
            r1.b(r0, r2)
        L_0x01ee:
            return
        L_0x01ef:
            java.lang.Object r0 = r1.f968f
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            r2 = 0
            b3.R1 r7 = r0.C(r2)
            b3.d1 r9 = new b3.d1
            java.lang.Object r2 = r1.f965c
            r4 = r2
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            java.lang.Object r2 = r1.f967e
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = r1.f964b
            java.lang.Object r2 = r1.f966d
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r2 = r9
            r3 = r0
            r2.<init>((b3.C0376n1) r3, (java.util.concurrent.atomic.AtomicReference) r4, (java.lang.String) r5, (java.lang.String) r6, (b3.R1) r7, (boolean) r8)
            r0.A(r9)
            return
        L_0x0222:
            java.lang.Object r0 = r1.f968f
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            b3.s0 r0 = r0.f13758g
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            r2 = 0
            b3.R1 r6 = r0.C(r2)
            b3.d1 r9 = new b3.d1
            boolean r7 = r1.f964b
            java.lang.Object r2 = r1.f965c
            r8 = r2
            com.google.android.gms.internal.measurement.L r8 = (com.google.android.gms.internal.measurement.L) r8
            java.lang.Object r2 = r1.f966d
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r1.f967e
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r2 = r9
            r3 = r0
            r2.<init>((b3.C0376n1) r3, (java.lang.String) r4, (java.lang.String) r5, (b3.R1) r6, (boolean) r7, (com.google.android.gms.internal.measurement.L) r8)
            r0.A(r9)
            return
        L_0x0253:
            java.lang.Object r0 = r1.f965c
            com.google.android.gms.cloudmessaging.CloudMessagingReceiver r0 = (com.google.android.gms.cloudmessaging.CloudMessagingReceiver) r0
            java.lang.Object r2 = r1.f966d
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.Object r3 = r1.f967e
            android.content.Context r3 = (android.content.Context) r3
            boolean r4 = r1.f964b
            java.lang.Object r5 = r1.f968f
            android.content.BroadcastReceiver$PendingResult r5 = (android.content.BroadcastReceiver.PendingResult) r5
            java.lang.String r6 = "wrapped_intent"
            android.os.Parcelable r6 = r2.getParcelableExtra(r6)     // Catch:{ all -> 0x0273 }
            boolean r7 = r6 instanceof android.content.Intent     // Catch:{ all -> 0x0273 }
            r8 = 0
            if (r7 == 0) goto L_0x0276
            android.content.Intent r6 = (android.content.Intent) r6     // Catch:{ all -> 0x0273 }
            goto L_0x0277
        L_0x0273:
            r0 = move-exception
            goto L_0x0333
        L_0x0276:
            r6 = r8
        L_0x0277:
            r7 = 500(0x1f4, float:7.0E-43)
            if (r6 == 0) goto L_0x02a9
            java.lang.String r2 = "pending_intent"
            android.os.Parcelable r3 = r6.getParcelableExtra(r2)     // Catch:{ all -> 0x0273 }
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3     // Catch:{ all -> 0x0273 }
            if (r3 == 0) goto L_0x0288
            r3.send()     // Catch:{ CanceledException -> 0x0288 }
        L_0x0288:
            android.os.Bundle r3 = r6.getExtras()     // Catch:{ all -> 0x0273 }
            if (r3 == 0) goto L_0x0292
            r3.remove(r2)     // Catch:{ all -> 0x0273 }
            goto L_0x0297
        L_0x0292:
            android.os.Bundle r3 = new android.os.Bundle     // Catch:{ all -> 0x0273 }
            r3.<init>()     // Catch:{ all -> 0x0273 }
        L_0x0297:
            java.lang.String r2 = r6.getAction()     // Catch:{ all -> 0x0273 }
            java.lang.String r6 = "com.google.firebase.messaging.NOTIFICATION_DISMISS"
            boolean r2 = java.util.Objects.equals(r2, r6)     // Catch:{ all -> 0x0273 }
            if (r2 == 0) goto L_0x0324
            r0.b(r3)     // Catch:{ all -> 0x0273 }
            r7 = -1
            goto L_0x0324
        L_0x02a9:
            android.os.Bundle r6 = r2.getExtras()     // Catch:{ all -> 0x0273 }
            if (r6 != 0) goto L_0x02b1
            goto L_0x0324
        L_0x02b1:
            E2.a r6 = new E2.a     // Catch:{ all -> 0x0273 }
            r6.<init>(r2)     // Catch:{ all -> 0x0273 }
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch     // Catch:{ all -> 0x0273 }
            r7 = 1
            r2.<init>(r7)     // Catch:{ all -> 0x0273 }
            java.lang.Class<com.google.android.gms.cloudmessaging.CloudMessagingReceiver> r9 = com.google.android.gms.cloudmessaging.CloudMessagingReceiver.class
            monitor-enter(r9)     // Catch:{ all -> 0x0273 }
            java.lang.ref.SoftReference r10 = com.google.android.gms.cloudmessaging.CloudMessagingReceiver.f13182b     // Catch:{ all -> 0x02ca }
            if (r10 == 0) goto L_0x02cc
            java.lang.Object r8 = r10.get()     // Catch:{ all -> 0x02ca }
            java.util.concurrent.Executor r8 = (java.util.concurrent.Executor) r8     // Catch:{ all -> 0x02ca }
            goto L_0x02cc
        L_0x02ca:
            r0 = move-exception
            goto L_0x0331
        L_0x02cc:
            if (r8 != 0) goto L_0x02fe
            N2.a r8 = new N2.a     // Catch:{ all -> 0x02ca }
            java.lang.String r10 = "pscm-ack-executor"
            r8.<init>(r10)     // Catch:{ all -> 0x02ca }
            java.util.concurrent.ThreadPoolExecutor r15 = new java.util.concurrent.ThreadPoolExecutor     // Catch:{ all -> 0x02ca }
            java.util.concurrent.TimeUnit r16 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x02ca }
            java.util.concurrent.LinkedBlockingQueue r17 = new java.util.concurrent.LinkedBlockingQueue     // Catch:{ all -> 0x02ca }
            r17.<init>()     // Catch:{ all -> 0x02ca }
            r13 = 60
            r11 = 1
            r12 = 1
            r10 = r15
            r20 = r15
            r15 = r16
            r16 = r17
            r17 = r8
            r10.<init>(r11, r12, r13, r15, r16, r17)     // Catch:{ all -> 0x02ca }
            r8 = r20
            r8.allowCoreThreadTimeOut(r7)     // Catch:{ all -> 0x02ca }
            java.util.concurrent.ExecutorService r8 = java.util.concurrent.Executors.unconfigurableExecutorService(r8)     // Catch:{ all -> 0x02ca }
            java.lang.ref.SoftReference r7 = new java.lang.ref.SoftReference     // Catch:{ all -> 0x02ca }
            r7.<init>(r8)     // Catch:{ all -> 0x02ca }
            com.google.android.gms.cloudmessaging.CloudMessagingReceiver.f13182b = r7     // Catch:{ all -> 0x02ca }
        L_0x02fe:
            monitor-exit(r9)     // Catch:{ all -> 0x02ca }
            E2.j r7 = new E2.j     // Catch:{ all -> 0x0273 }
            r9 = 0
            r7.<init>(r3, r6, r2, r9)     // Catch:{ all -> 0x0273 }
            r8.execute(r7)     // Catch:{ all -> 0x0273 }
            int r7 = r0.a(r3, r6)     // Catch:{ all -> 0x0273 }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException -> 0x031a }
            r8 = 1
            long r8 = r0.toMillis(r8)     // Catch:{ InterruptedException -> 0x031a }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x031a }
            r2.await(r8, r0)     // Catch:{ InterruptedException -> 0x031a }
            goto L_0x0324
        L_0x031a:
            r0 = move-exception
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0273 }
            java.lang.String r2 = "Message ack failed: "
            r2.concat(r0)     // Catch:{ all -> 0x0273 }
        L_0x0324:
            if (r4 == 0) goto L_0x032b
            if (r5 == 0) goto L_0x032b
            r5.setResultCode(r7)     // Catch:{ all -> 0x0273 }
        L_0x032b:
            if (r5 == 0) goto L_0x0330
            r5.finish()
        L_0x0330:
            return
        L_0x0331:
            monitor-exit(r9)     // Catch:{ all -> 0x02ca }
            throw r0     // Catch:{ all -> 0x0273 }
        L_0x0333:
            if (r5 == 0) goto L_0x0338
            r5.finish()
        L_0x0338:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.k.run():void");
    }

    public k(l lVar, boolean z9, Uri uri, String str, String str2) {
        this.f964b = z9;
        this.f965c = uri;
        this.f966d = str;
        this.f967e = str2;
        Objects.requireNonNull(lVar);
        this.f968f = lVar;
    }

    public k(R0 r02, AtomicReference atomicReference, String str, String str2, boolean z9) {
        this.f965c = atomicReference;
        this.f966d = str;
        this.f967e = str2;
        this.f964b = z9;
        Objects.requireNonNull(r02);
        this.f968f = r02;
    }

    public k(C0376n1 n1Var, R1 r12, boolean z9, C0395v vVar, Bundle bundle) {
        this.f965c = r12;
        this.f964b = z9;
        this.f966d = vVar;
        this.f967e = bundle;
        Objects.requireNonNull(n1Var);
        this.f968f = n1Var;
    }

    public k(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, String str, String str2, boolean z9) {
        this.f965c = l5;
        this.f966d = str;
        this.f967e = str2;
        this.f964b = z9;
        this.f968f = appMeasurementDynamiteService;
    }
}
