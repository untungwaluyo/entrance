package W4;

import java.util.TimeZone;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final TimeZone f6197a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i6, char c9) {
        if (i6 >= str.length() || str.charAt(i6) != c9) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c0, code lost:
        r5 = r11;
     */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Date b(java.lang.String r18, java.text.ParsePosition r19) {
        /*
            r1 = r18
            r2 = r19
            int r0 = r19.getIndex()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r3 = r0 + 4
            int r4 = c(r1, r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r5 = 45
            boolean r6 = a(r1, r3, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r7 = 5
            if (r6 == 0) goto L_0x0019
            int r3 = r0 + 5
        L_0x0019:
            int r0 = r3 + 2
            int r6 = c(r1, r3, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r8 = a(r1, r0, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r8 == 0) goto L_0x0027
            int r0 = r3 + 3
        L_0x0027:
            int r3 = r0 + 2
            int r8 = c(r1, r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r9 = 84
            boolean r9 = a(r1, r3, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r10 = 1
            r11 = 0
            if (r9 != 0) goto L_0x0054
            int r12 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r12 > r3) goto L_0x0054
            java.util.GregorianCalendar r0 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r6 = r6 - r10
            r0.<init>(r4, r6, r8)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.setLenient(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r2.setIndex(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.Date r0 = r0.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            return r0
        L_0x004e:
            r0 = move-exception
            goto L_0x01e5
        L_0x0051:
            r0 = move-exception
            goto L_0x01e5
        L_0x0054:
            r12 = 2
            r13 = 43
            r14 = 90
            if (r9 == 0) goto L_0x00f0
            int r3 = r0 + 3
            int r9 = r0 + 5
            int r3 = c(r1, r3, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r15 = 58
            boolean r16 = a(r1, r9, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r16 == 0) goto L_0x006d
            int r9 = r0 + 6
        L_0x006d:
            int r0 = r9 + 2
            int r16 = c(r1, r9, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r15 = a(r1, r0, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r15 == 0) goto L_0x007c
            int r9 = r9 + 3
            r0 = r9
        L_0x007c:
            int r9 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 <= r0) goto L_0x00e6
            char r9 = r1.charAt(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 == r14) goto L_0x00e6
            if (r9 == r13) goto L_0x00e6
            if (r9 == r5) goto L_0x00e6
            int r9 = r0 + 2
            int r15 = c(r1, r0, r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11 = 59
            if (r15 <= r11) goto L_0x009c
            r11 = 63
            if (r15 >= r11) goto L_0x009c
            r15 = 59
        L_0x009c:
            r11 = 46
            boolean r11 = a(r1, r9, r11)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 == 0) goto L_0x00e0
            int r9 = r0 + 3
            int r11 = r0 + 4
        L_0x00a8:
            int r7 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r11 >= r7) goto L_0x00c2
            char r7 = r1.charAt(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r5 = 48
            if (r7 < r5) goto L_0x00c0
            r5 = 57
            if (r7 <= r5) goto L_0x00bb
            goto L_0x00c0
        L_0x00bb:
            int r11 = r11 + 1
            r5 = 45
            goto L_0x00a8
        L_0x00c0:
            r5 = r11
            goto L_0x00c6
        L_0x00c2:
            int r5 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x00c6:
            int r0 = r0 + 6
            int r0 = java.lang.Math.min(r5, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r7 = c(r1, r9, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r0 = r0 - r9
            if (r0 == r10) goto L_0x00d9
            if (r0 == r12) goto L_0x00d6
            goto L_0x00db
        L_0x00d6:
            int r7 = r7 * 10
            goto L_0x00db
        L_0x00d9:
            int r7 = r7 * 100
        L_0x00db:
            r0 = r3
            r3 = r5
            r5 = r16
            goto L_0x00f4
        L_0x00e0:
            r0 = r3
            r3 = r9
            r5 = r16
            r7 = 0
            goto L_0x00f4
        L_0x00e6:
            r5 = r16
            r7 = 0
            r15 = 0
            r17 = r3
            r3 = r0
            r0 = r17
            goto L_0x00f4
        L_0x00f0:
            r0 = 0
            r5 = 0
            r7 = 0
            r15 = 0
        L_0x00f4:
            int r9 = r18.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r9 <= r3) goto L_0x01dd
            char r9 = r1.charAt(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.TimeZone r11 = f6197a
            if (r9 != r14) goto L_0x0105
            int r3 = r3 + r10
            goto L_0x01ac
        L_0x0105:
            if (r9 == r13) goto L_0x0128
            r13 = 45
            if (r9 != r13) goto L_0x010c
            goto L_0x0128
        L_0x010c:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "Invalid time zone indicator '"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "'"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x0128:
            java.lang.String r9 = r1.substring(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r13 = r9.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r14 = 5
            if (r13 < r14) goto L_0x0134
            goto L_0x0145
        L_0x0134:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r13.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r13.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r9 = "00"
            r13.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r9 = r13.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x0145:
            int r13 = r9.length()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r3 = r3 + r13
            java.lang.String r13 = "+0000"
            boolean r13 = r9.equals(r13)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r13 != 0) goto L_0x01ac
            java.lang.String r13 = "+00:00"
            boolean r13 = r9.equals(r13)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r13 == 0) goto L_0x015b
            goto L_0x01ac
        L_0x015b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r13 = "GMT"
            r11.append(r13)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r9 = r11.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.TimeZone r11 = java.util.TimeZone.getTimeZone(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r13 = r11.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r14 = r13.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r14 != 0) goto L_0x01ac
            java.lang.String r14 = ":"
            java.lang.String r12 = ""
            java.lang.String r12 = r13.replace(r14, r12)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            boolean r12 = r12.equals(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            if (r12 == 0) goto L_0x0189
            goto L_0x01ac
        L_0x0189:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = "Mismatching time zone indicator: "
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r9)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = " given, resolves to "
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r4 = r11.getID()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x01ac:
            java.util.GregorianCalendar r9 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r9.<init>(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r11 = 0
            r9.setLenient(r11)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r9.set(r10, r4)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            int r6 = r6 - r10
            r4 = 2
            r9.set(r4, r6)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r4 = 5
            r9.set(r4, r8)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r4 = 11
            r9.set(r4, r0)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 12
            r9.set(r0, r5)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 13
            r9.set(r0, r15)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r0 = 14
            r9.set(r0, r7)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            r2.setIndex(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.util.Date r0 = r9.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            return r0
        L_0x01dd:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            java.lang.String r3 = "No time zone indicator"
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x0051, IllegalArgumentException -> 0x004e }
        L_0x01e5:
            if (r1 != 0) goto L_0x01e9
            r1 = 0
            goto L_0x01fc
        L_0x01e9:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "\""
            r3.<init>(r4)
            r3.append(r1)
            r1 = 34
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L_0x01fc:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L_0x0208
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0223
        L_0x0208:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r3.<init>(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x0223:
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
        throw new UnsupportedOperationException("Method not decompiled: W4.a.b(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public static int c(String str, int i6, int i9) {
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
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i9));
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
                throw new NumberFormatException("Invalid number: " + str.substring(i6, i9));
            }
        }
        return -i10;
    }
}
