package E1;

import java.io.File;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f910a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f911b;

    /* renamed from: c  reason: collision with root package name */
    public final File[] f912c;

    /* renamed from: d  reason: collision with root package name */
    public final File[] f913d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f914e;

    /* renamed from: f  reason: collision with root package name */
    public c f915f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f916g;

    public d(e eVar, String str) {
        this.f916g = eVar;
        this.f910a = str;
        int i6 = eVar.f923g;
        this.f911b = new long[i6];
        this.f912c = new File[i6];
        this.f913d = new File[i6];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i9 = 0; i9 < eVar.f923g; i9++) {
            sb.append(i9);
            File[] fileArr = this.f912c;
            String sb2 = sb.toString();
            File file = eVar.f917a;
            fileArr[i9] = new File(file, sb2);
            sb.append(".tmp");
            this.f913d[i9] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long append : this.f911b) {
            sb.append(' ');
            sb.append(append);
        }
        return sb.toString();
    }
}
