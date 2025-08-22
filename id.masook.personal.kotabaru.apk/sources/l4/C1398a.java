package l4;

import D8.a;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import b4.d;
import com.facebook.stetho.common.Utf8Charset;
import g6.V;
import java.nio.charset.Charset;
import java.util.ArrayList;
import k4.O0;
import m2.C1410e;
import m2.g;
import o4.C1503a;
import p2.i;
import p2.p;
import w2.f;
import z2.C1907a;

/* renamed from: l4.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1398a implements b, C1410e, g, d, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20439a;

    public /* synthetic */ C1398a(int i6) {
        this.f20439a = i6;
    }

    public void a(Exception exc) {
    }

    public Object apply(Object obj) {
        byte[] bArr;
        switch (this.f20439a) {
            case 3:
                C1503a.f21290b.getClass();
                return c.f20440a.g((O0) obj).getBytes(Charset.forName(Utf8Charset.NAME));
            default:
                Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rawQuery.moveToNext()) {
                        V a3 = i.a();
                        a3.c0(rawQuery.getString(1));
                        a3.f16484d = C1907a.b(rawQuery.getInt(2));
                        String string = rawQuery.getString(3);
                        if (string == null) {
                            bArr = null;
                        } else {
                            bArr = Base64.decode(string, 0);
                        }
                        a3.f16483c = bArr;
                        arrayList.add(a3.K());
                    }
                    return arrayList;
                } finally {
                    rawQuery.close();
                }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(android.util.JsonReader r21) {
        /*
            r20 = this;
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r1 = " name"
            java.lang.String r2 = "Null name"
            r3 = 3
            java.lang.String r4 = "name"
            r5 = -1
            r6 = 0
            r7 = 0
            r8 = 2
            r9 = 1
            r10 = r20
            int r11 = r10.f20439a
            switch(r11) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x001a;
                default: goto L_0x0015;
            }
        L_0x0015:
            k4.Y r0 = l4.c.a(r21)
            return r0
        L_0x001a:
            r21.beginObject()
            r11 = 0
            r18 = r6
            r19 = r18
            r14 = r11
            r16 = r14
            r6 = 0
        L_0x0027:
            boolean r11 = r21.hasNext()
            if (r11 == 0) goto L_0x009f
            java.lang.String r11 = r21.nextName()
            r11.getClass()
            int r12 = r11.hashCode()
            switch(r12) {
                case 3373707: goto L_0x005e;
                case 3530753: goto L_0x0053;
                case 3601339: goto L_0x0048;
                case 1153765347: goto L_0x003d;
                default: goto L_0x003b;
            }
        L_0x003b:
            r11 = -1
            goto L_0x0066
        L_0x003d:
            java.lang.String r12 = "baseAddress"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0046
            goto L_0x003b
        L_0x0046:
            r11 = 3
            goto L_0x0066
        L_0x0048:
            java.lang.String r12 = "uuid"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0051
            goto L_0x003b
        L_0x0051:
            r11 = 2
            goto L_0x0066
        L_0x0053:
            java.lang.String r12 = "size"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x005c
            goto L_0x003b
        L_0x005c:
            r11 = 1
            goto L_0x0066
        L_0x005e:
            boolean r11 = r11.equals(r4)
            if (r11 != 0) goto L_0x0065
            goto L_0x003b
        L_0x0065:
            r11 = 0
        L_0x0066:
            switch(r11) {
                case 0: goto L_0x0090;
                case 1: goto L_0x0087;
                case 2: goto L_0x0075;
                case 3: goto L_0x006d;
                default: goto L_0x0069;
            }
        L_0x0069:
            r21.skipValue()
            goto L_0x0027
        L_0x006d:
            long r11 = r21.nextLong()
            r6 = r6 | r9
            byte r6 = (byte) r6
            r14 = r11
            goto L_0x0027
        L_0x0075:
            java.lang.String r11 = r21.nextString()
            byte[] r11 = android.util.Base64.decode(r11, r8)
            java.lang.String r12 = new java.lang.String
            java.nio.charset.Charset r13 = k4.O0.f19982a
            r12.<init>(r11, r13)
            r19 = r12
            goto L_0x0027
        L_0x0087:
            long r11 = r21.nextLong()
            r6 = r6 | r8
            byte r6 = (byte) r6
            r16 = r11
            goto L_0x0027
        L_0x0090:
            java.lang.String r11 = r21.nextString()
            if (r11 == 0) goto L_0x0099
            r18 = r11
            goto L_0x0027
        L_0x0099:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r2)
            throw r0
        L_0x009f:
            r21.endObject()
            if (r6 != r3) goto L_0x00ae
            if (r18 != 0) goto L_0x00a7
            goto L_0x00ae
        L_0x00a7:
            k4.T r0 = new k4.T
            r13 = r0
            r13.<init>(r14, r16, r18, r19)
            return r0
        L_0x00ae:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r6 & 1
            if (r3 != 0) goto L_0x00bc
            java.lang.String r3 = " baseAddress"
            r2.append(r3)
        L_0x00bc:
            r3 = r6 & 2
            if (r3 != 0) goto L_0x00c5
            java.lang.String r3 = " size"
            r2.append(r3)
        L_0x00c5:
            if (r18 != 0) goto L_0x00ca
            r2.append(r1)
        L_0x00ca:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = android.support.v4.media.session.h.q(r2, r0)
            r1.<init>(r0)
            throw r1
        L_0x00d4:
            r21.beginObject()
            r3 = r6
            r11 = 0
            r12 = 0
        L_0x00da:
            boolean r13 = r21.hasNext()
            if (r13 == 0) goto L_0x0141
            java.lang.String r13 = r21.nextName()
            r13.getClass()
            int r14 = r13.hashCode()
            switch(r14) {
                case -1266514778: goto L_0x0104;
                case 3373707: goto L_0x00fb;
                case 2125650548: goto L_0x00f0;
                default: goto L_0x00ee;
            }
        L_0x00ee:
            r13 = -1
            goto L_0x010e
        L_0x00f0:
            java.lang.String r14 = "importance"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L_0x00f9
            goto L_0x00ee
        L_0x00f9:
            r13 = 2
            goto L_0x010e
        L_0x00fb:
            boolean r13 = r13.equals(r4)
            if (r13 != 0) goto L_0x0102
            goto L_0x00ee
        L_0x0102:
            r13 = 1
            goto L_0x010e
        L_0x0104:
            java.lang.String r14 = "frames"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L_0x010d
            goto L_0x00ee
        L_0x010d:
            r13 = 0
        L_0x010e:
            switch(r13) {
                case 0: goto L_0x012b;
                case 1: goto L_0x011e;
                case 2: goto L_0x0117;
                default: goto L_0x0111;
            }
        L_0x0111:
            r21.skipValue()
        L_0x0114:
            r13 = r21
            goto L_0x00da
        L_0x0117:
            int r12 = r21.nextInt()
            r11 = r11 | r9
            byte r11 = (byte) r11
            goto L_0x0114
        L_0x011e:
            java.lang.String r6 = r21.nextString()
            if (r6 == 0) goto L_0x0125
            goto L_0x0114
        L_0x0125:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r2)
            throw r0
        L_0x012b:
            l4.a r3 = new l4.a
            r3.<init>(r8)
            r13 = r21
            java.util.List r3 = l4.c.d(r13, r3)
            if (r3 == 0) goto L_0x0139
            goto L_0x00da
        L_0x0139:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null frames"
            r0.<init>(r1)
            throw r0
        L_0x0141:
            r13 = r21
            r21.endObject()
            if (r11 != r9) goto L_0x0153
            if (r6 == 0) goto L_0x0153
            if (r3 != 0) goto L_0x014d
            goto L_0x0153
        L_0x014d:
            k4.W r0 = new k4.W
            r0.<init>(r6, r12, r3)
            return r0
        L_0x0153:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            if (r6 != 0) goto L_0x015d
            r2.append(r1)
        L_0x015d:
            r1 = r11 & 1
            if (r1 != 0) goto L_0x0166
            java.lang.String r1 = " importance"
            r2.append(r1)
        L_0x0166:
            if (r3 != 0) goto L_0x016d
            java.lang.String r1 = " frames"
            r2.append(r1)
        L_0x016d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = android.support.v4.media.session.h.q(r2, r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.C1398a.b(android.util.JsonReader):java.lang.Object");
    }

    public Object h(a aVar) {
        switch (this.f20439a) {
            case 6:
                return p.b((Context) aVar.a(Context.class));
            case 7:
                return p.b((Context) aVar.a(Context.class));
            default:
                return p.b((Context) aVar.a(Context.class));
        }
    }
}
