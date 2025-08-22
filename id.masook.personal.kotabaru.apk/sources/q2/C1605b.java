package q2;

import A1.c;
import android.content.Context;
import y2.C1869a;

/* renamed from: q2.b  reason: case insensitive filesystem */
public final class C1605b extends C1606c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f22322a;

    /* renamed from: b  reason: collision with root package name */
    public final C1869a f22323b;

    /* renamed from: c  reason: collision with root package name */
    public final C1869a f22324c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22325d;

    public C1605b(Context context, C1869a aVar, C1869a aVar2, String str) {
        if (context != null) {
            this.f22322a = context;
            if (aVar != null) {
                this.f22323b = aVar;
                if (aVar2 != null) {
                    this.f22324c = aVar2;
                    if (str != null) {
                        this.f22325d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1606c)) {
            return false;
        }
        C1606c cVar = (C1606c) obj;
        if (this.f22322a.equals(((C1605b) cVar).f22322a)) {
            C1605b bVar = (C1605b) cVar;
            if (!this.f22323b.equals(bVar.f22323b) || !this.f22324c.equals(bVar.f22324c) || !this.f22325d.equals(bVar.f22325d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f22322a.hashCode() ^ 1000003) * 1000003) ^ this.f22323b.hashCode()) * 1000003) ^ this.f22324c.hashCode()) * 1000003) ^ this.f22325d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f22322a);
        sb.append(", wallClock=");
        sb.append(this.f22323b);
        sb.append(", monotonicClock=");
        sb.append(this.f22324c);
        sb.append(", backendName=");
        return c.n(sb, this.f22325d, "}");
    }
}
