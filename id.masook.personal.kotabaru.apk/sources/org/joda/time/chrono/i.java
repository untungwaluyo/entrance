package org.joda.time.chrono;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDurationField;
import org.joda.time.field.a;

public final class i extends a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f21556b = 1;

    /* renamed from: c  reason: collision with root package name */
    public final Serializable f21557c;

    public i(BasicChronology basicChronology) {
        super(DateTimeFieldType.f21364a);
        this.f21557c = basicChronology;
    }

    public final boolean A() {
        switch (this.f21556b) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    public final long D(long j) {
        switch (this.f21556b) {
            case 0:
                if (c(j) == 0) {
                    return ((BasicChronology) this.f21557c).u0(1, 0);
                }
                return Long.MAX_VALUE;
            default:
                return Long.MAX_VALUE;
        }
    }

    public final long E(long j) {
        switch (this.f21556b) {
            case 0:
                if (c(j) == 1) {
                    return ((BasicChronology) this.f21557c).u0(1, 0);
                }
                return Long.MIN_VALUE;
            default:
                return Long.MIN_VALUE;
        }
    }

    public final long F(long j) {
        switch (this.f21556b) {
            case 0:
                return E(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    public final long G(long j) {
        switch (this.f21556b) {
            case 0:
                return E(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    public final long H(long j) {
        switch (this.f21556b) {
            case 0:
                return E(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    public final long I(int i6, long j) {
        switch (this.f21556b) {
            case 0:
                J1.t(this, i6, 0, 1);
                if (c(j) == i6) {
                    return j;
                }
                BasicChronology basicChronology = (BasicChronology) this.f21557c;
                return basicChronology.u0(-basicChronology.o0(j), j);
            default:
                J1.t(this, i6, 1, 1);
                return j;
        }
    }

    public final long J(long j, String str, Locale locale) {
        switch (this.f21556b) {
            case 0:
                Integer num = (Integer) j.b(locale).f21565g.get(str);
                if (num != null) {
                    return I(num.intValue(), j);
                }
                throw new IllegalFieldValueException(DateTimeFieldType.f21364a, str);
            default:
                if (((String) this.f21557c).equals(str) || "1".equals(str)) {
                    return j;
                }
                throw new IllegalFieldValueException(DateTimeFieldType.f21364a, str);
        }
    }

    public final int c(long j) {
        switch (this.f21556b) {
            case 0:
                if (((BasicChronology) this.f21557c).o0(j) <= 0) {
                    return 0;
                }
                return 1;
            default:
                return 1;
        }
    }

    public final String g(int i6, Locale locale) {
        switch (this.f21556b) {
            case 0:
                return j.b(locale).f21559a[i6];
            default:
                return (String) this.f21557c;
        }
    }

    public final d l() {
        switch (this.f21556b) {
            case 0:
                return UnsupportedDurationField.j(DurationFieldType.f21402a);
            default:
                return UnsupportedDurationField.j(DurationFieldType.f21402a);
        }
    }

    public final int n(Locale locale) {
        switch (this.f21556b) {
            case 0:
                return j.b(locale).j;
            default:
                return ((String) this.f21557c).length();
        }
    }

    public final int o() {
        switch (this.f21556b) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final int t() {
        switch (this.f21556b) {
            case 0:
                return 0;
            default:
                return 1;
        }
    }

    public final d x() {
        switch (this.f21556b) {
            case 0:
                return null;
            default:
                return null;
        }
    }

    public i() {
        super(DateTimeFieldType.f21364a);
        this.f21557c = "BE";
    }
}
