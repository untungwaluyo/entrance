package I;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* renamed from: I.g  reason: case insensitive filesystem */
public abstract class C0038g {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f2096a = new Object();

    public static Intent a(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String c9 = c(appCompatActivity, appCompatActivity.getComponentName());
            if (c9 == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, c9);
            try {
                if (c(appCompatActivity, componentName) == null) {
                    return Intent.makeMainActivity(componentName);
                }
                return new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static Intent b(AppCompatActivity appCompatActivity, ComponentName componentName) {
        String c9 = c(appCompatActivity, componentName);
        if (c9 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), c9);
        if (c(appCompatActivity, componentName2) == null) {
            return Intent.makeMainActivity(componentName2);
        }
        return new Intent().setComponent(componentName2);
    }

    public static String c(Activity activity, ComponentName componentName) {
        int i6;
        String string;
        PackageManager packageManager = activity.getPackageManager();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            i6 = 269222528;
        } else if (i9 >= 24) {
            i6 = 787072;
        } else {
            i6 = 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i6);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return activity.getPackageName() + string;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:21|(2:24|25)|26|27) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r5 != null) goto L_0x003e;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x004b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.Object r0 = f2096a
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0014
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch:{ all -> 0x0012 }
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0012:
            r5 = move-exception
            goto L_0x0053
        L_0x0014:
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r5 = r5.openFileOutput(r1, r2)     // Catch:{ FileNotFoundException -> 0x0051 }
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch:{ all -> 0x0012 }
            r2 = 0
            r1.setOutput(r5, r2)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            r1.startDocument(r3, r4)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            r1.endDocument()     // Catch:{ Exception -> 0x0044, all -> 0x0042 }
            if (r5 == 0) goto L_0x004f
        L_0x003e:
            r5.close()     // Catch:{ IOException -> 0x004f }
            goto L_0x004f
        L_0x0042:
            r6 = move-exception
            goto L_0x0046
        L_0x0044:
            goto L_0x004c
        L_0x0046:
            if (r5 == 0) goto L_0x004b
            r5.close()     // Catch:{ IOException -> 0x004b }
        L_0x004b:
            throw r6     // Catch:{ all -> 0x0012 }
        L_0x004c:
            if (r5 == 0) goto L_0x004f
            goto L_0x003e
        L_0x004f:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0051:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0053:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I.C0038g.d(android.content.Context, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0046, code lost:
        if (r2 != null) goto L_0x0048;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0053 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String e(android.content.Context r8) {
        /*
            java.lang.Object r0 = f2096a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch:{ FileNotFoundException -> 0x0065 }
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            int r4 = r3.getDepth()     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
        L_0x0018:
            int r5 = r3.next()     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            r6 = 1
            if (r5 == r6) goto L_0x0046
            r6 = 3
            if (r5 != r6) goto L_0x002d
            int r7 = r3.getDepth()     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            if (r7 <= r4) goto L_0x0046
            goto L_0x002d
        L_0x0029:
            r8 = move-exception
            goto L_0x004e
        L_0x002b:
            goto L_0x0054
        L_0x002d:
            if (r5 == r6) goto L_0x0018
            r6 = 4
            if (r5 != r6) goto L_0x0033
            goto L_0x0018
        L_0x0033:
            java.lang.String r5 = r3.getName()     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
            if (r5 == 0) goto L_0x0018
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch:{ IOException | XmlPullParserException -> 0x002b, all -> 0x0029 }
        L_0x0046:
            if (r2 == 0) goto L_0x0057
        L_0x0048:
            r2.close()     // Catch:{ IOException -> 0x0057 }
            goto L_0x0057
        L_0x004c:
            r8 = move-exception
            goto L_0x0067
        L_0x004e:
            if (r2 == 0) goto L_0x0053
            r2.close()     // Catch:{ IOException -> 0x0053 }
        L_0x0053:
            throw r8     // Catch:{ all -> 0x004c }
        L_0x0054:
            if (r2 == 0) goto L_0x0057
            goto L_0x0048
        L_0x0057:
            boolean r2 = r1.isEmpty()     // Catch:{ all -> 0x004c }
            if (r2 != 0) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch:{ all -> 0x004c }
        L_0x0063:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r1
        L_0x0065:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r1
        L_0x0067:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I.C0038g.e(android.content.Context):java.lang.String");
    }
}
