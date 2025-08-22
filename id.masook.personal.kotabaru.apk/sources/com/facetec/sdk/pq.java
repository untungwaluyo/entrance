package com.facetec.sdk;

import java.net.ProtocolException;

public final class pq {

    /* renamed from: c  reason: collision with root package name */
    public static int f12532c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12533d;

    /* renamed from: a  reason: collision with root package name */
    public final int f12534a;

    /* renamed from: b  reason: collision with root package name */
    public final oh f12535b;

    /* renamed from: e  reason: collision with root package name */
    public final String f12536e;

    private pq(oh ohVar, int i6, String str) {
        this.f12535b = ohVar;
        this.f12534a = i6;
        this.f12536e = str;
    }

    public static pq c(String str) {
        int i6;
        oh ohVar;
        String str2;
        if (str.startsWith("HTTP/1.")) {
            i6 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                ohVar = oh.HTTP_1_0;
            } else if (charAt == 1) {
                ohVar = oh.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (str.startsWith("ICY ")) {
            ohVar = oh.HTTP_1_0;
            i6 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i9 = i6 + 3;
        if (str.length() >= i9) {
            try {
                int parseInt = Integer.parseInt(str.substring(i6, i9));
                if (str.length() <= i9) {
                    str2 = "";
                } else if (str.charAt(i9) == ' ') {
                    str2 = str.substring(i6 + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                return new pq(ohVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static int e() {
        int i6 = f12533d;
        int i9 = i6 % 5754257;
        f12533d = i6 + 1;
        if (i9 != 0) {
            return f12532c;
        }
        int priority = Thread.currentThread().getPriority();
        f12532c = priority;
        return priority;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f12535b == oh.HTTP_1_0) {
            str = "HTTP/1.0";
        } else {
            str = "HTTP/1.1";
        }
        sb.append(str);
        sb.append(' ');
        sb.append(this.f12534a);
        if (this.f12536e != null) {
            sb.append(' ');
            sb.append(this.f12536e);
        }
        return sb.toString();
    }
}
