package F2;

import I2.P;
import M2.b;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final int f1143a = 12451000;

    /* renamed from: b  reason: collision with root package name */
    public static final f f1144b = new Object();

    /* JADX WARNING: type inference failed for: r0v2, types: [F2.f, java.lang.Object] */
    static {
        AtomicBoolean atomicBoolean = g.f1145a;
    }

    public Intent a(Context context, String str, int i6) {
        if (i6 == 1 || i6 == 2) {
            if (context == null || !b.c(context)) {
                StringBuilder sb = new StringBuilder("gcore_");
                sb.append(f1143a);
                sb.append("-");
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                }
                sb.append("-");
                if (context != null) {
                    sb.append(context.getPackageName());
                }
                sb.append("-");
                if (context != null) {
                    try {
                        sb.append(O2.b.a(context).b(0, context.getPackageName()).versionCode);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                String sb2 = sb.toString();
                int i9 = P.f2473a;
                Intent intent = new Intent("android.intent.action.VIEW");
                Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
                if (!TextUtils.isEmpty(sb2)) {
                    appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
                }
                intent.setData(appendQueryParameter.build());
                intent.setPackage("com.android.vending");
                intent.addFlags(524288);
                return intent;
            }
            int i10 = P.f2473a;
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        } else if (i6 != 3) {
            return null;
        } else {
            int i11 = P.f2473a;
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", (String) null);
            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent3.setData(fromParts);
            return intent3;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x018e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x018f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x010d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int b(android.content.Context r10, int r11) {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = F2.g.f1145a
            android.content.res.Resources r0 = r10.getResources()     // Catch:{ all -> 0x000d }
            r1 = 2131820768(0x7f1100e0, float:1.927426E38)
            r0.getString(r1)     // Catch:{ all -> 0x000d }
            goto L_0x000e
        L_0x000d:
        L_0x000e:
            java.lang.String r0 = r10.getPackageName()
            java.lang.String r1 = "com.google.android.gms"
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 != 0) goto L_0x0091
            java.util.concurrent.atomic.AtomicBoolean r0 = F2.g.f1148d
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0024
            goto L_0x0091
        L_0x0024:
            java.lang.Object r0 = I2.D.f2436a
            monitor-enter(r0)
            boolean r2 = I2.D.f2437b     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x002f
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            goto L_0x005c
        L_0x002d:
            r10 = move-exception
            goto L_0x008f
        L_0x002f:
            I2.D.f2437b = r1     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r10.getPackageName()     // Catch:{ all -> 0x002d }
            L1.d r3 = O2.b.a(r10)     // Catch:{ all -> 0x002d }
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r2 = r3.a(r4, r2)     // Catch:{ NameNotFoundException -> 0x0053 }
            android.os.Bundle r2 = r2.metaData     // Catch:{ NameNotFoundException -> 0x0053 }
            if (r2 != 0) goto L_0x0045
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            goto L_0x005c
        L_0x0045:
            java.lang.String r3 = "com.google.app.id"
            r2.getString(r3)     // Catch:{ NameNotFoundException -> 0x0053 }
            java.lang.String r3 = "com.google.android.gms.version"
            int r2 = r2.getInt(r3)     // Catch:{ NameNotFoundException -> 0x0053 }
            I2.D.f2438c = r2     // Catch:{ NameNotFoundException -> 0x0053 }
            goto L_0x005b
        L_0x0053:
            r2 = move-exception
            java.lang.String r3 = "MetadataValueReader"
            java.lang.String r4 = "This should never happen."
            android.util.Log.wtf(r3, r4, r2)     // Catch:{ all -> 0x002d }
        L_0x005b:
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
        L_0x005c:
            int r0 = I2.D.f2438c
            if (r0 == 0) goto L_0x0089
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            if (r0 != r2) goto L_0x0066
            goto L_0x0091
        L_0x0066:
            com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException r10 = new com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException
            int r11 = f1143a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " but found "
            r1.append(r11)
            r1.append(r0)
            java.lang.String r11 = ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r10.<init>(r11)
            throw r10
        L_0x0089:
            com.google.android.gms.common.GooglePlayServicesMissingManifestValueException r10 = new com.google.android.gms.common.GooglePlayServicesMissingManifestValueException
            r10.<init>()
            throw r10
        L_0x008f:
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            throw r10
        L_0x0091:
            boolean r0 = M2.b.c(r10)
            r2 = 0
            if (r0 != 0) goto L_0x00c7
            java.lang.Boolean r0 = M2.b.f3917e
            if (r0 != 0) goto L_0x00bd
            android.content.pm.PackageManager r0 = r10.getPackageManager()
            java.lang.String r3 = "android.hardware.type.iot"
            boolean r0 = r0.hasSystemFeature(r3)
            if (r0 != 0) goto L_0x00b4
            android.content.pm.PackageManager r0 = r10.getPackageManager()
            java.lang.String r3 = "android.hardware.type.embedded"
            boolean r0 = r0.hasSystemFeature(r3)
            if (r0 == 0) goto L_0x00b6
        L_0x00b4:
            r0 = 1
            goto L_0x00b7
        L_0x00b6:
            r0 = 0
        L_0x00b7:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            M2.b.f3917e = r0
        L_0x00bd:
            java.lang.Boolean r0 = M2.b.f3917e
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x00c7
            r0 = 1
            goto L_0x00c8
        L_0x00c7:
            r0 = 0
        L_0x00c8:
            if (r11 < 0) goto L_0x00cc
            r3 = 1
            goto L_0x00cd
        L_0x00cc:
            r3 = 0
        L_0x00cd:
            I2.D.b(r3)
            java.lang.String r3 = r10.getPackageName()
            android.content.pm.PackageManager r4 = r10.getPackageManager()
            r5 = 9
            if (r0 == 0) goto L_0x00f0
            java.lang.String r6 = "com.android.vending"
            r7 = 8256(0x2040, float:1.1569E-41)
            android.content.pm.PackageInfo r6 = r4.getPackageInfo(r6, r7)     // Catch:{ NameNotFoundException -> 0x00e5 }
            goto L_0x00f1
        L_0x00e5:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = " requires the Google Play Store, but it is missing."
            r11.concat(r0)
            goto L_0x017f
        L_0x00f0:
            r6 = 0
        L_0x00f1:
            java.lang.String r7 = "com.google.android.gms"
            r8 = 64
            android.content.pm.PackageInfo r7 = r4.getPackageInfo(r7, r8)     // Catch:{ NameNotFoundException -> 0x0175 }
            F2.h.b(r10)
            boolean r8 = F2.h.f(r7, r1)
            if (r8 != 0) goto L_0x010d
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = " requires Google Play services, but their signature is invalid."
            r11.concat(r0)
            goto L_0x017f
        L_0x010d:
            if (r0 == 0) goto L_0x0122
            I2.D.g(r6)
            boolean r8 = F2.h.f(r6, r1)
            if (r8 != 0) goto L_0x0122
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = " requires Google Play Store, but its signature is invalid."
            r11.concat(r0)
            goto L_0x017f
        L_0x0122:
            if (r0 == 0) goto L_0x013e
            if (r6 == 0) goto L_0x013e
            android.content.pm.Signature[] r0 = r6.signatures
            r0 = r0[r2]
            android.content.pm.Signature[] r6 = r7.signatures
            r6 = r6[r2]
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x013e
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = " requires Google Play Store, but its signature doesn't match that of Google Play services."
            r11.concat(r0)
            goto L_0x017f
        L_0x013e:
            int r0 = r7.versionCode
            r5 = -1
            if (r0 != r5) goto L_0x0145
            r0 = -1
            goto L_0x0147
        L_0x0145:
            int r0 = r0 / 1000
        L_0x0147:
            if (r11 != r5) goto L_0x014a
            goto L_0x014c
        L_0x014a:
            int r5 = r11 / 1000
        L_0x014c:
            if (r0 >= r5) goto L_0x0150
            r5 = 2
            goto L_0x017f
        L_0x0150:
            android.content.pm.ApplicationInfo r11 = r7.applicationInfo
            if (r11 != 0) goto L_0x016d
            java.lang.String r11 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r11 = r4.getApplicationInfo(r11, r2)     // Catch:{ NameNotFoundException -> 0x015b }
            goto L_0x016d
        L_0x015b:
            r11 = move-exception
            java.lang.String r0 = java.lang.String.valueOf(r3)
            java.lang.String r3 = " requires Google Play services, but they're missing when getting application info."
            java.lang.String r4 = "GooglePlayServicesUtil"
            java.lang.String r0 = r0.concat(r3)
            android.util.Log.wtf(r4, r0, r11)
        L_0x016b:
            r5 = 1
            goto L_0x017f
        L_0x016d:
            boolean r11 = r11.enabled
            if (r11 != 0) goto L_0x0173
            r5 = 3
            goto L_0x017f
        L_0x0173:
            r5 = 0
            goto L_0x017f
        L_0x0175:
            java.lang.String r11 = java.lang.String.valueOf(r3)
            java.lang.String r0 = " requires Google Play services, but they are missing."
            r11.concat(r0)
            goto L_0x016b
        L_0x017f:
            r11 = 18
            if (r5 != r11) goto L_0x0184
            goto L_0x018c
        L_0x0184:
            if (r5 != r1) goto L_0x018b
            boolean r1 = F2.g.b(r10)
            goto L_0x018c
        L_0x018b:
            r1 = 0
        L_0x018c:
            if (r1 == 0) goto L_0x018f
            return r11
        L_0x018f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.f.b(android.content.Context, int):int");
    }
}
