package S4;

import java.lang.reflect.Field;

/* 'enum' modifier removed */
/* renamed from: S4.c  reason: case insensitive filesystem */
public final class C0190c extends h {
    public C0190c() {
        super("UPPER_CAMEL_CASE_WITH_SPACES", 2);
    }

    public final String b(Field field) {
        return h.c(h.a(field.getName(), ' '));
    }
}
