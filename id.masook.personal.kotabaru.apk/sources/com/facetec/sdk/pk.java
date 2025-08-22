package com.facetec.sdk;

import android.os.SystemClock;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class pk {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<DateFormat> f12511a = new ThreadLocal<DateFormat>() {

        /* renamed from: a  reason: collision with root package name */
        public static int f12514a;

        /* renamed from: b  reason: collision with root package name */
        public static int f12515b;

        public static int c() {
            int i6 = f12514a;
            int i9 = i6 % 5380710;
            f12514a = i6 + 1;
            if (i9 != 0) {
                return f12515b;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f12515b = uptimeMillis;
            return uptimeMillis;
        }

        public final /* synthetic */ Object initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(or.f12338b);
            return simpleDateFormat;
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f12512c = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};

    /* renamed from: e  reason: collision with root package name */
    private static final DateFormat[] f12513e = new DateFormat[15];

    public static Date b(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f12511a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        String[] strArr = f12512c;
        synchronized (strArr) {
            try {
                int length = strArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    DateFormat[] dateFormatArr = f12513e;
                    DateFormat dateFormat = dateFormatArr[i6];
                    if (dateFormat == null) {
                        dateFormat = new SimpleDateFormat(f12512c[i6], Locale.US);
                        dateFormat.setTimeZone(or.f12338b);
                        dateFormatArr[i6] = dateFormat;
                    }
                    parsePosition.setIndex(0);
                    Date parse2 = dateFormat.parse(str, parsePosition);
                    if (parsePosition.getIndex() != 0) {
                        return parse2;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String c(Date date) {
        return f12511a.get().format(date);
    }
}
