package c1;

import I7.u;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.Set;
import kotlin.jvm.internal.k;
import m1.f;

/* renamed from: c1.e  reason: case insensitive filesystem */
public final class C0436e {
    public static final C0436e j = new C0436e(x.f9057a, false, false, false);

    /* renamed from: a  reason: collision with root package name */
    public final x f9018a;

    /* renamed from: b  reason: collision with root package name */
    public final f f9019b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f9020c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f9021d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f9022e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f9023f;

    /* renamed from: g  reason: collision with root package name */
    public final long f9024g;

    /* renamed from: h  reason: collision with root package name */
    public final long f9025h;

    /* renamed from: i  reason: collision with root package name */
    public final Set f9026i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0436e(x xVar, boolean z9, boolean z10, boolean z11) {
        this(xVar, z9, false, z10, z11);
        k.f(xVar, "requiredNetworkType");
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT < 24 || !this.f9026i.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!C0436e.class.equals(obj.getClass())) {
            return false;
        }
        C0436e eVar = (C0436e) obj;
        if (this.f9020c == eVar.f9020c && this.f9021d == eVar.f9021d && this.f9022e == eVar.f9022e && this.f9023f == eVar.f9023f && this.f9024g == eVar.f9024g && this.f9025h == eVar.f9025h && k.a(this.f9019b.f20521a, eVar.f9019b.f20521a) && this.f9018a == eVar.f9018a) {
            return k.a(this.f9026i, eVar.f9026i);
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j5 = this.f9024g;
        long j9 = this.f9025h;
        int hashCode = (this.f9026i.hashCode() + (((((((((((((this.f9018a.hashCode() * 31) + (this.f9020c ? 1 : 0)) * 31) + (this.f9021d ? 1 : 0)) * 31) + (this.f9022e ? 1 : 0)) * 31) + (this.f9023f ? 1 : 0)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.f9019b.f20521a;
        if (networkRequest != null) {
            i6 = networkRequest.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f9018a + ", requiresCharging=" + this.f9020c + ", requiresDeviceIdle=" + this.f9021d + ", requiresBatteryNotLow=" + this.f9022e + ", requiresStorageNotLow=" + this.f9023f + ", contentTriggerUpdateDelayMillis=" + this.f9024g + ", contentTriggerMaxDelayMillis=" + this.f9025h + ", contentUriTriggers=" + this.f9026i + ", }";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0436e(x xVar, boolean z9, boolean z10, boolean z11, boolean z12) {
        this(xVar, z9, z10, z11, z12, -1, -1, u.f2838a);
        x xVar2 = xVar;
        k.f(xVar, "requiredNetworkType");
    }

    public C0436e(x xVar, boolean z9, boolean z10, boolean z11, boolean z12, long j5, long j9, Set<C0435d> set) {
        k.f(xVar, "requiredNetworkType");
        k.f(set, "contentUriTriggers");
        this.f9019b = new f((NetworkRequest) null);
        this.f9018a = xVar;
        this.f9020c = z9;
        this.f9021d = z10;
        this.f9022e = z11;
        this.f9023f = z12;
        this.f9024g = j5;
        this.f9025h = j9;
        this.f9026i = set;
    }

    public C0436e(f fVar, x xVar, boolean z9, boolean z10, boolean z11, boolean z12, long j5, long j9, Set set) {
        k.f(fVar, "requiredNetworkRequestCompat");
        k.f(xVar, "requiredNetworkType");
        k.f(set, "contentUriTriggers");
        this.f9019b = fVar;
        this.f9018a = xVar;
        this.f9020c = z9;
        this.f9021d = z10;
        this.f9022e = z11;
        this.f9023f = z12;
        this.f9024g = j5;
        this.f9025h = j9;
        this.f9026i = set;
    }

    public C0436e(C0436e eVar) {
        k.f(eVar, "other");
        this.f9020c = eVar.f9020c;
        this.f9021d = eVar.f9021d;
        this.f9019b = eVar.f9019b;
        this.f9018a = eVar.f9018a;
        this.f9022e = eVar.f9022e;
        this.f9023f = eVar.f9023f;
        this.f9026i = eVar.f9026i;
        this.f9024g = eVar.f9024g;
        this.f9025h = eVar.f9025h;
    }
}
