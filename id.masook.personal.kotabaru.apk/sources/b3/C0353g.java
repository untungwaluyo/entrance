package b3;

import I.y;
import I2.D;
import O2.b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* renamed from: b3.g  reason: case insensitive filesystem */
public final class C0353g extends y {

    /* renamed from: c  reason: collision with root package name */
    public Boolean f8559c;

    /* renamed from: d  reason: collision with root package name */
    public String f8560d;

    /* renamed from: e  reason: collision with root package name */
    public C0350f f8561e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f8562f;

    public final boolean A() {
        Boolean y8 = y("google_analytics_automatic_screen_reporting_enabled");
        if (y8 == null || y8.booleanValue()) {
            return true;
        }
        return false;
    }

    public final B0 B(String str, boolean z9) {
        Object obj;
        D.d(str);
        Bundle x = x();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (x == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = x.get(str);
        }
        B0 b02 = B0.UNINITIALIZED;
        if (obj == null) {
            return b02;
        }
        if (Boolean.TRUE.equals(obj)) {
            return B0.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return B0.DENIED;
        }
        if (z9 && "eu_consent_policy".equals(obj)) {
            return B0.POLICY;
        }
        Y y9 = s0Var.f8737f;
        C0389s0.l(y9);
        y9.j.b(str, "Invalid manifest metadata for");
        return b02;
    }

    public final boolean n(String str) {
        return "1".equals(this.f8561e.b(str, "gaia_collection_enabled"));
    }

    public final boolean o(String str) {
        return "1".equals(this.f8561e.b(str, "measurement.event_sampling_enabled"));
    }

    public final boolean p() {
        if (this.f8559c == null) {
            Boolean y8 = y("app_measurement_lite");
            this.f8559c = y8;
            if (y8 == null) {
                this.f8559c = Boolean.FALSE;
            }
        }
        if (this.f8559c.booleanValue() || !((C0389s0) this.f2148b).f8733b) {
            return true;
        }
        return false;
    }

    public final String q(String str) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        try {
            Class<String> cls = String.class;
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{cls, cls}).invoke((Object) null, new Object[]{str, ""});
            D.g(str2);
            return str2;
        } catch (ClassNotFoundException e9) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(e9, "Could not find SystemProperties class");
            return "";
        } catch (NoSuchMethodException e10) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.b(e10, "Could not find SystemProperties.get() method");
            return "";
        } catch (IllegalAccessException e11) {
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.f8421g.b(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (InvocationTargetException e12) {
            Y y11 = s0Var.f8737f;
            C0389s0.l(y11);
            y11.f8421g.b(e12, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final void r() {
        ((C0389s0) this.f2148b).getClass();
    }

    public final String s(String str, G g5) {
        if (TextUtils.isEmpty(str)) {
            return (String) g5.a((Object) null);
        }
        return (String) g5.a(this.f8561e.b(str, g5.f8089a));
    }

    public final long t(String str, G g5) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) g5.a((Object) null)).longValue();
        }
        String b9 = this.f8561e.b(str, g5.f8089a);
        if (TextUtils.isEmpty(b9)) {
            return ((Long) g5.a((Object) null)).longValue();
        }
        try {
            return ((Long) g5.a(Long.valueOf(Long.parseLong(b9)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) g5.a((Object) null)).longValue();
        }
    }

    public final int u(String str, G g5) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) g5.a((Object) null)).intValue();
        }
        String b9 = this.f8561e.b(str, g5.f8089a);
        if (TextUtils.isEmpty(b9)) {
            return ((Integer) g5.a((Object) null)).intValue();
        }
        try {
            return ((Integer) g5.a(Integer.valueOf(Integer.parseInt(b9)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) g5.a((Object) null)).intValue();
        }
    }

    public final double v(String str, G g5) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) g5.a((Object) null)).doubleValue();
        }
        String b9 = this.f8561e.b(str, g5.f8089a);
        if (TextUtils.isEmpty(b9)) {
            return ((Double) g5.a((Object) null)).doubleValue();
        }
        try {
            return ((Double) g5.a(Double.valueOf(Double.parseDouble(b9)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) g5.a((Object) null)).doubleValue();
        }
    }

    public final boolean w(String str, G g5) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) g5.a((Object) null)).booleanValue();
        }
        String b9 = this.f8561e.b(str, g5.f8089a);
        if (TextUtils.isEmpty(b9)) {
            return ((Boolean) g5.a((Object) null)).booleanValue();
        }
        return ((Boolean) g5.a(Boolean.valueOf("1".equals(b9)))).booleanValue();
    }

    public final Bundle x() {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        try {
            Context context = s0Var.f8732a;
            Context context2 = s0Var.f8732a;
            PackageManager packageManager = context.getPackageManager();
            Y y8 = s0Var.f8737f;
            if (packageManager == null) {
                C0389s0.l(y8);
                y8.f8421g.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a3 = b.a(context2).a(128, context2.getPackageName());
            if (a3 != null) {
                return a3.metaData;
            }
            C0389s0.l(y8);
            y8.f8421g.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.b(e9, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean y(String str) {
        D.d(str);
        Bundle x = x();
        if (x == null) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!x.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(x.getBoolean(str));
        }
    }

    public final boolean z() {
        ((C0389s0) this.f2148b).getClass();
        Boolean y8 = y("firebase_analytics_collection_deactivated");
        if (y8 == null || !y8.booleanValue()) {
            return false;
        }
        return true;
    }
}
