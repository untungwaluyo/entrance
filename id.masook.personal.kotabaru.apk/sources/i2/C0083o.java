package I2;

import Q8.C0157a;
import Q8.C0158b;
import Q8.C0159c;
import Q8.C0161e;
import Q8.C0162f;
import Q8.C0163g;
import Q8.C0164h;
import Q8.i;
import Q8.r;
import Q8.v;
import Q8.w;
import Q8.x;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeFieldType;

/* renamed from: I2.o  reason: case insensitive filesystem */
public final class C0083o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2537a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f2538b;

    /* renamed from: c  reason: collision with root package name */
    public Object f2539c;

    public /* synthetic */ C0083o(Object obj) {
        this.f2537a = 0;
        this.f2539c = obj;
        this.f2538b = new ArrayList();
    }

    public static void n(Appendable appendable, int i6) {
        while (true) {
            i6--;
            if (i6 >= 0) {
                appendable.append(65533);
            } else {
                return;
            }
        }
    }

    public static boolean o(int i6, String str, String str2) {
        int length = str2.length();
        if (str.length() - i6 < length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            if (str.charAt(i6 + i9) != str2.charAt(i9)) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(int i6, String str, String str2) {
        char upperCase;
        char upperCase2;
        int length = str2.length();
        if (str.length() - i6 < length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            char charAt = str.charAt(i6 + i9);
            char charAt2 = str2.charAt(i9);
            if (charAt != charAt2 && (upperCase = Character.toUpperCase(charAt)) != (upperCase2 = Character.toUpperCase(charAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    public void a(Object obj, String str) {
        this.f2538b.add(j.g(str, "=", String.valueOf(obj)));
    }

    public void b(C0157a aVar) {
        if (aVar != null) {
            d(aVar.f4892a, aVar.f4893b);
            return;
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public void c(w[] wVarArr) {
        int length = wVarArr.length;
        int i6 = 0;
        if (length == 1) {
            w wVar = wVarArr[0];
            if (wVar != null) {
                d((x) null, r.a(wVar));
                return;
            }
            throw new IllegalArgumentException("No parser supplied");
        }
        v[] vVarArr = new v[length];
        while (i6 < length - 1) {
            v a3 = r.a(wVarArr[i6]);
            vVarArr[i6] = a3;
            if (a3 != null) {
                i6++;
            } else {
                throw new IllegalArgumentException("Incomplete parser array");
            }
        }
        vVarArr[i6] = r.a(wVarArr[i6]);
        d((x) null, new C0162f(vVarArr));
    }

    public void d(x xVar, v vVar) {
        this.f2539c = null;
        ArrayList arrayList = this.f2538b;
        arrayList.add(xVar);
        arrayList.add(vVar);
    }

    public void e(Object obj) {
        this.f2539c = null;
        ArrayList arrayList = this.f2538b;
        arrayList.add(obj);
        arrayList.add(obj);
    }

    public void f(DateTimeFieldType dateTimeFieldType, int i6, int i9) {
        if (dateTimeFieldType != null) {
            if (i9 < i6) {
                i9 = i6;
            }
            if (i6 < 0 || i9 <= 0) {
                throw new IllegalArgumentException();
            } else if (i6 <= 1) {
                e(new C0163g(dateTimeFieldType, i9, false));
            } else {
                e(new C0164h(dateTimeFieldType, i9, false, i6));
            }
        } else {
            throw new IllegalArgumentException("Field type must not be null");
        }
    }

    public void g(DateTimeFieldType dateTimeFieldType, int i6) {
        if (i6 > 0) {
            e(new C0164h(dateTimeFieldType, i6, false, i6));
            return;
        }
        throw new IllegalArgumentException(j.e(i6, "Illegal number of digits: "));
    }

    public void h(DateTimeFieldType dateTimeFieldType, int i6, int i9) {
        if (i9 < i6) {
            i9 = i6;
        }
        if (i6 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        }
        e(new C0161e(dateTimeFieldType, i6, i9));
    }

    public void i(char c9) {
        e(new C0158b(c9));
    }

    public void j(String str) {
        int length = str.length();
        if (length == 0) {
            return;
        }
        if (length != 1) {
            e(new i(str));
        } else {
            e(new C0158b(str.charAt(0)));
        }
    }

    public void k(w wVar) {
        if (wVar != null) {
            d((x) null, new C0162f(new v[]{r.a(wVar), null}));
            return;
        }
        throw new IllegalArgumentException("No parser supplied");
    }

    public void l(DateTimeFieldType dateTimeFieldType, int i6, int i9) {
        if (i9 < i6) {
            i9 = i6;
        }
        if (i6 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        } else if (i6 <= 1) {
            e(new C0163g(dateTimeFieldType, i9, true));
        } else {
            e(new C0164h(dateTimeFieldType, i9, true, i6));
        }
    }

    public void m(DateTimeFieldType dateTimeFieldType) {
        e(new Q8.j(dateTimeFieldType, false));
    }

    public Object q() {
        Object obj = this.f2539c;
        if (obj == null) {
            ArrayList arrayList = this.f2538b;
            if (arrayList.size() == 2) {
                Object obj2 = arrayList.get(0);
                Object obj3 = arrayList.get(1);
                if (obj2 == null) {
                    obj = obj3;
                } else if (obj2 == obj3 || obj3 == null) {
                    obj = obj2;
                }
            }
            if (obj == null) {
                obj = new C0159c(arrayList);
            }
            this.f2539c = obj;
        }
        return obj;
    }

    public C0157a r() {
        x xVar;
        Object q5 = q();
        v vVar = null;
        if (!(q5 instanceof x) || ((q5 instanceof C0159c) && ((C0159c) q5).f4899a == null)) {
            xVar = null;
        } else {
            xVar = (x) q5;
        }
        if ((q5 instanceof v) && (!(q5 instanceof C0159c) || ((C0159c) q5).f4900b != null)) {
            vVar = (v) q5;
        }
        if (xVar != null || vVar != null) {
            return new C0157a(xVar, vVar);
        }
        throw new UnsupportedOperationException("Both printing and parsing not supported");
    }

    public w s() {
        Object q5 = q();
        if ((q5 instanceof v) && (!(q5 instanceof C0159c) || ((C0159c) q5).f4900b != null)) {
            return w.a((v) q5);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public String toString() {
        switch (this.f2537a) {
            case 0:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f2539c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = this.f2538b;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    sb.append((String) arrayList.get(i6));
                    if (i6 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0083o() {
        this.f2537a = 1;
        this.f2538b = new ArrayList();
    }
}
