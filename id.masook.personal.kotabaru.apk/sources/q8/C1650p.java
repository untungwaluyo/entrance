package q8;

import A1.c;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import v8.b;

/* renamed from: q8.p  reason: case insensitive filesystem */
public final class C1650p {

    /* renamed from: k  reason: collision with root package name */
    public static final Pattern f22591k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: l  reason: collision with root package name */
    public static final Pattern f22592l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: m  reason: collision with root package name */
    public static final Pattern f22593m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: n  reason: collision with root package name */
    public static final Pattern f22594n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a  reason: collision with root package name */
    public final String f22595a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22596b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22597c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22598d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22599e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22600f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22601g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f22602h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f22603i;
    public final String j;

    public C1650p(long j5, String str, String str2, String str3, String str4, String str5, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f22595a = str;
        this.f22596b = str2;
        this.f22597c = j5;
        this.f22598d = str3;
        this.f22599e = str4;
        this.f22600f = z9;
        this.f22601g = z10;
        this.f22602h = z11;
        this.f22603i = z12;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1650p) {
            C1650p pVar = (C1650p) obj;
            if (!k.a(pVar.f22595a, this.f22595a) || !k.a(pVar.f22596b, this.f22596b) || pVar.f22597c != this.f22597c || !k.a(pVar.f22598d, this.f22598d) || !k.a(pVar.f22599e, this.f22599e) || pVar.f22600f != this.f22600f || pVar.f22601g != this.f22601g || pVar.f22602h != this.f22602h || pVar.f22603i != this.f22603i || !k.a(pVar.j, this.j)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int d9 = c.d(this.f22596b, c.d(this.f22595a, 527, 31), 31);
        long j5 = this.f22597c;
        int d10 = c.d(this.f22599e, c.d(this.f22598d, (d9 + ((int) (j5 ^ (j5 >>> 32)))) * 31, 31), 31);
        int i12 = 1237;
        if (this.f22600f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i13 = (d10 + i6) * 31;
        if (this.f22601g) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i14 = (i13 + i9) * 31;
        if (this.f22602h) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i15 = (i14 + i10) * 31;
        if (this.f22603i) {
            i12 = 1231;
        }
        int i16 = (i15 + i12) * 31;
        String str = this.j;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        return i16 + i11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f22595a);
        sb.append('=');
        sb.append(this.f22596b);
        if (this.f22602h) {
            long j5 = this.f22597c;
            if (j5 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String format = ((DateFormat) b.f23787a.get()).format(new Date(j5));
                k.e(format, "format(...)");
                sb.append(format);
            }
        }
        if (!this.f22603i) {
            sb.append("; domain=");
            sb.append(this.f22598d);
        }
        sb.append("; path=");
        sb.append(this.f22599e);
        if (this.f22600f) {
            sb.append("; secure");
        }
        if (this.f22601g) {
            sb.append("; httponly");
        }
        String str = this.j;
        if (str != null) {
            sb.append("; samesite=");
            sb.append(str);
        }
        String sb2 = sb.toString();
        k.e(sb2, "toString(...)");
        return sb2;
    }
}
