package S4;

import java.lang.reflect.Field;
import java.util.Locale;

/* 'enum' modifier removed */
public final class e extends h {
    public e() {
        super("LOWER_CASE_WITH_UNDERSCORES", 4);
    }

    public final String b(Field field) {
        return h.a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
    }
}
