package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import io.sentry.C1227m0;
import io.sentry.ILogger;
import io.sentry.S1;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.j;

/* renamed from: io.sentry.android.core.u  reason: case insensitive filesystem */
public abstract class C1179u {
    public static C1227m0 a(Context context, D d9) {
        if (Build.VERSION.SDK_INT >= 30) {
            return new AnrV2Integration(context);
        }
        return new AnrIntegration(context);
    }

    public static boolean b(Bundle bundle, ILogger iLogger, String str, boolean z9) {
        boolean z10 = bundle.getBoolean(str, z9);
        S1 s12 = S1.DEBUG;
        iLogger.h(s12, str + " read: " + z10, new Object[0]);
        return z10;
    }

    public static double c(Bundle bundle, ILogger iLogger, String str) {
        double doubleValue = Float.valueOf(bundle.getFloat(str, -1.0f)).doubleValue();
        if (doubleValue == -1.0d) {
            doubleValue = Integer.valueOf(bundle.getInt(str, -1)).doubleValue();
        }
        S1 s12 = S1.DEBUG;
        iLogger.h(s12, str + " read: " + doubleValue, new Object[0]);
        return doubleValue;
    }

    public static List d(Bundle bundle, ILogger iLogger, String str) {
        String string = bundle.getString(str);
        iLogger.h(S1.DEBUG, j.g(str, " read: ", string), new Object[0]);
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    public static long e(Bundle bundle, ILogger iLogger, String str, long j) {
        long j5 = (long) bundle.getInt(str, (int) j);
        S1 s12 = S1.DEBUG;
        iLogger.h(s12, str + " read: " + j5, new Object[0]);
        return j5;
    }

    public static String f(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.h(S1.DEBUG, j.g(str, " read: ", string), new Object[0]);
        return string;
    }

    public static String g(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.h(S1.DEBUG, j.g(str, " read: ", string), new Object[0]);
        return string;
    }
}
