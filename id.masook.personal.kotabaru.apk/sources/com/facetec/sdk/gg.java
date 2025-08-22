package com.facetec.sdk;

import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

final class gg extends ey<Date> {

    /* renamed from: a  reason: collision with root package name */
    static final ex f11678a = new ex() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11680a;

        /* renamed from: c  reason: collision with root package name */
        public static int f11681c;

        public static int b() {
            int i6 = f11680a;
            int i9 = i6 % 7540065;
            f11680a = i6 + 1;
            if (i9 != 0) {
                return f11681c;
            }
            int priority = Thread.currentThread().getPriority();
            f11681c = priority;
            return priority;
        }

        public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
            if (gjVar.d() == Date.class) {
                return new gg((byte) 0);
            }
            return null;
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final DateFormat f11679c;

    public /* synthetic */ gg(byte b9) {
        this();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0028, code lost:
        r0 = android.support.v4.media.session.h.s("Failed parsing '", r0, "' as SQL Date; at path ");
        r0.append(r6.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0040, code lost:
        throw new com.facetec.sdk.ep(r0.toString(), r1);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* renamed from: d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.sql.Date b(com.facetec.sdk.gm r6) {
        /*
            r5 = this;
            com.facetec.sdk.gi r0 = r6.h()
            com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL
            if (r0 != r1) goto L_0x000d
            r6.m()
            r6 = 0
            return r6
        L_0x000d:
            java.lang.String r0 = r6.f()
            monitor-enter(r5)     // Catch:{ ParseException -> 0x0023 }
            java.text.DateFormat r1 = r5.f11679c     // Catch:{ all -> 0x0025 }
            java.util.Date r1 = r1.parse(r0)     // Catch:{ all -> 0x0025 }
            monitor-exit(r5)     // Catch:{ all -> 0x0025 }
            java.sql.Date r2 = new java.sql.Date     // Catch:{ ParseException -> 0x0023 }
            long r3 = r1.getTime()     // Catch:{ ParseException -> 0x0023 }
            r2.<init>(r3)     // Catch:{ ParseException -> 0x0023 }
            return r2
        L_0x0023:
            r1 = move-exception
            goto L_0x0028
        L_0x0025:
            r1 = move-exception
            monitor-exit(r5)     // Catch:{ ParseException -> 0x0023 }
            throw r1     // Catch:{ ParseException -> 0x0023 }
        L_0x0028:
            com.facetec.sdk.ep r2 = new com.facetec.sdk.ep
            java.lang.String r3 = "Failed parsing '"
            java.lang.String r4 = "' as SQL Date; at path "
            java.lang.StringBuilder r0 = android.support.v4.media.session.h.s(r3, r0, r4)
            java.lang.String r6 = r6.q()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r2.<init>(r6, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gg.b(com.facetec.sdk.gm):java.sql.Date");
    }

    private gg() {
        this.f11679c = new SimpleDateFormat("MMM d, yyyy");
    }

    public final /* synthetic */ void b(gr grVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            grVar.f();
            return;
        }
        synchronized (this) {
            format = this.f11679c.format(date);
        }
        grVar.b(format);
    }
}
