package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class T extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        aVar.e();
        int i6 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (aVar.z0() != 4) {
            String t02 = aVar.t0();
            int r02 = aVar.r0();
            t02.getClass();
            char c9 = 65535;
            switch (t02.hashCode()) {
                case -1181204563:
                    if (t02.equals("dayOfMonth")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case -1074026988:
                    if (t02.equals("minute")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case -906279820:
                    if (t02.equals("second")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 3704893:
                    if (t02.equals("year")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 104080000:
                    if (t02.equals("month")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 985252545:
                    if (t02.equals("hourOfDay")) {
                        c9 = 5;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                    i10 = r02;
                    break;
                case 1:
                    i12 = r02;
                    break;
                case 2:
                    i13 = r02;
                    break;
                case 3:
                    i6 = r02;
                    break;
                case 4:
                    i9 = r02;
                    break;
                case 5:
                    i11 = r02;
                    break;
            }
        }
        aVar.t();
        return new GregorianCalendar(i6, i9, i10, i11, i12, i13);
    }

    public final void c(b bVar, Object obj) {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            bVar.w();
            return;
        }
        bVar.n();
        bVar.t("year");
        bVar.r0((long) calendar.get(1));
        bVar.t("month");
        bVar.r0((long) calendar.get(2));
        bVar.t("dayOfMonth");
        bVar.r0((long) calendar.get(5));
        bVar.t("hourOfDay");
        bVar.r0((long) calendar.get(11));
        bVar.t("minute");
        bVar.r0((long) calendar.get(12));
        bVar.t("second");
        bVar.r0((long) calendar.get(13));
        bVar.r();
    }
}
