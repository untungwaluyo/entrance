package w2;

import A1.c;
import com.facebook.stetho.server.http.HttpStatus;

/* renamed from: w2.a  reason: case insensitive filesystem */
public final class C1825a {

    /* renamed from: f  reason: collision with root package name */
    public static final C1825a f23884f = new C1825a(10485760, HttpStatus.HTTP_OK, 10000, 604800000, 81920);

    /* renamed from: a  reason: collision with root package name */
    public final long f23885a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23886b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23887c;

    /* renamed from: d  reason: collision with root package name */
    public final long f23888d;

    /* renamed from: e  reason: collision with root package name */
    public final int f23889e;

    public C1825a(long j, int i6, int i9, long j5, int i10) {
        this.f23885a = j;
        this.f23886b = i6;
        this.f23887c = i9;
        this.f23888d = j5;
        this.f23889e = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1825a)) {
            return false;
        }
        C1825a aVar = (C1825a) obj;
        if (this.f23885a == aVar.f23885a && this.f23886b == aVar.f23886b && this.f23887c == aVar.f23887c && this.f23888d == aVar.f23888d && this.f23889e == aVar.f23889e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f23885a;
        long j5 = this.f23888d;
        return this.f23889e ^ ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f23886b) * 1000003) ^ this.f23887c) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f23885a);
        sb.append(", loadBatchSize=");
        sb.append(this.f23886b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f23887c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f23888d);
        sb.append(", maxBlobByteSizePerRow=");
        return c.l(sb, this.f23889e, "}");
    }
}
