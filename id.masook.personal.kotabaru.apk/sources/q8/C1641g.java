package q8;

import A1.c;
import O2.a;
import e8.C0879a;
import e8.C0881c;
import kotlin.jvm.internal.k;

/* renamed from: q8.g  reason: case insensitive filesystem */
public final class C1641g {

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ int f22539n = 0;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22540a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f22541b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22542c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22543d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22544e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22545f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22546g;

    /* renamed from: h  reason: collision with root package name */
    public final int f22547h;

    /* renamed from: i  reason: collision with root package name */
    public final int f22548i;
    public final boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f22549k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f22550l;

    /* renamed from: m  reason: collision with root package name */
    public String f22551m;

    static {
        int i6 = C0879a.f15903d;
        C0881c cVar = C0881c.SECONDS;
        long d9 = C0879a.d(a.m(Integer.MAX_VALUE, cVar), cVar);
        if (d9 < 0) {
            throw new IllegalArgumentException(c.h(d9, "maxStale < 0: ").toString());
        }
    }

    public C1641g(boolean z9, boolean z10, int i6, int i9, boolean z11, boolean z12, boolean z13, int i10, int i11, boolean z14, boolean z15, boolean z16, String str) {
        this.f22540a = z9;
        this.f22541b = z10;
        this.f22542c = i6;
        this.f22543d = i9;
        this.f22544e = z11;
        this.f22545f = z12;
        this.f22546g = z13;
        this.f22547h = i10;
        this.f22548i = i11;
        this.j = z14;
        this.f22549k = z15;
        this.f22550l = z16;
        this.f22551m = str;
    }

    public final String toString() {
        String str = this.f22551m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f22540a) {
            sb.append("no-cache, ");
        }
        if (this.f22541b) {
            sb.append("no-store, ");
        }
        int i6 = this.f22542c;
        if (i6 != -1) {
            sb.append("max-age=");
            sb.append(i6);
            sb.append(", ");
        }
        int i9 = this.f22543d;
        if (i9 != -1) {
            sb.append("s-maxage=");
            sb.append(i9);
            sb.append(", ");
        }
        if (this.f22544e) {
            sb.append("private, ");
        }
        if (this.f22545f) {
            sb.append("public, ");
        }
        if (this.f22546g) {
            sb.append("must-revalidate, ");
        }
        int i10 = this.f22547h;
        if (i10 != -1) {
            sb.append("max-stale=");
            sb.append(i10);
            sb.append(", ");
        }
        int i11 = this.f22548i;
        if (i11 != -1) {
            sb.append("min-fresh=");
            sb.append(i11);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.f22549k) {
            sb.append("no-transform, ");
        }
        if (this.f22550l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        k.e(sb.delete(sb.length() - 2, sb.length()), "delete(...)");
        String sb2 = sb.toString();
        this.f22551m = sb2;
        return sb2;
    }
}
