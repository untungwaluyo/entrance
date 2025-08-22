package P8;

import N8.a;
import N8.b;
import N8.c;
import O8.d;
import a.C0252a;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.LocalDate;
import org.joda.time.chrono.ISOChronology;

public final class i extends C0252a implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final i f4665c = new C0252a(5);

    public final a a(Object obj) {
        a c9 = ((d) obj).c();
        AtomicReference atomicReference = c.f4379a;
        if (c9 == null) {
            return ISOChronology.U();
        }
        return c9;
    }

    public final Class b() {
        return d.class;
    }

    public final int[] s(LocalDate localDate, Date date, a aVar) {
        d dVar = (d) date;
        int[] iArr = new int[3];
        int i6 = 0;
        for (int i9 = 0; i9 < 3; i9++) {
            iArr[i9] = dVar.b(localDate.e(i9));
        }
        int i10 = 0;
        while (i10 < 3) {
            int i11 = iArr[i10];
            b d9 = localDate.d(i10, localDate.c());
            if (i11 < d9.t()) {
                throw new IllegalFieldValueException(d9.y(), Integer.valueOf(i11), Integer.valueOf(d9.t()), (Integer) null);
            } else if (i11 <= d9.o()) {
                i10++;
            } else {
                throw new IllegalFieldValueException(d9.y(), Integer.valueOf(i11), (Integer) null, Integer.valueOf(d9.o()));
            }
        }
        while (i6 < 3) {
            int i12 = iArr[i6];
            b d10 = localDate.d(i6, localDate.c());
            if (i12 < d10.v(localDate, iArr)) {
                throw new IllegalFieldValueException(d10.y(), Integer.valueOf(i12), Integer.valueOf(d10.v(localDate, iArr)), (Integer) null);
            } else if (i12 <= d10.r(localDate, iArr)) {
                i6++;
            } else {
                throw new IllegalFieldValueException(d10.y(), Integer.valueOf(i12), (Integer) null, Integer.valueOf(d10.r(localDate, iArr)));
            }
        }
        return iArr;
    }
}
