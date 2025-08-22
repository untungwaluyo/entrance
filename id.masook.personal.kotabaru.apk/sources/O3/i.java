package O3;

import P3.a;
import P3.j;
import P3.o;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public final class i {

    /* renamed from: e  reason: collision with root package name */
    public static final j f4498e = new j("AppUpdateService");

    /* renamed from: f  reason: collision with root package name */
    public static final Intent f4499f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* renamed from: a  reason: collision with root package name */
    public final o f4500a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4501b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f4502c;

    /* renamed from: d  reason: collision with root package name */
    public final j f4503d;

    public i(Context context, j jVar) {
        int length;
        String str;
        this.f4501b = context.getPackageName();
        this.f4502c = context;
        this.f4503d = jVar;
        j jVar2 = a.f4542a;
        try {
            int i6 = 0;
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr == null || (length = signatureArr.length) == 0) {
                    Object[] objArr = new Object[0];
                    j jVar3 = a.f4542a;
                    jVar3.getClass();
                    if (Log.isLoggable("PlayCore", 5)) {
                        j.b(jVar3.f4551a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr);
                        return;
                    }
                    return;
                }
                while (i6 < length) {
                    byte[] byteArray = signatureArr[i6].toByteArray();
                    try {
                        MessageDigest instance = MessageDigest.getInstance("SHA-256");
                        instance.update(byteArray);
                        str = Base64.encodeToString(instance.digest(), 11);
                    } catch (NoSuchAlgorithmException unused) {
                        str = "";
                    }
                    if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(str)) {
                        String str2 = Build.TAGS;
                        if ((!str2.contains("dev-keys") && !str2.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(str)) {
                            i6++;
                        }
                    }
                    Context applicationContext = context.getApplicationContext();
                    this.f4500a = new o(applicationContext != null ? applicationContext : context, f4498e, f4499f);
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    public static Bundle a(i iVar, String str) {
        Map map;
        Integer num;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        HashMap hashMap = P3.i.f4550a;
        synchronized (P3.i.class) {
            try {
                HashMap hashMap2 = P3.i.f4550a;
                if (!hashMap2.containsKey("app_update")) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("java", 11004);
                    hashMap2.put("app_update", hashMap3);
                }
                map = (Map) hashMap2.get("app_update");
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        bundle3.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
        if (map.containsKey("native")) {
            bundle3.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
        }
        if (map.containsKey("unity")) {
            bundle3.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
        }
        bundle2.putAll(bundle3);
        bundle2.putInt("playcore.version.code", 11004);
        bundle.putAll(bundle2);
        bundle.putString("package.name", str);
        try {
            num = Integer.valueOf(iVar.f4502c.getPackageManager().getPackageInfo(iVar.f4502c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            j jVar = f4498e;
            Object[] objArr = new Object[0];
            jVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                j.b(jVar.f4551a, "The current version of the app could not be retrieved", objArr);
            }
            num = null;
        }
        if (num != null) {
            bundle.putInt("app.version.code", num.intValue());
        }
        return bundle;
    }
}
