package g7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import s7.C1725c;
import s7.C1727e;

/* renamed from: g7.a  reason: case insensitive filesystem */
public final class C1010a extends l implements V7.l {

    /* renamed from: i  reason: collision with root package name */
    public static final C1010a f16794i = new C1010a(1, 0);
    public static final C1010a j = new C1010a(1, 1);

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16795h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1010a(int i6, int i9) {
        super(i6);
        this.f16795h = i9;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        switch (this.f16795h) {
            case 0:
                k.g(str, "it");
                switch (str.hashCode()) {
                    case 3551:
                        if (str.equals("on")) {
                            return C1725c.f23237e;
                        }
                        break;
                    case 109935:
                        if (str.equals("off")) {
                            return C1725c.f23236d;
                        }
                        break;
                    case 3005871:
                        if (str.equals("auto")) {
                            return C1725c.f23234b;
                        }
                        break;
                    case 110547964:
                        if (str.equals("torch")) {
                            return C1725c.f23238f;
                        }
                        break;
                    case 1081542389:
                        if (str.equals("red-eye")) {
                            return C1725c.f23235c;
                        }
                        break;
                }
                return null;
            default:
                k.g(str, "it");
                switch (str.hashCode()) {
                    case -194628547:
                        if (str.equals("continuous-video")) {
                            return C1727e.f23242d;
                        }
                        break;
                    case 3005871:
                        if (str.equals("auto")) {
                            return C1727e.f23240b;
                        }
                        break;
                    case 3108534:
                        if (str.equals("edof")) {
                            return C1727e.f23243e;
                        }
                        break;
                    case 97445748:
                        if (str.equals("fixed")) {
                            return C1727e.f23244f;
                        }
                        break;
                    case 103652300:
                        if (str.equals("macro")) {
                            return C1727e.f23246h;
                        }
                        break;
                    case 173173288:
                        if (str.equals("infinity")) {
                            return C1727e.f23245g;
                        }
                        break;
                    case 910005312:
                        if (str.equals("continuous-picture")) {
                            return C1727e.f23241c;
                        }
                        break;
                }
                return null;
        }
    }
}
