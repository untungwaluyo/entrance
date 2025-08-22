package b3;

import T3.h;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class w1 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8803a;

    public w1(Map map) {
        HashMap hashMap = new HashMap();
        this.f8803a = hashMap;
        hashMap.putAll(map);
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        h hVar = y1.f8817a;
        int i6 = hVar.f5467d;
        for (int i9 = 0; i9 < i6; i9++) {
            String str = (String) hVar.get(i9);
            HashMap hashMap = this.f8803a;
            if (hashMap.containsKey(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(str);
                sb.append("=");
                sb.append((String) hashMap.get(str));
            }
        }
        return sb.toString();
    }

    public final Bundle b() {
        String str;
        String str2;
        G g5 = H.f8150a1;
        boolean booleanValue = ((Boolean) g5.a((Object) null)).booleanValue();
        HashMap hashMap = this.f8803a;
        if (!booleanValue ? !(!"1".equals(hashMap.get("GoogleConsent")) || !"1".equals(hashMap.get("gdprApplies")) || !"1".equals(hashMap.get("EnableAdvertiserConsentMode"))) : !(!"1".equals(hashMap.get("gdprApplies")) || !"1".equals(hashMap.get("EnableAdvertiserConsentMode")))) {
            if (!((Boolean) g5.a((Object) null)).booleanValue()) {
                return d();
            }
            if (hashMap.get("Version") == null) {
                return d();
            }
            if (e() >= 0) {
                Bundle bundle = new Bundle();
                String str3 = "granted";
                if (true != Objects.equals(hashMap.get("AuthorizePurpose1"), "1")) {
                    str = "denied";
                } else {
                    str = str3;
                }
                bundle.putString("ad_storage", str);
                if (!Objects.equals(hashMap.get("AuthorizePurpose3"), "1") || !Objects.equals(hashMap.get("AuthorizePurpose4"), "1")) {
                    str2 = "denied";
                } else {
                    str2 = str3;
                }
                bundle.putString("ad_personalization", str2);
                if (e() >= 4) {
                    if (!Objects.equals(hashMap.get("AuthorizePurpose1"), "1") || !Objects.equals(hashMap.get("AuthorizePurpose7"), "1")) {
                        str3 = "denied";
                    }
                    bundle.putString("ad_user_data", str3);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    public final String c() {
        int i6;
        HashMap hashMap = this.f8803a;
        StringBuilder sb = new StringBuilder("1");
        int i9 = -1;
        try {
            String str = (String) hashMap.get("CmpSdkID");
            if (!TextUtils.isEmpty(str)) {
                i9 = Integer.parseInt(str);
            }
        } catch (NumberFormatException unused) {
        }
        if (i9 < 0 || i9 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9 >> 6));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9 & 63));
        }
        int e9 = e();
        if (e9 < 0 || e9 > 63) {
            sb.append("0");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(e9));
        }
        if (true != "1".equals(hashMap.get("gdprApplies"))) {
            i6 = 0;
        } else {
            i6 = 2;
        }
        int i10 = i6 | 4;
        if ("1".equals(hashMap.get("EnableAdvertiserConsentMode"))) {
            i10 = i6 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10));
        return sb.toString();
    }

    public final Bundle d() {
        int e9;
        String str;
        String str2;
        HashMap hashMap = this.f8803a;
        if ("1".equals(hashMap.get("GoogleConsent")) && (e9 = e()) >= 0) {
            String str3 = (String) hashMap.get("PurposeConsents");
            if (!TextUtils.isEmpty(str3)) {
                Bundle bundle = new Bundle();
                String str4 = "denied";
                if (str3.length() > 0) {
                    if (str3.charAt(0) == '1') {
                        str2 = "granted";
                    } else {
                        str2 = str4;
                    }
                    bundle.putString("ad_storage", str2);
                }
                if (str3.length() > 3) {
                    if (str3.charAt(2) == '1' && str3.charAt(3) == '1') {
                        str = "granted";
                    } else {
                        str = str4;
                    }
                    bundle.putString("ad_personalization", str);
                }
                if (str3.length() > 6 && e9 >= 4) {
                    if (str3.charAt(0) == '1' && str3.charAt(6) == '1') {
                        str4 = "granted";
                    }
                    bundle.putString("ad_user_data", str4);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    public final int e() {
        try {
            String str = (String) this.f8803a.get("PolicyVersion");
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str);
            }
            return -1;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w1)) {
            return false;
        }
        return a().equalsIgnoreCase(((w1) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
