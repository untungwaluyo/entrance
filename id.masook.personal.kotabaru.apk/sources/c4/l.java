package C4;

import D4.b;
import android.text.TextUtils;
import d4.C0846b;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class l {

    /* renamed from: b  reason: collision with root package name */
    public static final long f585b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f586c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d  reason: collision with root package name */
    public static l f587d;

    /* renamed from: a  reason: collision with root package name */
    public final C0846b f588a;

    public l(C0846b bVar) {
        this.f588a = bVar;
    }

    public final boolean a(b bVar) {
        if (TextUtils.isEmpty(bVar.f633c)) {
            return true;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f588a.getClass();
        if (bVar.f636f + bVar.f635e < timeUnit.toSeconds(System.currentTimeMillis()) + f585b) {
            return true;
        }
        return false;
    }
}
