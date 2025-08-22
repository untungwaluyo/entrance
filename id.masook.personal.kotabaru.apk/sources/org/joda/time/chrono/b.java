package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.f;

public final class b extends f {
    public final long J(long j, String str, Locale locale) {
        String[] strArr = j.b(locale).f21564f;
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                throw new IllegalFieldValueException(DateTimeFieldType.f21375m, str);
            }
        } while (!strArr[length].equalsIgnoreCase(str));
        return I(length, j);
    }

    public final String g(int i6, Locale locale) {
        return j.b(locale).f21564f[i6];
    }

    public final int n(Locale locale) {
        return j.b(locale).f21570m;
    }
}
