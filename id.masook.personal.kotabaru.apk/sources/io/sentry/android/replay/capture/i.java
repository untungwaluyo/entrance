package io.sentry.android.replay.capture;

import O2.a;
import io.sentry.rrweb.b;
import java.util.Comparator;

public final class i implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Long.valueOf(((b) obj).f19331b), Long.valueOf(((b) obj2).f19331b));
    }
}
