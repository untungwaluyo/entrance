package com.facetec.sdk;

import java.util.TimeZone;

public final class gf {

    /* renamed from: a  reason: collision with root package name */
    private static final TimeZone f11677a = TimeZone.getTimeZone("UTC");

    private static boolean a(String str, int i6, char c9) {
        if (i6 >= str.length() || str.charAt(i6) != c9) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c3, code lost:
        r5 = r11;
     */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Date b(java.lang.String r18, java.text.ParsePosition r19) {
        /*
            r1 = r18
            r2 = r19
            int r0 = r19.getIndex()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r3 = r0 + 4
            int r4 = d(r1, r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r5 = 45
            boolean r6 = a(r1, r3, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r7 = 5
            if (r6 == 0) goto L_0x0019
            int r3 = r0 + 5
        L_0x0019:
            int r0 = r3 + 2
            int r6 = d(r1, r3, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r8 = a(r1, r0, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r8 == 0) goto L_0x0027
            int r0 = r3 + 3
        L_0x0027:
            int r3 = r0 + 2
            int r8 = d(r1, r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r9 = 84
            boolean r9 = a(r1, r3, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r10 = 1
            r11 = 0
            if (r9 != 0) goto L_0x0057
            int r12 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r12 > r3) goto L_0x0057
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r6 = r6 - r10
            r0.<init>(r4, r6, r8)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.setLenient(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r2.setIndex(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.Date r0 = r0.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            return r0
        L_0x004e:
            r0 = move-exception
            goto L_0x01db
        L_0x0051:
            r0 = move-exception
            goto L_0x01db
        L_0x0054:
            r0 = move-exception
            goto L_0x01db
        L_0x0057:
            r12 = 43
            r13 = 90
            r14 = 2
            if (r9 == 0) goto L_0x00f3
            int r3 = r0 + 3
            int r9 = r0 + 5
            int r3 = d(r1, r3, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r15 = 58
            boolean r16 = a(r1, r9, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r16 == 0) goto L_0x0070
            int r9 = r0 + 6
        L_0x0070:
            int r0 = r9 + 2
            int r16 = d(r1, r9, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r15 = a(r1, r0, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r15 == 0) goto L_0x007f
            int r9 = r9 + 3
            r0 = r9
        L_0x007f:
            int r9 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 <= r0) goto L_0x00e9
            char r9 = r1.charAt(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 == r13) goto L_0x00e9
            if (r9 == r12) goto L_0x00e9
            if (r9 == r5) goto L_0x00e9
            int r9 = r0 + 2
            int r15 = d(r1, r0, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11 = 59
            if (r15 <= r11) goto L_0x009f
            r11 = 63
            if (r15 >= r11) goto L_0x009f
            r15 = 59
        L_0x009f:
            r11 = 46
            boolean r11 = a(r1, r9, r11)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 == 0) goto L_0x00e3
            int r9 = r0 + 3
            int r11 = r0 + 4
        L_0x00ab:
            int r7 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 >= r7) goto L_0x00c5
            char r7 = r1.charAt(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r5 = 48
            if (r7 < r5) goto L_0x00c3
            r5 = 57
            if (r7 <= r5) goto L_0x00be
            goto L_0x00c3
        L_0x00be:
            int r11 = r11 + 1
            r5 = 45
            goto L_0x00ab
        L_0x00c3:
            r5 = r11
            goto L_0x00c9
        L_0x00c5:
            int r5 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x00c9:
            int r0 = r0 + 6
            int r0 = java.lang.Math.min(r5, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r7 = d(r1, r9, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r0 = r0 - r9
            if (r0 == r10) goto L_0x00dc
            if (r0 == r14) goto L_0x00d9
            goto L_0x00de
        L_0x00d9:
            int r7 = r7 * 10
            goto L_0x00de
        L_0x00dc:
            int r7 = r7 * 100
        L_0x00de:
            r0 = r3
            r3 = r5
            r5 = r16
            goto L_0x00f7
        L_0x00e3:
            r0 = r3
            r3 = r9
            r5 = r16
            r7 = 0
            goto L_0x00f7
        L_0x00e9:
            r5 = r16
            r7 = 0
            r15 = 0
            r17 = r3
            r3 = r0
            r0 = r17
            goto L_0x00f7
        L_0x00f3:
            r0 = 0
            r5 = 0
            r7 = 0
            r15 = 0
        L_0x00f7:
            int r9 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 <= r3) goto L_0x01d3
            char r9 = r1.charAt(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 != r13) goto L_0x0108
            java.util.TimeZone r9 = f11677a     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r3 = r3 + r10
            goto L_0x01a2
        L_0x0108:
            if (r9 == r12) goto L_0x0128
            r11 = 45
            if (r9 != r11) goto L_0x010f
            goto L_0x0128
        L_0x010f:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "Invalid time zone indicator '"
            r3.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "'"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x0128:
            java.lang.String r9 = r1.substring(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r11 = r9.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r12 = 5
            if (r11 < r12) goto L_0x0134
            goto L_0x0145
        L_0x0134:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r9 = "00"
            r11.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r9 = r11.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x0145:
            int r11 = r9.length()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r3 = r3 + r11
            java.lang.String r11 = "+0000"
            boolean r11 = r11.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 != 0) goto L_0x01a0
            java.lang.String r11 = "+00:00"
            boolean r11 = r11.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 == 0) goto L_0x015b
            goto L_0x01a0
        L_0x015b:
            java.lang.String r11 = "GMT"
            java.lang.String r9 = r11.concat(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.TimeZone r11 = java.util.TimeZone.getTimeZone(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r12 = r11.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r13 = r12.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r13 != 0) goto L_0x019e
            java.lang.String r13 = ":"
            java.lang.String r14 = ""
            java.lang.String r12 = r12.replace(r13, r14)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r12 = r12.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r12 == 0) goto L_0x017e
            goto L_0x019e
        L_0x017e:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "Mismatching time zone indicator: "
            r3.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = " given, resolves to "
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = r11.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x019e:
            r9 = r11
            goto L_0x01a2
        L_0x01a0:
            java.util.TimeZone r9 = f11677a     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x01a2:
            java.util.GregorianCalendar r11 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.<init>(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r9 = 0
            r11.setLenient(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.set(r10, r4)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r6 = r6 - r10
            r4 = 2
            r11.set(r4, r6)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r4 = 5
            r11.set(r4, r8)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r4 = 11
            r11.set(r4, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 12
            r11.set(r0, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 13
            r11.set(r0, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 14
            r11.set(r0, r7)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            r2.setIndex(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.Date r0 = r11.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            return r0
        L_0x01d3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = "No time zone indicator"
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x01db:
            if (r1 != 0) goto L_0x01df
            r1 = 0
            goto L_0x01f2
        L_0x01df:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "\""
            r3.<init>(r4)
            r3.append(r1)
            r1 = 34
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L_0x01f2:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L_0x01fe
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0219
        L_0x01fe:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r3.<init>(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x0219:
            java.text.ParseException r4 = new java.text.ParseException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to parse date ["
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r1 = "]: "
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            int r2 = r19.getIndex()
            r4.<init>(r1, r2)
            r4.initCause(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gf.b(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static int d(String str, int i6, int i9) {
        int i10;
        int i11;
        if (i6 < 0 || i9 > str.length() || i6 > i9) {
            throw new NumberFormatException(str);
        }
        if (i6 < i9) {
            i11 = i6 + 1;
            int digit = Character.digit(str.charAt(i6), 10);
            if (digit >= 0) {
                i10 = -digit;
            } else {
                StringBuilder sb = new StringBuilder("Invalid number: ");
                sb.append(str.substring(i6, i9));
                throw new NumberFormatException(sb.toString());
            }
        } else {
            i10 = 0;
            i11 = i6;
        }
        while (i11 < i9) {
            int i12 = i11 + 1;
            int digit2 = Character.digit(str.charAt(i11), 10);
            if (digit2 >= 0) {
                i10 = (i10 * 10) - digit2;
                i11 = i12;
            } else {
                StringBuilder sb2 = new StringBuilder("Invalid number: ");
                sb2.append(str.substring(i6, i9));
                throw new NumberFormatException(sb2.toString());
            }
        }
        return -i10;
    }
}
