package F0;

import android.content.Context;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1073a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f1074b;

    public /* synthetic */ g(Context context, int i6) {
        this.f1073a = i6;
        this.f1074b = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0060, code lost:
        if (r2 != null) goto L_0x0065;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            int r0 = r11.f1073a
            switch(r0) {
                case 0: goto L_0x0097;
                case 1: goto L_0x0088;
                default: goto L_0x0005;
            }
        L_0x0005:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 33
            if (r0 < r2) goto L_0x0085
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.Context r4 = r11.f1074b
            java.lang.String r5 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r4, r5)
            android.content.pm.PackageManager r5 = r4.getPackageManager()
            int r5 = r5.getComponentEnabledSetting(r3)
            if (r5 == r1) goto L_0x0085
            java.lang.String r5 = "locale"
            if (r0 < r2) goto L_0x005e
            u.f r0 = i.C1085l.f17325g
            r0.getClass()
            u.a r2 = new u.a
            r2.<init>((u.f) r0)
        L_0x002d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x004c
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            i.l r0 = (i.C1085l) r0
            if (r0 == 0) goto L_0x002d
            i.x r0 = (i.C1097x) r0
            android.content.Context r0 = r0.f17388k
            if (r0 == 0) goto L_0x002d
            java.lang.Object r0 = r0.getSystemService(r5)
            goto L_0x004d
        L_0x004c:
            r0 = 0
        L_0x004d:
            if (r0 == 0) goto L_0x0063
            android.os.LocaleList r0 = i.C1084k.a(r0)
            R.f r2 = new R.f
            R.i r6 = new R.i
            r6.<init>(r0)
            r2.<init>(r6)
            goto L_0x0065
        L_0x005e:
            R.f r2 = i.C1085l.f17321c
            if (r2 == 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            R.f r2 = R.f.f5011b
        L_0x0065:
            R.h r0 = r2.f5012a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x007e
            java.lang.String r0 = I.C0038g.e(r4)
            java.lang.Object r2 = r4.getSystemService(r5)
            if (r2 == 0) goto L_0x007e
            android.os.LocaleList r0 = i.C1083j.a(r0)
            i.C1084k.b(r2, r0)
        L_0x007e:
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            r0.setComponentEnabledSetting(r3, r1, r1)
        L_0x0085:
            i.C1085l.f17324f = r1
            return
        L_0x0088:
            E0.d r0 = new E0.d
            r1 = 0
            r0.<init>(r1)
            d4.b r1 = F0.e.f1062a
            r2 = 0
            android.content.Context r3 = r11.f1074b
            F0.e.t(r3, r0, r1, r2)
            return
        L_0x0097:
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r10 = new java.util.concurrent.LinkedBlockingQueue
            r10.<init>()
            r6 = 1
            r7 = 0
            r5 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r9, r10)
            F0.g r1 = new F0.g
            android.content.Context r2 = r11.f1074b
            r3 = 1
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.g.run():void");
    }
}
