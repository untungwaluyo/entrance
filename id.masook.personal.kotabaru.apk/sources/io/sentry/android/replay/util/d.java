package io.sentry.android.replay.util;

import android.os.Build;
import kotlin.jvm.internal.k;

public final class d {
    public static String a(b bVar) {
        String str;
        k.f(bVar, "key");
        if (Build.VERSION.SDK_INT < 31) {
            return "";
        }
        int i6 = c.f18788a[bVar.ordinal()];
        if (i6 == 1) {
            str = Build.SOC_MODEL;
        } else if (i6 == 2) {
            str = Build.SOC_MANUFACTURER;
        } else {
            throw new RuntimeException();
        }
        k.e(str, "{\n      when (key) {\n   …ANUFACTURER\n      }\n    }");
        return str;
    }
}
