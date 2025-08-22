package org.joda.time;

import A1.c;
import Q8.s;
import com.facebook.stetho.websocket.CloseCodes;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import org.joda.time.tz.FixedDateTimeZone;
import org.joda.time.tz.e;
import org.joda.time.tz.f;

public abstract class DateTimeZone implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final DateTimeZone f21387a = UTCDateTimeZone.f21435e;

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f21388b = new AtomicReference();

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference f21389c = new AtomicReference();

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReference f21390d = new AtomicReference();
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;

    public static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;

        /* renamed from: a  reason: collision with root package name */
        public transient String f21391a;

        private void readObject(ObjectInputStream objectInputStream) {
            this.f21391a = objectInputStream.readUTF();
        }

        private Object readResolve() {
            return DateTimeZone.c(this.f21391a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) {
            objectOutputStream.writeUTF(this.f21391a);
        }
    }

    public DateTimeZone(String str) {
        if (str != null) {
            this.iID = str;
            return;
        }
        throw new IllegalArgumentException("Id must not be null");
    }

    public static DateTimeZone c(String str) {
        String str2;
        if (str == null) {
            return f();
        }
        boolean equals = str.equals("UTC");
        DateTimeZone dateTimeZone = f21387a;
        if (equals) {
            return dateTimeZone;
        }
        DateTimeZone a3 = n().a(str);
        if (a3 != null) {
            return a3;
        }
        if (str.equals("UT") || str.equals("GMT") || str.equals("Z")) {
            return dateTimeZone;
        }
        if (str.startsWith("UTC+") || str.startsWith("UTC-") || str.startsWith("GMT+") || str.startsWith("GMT-")) {
            str2 = str.substring(3);
        } else if (str.startsWith("UT+") || str.startsWith("UT-")) {
            str2 = str.substring(2);
        } else {
            str2 = str;
        }
        if (str2.startsWith("+") || str2.startsWith("-")) {
            int i6 = -((int) a.f21437b.b(str2));
            if (((long) i6) == 0) {
                return dateTimeZone;
            }
            String t2 = t(i6);
            if (i6 == 0) {
                return dateTimeZone;
            }
            return new FixedDateTimeZone(t2, (String) null, i6, i6);
        }
        throw new IllegalArgumentException(c.k("The datetime zone id '", str, "' is not recognised"));
    }

    public static DateTimeZone d(int i6) {
        if (i6 < -86399999 || i6 > 86399999) {
            throw new IllegalArgumentException(j.e(i6, "Millis out of range: "));
        }
        String t2 = t(i6);
        if (i6 == 0) {
            return f21387a;
        }
        return new FixedDateTimeZone(t2, (String) null, i6, i6);
    }

    public static DateTimeZone e(TimeZone timeZone) {
        DateTimeZone dateTimeZone;
        char charAt;
        if (timeZone == null) {
            return f();
        }
        String id2 = timeZone.getID();
        if (id2 != null) {
            boolean equals = id2.equals("UTC");
            DateTimeZone dateTimeZone2 = f21387a;
            if (equals) {
                return dateTimeZone2;
            }
            String str = (String) a.f21436a.get(id2);
            f n5 = n();
            if (str != null) {
                dateTimeZone = n5.a(str);
            } else {
                dateTimeZone = null;
            }
            if (dateTimeZone == null) {
                dateTimeZone = n5.a(id2);
            }
            if (dateTimeZone != null) {
                return dateTimeZone;
            }
            if (str != null || (!id2.startsWith("GMT+") && !id2.startsWith("GMT-"))) {
                throw new IllegalArgumentException(c.k("The datetime zone id '", id2, "' is not recognised"));
            }
            String substring = id2.substring(3);
            if (substring.length() > 2 && (charAt = substring.charAt(1)) > '9' && Character.isDigit(charAt)) {
                StringBuilder sb = new StringBuilder(substring);
                for (int i6 = 0; i6 < sb.length(); i6++) {
                    int digit = Character.digit(sb.charAt(i6), 10);
                    if (digit >= 0) {
                        sb.setCharAt(i6, (char) (digit + 48));
                    }
                }
                substring = sb.toString();
            }
            int i9 = -((int) a.f21437b.b(substring));
            if (((long) i9) == 0) {
                return dateTimeZone2;
            }
            String t2 = t(i9);
            if (i9 == 0) {
                return dateTimeZone2;
            }
            return new FixedDateTimeZone(t2, (String) null, i9, i9);
        }
        throw new IllegalArgumentException("The TimeZone id must not be null");
    }

    public static DateTimeZone f() {
        AtomicReference atomicReference = f21390d;
        DateTimeZone dateTimeZone = (DateTimeZone) atomicReference.get();
        if (dateTimeZone != null) {
            return dateTimeZone;
        }
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Timezone");
            if (property != null) {
                dateTimeZone = c(property);
            }
        } catch (RuntimeException unused) {
        }
        if (dateTimeZone == null) {
            try {
                dateTimeZone = e(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (dateTimeZone == null) {
            dateTimeZone = f21387a;
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        while (!atomicReference.compareAndSet((Object) null, dateTimeZone2)) {
            if (atomicReference.get() != null) {
                return (DateTimeZone) atomicReference.get();
            }
        }
        return dateTimeZone2;
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [org.joda.time.tz.e, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.joda.time.tz.e k() {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = f21389c
            java.lang.Object r1 = r0.get()
            org.joda.time.tz.e r1 = (org.joda.time.tz.e) r1
            if (r1 != 0) goto L_0x0080
            java.lang.Class<org.joda.time.tz.e> r1 = org.joda.time.tz.e.class
            java.lang.String r2 = "System property referred to class that does not implement "
            r3 = 0
            java.lang.String r4 = "org.joda.time.DateTimeZone.NameProvider"
            java.lang.String r4 = java.lang.System.getProperty(r4)     // Catch:{ SecurityException -> 0x0055 }
            if (r4 == 0) goto L_0x0056
            java.lang.Class<org.joda.time.DateTimeZone> r5 = org.joda.time.DateTimeZone.class
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch:{ Exception -> 0x003b }
            r6 = 0
            java.lang.Class r4 = java.lang.Class.forName(r4, r6, r5)     // Catch:{ Exception -> 0x003b }
            boolean r5 = r1.isAssignableFrom(r4)     // Catch:{ Exception -> 0x003b }
            if (r5 == 0) goto L_0x003d
            java.lang.Class r1 = r4.asSubclass(r1)     // Catch:{ Exception -> 0x003b }
            java.lang.Class[] r2 = new java.lang.Class[r6]     // Catch:{ Exception -> 0x003b }
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch:{ Exception -> 0x003b }
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x003b }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ Exception -> 0x003b }
            org.joda.time.tz.e r1 = (org.joda.time.tz.e) r1     // Catch:{ Exception -> 0x003b }
            goto L_0x0057
        L_0x003b:
            r1 = move-exception
            goto L_0x004f
        L_0x003d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x003b }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003b }
            r5.<init>(r2)     // Catch:{ Exception -> 0x003b }
            r5.append(r1)     // Catch:{ Exception -> 0x003b }
            java.lang.String r1 = r5.toString()     // Catch:{ Exception -> 0x003b }
            r4.<init>(r1)     // Catch:{ Exception -> 0x003b }
            throw r4     // Catch:{ Exception -> 0x003b }
        L_0x004f:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ SecurityException -> 0x0055 }
            r2.<init>(r1)     // Catch:{ SecurityException -> 0x0055 }
            throw r2     // Catch:{ SecurityException -> 0x0055 }
        L_0x0055:
        L_0x0056:
            r1 = r3
        L_0x0057:
            if (r1 != 0) goto L_0x006a
            org.joda.time.tz.e r1 = new org.joda.time.tz.e
            r1.<init>()
            java.util.HashMap r2 = org.joda.time.tz.e.a()
            r1.f21634a = r2
            java.util.HashMap r2 = org.joda.time.tz.e.a()
            r1.f21635b = r2
        L_0x006a:
            r2 = r1
        L_0x006b:
            boolean r1 = r0.compareAndSet(r3, r2)
            if (r1 == 0) goto L_0x0073
            r1 = r2
            goto L_0x0080
        L_0x0073:
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto L_0x006b
            java.lang.Object r0 = r0.get()
            r1 = r0
            org.joda.time.tz.e r1 = (org.joda.time.tz.e) r1
        L_0x0080:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.DateTimeZone.k():org.joda.time.tz.e");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: org.joda.time.tz.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: org.joda.time.tz.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: org.joda.time.tz.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: org.joda.time.tz.f} */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x0075 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.joda.time.tz.f n() {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = f21388b
            java.lang.Object r1 = r0.get()
            org.joda.time.tz.f r1 = (org.joda.time.tz.f) r1
            if (r1 != 0) goto L_0x009e
            java.lang.Class<org.joda.time.tz.f> r1 = org.joda.time.tz.f.class
            java.lang.String r2 = "System property referred to class that does not implement "
            java.lang.String r3 = "org.joda.time.DateTimeZone.Provider"
            java.lang.String r3 = java.lang.System.getProperty(r3)     // Catch:{ SecurityException -> 0x0058 }
            if (r3 == 0) goto L_0x0058
            java.lang.Class<org.joda.time.DateTimeZone> r4 = org.joda.time.DateTimeZone.class
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch:{ Exception -> 0x003e }
            r5 = 0
            java.lang.Class r3 = java.lang.Class.forName(r3, r5, r4)     // Catch:{ Exception -> 0x003e }
            boolean r4 = r1.isAssignableFrom(r3)     // Catch:{ Exception -> 0x003e }
            if (r4 == 0) goto L_0x0040
            java.lang.Class r1 = r3.asSubclass(r1)     // Catch:{ Exception -> 0x003e }
            java.lang.Class[] r2 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x003e }
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x003e }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ Exception -> 0x003e }
            org.joda.time.tz.f r1 = (org.joda.time.tz.f) r1     // Catch:{ Exception -> 0x003e }
            u(r1)     // Catch:{ Exception -> 0x003e }
        L_0x003c:
            r2 = r1
            goto L_0x0088
        L_0x003e:
            r1 = move-exception
            goto L_0x0052
        L_0x0040:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x003e }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r4.<init>(r2)     // Catch:{ Exception -> 0x003e }
            r4.append(r1)     // Catch:{ Exception -> 0x003e }
            java.lang.String r1 = r4.toString()     // Catch:{ Exception -> 0x003e }
            r3.<init>(r1)     // Catch:{ Exception -> 0x003e }
            throw r3     // Catch:{ Exception -> 0x003e }
        L_0x0052:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ SecurityException -> 0x0058 }
            r2.<init>(r1)     // Catch:{ SecurityException -> 0x0058 }
            throw r2     // Catch:{ SecurityException -> 0x0058 }
        L_0x0058:
            java.lang.String r1 = "org.joda.time.DateTimeZone.Folder"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch:{ SecurityException -> 0x0075 }
            if (r1 == 0) goto L_0x0075
            org.joda.time.tz.i r2 = new org.joda.time.tz.i     // Catch:{ Exception -> 0x006e }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x006e }
            r3.<init>(r1)     // Catch:{ Exception -> 0x006e }
            r2.<init>(r3)     // Catch:{ Exception -> 0x006e }
            u(r2)     // Catch:{ Exception -> 0x006e }
            goto L_0x0088
        L_0x006e:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ SecurityException -> 0x0075 }
            r2.<init>(r1)     // Catch:{ SecurityException -> 0x0075 }
            throw r2     // Catch:{ SecurityException -> 0x0075 }
        L_0x0075:
            org.joda.time.tz.i r1 = new org.joda.time.tz.i     // Catch:{ Exception -> 0x007e }
            r1.<init>()     // Catch:{ Exception -> 0x007e }
            u(r1)     // Catch:{ Exception -> 0x007e }
            goto L_0x003c
        L_0x007e:
            r1 = move-exception
            r1.printStackTrace()
            org.joda.time.tz.g r1 = new org.joda.time.tz.g
            r1.<init>()
            goto L_0x003c
        L_0x0088:
            r1 = 0
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L_0x0091
            r1 = r2
            goto L_0x009e
        L_0x0091:
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto L_0x0088
            java.lang.Object r0 = r0.get()
            r1 = r0
            org.joda.time.tz.f r1 = (org.joda.time.tz.f) r1
        L_0x009e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.DateTimeZone.n():org.joda.time.tz.f");
    }

    public static String t(int i6) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i6 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i6 = -i6;
        }
        int i9 = i6 / 3600000;
        try {
            s.a(stringBuffer, i9, 2);
        } catch (IOException unused) {
        }
        int i10 = i6 - (i9 * 3600000);
        int i11 = i10 / 60000;
        stringBuffer.append(':');
        try {
            s.a(stringBuffer, i11, 2);
        } catch (IOException unused2) {
        }
        int i12 = i10 - (i11 * 60000);
        if (i12 == 0) {
            return stringBuffer.toString();
        }
        int i13 = i12 / CloseCodes.NORMAL_CLOSURE;
        stringBuffer.append(':');
        try {
            s.a(stringBuffer, i13, 2);
        } catch (IOException unused3) {
        }
        int i14 = i12 - (i13 * CloseCodes.NORMAL_CLOSURE);
        if (i14 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        try {
            s.a(stringBuffer, i14, 3);
        } catch (IOException unused4) {
        }
        return stringBuffer.toString();
    }

    public static void u(f fVar) {
        Set b9 = fVar.b();
        if (b9 == null || b9.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        } else if (b9.contains("UTC")) {
            DateTimeZone dateTimeZone = f21387a;
            DateTimeZone a3 = fVar.a("UTC");
            ((UTCDateTimeZone) dateTimeZone).getClass();
            if (!(a3 instanceof UTCDateTimeZone)) {
                throw new IllegalArgumentException("Invalid UTC zone provided");
            }
        } else {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r2 != r4) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(long r10, long r12) {
        /*
            r9 = this;
            int r12 = r9.l(r12)
            long r0 = (long) r12
            long r0 = r10 - r0
            int r13 = r9.l(r0)
            if (r13 != r12) goto L_0x000e
            return r0
        L_0x000e:
            int r12 = r9.l(r10)
            long r0 = (long) r12
            long r0 = r10 - r0
            int r13 = r9.l(r0)
            if (r12 == r13) goto L_0x003d
            if (r12 >= 0) goto L_0x003d
            long r2 = r9.r(r0)
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 != 0) goto L_0x002b
            r2 = r4
        L_0x002b:
            long r0 = (long) r13
            long r0 = r10 - r0
            long r6 = r9.r(r0)
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 != 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r4 = r6
        L_0x0038:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r12 = r13
        L_0x003e:
            long r12 = (long) r12
            long r0 = r10 - r12
            long r2 = r10 ^ r0
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x0057
            long r10 = r10 ^ r12
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 < 0) goto L_0x004f
            goto L_0x0057
        L_0x004f:
            java.lang.ArithmeticException r10 = new java.lang.ArithmeticException
            java.lang.String r11 = "Subtracting time zone offset caused overflow"
            r10.<init>(r11)
            throw r10
        L_0x0057:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.DateTimeZone.a(long, long):long");
    }

    public final long b(long j) {
        long l5 = (long) l(j);
        long j5 = j + l5;
        if ((j ^ j5) >= 0 || (j ^ l5) < 0) {
            return j5;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    public final String g() {
        return this.iID;
    }

    public final long h(long j, DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = f();
        }
        if (dateTimeZone == this) {
            return j;
        }
        return dateTimeZone.a(b(j), j);
    }

    public abstract int hashCode();

    public final String i(long j, Locale locale) {
        boolean z9;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String j5 = j(j);
        if (j5 == null) {
            return this.iID;
        }
        e k2 = k();
        String str = null;
        if (k2 instanceof e) {
            String str2 = this.iID;
            if (l(j) == p(j)) {
                z9 = true;
            } else {
                z9 = false;
            }
            String[] c9 = k2.c(locale, str2, j5, z9);
            if (c9 != null) {
                str = c9[1];
            }
        } else {
            String[] b9 = k2.b(locale, this.iID, j5);
            if (b9 != null) {
                str = b9[1];
            }
        }
        if (str != null) {
            return str;
        }
        return t(l(j));
    }

    public abstract String j(long j);

    public abstract int l(long j);

    public int m(long j) {
        int l5 = l(j);
        long j5 = j - ((long) l5);
        int l7 = l(j5);
        if (l5 != l7) {
            if (l5 - l7 < 0) {
                long r7 = r(j5);
                long j9 = Long.MAX_VALUE;
                if (r7 == j5) {
                    r7 = Long.MAX_VALUE;
                }
                long j10 = j - ((long) l7);
                long r9 = r(j10);
                if (r9 != j10) {
                    j9 = r9;
                }
                if (r7 != j9) {
                    return l5;
                }
            }
        } else if (l5 >= 0) {
            long s3 = s(j5);
            if (s3 < j5) {
                int l8 = l(s3);
                if (j5 - s3 <= ((long) (l8 - l5))) {
                    return l8;
                }
            }
        }
        return l7;
    }

    public final String o(long j, Locale locale) {
        boolean z9;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String j5 = j(j);
        if (j5 == null) {
            return this.iID;
        }
        e k2 = k();
        String str = null;
        if (k2 instanceof e) {
            String str2 = this.iID;
            if (l(j) == p(j)) {
                z9 = true;
            } else {
                z9 = false;
            }
            String[] c9 = k2.c(locale, str2, j5, z9);
            if (c9 != null) {
                str = c9[0];
            }
        } else {
            String[] b9 = k2.b(locale, this.iID, j5);
            if (b9 != null) {
                str = b9[0];
            }
        }
        if (str != null) {
            return str;
        }
        return t(l(j));
    }

    public abstract int p(long j);

    public abstract boolean q();

    public abstract long r(long j);

    public abstract long s(long j);

    public final String toString() {
        return this.iID;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.DateTimeZone$Stub, java.lang.Object] */
    public Object writeReplace() {
        String str = this.iID;
        ? obj = new Object();
        obj.f21391a = str;
        return obj;
    }
}
