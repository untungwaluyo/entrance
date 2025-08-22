package R;

import A8.c;
import android.os.LocaleList;
import java.util.Locale;

public final class i implements h {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleList f5016a;

    public i(Object obj) {
        this.f5016a = c.f(obj);
    }

    public final String a() {
        return this.f5016a.toLanguageTags();
    }

    public final Object b() {
        return this.f5016a;
    }

    public final boolean equals(Object obj) {
        return this.f5016a.equals(((h) obj).b());
    }

    public final Locale get(int i6) {
        return this.f5016a.get(i6);
    }

    public final int hashCode() {
        return this.f5016a.hashCode();
    }

    public final boolean isEmpty() {
        return this.f5016a.isEmpty();
    }

    public final int size() {
        return this.f5016a.size();
    }

    public final String toString() {
        return this.f5016a.toString();
    }
}
