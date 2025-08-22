package S4;

import java.lang.reflect.Field;
import java.util.Locale;

/* 'enum' modifier removed */
public final class g extends h {
    public g() {
        super("LOWER_CASE_WITH_DOTS", 6);
    }

    public final String b(Field field) {
        return h.a(field.getName(), '.').toLowerCase(Locale.ENGLISH);
    }
}
