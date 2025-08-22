package S4;

import U4.h;
import U4.j;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

public final class u extends q {

    /* renamed from: a  reason: collision with root package name */
    public final Serializable f5325a;

    public u(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f5325a = bool;
    }

    public static boolean f(u uVar) {
        Serializable serializable = uVar.f5325a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return true;
        }
        return false;
    }

    public final String a() {
        Serializable serializable = this.f5325a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return c().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final BigInteger b() {
        Serializable serializable = this.f5325a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (f(this)) {
            return BigInteger.valueOf(c().longValue());
        }
        String a3 = a();
        h.d(a3);
        return new BigInteger(a3);
    }

    public final Number c() {
        Serializable serializable = this.f5325a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new j((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final boolean equals(Object obj) {
        double d9;
        double d10;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        Serializable serializable = this.f5325a;
        Serializable serializable2 = uVar.f5325a;
        if (serializable == null) {
            if (serializable2 == null) {
                return true;
            }
            return false;
        } else if (!f(this) || !f(uVar)) {
            if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
                return serializable.equals(serializable2);
            }
            if (!(serializable instanceof BigDecimal) || !(serializable2 instanceof BigDecimal)) {
                if (serializable instanceof Number) {
                    d9 = c().doubleValue();
                } else {
                    d9 = Double.parseDouble(a());
                }
                if (serializable2 instanceof Number) {
                    d10 = uVar.c().doubleValue();
                } else {
                    d10 = Double.parseDouble(uVar.a());
                }
                if (d9 == d10) {
                    return true;
                }
                if (!Double.isNaN(d9) || !Double.isNaN(d10)) {
                    return false;
                }
                return true;
            }
            if (serializable instanceof BigDecimal) {
                bigDecimal = (BigDecimal) serializable;
            } else {
                bigDecimal = h.j(a());
            }
            if (serializable2 instanceof BigDecimal) {
                bigDecimal2 = (BigDecimal) serializable2;
            } else {
                bigDecimal2 = h.j(uVar.a());
            }
            if (bigDecimal.compareTo(bigDecimal2) == 0) {
                return true;
            }
            return false;
        } else if ((serializable instanceof BigInteger) || (serializable2 instanceof BigInteger)) {
            return b().equals(uVar.b());
        } else {
            if (c().longValue() == uVar.c().longValue()) {
                return true;
            }
            return false;
        }
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f5325a;
        if (serializable == null) {
            return 31;
        }
        if (f(this)) {
            doubleToLongBits = c().longValue();
        } else if (!(serializable instanceof Number)) {
            return serializable.hashCode();
        } else {
            doubleToLongBits = Double.doubleToLongBits(c().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public u(Number number) {
        Objects.requireNonNull(number);
        this.f5325a = number;
    }

    public u(String str) {
        Objects.requireNonNull(str);
        this.f5325a = str;
    }
}
