package G1;

import N1.C0146c;
import N1.h;
import N1.m;
import N1.q;
import N1.r;
import c2.b;
import java.io.File;
import q8.C1619C;

public final class c implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1392a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1393b;

    public /* synthetic */ c(Object obj, int i6) {
        this.f1392a = i6;
        this.f1393b = obj;
    }

    public final boolean a(Object obj) {
        switch (this.f1392a) {
            case 0:
                h hVar = (h) obj;
                return true;
            case 1:
                byte[] bArr = (byte[]) obj;
                return true;
            case 2:
                return obj.toString().startsWith("data:image");
            default:
                File file = (File) obj;
                return true;
        }
    }

    public final q b(Object obj, int i6, int i9, H1.h hVar) {
        switch (this.f1392a) {
            case 0:
                h hVar2 = (h) obj;
                return new q(hVar2, new a((C1619C) this.f1393b, hVar2));
            case 1:
                byte[] bArr = (byte[]) obj;
                return new q(new b(bArr), new m(bArr, (C0146c) this.f1393b, 1));
            case 2:
                return new q(new b(obj), new I1.b(1, obj.toString(), (C0146c) this.f1393b));
            default:
                File file = (File) obj;
                return new q(new b(file), new I1.b(2, file, (C0146c) this.f1393b));
        }
    }
}
