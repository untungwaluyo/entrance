package f8;

import L7.a;
import kotlin.jvm.internal.k;

/* renamed from: f8.t  reason: case insensitive filesystem */
public final class C0963t extends a {

    /* renamed from: c  reason: collision with root package name */
    public static final C0962s f16273c = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final String f16274b = "Room Invalidation Tracker Refresh";

    public C0963t() {
        super(f16273c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0963t) && k.a(this.f16274b, ((C0963t) obj).f16274b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f16274b.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.f16274b + ')';
    }
}
