package S6;

import H7.r;
import L7.g;
import U8.a;
import V7.l;
import Y5.h;
import android.content.DialogInterface;
import b6.C0411c;
import c1.J;
import c8.f;
import e6.C0876c;
import id.masook.masookpersonal.ui.MainActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final /* synthetic */ class e implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5363a;

    public /* synthetic */ e(int i6) {
        this.f5363a = i6;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        switch (this.f5363a) {
            case 0:
                return ((C0411c) obj).f8897a;
            case 1:
                return ((C0411c) obj).f8898b;
            case 2:
                return ((C0411c) obj).f8899c;
            case 3:
                return ((C0876c) obj).f15885a;
            case 4:
                return ((C0876c) obj).f15886b;
            case 5:
                return ((C0876c) obj).f15887c;
            case 6:
                return ((h) obj).f6554a;
            case 7:
                return ((h) obj).f6555b;
            case 8:
                return ((h) obj).f6557d;
            case 9:
                return ((h) obj).f6556c;
            case 10:
                return ((h) obj).f6558e;
            case 11:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b9}, 1));
            case 12:
                f fVar = (f) obj;
                k.f(fVar, "it");
                return fVar.iterator();
            case 13:
                k.f(obj, "it");
                return f.f.f15924h.invoke();
            case 14:
                return obj;
            case 15:
                g gVar = (g) obj;
                if (gVar instanceof f8.r) {
                    return (f8.r) gVar;
                }
                return null;
            case 16:
                int i6 = MainActivity.f17631U;
                k.f((DialogInterface) obj, "it");
                return rVar;
            case 17:
                int i9 = MainActivity.f17631U;
                C1868e eVar = a.f5785a;
                Objects.toString(((J) ((List) obj).get(0)).f8982b);
                eVar.getClass();
                C1868e.g(new Object[0]);
                return rVar;
            case 18:
                int i10 = MainActivity.f17631U;
                C1868e eVar2 = a.f5785a;
                Objects.toString(((J) ((List) obj).get(0)).f8982b);
                eVar2.getClass();
                C1868e.g(new Object[0]);
                return rVar;
            case 19:
                return ((P5.e) obj).f4591b;
            case 20:
                return ((P5.e) obj).f4590a;
            case 21:
                return ((P5.e) obj).f4592c;
            case 22:
                return ((P5.f) obj).f4594b;
            case 23:
                return ((P5.f) obj).f4593a;
            case 24:
                return ((P5.f) obj).f4595c;
            case 25:
                return ((R5.g) obj).f5049a;
            case 26:
                return ((R5.g) obj).f5050b;
            case 27:
                return ((R5.h) obj).f5053b;
            case 28:
                return ((R5.h) obj).f5052a;
            default:
                return ((R5.h) obj).f5054c;
        }
    }
}
