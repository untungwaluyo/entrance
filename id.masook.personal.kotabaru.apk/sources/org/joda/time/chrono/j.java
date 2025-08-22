package org.joda.time.chrono;

import N8.c;
import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public final class j {

    /* renamed from: n  reason: collision with root package name */
    public static final ConcurrentHashMap f21558n = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final String[] f21559a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f21560b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f21561c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f21562d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f21563e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f21564f;

    /* renamed from: g  reason: collision with root package name */
    public final TreeMap f21565g;

    /* renamed from: h  reason: collision with root package name */
    public final TreeMap f21566h;

    /* renamed from: i  reason: collision with root package name */
    public final TreeMap f21567i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f21568k;

    /* renamed from: l  reason: collision with root package name */
    public final int f21569l;

    /* renamed from: m  reason: collision with root package name */
    public final int f21570m;

    public j(Locale locale) {
        int i6;
        int i9;
        DateFormatSymbols a3 = c.a(locale);
        this.f21559a = a3.getEras();
        String[] weekdays = a3.getWeekdays();
        String[] strArr = new String[8];
        for (int i10 = 1; i10 < 8; i10++) {
            if (i10 < 7) {
                i9 = i10 + 1;
            } else {
                i9 = 1;
            }
            strArr[i10] = weekdays[i9];
        }
        this.f21560b = strArr;
        String[] shortWeekdays = a3.getShortWeekdays();
        String[] strArr2 = new String[8];
        for (int i11 = 1; i11 < 8; i11++) {
            if (i11 < 7) {
                i6 = i11 + 1;
            } else {
                i6 = 1;
            }
            strArr2[i11] = shortWeekdays[i6];
        }
        this.f21561c = strArr2;
        String[] months = a3.getMonths();
        String[] strArr3 = new String[13];
        for (int i12 = 1; i12 < 13; i12++) {
            strArr3[i12] = months[i12 - 1];
        }
        this.f21562d = strArr3;
        String[] shortMonths = a3.getShortMonths();
        String[] strArr4 = new String[13];
        for (int i13 = 1; i13 < 13; i13++) {
            strArr4[i13] = shortMonths[i13 - 1];
        }
        this.f21563e = strArr4;
        this.f21564f = a3.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i14 = 0; i14 < 13; i14++) {
            numArr[i14] = Integer.valueOf(i14);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        this.f21565g = treeMap;
        a(treeMap, this.f21559a, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap treeMap2 = new TreeMap(comparator);
        this.f21566h = treeMap2;
        a(treeMap2, this.f21560b, numArr);
        a(treeMap2, this.f21561c, numArr);
        for (int i15 = 1; i15 <= 7; i15++) {
            treeMap2.put(String.valueOf(i15).intern(), numArr[i15]);
        }
        TreeMap treeMap3 = new TreeMap(comparator);
        this.f21567i = treeMap3;
        a(treeMap3, this.f21562d, numArr);
        a(treeMap3, this.f21563e, numArr);
        for (int i16 = 1; i16 <= 12; i16++) {
            treeMap3.put(String.valueOf(i16).intern(), numArr[i16]);
        }
        this.j = c(this.f21559a);
        this.f21568k = c(this.f21560b);
        c(this.f21561c);
        this.f21569l = c(this.f21562d);
        c(this.f21563e);
        this.f21570m = c(this.f21564f);
    }

    public static void a(TreeMap treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                String str = strArr[length];
                if (str != null) {
                    treeMap.put(str, numArr[length]);
                }
            } else {
                return;
            }
        }
    }

    public static j b(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        ConcurrentHashMap concurrentHashMap = f21558n;
        j jVar = (j) concurrentHashMap.get(locale);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(locale);
        j jVar3 = (j) concurrentHashMap.putIfAbsent(locale, jVar2);
        if (jVar3 != null) {
            return jVar3;
        }
        return jVar2;
    }

    public static int c(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i6 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i6;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i6) {
                i6 = length;
            }
        }
    }
}
