package io.sentry.android.core.performance;

public final class c implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final g f18573a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final g f18574b = new Object();

    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        int compare = Long.compare(this.f18573a.f18595c, cVar.f18573a.f18595c);
        if (compare == 0) {
            return Long.compare(this.f18574b.f18595c, cVar.f18574b.f18595c);
        }
        return compare;
    }
}
