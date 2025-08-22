package b3;

import T3.b;
import T3.d;
import T3.h;
import T3.m;
import T3.o;
import a.C0252a;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Q1;
import com.google.android.gms.internal.measurement.R1;

public abstract class y1 {

    /* renamed from: a  reason: collision with root package name */
    public static final h f8817a;

    static {
        b bVar = d.f5457b;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        C0252a.h(24, objArr);
        f8817a = d.g(24, objArr);
    }

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static int b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public static final boolean c(Q1 q12, m mVar, m mVar2, o oVar, char[] cArr, int i6, int i9, int i10, String str, String str2, String str3, boolean z9, boolean z10) {
        char c9;
        x1 x1Var;
        int d9 = d(q12);
        if (d9 > 0 && !(i9 == 1 && i6 == 1)) {
            cArr[d9] = '2';
        }
        if (h(q12, mVar2) == R1.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c9 = '3';
        } else if (q12 == Q1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i10 == 1 && oVar.f5490d.equals(str)) {
            if (d9 > 0 && cArr[d9] != '2') {
                cArr[d9] = '1';
            }
            return true;
        } else {
            if (mVar.containsKey(q12) && (x1Var = (x1) mVar.get(q12)) != null) {
                int ordinal = x1Var.ordinal();
                R1 r12 = R1.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (ordinal != 0) {
                    R1 r13 = R1.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                if (h(q12, mVar2) == r13) {
                                    return f(q12, cArr, str2, z9);
                                }
                                return g(q12, cArr, str3, z10);
                            }
                        } else if (h(q12, mVar2) == r12) {
                            return g(q12, cArr, str3, z10);
                        } else {
                            return f(q12, cArr, str2, z9);
                        }
                    } else if (h(q12, mVar2) != r13) {
                        return g(q12, cArr, str3, z10);
                    }
                } else if (h(q12, mVar2) != r12) {
                    return f(q12, cArr, str2, z9);
                }
                c9 = '8';
            }
            c9 = '0';
        }
        if (d9 <= 0 || cArr[d9] == '2') {
            return false;
        }
        cArr[d9] = c9;
        return false;
    }

    public static final int d(Q1 q12) {
        if (q12 == Q1.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (q12 == Q1.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (q12 == Q1.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        if (q12 == Q1.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE) {
            return 4;
        }
        return -1;
    }

    public static final String e(Q1 q12, String str, String str2) {
        String str3;
        String str4 = "0";
        if (TextUtils.isEmpty(str) || str.length() < q12.a()) {
            str3 = str4;
        } else {
            str3 = String.valueOf(str.charAt(q12.a() - 1));
        }
        if (!TextUtils.isEmpty(str2) && str2.length() >= q12.a()) {
            str4 = String.valueOf(str2.charAt(q12.a() - 1));
        }
        return String.valueOf(str3).concat(String.valueOf(str4));
    }

    public static final boolean f(Q1 q12, char[] cArr, String str, boolean z9) {
        char c9;
        int d9 = d(q12);
        boolean z10 = false;
        if (!z9) {
            c9 = '4';
        } else if (str.length() < q12.a()) {
            c9 = '0';
        } else {
            char charAt = str.charAt(q12.a() - 1);
            char c10 = '1';
            if (charAt == '1') {
                z10 = true;
            }
            if (d9 > 0 && cArr[d9] != '2') {
                if (charAt != '1') {
                    c10 = '6';
                }
                cArr[d9] = c10;
            }
            return z10;
        }
        if (d9 > 0 && cArr[d9] != '2') {
            cArr[d9] = c9;
        }
        return false;
    }

    public static final boolean g(Q1 q12, char[] cArr, String str, boolean z9) {
        char c9;
        int d9 = d(q12);
        boolean z10 = false;
        if (!z9) {
            c9 = '5';
        } else if (str.length() < q12.a()) {
            c9 = '0';
        } else {
            char charAt = str.charAt(q12.a() - 1);
            char c10 = '1';
            if (charAt == '1') {
                z10 = true;
            }
            if (d9 > 0 && cArr[d9] != '2') {
                if (charAt != '1') {
                    c10 = '7';
                }
                cArr[d9] = c10;
            }
            return z10;
        }
        if (d9 > 0 && cArr[d9] != '2') {
            cArr[d9] = c9;
        }
        return false;
    }

    public static final R1 h(Q1 q12, m mVar) {
        Object obj = R1.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = mVar.get(q12);
        if (obj2 != null) {
            obj = obj2;
        }
        return (R1) obj;
    }
}
