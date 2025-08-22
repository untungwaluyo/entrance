package org.joda.time;

final class UTCDateTimeZone extends DateTimeZone {

    /* renamed from: e  reason: collision with root package name */
    public static final DateTimeZone f21435e = new UTCDateTimeZone();
    private static final long serialVersionUID = -3513011772763289092L;

    public UTCDateTimeZone() {
        super("UTC");
    }

    public final boolean equals(Object obj) {
        return obj instanceof UTCDateTimeZone;
    }

    public final int hashCode() {
        return g().hashCode();
    }

    public final String j(long j) {
        return "UTC";
    }

    public final int l(long j) {
        return 0;
    }

    public final int m(long j) {
        return 0;
    }

    public final int p(long j) {
        return 0;
    }

    public final boolean q() {
        return true;
    }

    public final long r(long j) {
        return j;
    }

    public final long s(long j) {
        return j;
    }
}
