package androidx.core.app;

import A1.c;
import A3.u;
import I.C0032a;
import I.C0033b;
import I.C0034c;
import I.C0035d;
import K.e;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;

public class ActivityCompat extends e {

    public interface PermissionCompatDelegate {
    }

    public static void q(Activity activity) {
        activity.finishAffinity();
    }

    public static void r(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new u((Object) activity, 2));
        }
    }

    public static void s(Activity activity, String[] strArr, int i6) {
        String[] strArr2;
        HashSet hashSet = new HashSet();
        int i9 = 0;
        while (i9 < strArr.length) {
            if (!TextUtils.isEmpty(strArr[i9])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i9], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i9));
                }
                i9++;
            } else {
                throw new IllegalArgumentException(c.n(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            strArr2 = new String[(strArr.length - size)];
        } else {
            strArr2 = strArr;
        }
        if (size > 0) {
            if (size != strArr.length) {
                int i10 = 0;
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    if (!hashSet.contains(Integer.valueOf(i11))) {
                        strArr2[i10] = strArr[i11];
                        i10++;
                    }
                }
            } else {
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof C0035d) {
                ((C0035d) activity).getClass();
            }
            C0033b.e(activity, strArr, i6);
        } else if (activity instanceof C0034c) {
            new Handler(Looper.getMainLooper()).post(new C0032a(i6, 0, strArr2, activity));
        }
    }

    public static boolean t(Activity activity, String str) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i6 >= 32) {
            return C0033b.i(activity, str);
        }
        if (i6 == 31) {
            return C0033b.h(activity, str);
        }
        if (i6 >= 23) {
            return C0033b.g(activity, str);
        }
        return false;
    }

    public static void u(Activity activity, Intent intent, int i6, Bundle bundle) {
        activity.startActivityForResult(intent, i6, bundle);
    }

    public static void v(Activity activity, IntentSender intentSender, int i6, Intent intent, int i9, int i10, int i11, Bundle bundle) {
        activity.startIntentSenderForResult(intentSender, i6, intent, i9, i10, i11, bundle);
    }
}
