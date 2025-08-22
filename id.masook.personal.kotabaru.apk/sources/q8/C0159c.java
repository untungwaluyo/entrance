package Q8;

import N8.a;
import O8.d;
import java.util.ArrayList;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* renamed from: Q8.c  reason: case insensitive filesystem */
public final class C0159c implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final x[] f4899a;

    /* renamed from: b  reason: collision with root package name */
    public final v[] f4900b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4901c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4902d;

    public C0159c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6 += 2) {
            Object obj = arrayList.get(i6);
            if (obj instanceof C0159c) {
                x[] xVarArr = ((C0159c) obj).f4899a;
                if (xVarArr != null) {
                    for (x add : xVarArr) {
                        arrayList2.add(add);
                    }
                }
            } else {
                arrayList2.add(obj);
            }
            Object obj2 = arrayList.get(i6 + 1);
            if (obj2 instanceof C0159c) {
                v[] vVarArr = ((C0159c) obj2).f4900b;
                if (vVarArr != null) {
                    for (v add2 : vVarArr) {
                        arrayList3.add(add2);
                    }
                }
            } else {
                arrayList3.add(obj2);
            }
        }
        if (arrayList2.contains((Object) null) || arrayList2.isEmpty()) {
            this.f4899a = null;
            this.f4901c = 0;
        } else {
            int size2 = arrayList2.size();
            this.f4899a = new x[size2];
            int i9 = 0;
            for (int i10 = 0; i10 < size2; i10++) {
                x xVar = (x) arrayList2.get(i10);
                i9 += xVar.c();
                this.f4899a[i10] = xVar;
            }
            this.f4901c = i9;
        }
        if (arrayList3.contains((Object) null) || arrayList3.isEmpty()) {
            this.f4900b = null;
            this.f4902d = 0;
            return;
        }
        int size3 = arrayList3.size();
        this.f4900b = new v[size3];
        int i11 = 0;
        for (int i12 = 0; i12 < size3; i12++) {
            v vVar = (v) arrayList3.get(i12);
            i11 += vVar.e();
            this.f4900b[i12] = vVar;
        }
        this.f4902d = i11;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        x[] xVarArr = this.f4899a;
        if (xVarArr != null) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            for (x a3 : xVarArr) {
                a3.a(sb, dVar, locale);
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        Locale locale2;
        x[] xVarArr = this.f4899a;
        if (xVarArr != null) {
            if (locale == null) {
                locale2 = Locale.getDefault();
            } else {
                locale2 = locale;
            }
            for (x b9 : xVarArr) {
                b9.b(appendable, j, aVar, i6, dateTimeZone, locale2);
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final int c() {
        return this.f4901c;
    }

    public final int d(q qVar, String str, int i6) {
        v[] vVarArr = this.f4900b;
        if (vVarArr != null) {
            int length = vVarArr.length;
            for (int i9 = 0; i9 < length && i6 >= 0; i9++) {
                i6 = vVarArr[i9].d(qVar, str, i6);
            }
            return i6;
        }
        throw new UnsupportedOperationException();
    }

    public final int e() {
        return this.f4902d;
    }
}
