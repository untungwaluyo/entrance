package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.measurement.z1  reason: case insensitive filesystem */
public abstract class C0643z1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f13729a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f13730b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f13731c = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
    }
}
