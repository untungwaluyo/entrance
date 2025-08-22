package v8;

import E1.c;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import q8.C1621E;
import q8.C1628L;
import q8.C1657w;
import q8.C1658x;
import u8.i;
import u8.o;

public final class f implements C1657w {

    /* renamed from: a  reason: collision with root package name */
    public final o f23790a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f23791b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23792c;

    /* renamed from: d  reason: collision with root package name */
    public final c f23793d;

    /* renamed from: e  reason: collision with root package name */
    public final C1621E f23794e;

    /* renamed from: f  reason: collision with root package name */
    public final int f23795f;

    /* renamed from: g  reason: collision with root package name */
    public final int f23796g;

    /* renamed from: h  reason: collision with root package name */
    public final int f23797h;

    /* renamed from: i  reason: collision with root package name */
    public int f23798i;

    public f(o oVar, ArrayList arrayList, int i6, c cVar, C1621E e9, int i9, int i10, int i11) {
        k.f(oVar, "call");
        this.f23790a = oVar;
        this.f23791b = arrayList;
        this.f23792c = i6;
        this.f23793d = cVar;
        this.f23794e = e9;
        this.f23795f = i9;
        this.f23796g = i10;
        this.f23797h = i11;
    }

    public static f a(f fVar, int i6, c cVar, C1621E e9, int i9) {
        if ((i9 & 1) != 0) {
            i6 = fVar.f23792c;
        }
        int i10 = i6;
        if ((i9 & 2) != 0) {
            cVar = fVar.f23793d;
        }
        c cVar2 = cVar;
        if ((i9 & 4) != 0) {
            e9 = fVar.f23794e;
        }
        C1621E e10 = e9;
        int i11 = fVar.f23795f;
        int i12 = fVar.f23796g;
        int i13 = fVar.f23797h;
        fVar.getClass();
        k.f(e10, "request");
        return new f(fVar.f23790a, fVar.f23791b, i10, cVar2, e10, i11, i12, i13);
    }

    public final C1628L b(C1621E e9) {
        k.f(e9, "request");
        ArrayList arrayList = this.f23791b;
        int size = arrayList.size();
        int i6 = this.f23792c;
        if (i6 < size) {
            this.f23798i++;
            c cVar = this.f23793d;
            if (cVar != null) {
                if (!((i) cVar.f906b).d().d(e9.f22450a)) {
                    throw new IllegalStateException(("network interceptor " + arrayList.get(i6 - 1) + " must retain the same host and port").toString());
                } else if (this.f23798i != 1) {
                    throw new IllegalStateException(("network interceptor " + arrayList.get(i6 - 1) + " must call proceed() exactly once").toString());
                }
            }
            int i9 = i6 + 1;
            f a3 = a(this, i9, (c) null, e9, 58);
            C1658x xVar = (C1658x) arrayList.get(i6);
            C1628L intercept = xVar.intercept(a3);
            if (intercept == null) {
                throw new NullPointerException("interceptor " + xVar + " returned null");
            } else if (cVar == null || i9 >= arrayList.size() || a3.f23798i == 1) {
                return intercept;
            } else {
                throw new IllegalStateException(("network interceptor " + xVar + " must call proceed() exactly once").toString());
            }
        } else {
            throw new IllegalStateException("Check failed.");
        }
    }
}
