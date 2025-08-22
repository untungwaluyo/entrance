package com.microsoft.clarity.q;

import d8.l;
import java.security.MessageDigest;
import java.util.Base64;
import kotlin.jvm.internal.k;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final MessageDigest f15410a = MessageDigest.getInstance("MD5");

    public static String a(byte[] bArr, boolean z9) {
        String str;
        k.f(bArr, "bytes");
        if (z9) {
            str = Base64.getUrlEncoder().encodeToString(bArr);
        } else {
            str = Base64.getEncoder().encodeToString(bArr);
        }
        k.e(str, "if (urlSafe) {\n         …ToString(bytes)\n        }");
        return l.e0(str).toString();
    }

    public static String a(MessageDigest messageDigest, byte[] bArr) {
        byte[] digest = messageDigest.digest(bArr != null ? messageDigest.digest(bArr) : messageDigest.digest());
        k.e(digest, "bytes");
        return a(digest, true);
    }
}
