package v8;

import I8.B;
import a.C0252a;
import d8.k;
import q8.C1632P;
import q8.C1659y;

public final class g extends C1632P {

    /* renamed from: a  reason: collision with root package name */
    public final String f23799a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23800b;

    /* renamed from: c  reason: collision with root package name */
    public final B f23801c;

    public g(String str, long j, B b9) {
        this.f23799a = str;
        this.f23800b = j;
        this.f23801c = b9;
    }

    public final long contentLength() {
        return this.f23800b;
    }

    public final C1659y contentType() {
        String str = this.f23799a;
        if (str == null) {
            return null;
        }
        k kVar = C1659y.f22632e;
        return C0252a.v(str);
    }

    public final I8.k source() {
        return this.f23801c;
    }
}
