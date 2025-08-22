package b3;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* renamed from: b3.q  reason: case insensitive filesystem */
public final class C0383q {

    /* renamed from: f  reason: collision with root package name */
    public static final C0383q f8705f = new C0383q((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a  reason: collision with root package name */
    public final int f8706a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8707b;

    /* renamed from: c  reason: collision with root package name */
    public final Boolean f8708c;

    /* renamed from: d  reason: collision with root package name */
    public final String f8709d;

    /* renamed from: e  reason: collision with root package name */
    public final EnumMap f8710e;

    public C0383q(Boolean bool, int i6, Boolean bool2, String str) {
        B0 b02;
        EnumMap enumMap = new EnumMap(D0.class);
        this.f8710e = enumMap;
        D0 d02 = D0.AD_USER_DATA;
        if (bool == null) {
            b02 = B0.UNINITIALIZED;
        } else if (bool.booleanValue()) {
            b02 = B0.GRANTED;
        } else {
            b02 = B0.DENIED;
        }
        enumMap.put(d02, b02);
        this.f8706a = i6;
        this.f8707b = d();
        this.f8708c = bool2;
        this.f8709d = str;
    }

    public static C0383q b(String str) {
        if (str == null || str.length() <= 0) {
            return f8705f;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(D0.class);
        D0[] d0Arr = C0.DMA.f8053a;
        int length = d0Arr.length;
        int i6 = 1;
        int i9 = 0;
        while (i9 < length) {
            enumMap.put(d0Arr[i9], E0.e(split[i6].charAt(0)));
            i9++;
            i6++;
        }
        return new C0383q(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static C0383q c(int i6, Bundle bundle) {
        Boolean bool = null;
        if (bundle == null) {
            return new C0383q((Boolean) null, i6, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(D0.class);
        for (D0 d02 : C0.DMA.f8053a) {
            enumMap.put(d02, E0.d(bundle.getString(d02.f8069a)));
        }
        if (bundle.containsKey("is_dma_region")) {
            bool = Boolean.valueOf(bundle.getString("is_dma_region"));
        }
        return new C0383q(enumMap, i6, bool, bundle.getString("cps_display_str"));
    }

    public final B0 a() {
        B0 b02 = (B0) this.f8710e.get(D0.AD_USER_DATA);
        if (b02 == null) {
            return B0.UNINITIALIZED;
        }
        return b02;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8706a);
        for (D0 d02 : C0.DMA.f8053a) {
            sb.append(":");
            sb.append(E0.h((B0) this.f8710e.get(d02)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0383q)) {
            return false;
        }
        C0383q qVar = (C0383q) obj;
        if (!this.f8707b.equalsIgnoreCase(qVar.f8707b) || !Objects.equals(this.f8708c, qVar.f8708c)) {
            return false;
        }
        return Objects.equals(this.f8709d, qVar.f8709d);
    }

    public final int hashCode() {
        int i6;
        int i9;
        Boolean bool = this.f8708c;
        if (bool == null) {
            i6 = 3;
        } else if (true != bool.booleanValue()) {
            i6 = 13;
        } else {
            i6 = 7;
        }
        String str = this.f8709d;
        if (str == null) {
            i9 = 17;
        } else {
            i9 = str.hashCode();
        }
        return (i9 * 137) + this.f8707b.hashCode() + (i6 * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(E0.a(this.f8706a));
        for (D0 d02 : C0.DMA.f8053a) {
            sb.append(",");
            sb.append(d02.f8069a);
            sb.append("=");
            B0 b02 = (B0) this.f8710e.get(d02);
            if (b02 == null) {
                sb.append("uninitialized");
            } else {
                int ordinal = b02.ordinal();
                if (ordinal == 0) {
                    sb.append("uninitialized");
                } else if (ordinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (ordinal == 2) {
                    sb.append("denied");
                } else if (ordinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f8708c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f8709d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public C0383q(EnumMap enumMap, int i6, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(D0.class);
        this.f8710e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f8706a = i6;
        this.f8707b = d();
        this.f8708c = bool;
        this.f8709d = str;
    }
}
