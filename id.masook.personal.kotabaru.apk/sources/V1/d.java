package V1;

import E2.r;
import H1.h;
import J1.z;
import Q1.C;
import U1.c;
import U1.g;
import d2.b;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

public final class d implements a {

    /* renamed from: b  reason: collision with root package name */
    public static final d f5901b = new d(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5902a;

    public /* synthetic */ d(int i6) {
        this.f5902a = i6;
    }

    public final z n(z zVar, h hVar) {
        r rVar;
        byte[] bArr;
        switch (this.f5902a) {
            case 0:
                return zVar;
            default:
                ByteBuffer asReadOnlyBuffer = ((g) ((c) zVar.get()).f5531a.f5530b).f5548a.f1112d.asReadOnlyBuffer();
                AtomicReference atomicReference = b.f15653a;
                if (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) {
                    rVar = null;
                } else {
                    rVar = new r(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
                }
                if (rVar != null && rVar.f989a == 0 && rVar.f990b == ((byte[]) rVar.f991c).length) {
                    bArr = asReadOnlyBuffer.array();
                } else {
                    ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
                    ByteBuffer byteBuffer = (ByteBuffer) asReadOnlyBuffer2.position(0);
                    asReadOnlyBuffer2.get(bArr2);
                    bArr = bArr2;
                }
                return new C(bArr);
        }
    }
}
