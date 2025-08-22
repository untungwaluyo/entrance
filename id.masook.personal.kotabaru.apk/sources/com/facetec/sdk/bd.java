package com.facetec.sdk;

final class bd {

    /* renamed from: a  reason: collision with root package name */
    static boolean f9987a = false;

    /* renamed from: b  reason: collision with root package name */
    static boolean f9988b = false;

    /* renamed from: c  reason: collision with root package name */
    static boolean f9989c = false;

    /* renamed from: d  reason: collision with root package name */
    static boolean f9990d = false;

    /* renamed from: e  reason: collision with root package name */
    static boolean f9991e = false;

    /* renamed from: f  reason: collision with root package name */
    static boolean f9992f = false;

    /* renamed from: g  reason: collision with root package name */
    static boolean f9993g = false;

    /* renamed from: h  reason: collision with root package name */
    static boolean f9994h = false;
    static boolean j = false;

    public static void b() {
        f9990d = false;
        f9987a = false;
        f9991e = false;
        f9988b = false;
        f9989c = false;
        f9992f = false;
        f9994h = false;
        String str = FaceTecSDK.f9398a.f9369s.get("ac_duw");
        if (str != null) {
            f9987a = str.equals("0236a982-6831-4294-a64c-27c2149a3a96");
        }
        String str2 = FaceTecSDK.f9398a.f9369s.get("ac_dilo");
        if (str2 != null) {
            f9990d = str2.equals("040dfacf-ed9b-403e-81c2-564d932de5da");
        }
        String str3 = FaceTecSDK.f9398a.f9369s.get("ac_ner");
        if (str3 != null) {
            f9991e = str3.equals("aeb9053d-b2a6-4145-aed5-7dd4a20c657c");
        }
        String str4 = FaceTecSDK.f9398a.f9369s.get("ac_croo1");
        if (str4 != null) {
            f9988b = str4.equals("095b8251-1859-4077-bcd0-721ca94b0fe0");
        }
        String str5 = FaceTecSDK.f9398a.f9369s.get("ac_puw");
        if (str5 != null) {
            f9989c = str5.equals("guq975rb-5ras-vhj3-2nya-v4trvx3214bi");
        }
        String str6 = FaceTecSDK.f9398a.f9369s.get("ac_rcf");
        if (str6 != null) {
            f9994h = str6.equals("85c13fc9-c119-4729-8126-6005d67235c9");
        }
        String str7 = FaceTecSDK.f9398a.f9369s.get("ac_dm");
        if (str7 != null) {
            f9992f = str7.equals("419f584a-170c-414c-946a-d4b3d02b353e");
        }
        j = b("ac_chri", "f8956461-4b1c-49b0-805b-678a45e48e9a");
        f9993g = b("ac_ent", "008c70d6-0fe6-4f75-8d54-91da1c21522a");
    }

    private static boolean b(String str, String str2) {
        String str3 = FaceTecSDK.f9398a.f9369s.get(str);
        return str3 != null && str3.equals(str2);
    }
}
