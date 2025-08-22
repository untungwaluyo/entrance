package S4;

import java.lang.reflect.Field;
import java.util.Locale;

/* 'enum' modifier removed */
public final class f extends h {
    public f() {
        super("LOWER_CASE_WITH_DASHES", 5);
    }

    public final String b(Field field) {
        return h.a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
    }
}
