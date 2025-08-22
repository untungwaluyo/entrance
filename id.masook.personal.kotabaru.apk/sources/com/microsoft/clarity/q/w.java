package com.microsoft.clarity.q;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class w extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15433a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(int i6) {
        super(1);
        this.f15433a = i6;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        k.f(str, "it");
        if (!d8.l.D(str, "@", false)) {
            return str;
        }
        int i6 = this.f15433a;
        if (i6 >= 0) {
            if (i6 != 0) {
                int i9 = 1;
                if (i6 == 1) {
                    return "*".toString();
                }
                int length = "*".length();
                if (length != 0) {
                    if (length != 1) {
                        StringBuilder sb = new StringBuilder("*".length() * i6);
                        if (1 <= i6) {
                            while (true) {
                                sb.append("*");
                                if (i9 == i6) {
                                    break;
                                }
                                i9++;
                            }
                        }
                        String sb2 = sb.toString();
                        k.c(sb2);
                        return sb2;
                    }
                    char charAt = "*".charAt(0);
                    char[] cArr = new char[i6];
                    for (int i10 = 0; i10 < i6; i10++) {
                        cArr[i10] = charAt;
                    }
                    return new String(cArr);
                }
            }
            return "";
        }
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i6 + '.').toString());
    }
}
