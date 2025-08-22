package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f13922a = new AtomicReference();

    public static long a(long j) {
        Calendar g5 = g((Calendar) null);
        g5.setTimeInMillis(j);
        return d(g5).getTimeInMillis();
    }

    public static int b(int i6, int i9, String str, String str2) {
        while (i9 >= 0 && i9 < str.length() && str2.indexOf(str.charAt(i9)) == -1) {
            if (str.charAt(i9) == '\'') {
                do {
                    i9 += i6;
                    if (i9 < 0) {
                        break;
                    } else if (i9 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i9) == '\'');
            }
            i9 += i6;
        }
        return i9;
    }

    public static DateFormat c(String str, Locale locale) {
        DateFormat d9 = DateFormat.getInstanceForSkeleton(str, locale);
        d9.setTimeZone(TimeZone.getTimeZone("UTC"));
        d9.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return d9;
    }

    public static Calendar d(Calendar calendar) {
        Calendar g5 = g(calendar);
        Calendar g9 = g((Calendar) null);
        g9.set(g5.get(1), g5.get(2), g5.get(5));
        return g9;
    }

    public static java.text.DateFormat e(int i6, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i6, locale);
        dateInstance.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return dateInstance;
    }

    public static Calendar f() {
        B b9 = (B) f13922a.get();
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        instance.set(14, 0);
        instance.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return instance;
    }

    public static Calendar g(Calendar calendar) {
        Calendar instance = Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }
        return instance;
    }
}
