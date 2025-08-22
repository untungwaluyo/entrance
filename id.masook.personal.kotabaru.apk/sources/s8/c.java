package s8;

import I8.G;
import I8.y;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.jvm.internal.k;
import r8.C1681c;
import r8.C1683e;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f23282a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f23283b = new long[2];

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f23284c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f23285d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public boolean f23286e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f23287f;

    /* renamed from: g  reason: collision with root package name */
    public E1.c f23288g;

    /* renamed from: h  reason: collision with root package name */
    public int f23289h;

    /* renamed from: i  reason: collision with root package name */
    public long f23290i;
    public final /* synthetic */ g j;

    public c(g gVar, String str) {
        k.f(str, "key");
        this.j = gVar;
        this.f23282a = str;
        gVar.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i6 = 0; i6 < 2; i6++) {
            sb.append(i6);
            ArrayList arrayList = this.f23284c;
            y yVar = this.j.f23302a;
            String sb2 = sb.toString();
            k.e(sb2, "toString(...)");
            arrayList.add(yVar.e(sb2));
            sb.append(".tmp");
            ArrayList arrayList2 = this.f23285d;
            y yVar2 = this.j.f23302a;
            String sb3 = sb.toString();
            k.e(sb3, "toString(...)");
            arrayList2.add(yVar2.e(sb3));
            sb.setLength(length);
        }
    }

    public final d a() {
        TimeZone timeZone = C1683e.f22887a;
        if (!this.f23286e) {
            return null;
        }
        g gVar = this.j;
        if (!gVar.f23312l && (this.f23288g != null || this.f23287f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.f23283b.clone();
        int i6 = 0;
        while (i6 < 2) {
            try {
                G u9 = gVar.f23303b.u((y) this.f23284c.get(i6));
                if (!gVar.f23312l) {
                    this.f23289h++;
                    u9 = new C1733b(u9, gVar, this);
                }
                arrayList.add(u9);
                i6++;
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1681c.b((G) it.next());
                }
                try {
                    gVar.y(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }
        return new d(this.j, this.f23282a, this.f23290i, arrayList, jArr);
    }
}
