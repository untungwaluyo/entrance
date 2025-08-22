package com.google.android.gms.internal.measurement;

import I4.w;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.g  reason: case insensitive filesystem */
public final class C0547g implements C0582n {

    /* renamed from: a  reason: collision with root package name */
    public final Double f13540a;

    public C0547g(Double d9) {
        if (d9 == null) {
            this.f13540a = Double.valueOf(Double.NaN);
        } else {
            this.f13540a = d9;
        }
    }

    public final Boolean a() {
        Double d9 = this.f13540a;
        boolean z9 = false;
        if (!Double.isNaN(d9.doubleValue()) && d9.doubleValue() != 0.0d) {
            z9 = true;
        }
        return Boolean.valueOf(z9);
    }

    public final String b() {
        BigDecimal bigDecimal;
        int scale;
        Double d9 = this.f13540a;
        if (Double.isNaN(d9.doubleValue())) {
            return "NaN";
        }
        if (!Double.isInfinite(d9.doubleValue())) {
            BigDecimal valueOf = BigDecimal.valueOf(d9.doubleValue());
            if (valueOf.signum() == 0) {
                bigDecimal = new BigDecimal(BigInteger.ZERO, 0);
            } else {
                bigDecimal = valueOf.stripTrailingZeros();
            }
            DecimalFormat decimalFormat = new DecimalFormat("0E0");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            if (bigDecimal.scale() > 0) {
                scale = bigDecimal.precision();
            } else {
                scale = bigDecimal.scale();
            }
            decimalFormat.setMinimumFractionDigits(scale - 1);
            String format = decimalFormat.format(bigDecimal);
            int indexOf = format.indexOf("E");
            if (indexOf <= 0) {
                return format;
            }
            int parseInt = Integer.parseInt(format.substring(indexOf + 1));
            if ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) {
                return format.replace("E-", "e-").replace("E", "e+");
            }
            return bigDecimal.toPlainString();
        } else if (d9.doubleValue() > 0.0d) {
            return "Infinity";
        } else {
            return "-Infinity";
        }
    }

    public final Double c() {
        return this.f13540a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0547g)) {
            return false;
        }
        return this.f13540a.equals(((C0547g) obj).f13540a);
    }

    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return this.f13540a.hashCode();
    }

    public final C0582n j(String str, w wVar, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C0597q(b());
        }
        String b9 = b();
        throw new IllegalArgumentException(b9 + "." + str + " is not a function.");
    }

    public final C0582n k() {
        return new C0547g(this.f13540a);
    }

    public final String toString() {
        return b();
    }
}
