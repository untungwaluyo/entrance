package V4;

import S4.B;
import U4.i;
import a5.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.j;

/* renamed from: V4.h  reason: case insensitive filesystem */
public final class C0226h extends B {

    /* renamed from: c  reason: collision with root package name */
    public static final C0223e f6043c = new C0223e();

    /* renamed from: a  reason: collision with root package name */
    public final C0225g f6044a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6045b;

    public C0226h(C0225g gVar, int i6, int i9) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        this.f6045b = arrayList;
        Objects.requireNonNull(gVar);
        this.f6044a = gVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i6, i9, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i6, i9));
        }
        if (i.f5592a >= 9) {
            StringBuilder sb = new StringBuilder();
            if (i6 == 0) {
                str = "EEEE, MMMM d, yyyy";
            } else if (i6 == 1) {
                str = "MMMM d, yyyy";
            } else if (i6 == 2) {
                str = "MMM d, yyyy";
            } else if (i6 == 3) {
                str = "M/d/yy";
            } else {
                throw new IllegalArgumentException(j.e(i6, "Unknown DateFormat style: "));
            }
            sb.append(str);
            sb.append(" ");
            if (i9 == 0 || i9 == 1) {
                str2 = "h:mm:ss a z";
            } else if (i9 == 2) {
                str2 = "h:mm:ss a";
            } else if (i9 == 3) {
                str2 = "h:mm a";
            } else {
                throw new IllegalArgumentException(j.e(i9, "Unknown DateFormat style: "));
            }
            sb.append(str2);
            arrayList.add(new SimpleDateFormat(sb.toString(), locale));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r3.setTimeZone(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(a5.C0263a r6) {
        /*
            r5 = this;
            int r0 = r6.z0()
            r1 = 9
            if (r0 != r1) goto L_0x000d
            r6.v0()
            r6 = 0
            goto L_0x004f
        L_0x000d:
            java.lang.String r0 = r6.x0()
            java.util.ArrayList r1 = r5.f6045b
            monitor-enter(r1)
            java.util.ArrayList r2 = r5.f6045b     // Catch:{ all -> 0x0033 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0033 }
        L_0x001a:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x003e
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0033 }
            java.text.DateFormat r3 = (java.text.DateFormat) r3     // Catch:{ all -> 0x0033 }
            java.util.TimeZone r4 = r3.getTimeZone()     // Catch:{ all -> 0x0033 }
            java.util.Date r6 = r3.parse(r0)     // Catch:{ ParseException -> 0x003a, all -> 0x0035 }
            r3.setTimeZone(r4)     // Catch:{ all -> 0x0033 }
            monitor-exit(r1)     // Catch:{ all -> 0x0033 }
            goto L_0x0049
        L_0x0033:
            r6 = move-exception
            goto L_0x006b
        L_0x0035:
            r6 = move-exception
            r3.setTimeZone(r4)     // Catch:{ all -> 0x0033 }
            throw r6     // Catch:{ all -> 0x0033 }
        L_0x003a:
            r3.setTimeZone(r4)     // Catch:{ all -> 0x0033 }
            goto L_0x001a
        L_0x003e:
            monitor-exit(r1)     // Catch:{ all -> 0x0033 }
            java.text.ParsePosition r1 = new java.text.ParsePosition     // Catch:{ ParseException -> 0x0050 }
            r2 = 0
            r1.<init>(r2)     // Catch:{ ParseException -> 0x0050 }
            java.util.Date r6 = W4.a.b(r0, r1)     // Catch:{ ParseException -> 0x0050 }
        L_0x0049:
            V4.g r0 = r5.f6044a
            java.util.Date r6 = r0.a(r6)
        L_0x004f:
            return r6
        L_0x0050:
            r1 = move-exception
            S4.r r2 = new S4.r
            java.lang.String r3 = "Failed parsing '"
            java.lang.String r4 = "' as Date; at path "
            java.lang.StringBuilder r0 = android.support.v4.media.session.h.s(r3, r0, r4)
            r3 = 1
            java.lang.String r6 = r6.w(r3)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r2.<init>(r6, r1)
            throw r2
        L_0x006b:
            monitor-exit(r1)     // Catch:{ all -> 0x0033 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: V4.C0226h.b(a5.a):java.lang.Object");
    }

    public final void c(b bVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            bVar.w();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f6045b.get(0);
        synchronized (this.f6045b) {
            format = dateFormat.format(date);
        }
        bVar.t0(format);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f6045b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
