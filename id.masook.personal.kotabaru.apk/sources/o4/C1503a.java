package o4;

import l4.C1398a;
import l4.c;

/* renamed from: o4.a  reason: case insensitive filesystem */
public final class C1503a {

    /* renamed from: b  reason: collision with root package name */
    public static final c f21290b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final String f21291c = a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: d  reason: collision with root package name */
    public static final String f21292d = a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: e  reason: collision with root package name */
    public static final C1398a f21293e = new C1398a(3);

    /* renamed from: a  reason: collision with root package name */
    public final c f21294a;

    public C1503a(c cVar) {
        this.f21294a = cVar;
    }

    public static String a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            sb.append(str.charAt(i6));
            if (str2.length() > i6) {
                sb.append(str2.charAt(i6));
            }
        }
        return sb.toString();
    }
}
