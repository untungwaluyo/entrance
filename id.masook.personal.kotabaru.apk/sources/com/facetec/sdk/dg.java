package com.facetec.sdk;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

final class dg {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<Integer, String> f10805a;

    /* renamed from: e  reason: collision with root package name */
    private static Resources f10806e;

    private static String a(Activity activity, int i6, String str) {
        Configuration configuration = new Configuration(dm.b(activity).getConfiguration());
        configuration.setLocale(new Locale(str));
        return activity.createConfigurationContext(configuration).getResources().getString(i6);
    }

    public static String b(int i6) {
        String str;
        if (i6 == 0) {
            return "";
        }
        HashMap<Integer, String> hashMap = f10805a;
        if (hashMap != null) {
            str = hashMap.get(Integer.valueOf(i6));
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return f10806e.getString(i6);
    }

    public static void c(Activity activity) {
        if (f10806e == null) {
            f10806e = dm.b(activity.getApplicationContext());
        }
    }

    public static boolean e(Activity activity, int i6) {
        String str;
        if (f10806e.getConfiguration().locale != Locale.ENGLISH && !Locale.getDefault().getLanguage().equals("en")) {
            HashMap<Integer, String> hashMap = f10805a;
            String str2 = null;
            if (hashMap != null) {
                str = hashMap.get(Integer.valueOf(i6));
            } else {
                str = null;
            }
            if (str == null) {
                try {
                    if (!Objects.equals(a(activity, i6, "en"), a(activity, i6, Locale.getDefault().getLanguage()))) {
                        str2 = a(activity, i6, Locale.getDefault().getLanguage());
                    }
                } catch (Exception unused) {
                }
                if (str2 != null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static void c(TextView textView, int i6) {
        if (textView != null) {
            textView.setText(b(i6));
        }
    }

    public static synchronized void c(Map<Integer, String> map) {
        synchronized (dg.class) {
            f10805a = new HashMap<>(map);
        }
    }
}
