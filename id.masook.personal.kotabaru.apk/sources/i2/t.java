package I2;

import F2.g;
import O2.b;
import R.f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import id.masook.personal.kotabaru.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import u.i;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final i f2552a = new i(0);

    /* renamed from: b  reason: collision with root package name */
    public static Locale f2553b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = b.a(context).f3693a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i6) {
        Resources resources = context.getResources();
        String a3 = a(context);
        if (i6 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, new Object[]{a3});
        } else if (i6 != 2) {
            if (i6 == 3) {
                return resources.getString(R.string.common_google_play_services_enable_text, new Object[]{a3});
            } else if (i6 == 5) {
                return d(context, "common_google_play_services_invalid_account_text", a3);
            } else {
                if (i6 == 7) {
                    return d(context, "common_google_play_services_network_error_text", a3);
                }
                if (i6 == 9) {
                    return resources.getString(R.string.common_google_play_services_unsupported_text, new Object[]{a3});
                } else if (i6 == 20) {
                    return d(context, "common_google_play_services_restricted_profile_text", a3);
                } else {
                    switch (i6) {
                        case 16:
                            return d(context, "common_google_play_services_api_unavailable_text", a3);
                        case 17:
                            return d(context, "common_google_play_services_sign_in_failed_text", a3);
                        case 18:
                            return resources.getString(R.string.common_google_play_services_updating_text, new Object[]{a3});
                        default:
                            return resources.getString(R.string.common_google_play_services_unknown_issue, new Object[]{a3});
                    }
                }
            }
        } else if (M2.b.c(context)) {
            return resources.getString(R.string.common_google_play_services_wear_update_text);
        } else {
            return resources.getString(R.string.common_google_play_services_update_text, new Object[]{a3});
        }
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        if (i6 == 1) {
            return resources.getString(R.string.common_google_play_services_install_title);
        }
        if (i6 == 2) {
            return resources.getString(R.string.common_google_play_services_update_title);
        }
        if (i6 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_title);
        }
        if (i6 == 5) {
            return e(context, "common_google_play_services_invalid_account_title");
        }
        if (i6 == 7) {
            return e(context, "common_google_play_services_network_error_title");
        }
        if (i6 == 17) {
            return e(context, "common_google_play_services_sign_in_failed_title");
        }
        if (i6 != 20) {
            return null;
        }
        return e(context, "common_google_play_services_restricted_profile_title");
    }

    public static String d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String e9 = e(context, str);
        if (e9 == null) {
            e9 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, e9, new Object[]{str2});
    }

    public static String e(Context context, String str) {
        f fVar;
        Resources resources;
        i iVar = f2552a;
        synchronized (iVar) {
            try {
                Configuration configuration = context.getResources().getConfiguration();
                if (Build.VERSION.SDK_INT >= 24) {
                    fVar = new f(new R.i(K.b.e(configuration)));
                } else {
                    fVar = f.a(configuration.locale);
                }
                Locale locale = fVar.f5012a.get(0);
                if (!locale.equals(f2553b)) {
                    iVar.clear();
                    f2553b = locale;
                }
                String str2 = (String) iVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = g.f1145a;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources == null) {
                    return null;
                }
                int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    return null;
                }
                String string = resources.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                f2552a.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
