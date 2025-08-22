package L7;

import V7.p;
import k8.w;
import k8.z;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3818a;

    public /* synthetic */ b(int i6) {
        this.f3818a = i6;
    }

    public final Object invoke(Object obj, Object obj2) {
        c cVar;
        Integer num;
        int i6;
        switch (this.f3818a) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                k.f(str, "acc");
                k.f(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            case 1:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                k.f(iVar, "acc");
                k.f(gVar2, "element");
                i r7 = iVar.r(gVar2.getKey());
                j jVar = j.f3822a;
                if (r7 == jVar) {
                    return gVar2;
                }
                e eVar = e.f3821a;
                f fVar = (f) r7.u(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, r7);
                } else {
                    i r9 = r7.r(eVar);
                    if (r9 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, r9));
                }
                return cVar;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                g gVar3 = (g) obj2;
                return bool;
            case 3:
                return ((i) obj).o((g) obj2);
            case 4:
                return ((i) obj).o((g) obj2);
            case 5:
                g gVar4 = (g) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                g gVar5 = (g) obj2;
                if (!(gVar5 instanceof w)) {
                    return obj;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = 1;
                }
                if (i6 == 0) {
                    return gVar5;
                }
                return Integer.valueOf(i6 + 1);
            case 7:
                w wVar = (w) obj;
                g gVar6 = (g) obj2;
                if (wVar != null) {
                    return wVar;
                }
                if (gVar6 instanceof w) {
                    return (w) gVar6;
                }
                return null;
            default:
                z zVar = (z) obj;
                g gVar7 = (g) obj2;
                if (gVar7 instanceof w) {
                    w wVar2 = (w) gVar7;
                    Object f9 = wVar2.f(zVar.f20317a);
                    int i9 = zVar.f20320d;
                    zVar.f20318b[i9] = f9;
                    zVar.f20320d = i9 + 1;
                    zVar.f20319c[i9] = wVar2;
                }
                return zVar;
        }
    }
}
