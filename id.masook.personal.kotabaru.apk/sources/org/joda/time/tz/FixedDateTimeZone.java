package org.joda.time.tz;

import org.joda.time.DateTimeZone;

public final class FixedDateTimeZone extends DateTimeZone {
    private static final long serialVersionUID = -3513011772763289092L;
    private final String iNameKey;
    private final int iStandardOffset;
    private final int iWallOffset;

    public FixedDateTimeZone(String str, String str2, int i6, int i9) {
        super(str);
        this.iNameKey = str2;
        this.iWallOffset = i6;
        this.iStandardOffset = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FixedDateTimeZone)) {
            return false;
        }
        FixedDateTimeZone fixedDateTimeZone = (FixedDateTimeZone) obj;
        if (g().equals(fixedDateTimeZone.g()) && this.iStandardOffset == fixedDateTimeZone.iStandardOffset && this.iWallOffset == fixedDateTimeZone.iWallOffset) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.iWallOffset * 31) + (this.iStandardOffset * 37) + g().hashCode();
    }

    public final String j(long j) {
        return this.iNameKey;
    }

    public final int l(long j) {
        return this.iWallOffset;
    }

    public final int m(long j) {
        return this.iWallOffset;
    }

    public final int p(long j) {
        return this.iStandardOffset;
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
