package M4;

import A1.c;
import kotlin.jvm.internal.k;

/* renamed from: M4.b  reason: case insensitive filesystem */
public final class C0120b {

    /* renamed from: a  reason: collision with root package name */
    public final String f4022a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4023b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4024c;

    /* renamed from: d  reason: collision with root package name */
    public final C0119a f4025d;

    public C0120b(String str, String str2, String str3, C0119a aVar) {
        k.f(str, "appId");
        this.f4022a = str;
        this.f4023b = str2;
        this.f4024c = str3;
        this.f4025d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0120b)) {
            return false;
        }
        C0120b bVar = (C0120b) obj;
        if (k.a(this.f4022a, bVar.f4022a) && this.f4023b.equals(bVar.f4023b) && this.f4024c.equals(bVar.f4024c) && this.f4025d.equals(bVar.f4025d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f4023b.hashCode();
        int d9 = c.d(this.f4024c, (((hashCode + (this.f4022a.hashCode() * 31)) * 31) + 47595001) * 31, 31);
        return this.f4025d.hashCode() + ((C.LOG_ENVIRONMENT_PROD.hashCode() + d9) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f4022a + ", deviceModel=" + this.f4023b + ", sessionSdkVersion=2.1.2, osVersion=" + this.f4024c + ", logEnvironment=" + C.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.f4025d + ')';
    }
}
