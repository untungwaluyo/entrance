package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import b3.C0389s0;

public final class zzw extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final C0389s0 f13760a;

    public zzw(C0389s0 s0Var) {
        this.f13760a = s0Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r4, android.content.Intent r5) {
        /*
            r3 = this;
            b3.s0 r4 = r3.f13760a
            if (r5 != 0) goto L_0x0011
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r5 = "App receiver called with null intent"
            b3.W r4 = r4.j
            r4.a(r5)
            return
        L_0x0011:
            java.lang.String r5 = r5.getAction()
            if (r5 != 0) goto L_0x0024
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r5 = "App receiver called with null action"
            b3.W r4 = r4.j
            r4.a(r5)
            return
        L_0x0024:
            int r0 = r5.hashCode()
            r1 = -1928239649(0xffffffff8d1165df, float:-4.4804198E-31)
            r2 = 1
            if (r0 == r1) goto L_0x003e
            r1 = 1279883384(0x4c497878, float:5.2814304E7)
            if (r0 == r1) goto L_0x0034
            goto L_0x0048
        L_0x0034:
            java.lang.String r0 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = 1
            goto L_0x0049
        L_0x003e:
            java.lang.String r0 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0048
            r5 = 0
            goto L_0x0049
        L_0x0048:
            r5 = -1
        L_0x0049:
            if (r5 == 0) goto L_0x0076
            if (r5 == r2) goto L_0x005a
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r5 = "App receiver called with unknown action"
            b3.W r4 = r4.j
            r4.a(r5)
            return
        L_0x005a:
            b3.Y r5 = r4.f8737f
            b3.C0389s0.l(r5)
            java.lang.String r0 = "[sgtm] App Receiver notified batches are available"
            b3.W r5 = r5.f8428o
            r5.a(r0)
            b3.p0 r4 = r4.f8738g
            b3.C0389s0.l(r4)
            E2.e r5 = new E2.e
            r0 = 18
            r5.<init>((java.lang.Object) r3, (int) r0)
            r4.v(r5)
            return
        L_0x0076:
            com.google.android.gms.internal.measurement.M3.a()
            b3.g r5 = r4.f8735d
            r0 = 0
            b3.G r1 = b3.H.f8132R0
            boolean r5 = r5.w(r0, r1)
            if (r5 != 0) goto L_0x0085
            return
        L_0x0085:
            b3.Y r5 = r4.f8737f
            b3.C0389s0.l(r5)
            java.lang.String r0 = "App receiver notified triggers are available"
            b3.W r5 = r5.f8428o
            r5.a(r0)
            b3.p0 r5 = r4.f8738g
            b3.C0389s0.l(r5)
            E2.e r0 = new E2.e
            r1 = 19
            r0.<init>((java.lang.Object) r4, (int) r1)
            r5.v(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzw.onReceive(android.content.Context, android.content.Intent):void");
    }
}
