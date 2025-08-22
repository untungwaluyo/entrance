package n2;

import com.bumptech.glide.d;
import com.facebook.stetho.common.Utf8Charset;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import m2.C1408c;
import p2.j;

/* renamed from: n2.a  reason: case insensitive filesystem */
public final class C1440a implements j {

    /* renamed from: c  reason: collision with root package name */
    public static final String f20786c;

    /* renamed from: d  reason: collision with root package name */
    public static final Set f20787d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1408c[]{new C1408c("proto"), new C1408c("json")})));

    /* renamed from: e  reason: collision with root package name */
    public static final C1440a f20788e;

    /* renamed from: f  reason: collision with root package name */
    public static final C1440a f20789f;

    /* renamed from: a  reason: collision with root package name */
    public final String f20790a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20791b;

    static {
        String v9 = d.v("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f20786c = v9;
        String v10 = d.v("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String v11 = d.v("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f20788e = new C1440a(v9, (String) null);
        f20789f = new C1440a(v10, v11);
    }

    public C1440a(String str, String str2) {
        this.f20790a = str;
        this.f20791b = str2;
    }

    public static C1440a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName(Utf8Charset.NAME));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new C1440a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }
}
