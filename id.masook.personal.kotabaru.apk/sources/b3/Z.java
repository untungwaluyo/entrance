package b3;

import A1.c;
import android.os.Bundle;
import java.util.Objects;

public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8435a = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f8436b;

    /* renamed from: c  reason: collision with root package name */
    public Object f8437c;

    /* renamed from: d  reason: collision with root package name */
    public Object f8438d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f8439e;

    public Z(long j, Bundle bundle, String str, String str2) {
        this.f8437c = str;
        this.f8438d = str2;
        this.f8439e = bundle;
        this.f8436b = j;
    }

    public static Z a(C0397w wVar) {
        Bundle f9 = wVar.f8795b.f();
        return new Z(wVar.f8797d, f9, wVar.f8794a, wVar.f8796c);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x010a, code lost:
        if (r4 != null) goto L_0x00ee;
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.measurement.C0529c1 b(com.google.android.gms.internal.measurement.C0529c1 r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r8 = r20
            r3 = r21
            java.lang.String r0 = r20.s()
            java.util.List r9 = r20.p()
            java.lang.Object r2 = r1.f8439e
            b3.c r2 = (b3.C0341c) r2
            b3.K1 r4 = r2.f8030c
            r4.i0()
            java.lang.String r5 = "_eid"
            com.google.android.gms.internal.measurement.f1 r6 = b3.C0342c0.u(r8, r5)
            r7 = 0
            if (r6 != 0) goto L_0x0022
            r6 = r7
            goto L_0x0026
        L_0x0022:
            java.io.Serializable r6 = b3.C0342c0.B(r6)
        L_0x0026:
            java.lang.Long r6 = (java.lang.Long) r6
            if (r6 == 0) goto L_0x022c
            java.lang.String r10 = "_ep"
            boolean r10 = r0.equals(r10)
            java.lang.Object r11 = r2.f2148b
            b3.s0 r11 = (b3.C0389s0) r11
            if (r10 == 0) goto L_0x01e1
            r4.i0()
            java.lang.String r0 = "_en"
            com.google.android.gms.internal.measurement.f1 r0 = b3.C0342c0.u(r8, r0)
            if (r0 != 0) goto L_0x0043
            r0 = r7
            goto L_0x0047
        L_0x0043:
            java.io.Serializable r0 = b3.C0342c0.B(r0)
        L_0x0047:
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L_0x005d
            b3.Y r0 = r11.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r2 = "Extra parameter without an event name. eventId"
            b3.W r0 = r0.f8422h
            r0.b(r6, r2)
            return r7
        L_0x005d:
            java.lang.Object r0 = r1.f8437c
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0
            b3.K1 r14 = r2.f8030c
            if (r0 == 0) goto L_0x007b
            java.lang.Object r0 = r1.f8438d
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L_0x007b
            long r15 = r6.longValue()
            java.lang.Object r0 = r1.f8438d
            java.lang.Long r0 = (java.lang.Long) r0
            long r17 = r0.longValue()
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 == 0) goto L_0x0132
        L_0x007b:
            b3.o r0 = r4.f8238c
            b3.K1.S(r0)
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            r0.m()
            r0.n()
            android.database.sqlite.SQLiteDatabase r0 = r0.d0()     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            java.lang.String r4 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            java.lang.String r15 = r6.toString()     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            java.lang.String[] r15 = new java.lang.String[]{r3, r15}     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            android.database.Cursor r4 = r0.rawQuery(r4, r15)     // Catch:{ SQLiteException -> 0x00f8, all -> 0x00f6 }
            boolean r0 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x00b5 }
            if (r0 != 0) goto L_0x00b7
            b3.Y r0 = r2.f8737f     // Catch:{ SQLiteException -> 0x00b5 }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x00b5 }
            b3.W r0 = r0.f8428o     // Catch:{ SQLiteException -> 0x00b5 }
            java.lang.String r15 = "Main event not found"
            r0.a(r15)     // Catch:{ SQLiteException -> 0x00b5 }
            r4.close()
            r0 = r7
            goto L_0x010d
        L_0x00b3:
            r0 = move-exception
            goto L_0x00f3
        L_0x00b5:
            r0 = move-exception
            goto L_0x00fe
        L_0x00b7:
            r0 = 0
            byte[] r0 = r4.getBlob(r0)     // Catch:{ SQLiteException -> 0x00b5 }
            r15 = 1
            long r15 = r4.getLong(r15)     // Catch:{ SQLiteException -> 0x00b5 }
            java.lang.Long r15 = java.lang.Long.valueOf(r15)     // Catch:{ SQLiteException -> 0x00b5 }
            com.google.android.gms.internal.measurement.b1 r7 = com.google.android.gms.internal.measurement.C0529c1.z()     // Catch:{ IOException -> 0x00dd }
            com.google.android.gms.internal.measurement.g2 r0 = b3.C0342c0.Z(r7, r0)     // Catch:{ IOException -> 0x00dd }
            com.google.android.gms.internal.measurement.b1 r0 = (com.google.android.gms.internal.measurement.C0524b1) r0     // Catch:{ IOException -> 0x00dd }
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()     // Catch:{ IOException -> 0x00dd }
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0     // Catch:{ IOException -> 0x00dd }
            android.util.Pair r0 = android.util.Pair.create(r0, r15)     // Catch:{ SQLiteException -> 0x00b5 }
            r4.close()
            goto L_0x010d
        L_0x00dd:
            r0 = move-exception
            b3.Y r7 = r2.f8737f     // Catch:{ SQLiteException -> 0x00b5 }
            b3.C0389s0.l(r7)     // Catch:{ SQLiteException -> 0x00b5 }
            b3.W r7 = r7.f8421g     // Catch:{ SQLiteException -> 0x00b5 }
            java.lang.String r15 = "Failed to merge main event. appId, eventId"
            b3.X r12 = b3.Y.u(r21)     // Catch:{ SQLiteException -> 0x00b5 }
            r7.d(r15, r12, r6, r0)     // Catch:{ SQLiteException -> 0x00b5 }
        L_0x00ee:
            r4.close()
        L_0x00f1:
            r0 = 0
            goto L_0x010d
        L_0x00f3:
            r7 = r4
            goto L_0x01db
        L_0x00f6:
            r0 = move-exception
            goto L_0x00fa
        L_0x00f8:
            r0 = move-exception
            goto L_0x00fd
        L_0x00fa:
            r7 = 0
            goto L_0x01db
        L_0x00fd:
            r4 = 0
        L_0x00fe:
            b3.Y r2 = r2.f8737f     // Catch:{ all -> 0x00b3 }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x00b3 }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x00b3 }
            java.lang.String r7 = "Error selecting main event"
            r2.b(r0, r7)     // Catch:{ all -> 0x00b3 }
            if (r4 == 0) goto L_0x00f1
            goto L_0x00ee
        L_0x010d:
            if (r0 == 0) goto L_0x01cd
            java.lang.Object r2 = r0.first
            if (r2 != 0) goto L_0x0115
            goto L_0x01cd
        L_0x0115:
            com.google.android.gms.internal.measurement.c1 r2 = (com.google.android.gms.internal.measurement.C0529c1) r2
            r1.f8437c = r2
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r12 = r0.longValue()
            r1.f8436b = r12
            r14.i0()
            java.lang.Object r0 = r1.f8437c
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0
            java.io.Serializable r0 = b3.C0342c0.v(r0, r5)
            java.lang.Long r0 = (java.lang.Long) r0
            r1.f8438d = r0
        L_0x0132:
            long r4 = r1.f8436b
            r12 = -1
            long r4 = r4 + r12
            r1.f8436b = r4
            r12 = 0
            int r0 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r0 > 0) goto L_0x0173
            b3.o r0 = r14.f8238c
            b3.K1.S(r0)
            r0.m()
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r4 = r2.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r5 = "Clearing complex main event info. appId"
            b3.W r4 = r4.f8428o
            r4.b(r3, r5)
            android.database.sqlite.SQLiteDatabase r0 = r0.d0()     // Catch:{ SQLiteException -> 0x0165 }
            java.lang.String r4 = "delete from main_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r21}     // Catch:{ SQLiteException -> 0x0165 }
            r0.execSQL(r4, r3)     // Catch:{ SQLiteException -> 0x0165 }
            goto L_0x0186
        L_0x0165:
            r0 = move-exception
            b3.Y r2 = r2.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Error clearing complex main event"
            b3.W r2 = r2.f8421g
            r2.b(r0, r3)
            goto L_0x0186
        L_0x0173:
            b3.o r2 = r14.f8238c
            b3.K1.S(r2)
            long r12 = r1.f8436b
            java.lang.Object r0 = r1.f8437c
            r7 = r0
            com.google.android.gms.internal.measurement.c1 r7 = (com.google.android.gms.internal.measurement.C0529c1) r7
            r3 = r21
            r4 = r6
            r5 = r12
            r2.F(r3, r4, r5, r7)
        L_0x0186:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r2 = r1.f8437c
            com.google.android.gms.internal.measurement.c1 r2 = (com.google.android.gms.internal.measurement.C0529c1) r2
            java.util.List r2 = r2.p()
            java.util.Iterator r2 = r2.iterator()
        L_0x0197:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01b4
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.f1 r3 = (com.google.android.gms.internal.measurement.C0544f1) r3
            r14.i0()
            java.lang.String r4 = r3.q()
            com.google.android.gms.internal.measurement.f1 r4 = b3.C0342c0.u(r8, r4)
            if (r4 != 0) goto L_0x0197
            r0.add(r3)
            goto L_0x0197
        L_0x01b4:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x01bf
            r0.addAll(r9)
            r9 = r0
            goto L_0x01cb
        L_0x01bf:
            b3.Y r0 = r11.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r2 = "No unique parameters in main event. eventName"
            b3.W r0 = r0.f8422h
            r0.b(r10, r2)
        L_0x01cb:
            r0 = r10
            goto L_0x022c
        L_0x01cd:
            b3.Y r0 = r11.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r2 = "Extra parameter without existing main event. eventName, eventId"
            b3.W r0 = r0.f8422h
            r0.c(r10, r6, r2)
            r2 = 0
            return r2
        L_0x01db:
            if (r7 == 0) goto L_0x01e0
            r7.close()
        L_0x01e0:
            throw r0
        L_0x01e1:
            r2 = r7
            r1.f8438d = r6
            r1.f8437c = r8
            r4.i0()
            r12 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r12)
            java.lang.String r7 = "_epc"
            com.google.android.gms.internal.measurement.f1 r7 = b3.C0342c0.u(r8, r7)
            if (r7 != 0) goto L_0x01f9
            r7 = r2
            goto L_0x01fd
        L_0x01f9:
            java.io.Serializable r7 = b3.C0342c0.B(r7)
        L_0x01fd:
            if (r7 != 0) goto L_0x0200
            goto L_0x0201
        L_0x0200:
            r5 = r7
        L_0x0201:
            java.lang.Long r5 = (java.lang.Long) r5
            long r12 = r5.longValue()
            r1.f8436b = r12
            r14 = 0
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r2 > 0) goto L_0x021c
            b3.Y r2 = r11.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Complex event with zero extra param count. eventName"
            b3.W r2 = r2.f8422h
            r2.b(r0, r3)
            goto L_0x022c
        L_0x021c:
            b3.o r2 = r4.f8238c
            b3.K1.S(r2)
            long r10 = r1.f8436b
            r3 = r21
            r4 = r6
            r5 = r10
            r7 = r20
            r2.F(r3, r4, r5, r7)
        L_0x022c:
            com.google.android.gms.internal.measurement.g2 r2 = r20.i()
            com.google.android.gms.internal.measurement.b1 r2 = (com.google.android.gms.internal.measurement.C0524b1) r2
            r2.b()
            com.google.android.gms.internal.measurement.h2 r3 = r2.f13543b
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3
            r3.F(r0)
            r2.b()
            com.google.android.gms.internal.measurement.h2 r0 = r2.f13543b
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0
            r0.D()
            r2.b()
            com.google.android.gms.internal.measurement.h2 r0 = r2.f13543b
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0
            r0.C(r9)
            com.google.android.gms.internal.measurement.h2 r0 = r2.e()
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.Z.b(com.google.android.gms.internal.measurement.c1, java.lang.String):com.google.android.gms.internal.measurement.c1");
    }

    public C0397w c() {
        return new C0397w((String) this.f8437c, new C0395v(new Bundle((Bundle) this.f8439e)), (String) this.f8438d, this.f8436b);
    }

    public String toString() {
        switch (this.f8435a) {
            case 0:
                String obj = ((Bundle) this.f8439e).toString();
                String str = (String) this.f8438d;
                int length = String.valueOf(str).length();
                String str2 = (String) this.f8437c;
                StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + obj.length());
                c.p(sb, "origin=", str, ",name=", str2);
                return c.n(sb, ",params=", obj);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ Z(C0341c cVar) {
        Objects.requireNonNull(cVar);
        this.f8439e = cVar;
    }
}
