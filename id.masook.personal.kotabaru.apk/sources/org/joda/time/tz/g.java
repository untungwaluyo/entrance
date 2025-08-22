package org.joda.time.tz;

import java.util.Collections;
import java.util.Set;
import org.joda.time.DateTimeZone;

public final class g implements f {

    /* renamed from: a  reason: collision with root package name */
    public static final Set f21636a = Collections.singleton("UTC");

    public final DateTimeZone a(String str) {
        if ("UTC".equalsIgnoreCase(str)) {
            return DateTimeZone.f21387a;
        }
        return null;
    }

    public final Set b() {
        return f21636a;
    }
}
