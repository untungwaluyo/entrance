package com.microsoft.clarity.g;

import O2.a;
import com.microsoft.clarity.models.PayloadMetadata;
import java.util.Comparator;

public final class P implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ O f14771a;

    public P(O o5) {
        this.f14771a = o5;
    }

    public final int compare(Object obj, Object obj2) {
        int compare = this.f14771a.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        return a.b(Integer.valueOf(((PayloadMetadata) obj).getSequence()), Integer.valueOf(((PayloadMetadata) obj2).getSequence()));
    }
}
