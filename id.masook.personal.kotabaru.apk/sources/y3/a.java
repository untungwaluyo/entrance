package Y3;

import T3.b;
import T3.d;
import T3.f;
import T3.h;
import a.C0252a;
import b3.F0;
import java.util.Arrays;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final f f6497a;

    /* renamed from: b  reason: collision with root package name */
    public static final h f6498b;

    /* renamed from: c  reason: collision with root package name */
    public static final h f6499c;

    /* renamed from: d  reason: collision with root package name */
    public static final h f6500d;

    static {
        int i6 = f.f5461c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f6497a = f.i(15, objArr);
        b bVar = d.f5457b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        C0252a.h(7, objArr2);
        f6498b = d.g(7, objArr2);
        Object[] objArr3 = {"auto", "app", "am"};
        C0252a.h(3, objArr3);
        f6499c = d.g(3, objArr3);
        Object[] objArr4 = {"_r", "_dbg"};
        C0252a.h(2, objArr4);
        f6500d = d.g(2, objArr4);
        O3.b.f(4, "initialCapacity");
        String[] strArr = F0.f8085i;
        C0252a.h(15, strArr);
        Object[] copyOf = Arrays.copyOf(new Object[4], V3.b.k(4, 15));
        System.arraycopy(strArr, 0, copyOf, 0, 15);
        String[] strArr2 = F0.j;
        C0252a.h(15, strArr2);
        if (copyOf.length < 30) {
            copyOf = Arrays.copyOf(copyOf, V3.b.k(copyOf.length, 30));
        }
        System.arraycopy(strArr2, 0, copyOf, 15, 15);
        d.g(30, copyOf);
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        C0252a.h(2, objArr5);
        d.g(2, objArr5);
    }
}
