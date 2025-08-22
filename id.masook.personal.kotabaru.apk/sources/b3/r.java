package b3;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class r extends C0404z0 {

    /* renamed from: d  reason: collision with root package name */
    public long f8714d;

    /* renamed from: e  reason: collision with root package name */
    public String f8715e;

    public final boolean n() {
        Calendar instance = Calendar.getInstance();
        this.f8714d = TimeUnit.MINUTES.convert((long) (instance.get(16) + instance.get(15)), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f8715e = sb.toString();
        return false;
    }

    public final long q() {
        o();
        return this.f8714d;
    }

    public final String r() {
        o();
        return this.f8715e;
    }
}
