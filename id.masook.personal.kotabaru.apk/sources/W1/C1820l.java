package w1;

import android.graphics.Path;
import p1.h;
import p1.u;
import r1.c;
import r1.g;
import v1.C1782a;
import x1.b;

/* renamed from: w1.l  reason: case insensitive filesystem */
public final class C1820l implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f23857a;

    /* renamed from: b  reason: collision with root package name */
    public final Path.FillType f23858b;

    /* renamed from: c  reason: collision with root package name */
    public final String f23859c;

    /* renamed from: d  reason: collision with root package name */
    public final C1782a f23860d;

    /* renamed from: e  reason: collision with root package name */
    public final C1782a f23861e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f23862f;

    public C1820l(String str, boolean z9, Path.FillType fillType, C1782a aVar, C1782a aVar2, boolean z10) {
        this.f23859c = str;
        this.f23857a = z9;
        this.f23858b = fillType;
        this.f23860d = aVar;
        this.f23861e = aVar2;
        this.f23862f = z10;
    }

    public final c a(u uVar, h hVar, b bVar) {
        return new g(uVar, bVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f23857a + '}';
    }
}
