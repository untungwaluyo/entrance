package k8;

import android.text.TextUtils;
import b3.C;
import g6.V;
import java.util.HashMap;
import n0.l;
import n0.s;
import p4.C1588c;

public final class u implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20308a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20309b;

    public /* synthetic */ u(String str, int i6) {
        this.f20308a = i6;
        this.f20309b = str;
    }

    public static void b(V v9, C1588c cVar) {
        c(v9, "X-CRASHLYTICS-GOOGLE-APP-ID", cVar.f22196a);
        c(v9, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(v9, "X-CRASHLYTICS-API-CLIENT-VERSION", "19.4.4");
        c(v9, "Accept", "application/json");
        c(v9, "X-CRASHLYTICS-DEVICE-MODEL", cVar.f22197b);
        c(v9, "X-CRASHLYTICS-OS-BUILD-VERSION", cVar.f22198c);
        c(v9, "X-CRASHLYTICS-OS-DISPLAY-VERSION", cVar.f22199d);
        c(v9, "X-CRASHLYTICS-INSTALLATION-ID", cVar.f22200e.c().f16934a);
    }

    public static void c(V v9, String str, String str2) {
        if (str2 != null) {
            ((HashMap) v9.f16484d).put(str, str2);
        }
    }

    public static HashMap d(C1588c cVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", cVar.f22203h);
        hashMap.put("display_version", cVar.f22202g);
        hashMap.put("source", Integer.toString(cVar.f22204i));
        String str = cVar.f22201f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public boolean e(CharSequence charSequence, int i6, int i9, s sVar) {
        if (!TextUtils.equals(charSequence.subSequence(i6, i9), this.f20309b)) {
            return true;
        }
        sVar.f20778c = (sVar.f20778c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f20308a) {
            case 0:
                return "<" + this.f20309b + '>';
            default:
                return super.toString();
        }
    }

    public u(String str, C c9) {
        this.f20308a = 2;
        if (str != null) {
            this.f20309b = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }

    public Object a() {
        return this;
    }
}
