package com.google.android.gms.internal.measurement;

import android.net.Uri;
import u.e;
import u.i;

public abstract class M1 {

    /* renamed from: a  reason: collision with root package name */
    public static final e f13285a = new i(0);

    public static synchronized Uri a() {
        synchronized (M1.class) {
            e eVar = f13285a;
            Uri uri = (Uri) eVar.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            eVar.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
