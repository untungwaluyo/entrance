package w4;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import u4.C1767f;
import u4.C1768g;

public final class c implements C1767f {

    /* renamed from: a  reason: collision with root package name */
    public static final SimpleDateFormat f23911a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f23911a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public final void a(Object obj, Object obj2) {
        ((C1768g) obj2).c(f23911a.format((Date) obj));
    }
}
