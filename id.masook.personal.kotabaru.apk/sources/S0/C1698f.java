package s0;

import i.C1093t;
import io.sentry.C1219j1;

/* renamed from: s0.f  reason: case insensitive filesystem */
public final class C1698f extends C1093t {

    /* renamed from: c  reason: collision with root package name */
    public boolean f23030c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f23031d;

    /* renamed from: e  reason: collision with root package name */
    public C1219j1 f23032e;

    /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x00e3 */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00e3 A[SYNTHETIC, Splitter:B:73:0x00e3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.C1219j1 j(android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.f23031d
            if (r0 == 0) goto L_0x0007
            io.sentry.j1 r9 = r8.f23032e
            return r9
        L_0x0007:
            java.lang.Object r0 = r8.f17340a
            s0.P r0 = (s0.P) r0
            int r1 = r0.f22981a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 != r3) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            s0.q r0 = r0.f22983c
            s0.p r3 = r0.f23079J
            if (r3 != 0) goto L_0x001d
            r5 = 0
            goto L_0x001f
        L_0x001d:
            int r5 = r3.f23064f
        L_0x001f:
            boolean r6 = r8.f23030c
            if (r6 == 0) goto L_0x0032
            if (r1 == 0) goto L_0x002c
            if (r3 != 0) goto L_0x0029
        L_0x0027:
            r3 = 0
            goto L_0x003f
        L_0x0029:
            int r3 = r3.f23062d
            goto L_0x003f
        L_0x002c:
            if (r3 != 0) goto L_0x002f
            goto L_0x0027
        L_0x002f:
            int r3 = r3.f23063e
            goto L_0x003f
        L_0x0032:
            if (r1 == 0) goto L_0x003a
            if (r3 != 0) goto L_0x0037
            goto L_0x0027
        L_0x0037:
            int r3 = r3.f23060b
            goto L_0x003f
        L_0x003a:
            if (r3 != 0) goto L_0x003d
            goto L_0x0027
        L_0x003d:
            int r3 = r3.f23061c
        L_0x003f:
            r0.U(r2, r2, r2, r2)
            android.view.ViewGroup r2 = r0.f23075F
            r6 = 0
            if (r2 == 0) goto L_0x0055
            r7 = 2131232278(0x7f080616, float:1.808066E38)
            java.lang.Object r2 = r2.getTag(r7)
            if (r2 == 0) goto L_0x0055
            android.view.ViewGroup r2 = r0.f23075F
            r2.setTag(r7, r6)
        L_0x0055:
            android.view.ViewGroup r0 = r0.f23075F
            if (r0 == 0) goto L_0x0061
            android.animation.LayoutTransition r0 = r0.getLayoutTransition()
            if (r0 == 0) goto L_0x0061
            goto L_0x0102
        L_0x0061:
            if (r3 != 0) goto L_0x00bf
            if (r5 == 0) goto L_0x00bf
            r0 = 4097(0x1001, float:5.741E-42)
            if (r5 == r0) goto L_0x00b5
            r0 = 8194(0x2002, float:1.1482E-41)
            if (r5 == r0) goto L_0x00ab
            r0 = 8197(0x2005, float:1.1486E-41)
            if (r5 == r0) goto L_0x0099
            r0 = 4099(0x1003, float:5.744E-42)
            if (r5 == r0) goto L_0x008f
            r0 = 4100(0x1004, float:5.745E-42)
            if (r5 == r0) goto L_0x007c
            r0 = -1
            r3 = -1
            goto L_0x00bf
        L_0x007c:
            if (r1 == 0) goto L_0x0086
            r0 = 16842936(0x10100b8, float:2.3694074E-38)
            int r0 = com.google.android.gms.internal.measurement.C0540e2.G(r9, r0)
            goto L_0x008d
        L_0x0086:
            r0 = 16842937(0x10100b9, float:2.3694076E-38)
            int r0 = com.google.android.gms.internal.measurement.C0540e2.G(r9, r0)
        L_0x008d:
            r3 = r0
            goto L_0x00bf
        L_0x008f:
            if (r1 == 0) goto L_0x0095
            r0 = 2130837514(0x7f02000a, float:1.7279984E38)
            goto L_0x008d
        L_0x0095:
            r0 = 2130837515(0x7f02000b, float:1.7279986E38)
            goto L_0x008d
        L_0x0099:
            if (r1 == 0) goto L_0x00a3
            r0 = 16842938(0x10100ba, float:2.369408E-38)
            int r0 = com.google.android.gms.internal.measurement.C0540e2.G(r9, r0)
            goto L_0x008d
        L_0x00a3:
            r0 = 16842939(0x10100bb, float:2.3694082E-38)
            int r0 = com.google.android.gms.internal.measurement.C0540e2.G(r9, r0)
            goto L_0x008d
        L_0x00ab:
            if (r1 == 0) goto L_0x00b1
            r0 = 2130837512(0x7f020008, float:1.727998E38)
            goto L_0x008d
        L_0x00b1:
            r0 = 2130837513(0x7f020009, float:1.7279982E38)
            goto L_0x008d
        L_0x00b5:
            if (r1 == 0) goto L_0x00bb
            r0 = 2130837516(0x7f02000c, float:1.7279988E38)
            goto L_0x008d
        L_0x00bb:
            r0 = 2130837517(0x7f02000d, float:1.727999E38)
            goto L_0x008d
        L_0x00bf:
            if (r3 == 0) goto L_0x0102
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r3)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00e3
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r3)     // Catch:{ NotFoundException -> 0x00e1, RuntimeException -> 0x00e3 }
            if (r1 == 0) goto L_0x0102
            io.sentry.j1 r2 = new io.sentry.j1     // Catch:{ NotFoundException -> 0x00e1, RuntimeException -> 0x00e3 }
            r5 = 19
            r7 = 0
            r2.<init>((int) r5, (java.lang.Object) r1, (boolean) r7)     // Catch:{ NotFoundException -> 0x00e1, RuntimeException -> 0x00e3 }
        L_0x00df:
            r6 = r2
            goto L_0x0102
        L_0x00e1:
            r9 = move-exception
            throw r9
        L_0x00e3:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r3)     // Catch:{ RuntimeException -> 0x00ef }
            if (r1 == 0) goto L_0x0102
            io.sentry.j1 r2 = new io.sentry.j1     // Catch:{ RuntimeException -> 0x00ef }
            r2.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x00ef }
            goto L_0x00df
        L_0x00ef:
            r1 = move-exception
            if (r0 != 0) goto L_0x0101
            android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r3)
            if (r9 == 0) goto L_0x0102
            io.sentry.j1 r6 = new io.sentry.j1
            r0 = 19
            r1 = 0
            r6.<init>((int) r0, (java.lang.Object) r9, (boolean) r1)
            goto L_0x0102
        L_0x0101:
            throw r1
        L_0x0102:
            r8.f23032e = r6
            r8.f23031d = r4
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C1698f.j(android.content.Context):io.sentry.j1");
    }
}
