package h4;

import C4.d;
import C4.e;
import D8.a;
import I0.C0055l;
import P3.j;
import a.C0252a;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import i4.C1119c;
import i4.C1120d;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class y {

    /* renamed from: g  reason: collision with root package name */
    public static final Pattern f17023g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h  reason: collision with root package name */
    public static final String f17024h = Pattern.quote("/");

    /* renamed from: a  reason: collision with root package name */
    public final j f17025a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f17026b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17027c;

    /* renamed from: d  reason: collision with root package name */
    public final e f17028d;

    /* renamed from: e  reason: collision with root package name */
    public final a f17029e;

    /* renamed from: f  reason: collision with root package name */
    public b f17030f;

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, P3.j] */
    public y(Context context, String str, e eVar, a aVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        } else if (str != null) {
            this.f17026b = context;
            this.f17027c = str;
            this.f17028d = eVar;
            this.f17029e = aVar;
            this.f17025a = new Object();
        } else {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f17023g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final x b(boolean z9) {
        String str;
        if (!((Boolean) new C0055l(0, C1120d.f17437d, C1119c.class, "isNotMainThread", "isNotMainThread()Z", 0, 10).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
        e eVar = this.f17028d;
        String str2 = null;
        if (z9) {
            try {
                str = ((C4.a) C0252a.f(((d) eVar).e(), 10000, TimeUnit.MILLISECONDS)).f560a;
            } catch (Exception unused) {
            }
            str2 = (String) C0252a.f(((d) eVar).d(), 10000, TimeUnit.MILLISECONDS);
            return new x(str2, str);
        }
        str = null;
        try {
            str2 = (String) C0252a.f(((d) eVar).d(), 10000, TimeUnit.MILLISECONDS);
        } catch (Exception unused2) {
        }
        return new x(str2, str);
    }

    public final synchronized b c() {
        String str;
        b bVar = this.f17030f;
        if (bVar != null) {
            if (bVar.f16935b != null || !this.f17029e.n()) {
                return this.f17030f;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.f17026b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", (String) null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.f17029e.n()) {
            x b9 = b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (b9.f17021a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b9 = new x(str, (String) null);
            }
            if (Objects.equals(b9.f17021a, string)) {
                this.f17030f = new b(sharedPreferences.getString("crashlytics.installation.id", (String) null), b9.f17021a, b9.f17022b);
            } else {
                this.f17030f = new b(a(sharedPreferences, b9.f17021a), b9.f17021a, b9.f17022b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f17030f = new b(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), (String) null, (String) null);
        } else {
            this.f17030f = new b(sharedPreferences.getString("crashlytics.installation.id", (String) null), (String) null, (String) null);
        }
        Objects.toString(this.f17030f);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f17030f;
    }

    public final String d() {
        String str;
        j jVar = this.f17025a;
        Context context = this.f17026b;
        synchronized (jVar) {
            try {
                if (jVar.f4551a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    jVar.f4551a = installerPackageName;
                }
                if ("".equals(jVar.f4551a)) {
                    str = null;
                } else {
                    str = jVar.f4551a;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return str;
    }
}
