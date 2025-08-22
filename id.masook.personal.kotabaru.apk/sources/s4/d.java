package S4;

import java.lang.reflect.Field;
import java.util.Locale;

/* 'enum' modifier removed */
public final class d extends h {
    public d() {
        super("UPPER_CASE_WITH_UNDERSCORES", 3);
    }

    public final String b(Field field) {
        return h.a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
    }
}
