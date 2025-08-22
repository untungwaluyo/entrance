package S;

import com.microsoft.clarity.d.c;
import io.sentry.C1199e0;
import java.io.File;
import java.util.Comparator;
import k4.F;
import k4.r0;
import n4.C1443a;

public final /* synthetic */ class a implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5227a;

    public /* synthetic */ a(int i6) {
        this.f5227a = i6;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f5227a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b9 = bArr[i6];
                    byte b10 = bArr2[i6];
                    if (b9 != b10) {
                        return b9 - b10;
                    }
                }
                return 0;
            case 1:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 2:
                return ((F) ((r0) obj)).f19922a.compareTo(((F) ((r0) obj2)).f19922a);
            case 3:
                return c.a((com.microsoft.clarity.d.a) obj, (com.microsoft.clarity.d.a) obj2);
            case 4:
                return c.a((Long) obj, (Long) obj2);
            case 5:
                C1199e0 e0Var = (C1199e0) obj;
                C1199e0 e0Var2 = (C1199e0) obj2;
                if (e0Var == e0Var2) {
                    return 0;
                }
                int a3 = e0Var.u().compareTo(e0Var2.u());
                if (a3 != 0) {
                    return a3;
                }
                return e0Var.k().f19543b.toString().compareTo(e0Var2.k().f19543b.toString());
            case 6:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case 7:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            default:
                String name = ((File) obj).getName();
                int i9 = C1443a.f20827f;
                return name.substring(0, i9).compareTo(((File) obj2).getName().substring(0, i9));
        }
    }
}
