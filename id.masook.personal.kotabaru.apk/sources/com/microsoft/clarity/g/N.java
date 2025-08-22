package com.microsoft.clarity.g;

import O2.a;
import com.microsoft.clarity.models.SessionMetadata;
import java.util.Comparator;

public final class N implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Long.valueOf(((SessionMetadata) obj2).getTimestamp()), Long.valueOf(((SessionMetadata) obj).getTimestamp()));
    }
}
