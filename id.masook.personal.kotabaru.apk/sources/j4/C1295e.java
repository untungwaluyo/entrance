package j4;

import b3.C0334A;
import n4.C1444b;

/* renamed from: j4.e  reason: case insensitive filesystem */
public final class C1295e implements j {

    /* renamed from: c  reason: collision with root package name */
    public static final C0334A f19680c = new C0334A(24);

    /* renamed from: a  reason: collision with root package name */
    public final Object f19681a;

    /* renamed from: b  reason: collision with root package name */
    public Object f19682b;

    public C1295e(C1444b bVar) {
        this.f19681a = bVar;
        this.f19682b = f19680c;
    }

    public void a(i iVar, int i6) {
        int[] iArr = (int[]) this.f19682b;
        try {
            iVar.read((byte[]) this.f19681a, iArr[0], i6);
            iArr[0] = iArr[0] + i6;
        } finally {
            iVar.close();
        }
    }

    public C1295e(byte[] bArr, int[] iArr) {
        this.f19681a = bArr;
        this.f19682b = iArr;
    }
}
