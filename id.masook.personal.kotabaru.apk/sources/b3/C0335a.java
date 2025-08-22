package b3;

import I2.D;
import java.util.Objects;
import u.e;

/* renamed from: b3.a  reason: case insensitive filesystem */
public final class C0335a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f8446b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f8447c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D f8448d;

    public C0335a(D d9, String str, long j, int i6) {
        this.f8445a = i6;
        switch (i6) {
            case 1:
                this.f8446b = str;
                this.f8447c = j;
                Objects.requireNonNull(d9);
                this.f8448d = d9;
                return;
            default:
                this.f8446b = str;
                this.f8447c = j;
                Objects.requireNonNull(d9);
                this.f8448d = d9;
                return;
        }
    }

    public final void run() {
        switch (this.f8445a) {
            case 0:
                D d9 = this.f8448d;
                d9.m();
                String str = this.f8446b;
                D.d(str);
                e eVar = d9.f8062d;
                boolean isEmpty = eVar.isEmpty();
                long j = this.f8447c;
                if (isEmpty) {
                    d9.f8063e = j;
                }
                Integer num = (Integer) eVar.get(str);
                if (num != null) {
                    eVar.put(str, Integer.valueOf(num.intValue() + 1));
                    return;
                } else if (eVar.f23408c >= 100) {
                    Y y8 = ((C0389s0) d9.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.j.a("Too many ads visible");
                    return;
                } else {
                    eVar.put(str, 1);
                    d9.f8061c.put(str, Long.valueOf(j));
                    return;
                }
            default:
                D d10 = this.f8448d;
                d10.m();
                String str2 = this.f8446b;
                D.d(str2);
                e eVar2 = d10.f8062d;
                Integer num2 = (Integer) eVar2.get(str2);
                C0389s0 s0Var = (C0389s0) d10.f2148b;
                if (num2 != null) {
                    C0343c1 c1Var = s0Var.f8742l;
                    C0389s0.k(c1Var);
                    Y0 s3 = c1Var.s(false);
                    int intValue = num2.intValue() - 1;
                    if (intValue == 0) {
                        eVar2.remove(str2);
                        e eVar3 = d10.f8061c;
                        Long l5 = (Long) eVar3.get(str2);
                        long j5 = this.f8447c;
                        Y y9 = s0Var.f8737f;
                        if (l5 == null) {
                            C0389s0.l(y9);
                            y9.f8421g.a("First ad unit exposure time was never set");
                        } else {
                            eVar3.remove(str2);
                            d10.r(str2, j5 - l5.longValue(), s3);
                        }
                        if (eVar2.isEmpty()) {
                            long j9 = d10.f8063e;
                            if (j9 == 0) {
                                C0389s0.l(y9);
                                y9.f8421g.a("First ad exposure time was never set");
                                return;
                            }
                            d10.q(j5 - j9, s3);
                            d10.f8063e = 0;
                            return;
                        }
                        return;
                    }
                    eVar2.put(str2, Integer.valueOf(intValue));
                    return;
                }
                Y y10 = s0Var.f8737f;
                C0389s0.l(y10);
                y10.f8421g.b(str2, "Call to endAdUnitExposure for unknown ad unit id");
                return;
        }
    }
}
