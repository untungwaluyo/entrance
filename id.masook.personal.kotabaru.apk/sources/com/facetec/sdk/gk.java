package com.facetec.sdk;

import android.os.Process;
import java.sql.Timestamp;
import java.util.Date;

final class gk extends ey<Timestamp> {

    /* renamed from: c  reason: collision with root package name */
    static final ex f11701c = new ex() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11703a;

        /* renamed from: d  reason: collision with root package name */
        public static int f11704d;

        public static int b() {
            int i6 = f11704d;
            int i9 = i6 % 6980733;
            f11704d = i6 + 1;
            if (i9 != 0) {
                return f11703a;
            }
            int myUid = Process.myUid();
            f11703a = myUid;
            return myUid;
        }

        public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
            if (gjVar.d() == Timestamp.class) {
                return new gk(eaVar.c(Date.class), (byte) 0);
            }
            return null;
        }
    };

    /* renamed from: d  reason: collision with root package name */
    private final ey<Date> f11702d;

    public /* synthetic */ gk(ey eyVar, byte b9) {
        this(eyVar);
    }

    public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
        this.f11702d.b(grVar, (Timestamp) obj);
    }

    private gk(ey<Date> eyVar) {
        this.f11702d = eyVar;
    }

    public final /* synthetic */ Object b(gm gmVar) {
        Date b9 = this.f11702d.b(gmVar);
        if (b9 != null) {
            return new Timestamp(b9.getTime());
        }
        return null;
    }
}
