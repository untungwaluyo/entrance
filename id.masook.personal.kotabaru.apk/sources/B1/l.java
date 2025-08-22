package B1;

import L8.c;
import android.graphics.Path;
import android.graphics.PathMeasure;
import io.sentry.util.g;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import r8.C1683e;

public final class l extends ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f387a;

    public /* synthetic */ l(int i6) {
        this.f387a = i6;
    }

    public final Object initialValue() {
        switch (this.f387a) {
            case 0:
                return new PathMeasure();
            case 1:
                return new Path();
            case 2:
                return new Path();
            case 3:
                return new float[4];
            case 4:
                return new c();
            case 5:
                return 0L;
            case 6:
                return new Random();
            case 7:
                return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
            case 8:
                return new g();
            default:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(C1683e.f22887a);
                return simpleDateFormat;
        }
    }
}
