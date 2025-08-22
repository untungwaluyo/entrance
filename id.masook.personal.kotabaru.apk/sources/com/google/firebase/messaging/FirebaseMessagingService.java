package com.google.firebase.messaging;

import E2.b;
import I4.v;
import I4.w;
import android.content.Intent;
import java.util.ArrayDeque;

public class FirebaseMessagingService extends EnhancedIntentService {

    /* renamed from: h  reason: collision with root package name */
    public static final ArrayDeque f14337h = new ArrayDeque(10);

    /* renamed from: g  reason: collision with root package name */
    public b f14338g;

    public final Intent b(Intent intent) {
        return (Intent) ((ArrayDeque) w.k().f2686e).poll();
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0174  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.content.Intent r10) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = r10.getAction()
            java.lang.String r3 = "com.google.android.c2dm.intent.RECEIVE"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L_0x002f
            java.lang.String r3 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L_0x0017
            goto L_0x002f
        L_0x0017:
            java.lang.String r0 = "com.google.firebase.messaging.NEW_TOKEN"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x002a
            java.lang.String r0 = "token"
            java.lang.String r10 = r10.getStringExtra(r0)
            r9.e(r10)
            goto L_0x017e
        L_0x002a:
            r10.getAction()
            goto L_0x017e
        L_0x002f:
            java.lang.String r2 = "google.message_id"
            java.lang.String r3 = r10.getStringExtra(r2)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            java.lang.String r5 = "message_id"
            r6 = 3
            if (r4 == 0) goto L_0x003f
            goto L_0x005c
        L_0x003f:
            java.util.ArrayDeque r4 = f14337h
            boolean r7 = r4.contains(r3)
            if (r7 == 0) goto L_0x004e
            java.lang.String r3 = "FirebaseMessaging"
            android.util.Log.isLoggable(r3, r6)
            goto L_0x0112
        L_0x004e:
            int r7 = r4.size()
            r8 = 10
            if (r7 < r8) goto L_0x0059
            r4.remove()
        L_0x0059:
            r4.add(r3)
        L_0x005c:
            java.lang.String r3 = "message_type"
            java.lang.String r3 = r10.getStringExtra(r3)
            if (r3 != 0) goto L_0x0066
            java.lang.String r3 = "gcm"
        L_0x0066:
            r4 = -1
            int r7 = r3.hashCode()
            switch(r7) {
                case 102161: goto L_0x0085;
                case 814694033: goto L_0x007a;
                case 814800675: goto L_0x006f;
                default: goto L_0x006e;
            }
        L_0x006e:
            goto L_0x008f
        L_0x006f:
            java.lang.String r7 = "send_event"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x0078
            goto L_0x008f
        L_0x0078:
            r4 = 2
            goto L_0x008f
        L_0x007a:
            java.lang.String r7 = "send_error"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x0083
            goto L_0x008f
        L_0x0083:
            r4 = 1
            goto L_0x008f
        L_0x0085:
            java.lang.String r7 = "gcm"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x008e
            goto L_0x008f
        L_0x008e:
            r4 = 0
        L_0x008f:
            switch(r4) {
                case 0: goto L_0x00ba;
                case 1: goto L_0x0099;
                case 2: goto L_0x0094;
                default: goto L_0x0092;
            }
        L_0x0092:
            goto L_0x0112
        L_0x0094:
            r10.getStringExtra(r2)
            goto L_0x0112
        L_0x0099:
            java.lang.String r3 = r10.getStringExtra(r2)
            if (r3 != 0) goto L_0x00a2
            r10.getStringExtra(r5)
        L_0x00a2:
            E2.p r3 = new E2.p
            java.lang.String r4 = "error"
            java.lang.String r4 = r10.getStringExtra(r4)
            r3.<init>(r4)
            if (r4 != 0) goto L_0x00b0
            goto L_0x0112
        L_0x00b0:
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r3 = r4.toLowerCase(r3)
            r3.getClass()
            goto L_0x0112
        L_0x00ba:
            B8.g.n(r10)
            android.os.Bundle r3 = r10.getExtras()
            if (r3 != 0) goto L_0x00c8
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L_0x00c8:
            java.lang.String r4 = "androidx.content.wakelockid"
            r3.remove(r4)
            boolean r4 = K4.c.G(r3)
            if (r4 == 0) goto L_0x010a
            K4.c r4 = new K4.c
            r4.<init>((android.os.Bundle) r3)
            N2.a r7 = new N2.a
            java.lang.String r8 = "Firebase-Messaging-Network-Io"
            r7.<init>(r8)
            java.util.concurrent.ExecutorService r7 = java.util.concurrent.Executors.newSingleThreadExecutor(r7)
            C.c r8 = new C.c
            r8.<init>((com.google.firebase.messaging.FirebaseMessagingService) r9, (K4.c) r4, (java.util.concurrent.ExecutorService) r7)
            boolean r4 = r8.w()     // Catch:{ all -> 0x0105 }
            if (r4 == 0) goto L_0x00f2
            r7.shutdown()
            goto L_0x0112
        L_0x00f2:
            r7.shutdown()
            boolean r4 = B8.g.u(r10)
            if (r4 == 0) goto L_0x010a
            java.lang.String r4 = "_nf"
            android.os.Bundle r7 = r10.getExtras()
            B8.g.o(r4, r7)
            goto L_0x010a
        L_0x0105:
            r10 = move-exception
            r7.shutdown()
            throw r10
        L_0x010a:
            I4.v r4 = new I4.v
            r4.<init>(r3)
            r9.d(r4)
        L_0x0112:
            E2.b r3 = r9.f14338g
            if (r3 != 0) goto L_0x0121
            E2.b r3 = new E2.b
            android.content.Context r4 = r9.getApplicationContext()
            r3.<init>(r4)
            r9.f14338g = r3
        L_0x0121:
            E2.b r3 = r9.f14338g
            E2.r r4 = r3.f942c
            int r4 = r4.b()
            r7 = 233700000(0xdedfaa0, float:1.46665885E-30)
            if (r4 < r7) goto L_0x0174
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r7 = r10.getStringExtra(r2)
            if (r7 != 0) goto L_0x013d
            java.lang.String r7 = r10.getStringExtra(r5)
        L_0x013d:
            r4.putString(r2, r7)
            java.lang.String r2 = "google.product_id"
            boolean r5 = r10.hasExtra(r2)
            if (r5 == 0) goto L_0x0151
            int r10 = r10.getIntExtra(r2, r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L_0x0152
        L_0x0151:
            r10 = 0
        L_0x0152:
            if (r10 == 0) goto L_0x015b
            int r10 = r10.intValue()
            r4.putInt(r2, r10)
        L_0x015b:
            android.content.Context r10 = r3.f941b
            E2.q r10 = E2.q.d(r10)
            E2.o r2 = new E2.o
            monitor-enter(r10)
            int r3 = r10.f985a     // Catch:{ all -> 0x0171 }
            int r0 = r0 + r3
            r10.f985a = r0     // Catch:{ all -> 0x0171 }
            monitor-exit(r10)
            r2.<init>(r3, r6, r4, r1)
            r10.e(r2)
            goto L_0x017e
        L_0x0171:
            r0 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0171 }
            throw r0
        L_0x0174:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r0 = "SERVICE_NOT_AVAILABLE"
            r10.<init>(r0)
            a.C0252a.p(r10)
        L_0x017e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.FirebaseMessagingService.c(android.content.Intent):void");
    }

    public void e(String str) {
    }

    public void d(v vVar) {
    }
}
