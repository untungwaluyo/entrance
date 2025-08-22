package com.microsoft.clarity.q;

import java.util.TimeZone;
import kotlin.jvm.internal.k;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final String f15416a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f15417b;

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f15418c;

    /* renamed from: d  reason: collision with root package name */
    public static Integer f15419d;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f15420e;

    static {
        String id2 = TimeZone.getDefault().getID();
        k.e(id2, "getDefault().id");
        f15416a = id2;
        TimeZone timeZone = TimeZone.getDefault();
        f15417b = (-(timeZone.getDSTSavings() + timeZone.getRawOffset())) / 60000;
    }
}
