package com.microsoft.clarity.g;

import O2.a;
import com.microsoft.clarity.models.PayloadMetadata;
import java.util.Comparator;

public final class O implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return a.b(Integer.valueOf(((PayloadMetadata) obj).getPageNum()), Integer.valueOf(((PayloadMetadata) obj2).getPageNum()));
    }
}
