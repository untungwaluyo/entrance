package com.facetec.sdk;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class og {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f12226a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f12227c = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: b  reason: collision with root package name */
    public final String f12228b;

    /* renamed from: d  reason: collision with root package name */
    private final String f12229d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12230e;

    /* renamed from: g  reason: collision with root package name */
    private final String f12231g;

    private og(String str, String str2, String str3, String str4) {
        this.f12230e = str;
        this.f12228b = str2;
        this.f12229d = str3;
        this.f12231g = str4;
    }

    public static og a(String str) {
        try {
            return e(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static og e(String str) {
        Matcher matcher = f12226a.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = group.toLowerCase(locale);
            String lowerCase2 = matcher.group(2).toLowerCase(locale);
            Matcher matcher2 = f12227c.matcher(str);
            int end = matcher.end();
            String str2 = null;
            while (end < str.length()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group2 = matcher2.group(1);
                    if (group2 != null && group2.equalsIgnoreCase("charset")) {
                        String group3 = matcher2.group(2);
                        if (group3 == null) {
                            group3 = matcher2.group(3);
                        } else if (group3.startsWith("'") && group3.endsWith("'") && group3.length() > 2) {
                            group3 = group3.substring(1, group3.length() - 1);
                        }
                        if (str2 == null || group3.equalsIgnoreCase(str2)) {
                            str2 = group3;
                        } else {
                            StringBuilder sb = new StringBuilder("Multiple charsets defined: \"");
                            sb.append(str2);
                            sb.append("\" and: \"");
                            sb.append(group3);
                            sb.append("\" for: \"");
                            sb.append(str);
                            sb.append('\"');
                            throw new IllegalArgumentException(sb.toString());
                        }
                    }
                    end = matcher2.end();
                } else {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    sb2.append(str.substring(end));
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
            return new og(str, lowerCase, lowerCase2, str2);
        }
        StringBuilder sb3 = new StringBuilder("No subtype found for: \"");
        sb3.append(str);
        sb3.append('\"');
        throw new IllegalArgumentException(sb3.toString());
    }

    public final Charset d() {
        return d((Charset) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof og) || !((og) obj).f12230e.equals(this.f12230e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f12230e.hashCode();
    }

    public final String toString() {
        return this.f12230e;
    }

    public final Charset d(Charset charset) {
        try {
            String str = this.f12231g;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
