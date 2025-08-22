package i;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import g6.V;

/* renamed from: i.s  reason: case insensitive filesystem */
public final class C1092s extends C1093t {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f17337c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1097x f17338d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f17339e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1092s(C1097x xVar, V v9) {
        super(xVar);
        this.f17338d = xVar;
        this.f17339e = v9;
    }

    public final IntentFilter e() {
        switch (this.f17337c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int f() {
        /*
            r21 = this;
            r0 = r21
            int r1 = r0.f17337c
            switch(r1) {
                case 0: goto L_0x00f7;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r1 = r0.f17339e
            g6.V r1 = (g6.V) r1
            java.lang.Object r2 = r1.f16484d
            i.G r2 = (i.C1070G) r2
            long r3 = r2.f17243b
            long r5 = java.lang.System.currentTimeMillis()
            r7 = 1
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x001e
            boolean r1 = r2.f17242a
            goto L_0x00f3
        L_0x001e:
            java.lang.Object r3 = r1.f16482b
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r4 = "android.permission.ACCESS_COARSE_LOCATION"
            int r4 = l1.C1393f.c(r3, r4)
            r5 = 0
            java.lang.Object r1 = r1.f16483c
            android.location.LocationManager r1 = (android.location.LocationManager) r1
            if (r4 != 0) goto L_0x003d
            java.lang.String r4 = "network"
            boolean r6 = r1.isProviderEnabled(r4)     // Catch:{ Exception -> 0x003c }
            if (r6 == 0) goto L_0x003d
            android.location.Location r4 = r1.getLastKnownLocation(r4)     // Catch:{ Exception -> 0x003c }
            goto L_0x003e
        L_0x003c:
        L_0x003d:
            r4 = r5
        L_0x003e:
            java.lang.String r6 = "android.permission.ACCESS_FINE_LOCATION"
            int r3 = l1.C1393f.c(r3, r6)
            if (r3 != 0) goto L_0x0054
            java.lang.String r3 = "gps"
            boolean r6 = r1.isProviderEnabled(r3)     // Catch:{ Exception -> 0x0053 }
            if (r6 == 0) goto L_0x0054
            android.location.Location r5 = r1.getLastKnownLocation(r3)     // Catch:{ Exception -> 0x0053 }
            goto L_0x0054
        L_0x0053:
        L_0x0054:
            if (r5 == 0) goto L_0x0066
            if (r4 == 0) goto L_0x0066
            long r8 = r5.getTime()
            long r10 = r4.getTime()
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x0069
        L_0x0064:
            r4 = r5
            goto L_0x0069
        L_0x0066:
            if (r5 == 0) goto L_0x0069
            goto L_0x0064
        L_0x0069:
            r1 = 0
            if (r4 == 0) goto L_0x00e1
            long r5 = java.lang.System.currentTimeMillis()
            i.F r3 = i.C1069F.f17237e
            if (r3 != 0) goto L_0x007b
            i.F r3 = new i.F
            r3.<init>()
            i.C1069F.f17237e = r3
        L_0x007b:
            i.F r3 = i.C1069F.f17237e
            r15 = 86400000(0x5265c00, double:4.2687272E-316)
            long r13 = r5 - r15
            double r9 = r4.getLatitude()
            double r11 = r4.getLongitude()
            r8 = r3
            r8.a(r9, r11, r13)
            double r9 = r4.getLatitude()
            double r11 = r4.getLongitude()
            r13 = r5
            r8.a(r9, r11, r13)
            int r8 = r3.f17239b
            if (r8 != r7) goto L_0x009f
            r1 = 1
        L_0x009f:
            long r13 = r3.f17241d
            long r11 = r3.f17240c
            long r15 = r15 + r5
            double r9 = r4.getLatitude()
            double r17 = r4.getLongitude()
            r8 = r3
            r19 = r11
            r11 = r17
            r17 = r13
            r13 = r15
            r8.a(r9, r11, r13)
            long r13 = r3.f17241d
            r3 = -1
            int r8 = (r17 > r3 ? 1 : (r17 == r3 ? 0 : -1))
            if (r8 == 0) goto L_0x00d7
            int r8 = (r19 > r3 ? 1 : (r19 == r3 ? 0 : -1))
            if (r8 != 0) goto L_0x00c4
            goto L_0x00d7
        L_0x00c4:
            int r3 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r3 <= 0) goto L_0x00c9
            goto L_0x00d2
        L_0x00c9:
            int r3 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r3 <= 0) goto L_0x00d0
            r13 = r19
            goto L_0x00d2
        L_0x00d0:
            r13 = r17
        L_0x00d2:
            r3 = 60000(0xea60, double:2.9644E-319)
            long r13 = r13 + r3
            goto L_0x00dc
        L_0x00d7:
            r3 = 43200000(0x2932e00, double:2.1343636E-316)
            long r13 = r5 + r3
        L_0x00dc:
            r2.f17242a = r1
            r2.f17243b = r13
            goto L_0x00f3
        L_0x00e1:
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r3 = 11
            int r2 = r2.get(r3)
            r3 = 6
            if (r2 < r3) goto L_0x00f2
            r3 = 22
            if (r2 < r3) goto L_0x00f3
        L_0x00f2:
            r1 = 1
        L_0x00f3:
            if (r1 == 0) goto L_0x00f6
            r7 = 2
        L_0x00f6:
            return r7
        L_0x00f7:
            java.lang.Object r1 = r0.f17339e
            android.os.PowerManager r1 = (android.os.PowerManager) r1
            boolean r1 = i.C1088o.a(r1)
            if (r1 == 0) goto L_0x0103
            r1 = 2
            goto L_0x0104
        L_0x0103:
            r1 = 1
        L_0x0104:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1092s.f():int");
    }

    public final void h() {
        switch (this.f17337c) {
            case 0:
                this.f17338d.k(true, true);
                return;
            default:
                this.f17338d.k(true, true);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1092s(C1097x xVar, Context context) {
        super(xVar);
        this.f17338d = xVar;
        this.f17339e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
