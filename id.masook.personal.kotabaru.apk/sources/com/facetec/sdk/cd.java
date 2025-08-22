package com.facetec.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.media.session.h;
import java.util.UUID;

final class cd {

    /* renamed from: c  reason: collision with root package name */
    public static int f10420c;

    /* renamed from: d  reason: collision with root package name */
    public static int f10421d;

    public static String a(String str) {
        int i6 = h.i(8);
        int i9 = i6 + 2;
        String replace = UUID.randomUUID().toString().replace("-", "");
        StringBuilder sb = new StringBuilder();
        sb.append(replace.substring(0, 1));
        sb.append(i9);
        sb.append(replace.substring(2));
        String obj = sb.toString();
        int length = (replace.length() - 1) - i9;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj.substring(0, i9));
        sb2.append(str.charAt(0));
        sb2.append(obj.substring(i6 + 3));
        String obj2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj2.substring(0, length));
        sb3.append(str.charAt(1));
        sb3.append(obj2.substring(length + 1));
        return sb3.toString();
    }

    public static int b() {
        int i6 = f10421d;
        int i9 = i6 % 7321439;
        f10421d = i6 + 1;
        if (i9 != 0) {
            return f10420c;
        }
        int priority = Thread.currentThread().getPriority();
        f10420c = priority;
        return priority;
    }

    public static String c(String str) {
        int i6 = h.i(8);
        int i9 = i6 + 2;
        String replace = UUID.randomUUID().toString().replace("-", "");
        StringBuilder sb = new StringBuilder();
        sb.append(replace.substring(0, 1));
        sb.append(i9);
        sb.append(replace.substring(2));
        String obj = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj.substring(0, i9));
        sb2.append(str);
        sb2.append(obj.substring(i6 + 3));
        return sb2.toString();
    }

    public static boolean e(Context context) {
        boolean z9;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (activeNetworkInfo.isConnected() && z9) {
                return true;
            }
        }
        return false;
    }
}
