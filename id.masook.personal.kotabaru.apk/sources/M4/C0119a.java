package M4;

import A1.c;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* renamed from: M4.a  reason: case insensitive filesystem */
public final class C0119a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4014a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4015b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4016c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4017d;

    /* renamed from: e  reason: collision with root package name */
    public final D f4018e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f4019f;

    public C0119a(String str, String str2, String str3, String str4, D d9, ArrayList arrayList) {
        k.f(str2, "versionName");
        k.f(str3, "appBuildVersion");
        this.f4014a = str;
        this.f4015b = str2;
        this.f4016c = str3;
        this.f4017d = str4;
        this.f4018e = d9;
        this.f4019f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0119a)) {
            return false;
        }
        C0119a aVar = (C0119a) obj;
        if (this.f4014a.equals(aVar.f4014a) && k.a(this.f4015b, aVar.f4015b) && k.a(this.f4016c, aVar.f4016c) && this.f4017d.equals(aVar.f4017d) && this.f4018e.equals(aVar.f4018e) && this.f4019f.equals(aVar.f4019f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int d9 = c.d(this.f4017d, c.d(this.f4016c, c.d(this.f4015b, this.f4014a.hashCode() * 31, 31), 31), 31);
        return this.f4019f.hashCode() + ((this.f4018e.hashCode() + d9) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f4014a + ", versionName=" + this.f4015b + ", appBuildVersion=" + this.f4016c + ", deviceManufacturer=" + this.f4017d + ", currentProcessDetails=" + this.f4018e + ", appProcessDetails=" + this.f4019f + ')';
    }
}
