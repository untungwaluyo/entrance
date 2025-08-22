package p;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import q8.C1634S;
import q8.C1646l;
import q8.C1649o;

public final class U0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21730a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f21731b;

    /* renamed from: c  reason: collision with root package name */
    public Object f21732c;

    /* renamed from: d  reason: collision with root package name */
    public Serializable f21733d;

    public U0() {
        this.f21730a = true;
    }

    public C1649o a() {
        return new C1649o(this.f21730a, this.f21731b, (String[]) this.f21732c, (String[]) this.f21733d);
    }

    public void b(String... strArr) {
        k.f(strArr, "cipherSuites");
        if (!this.f21730a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
            k.e(copyOf, "copyOf(...)");
            this.f21732c = (String[]) copyOf;
        } else {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
    }

    public void c(C1646l... lVarArr) {
        k.f(lVarArr, "cipherSuites");
        if (this.f21730a) {
            ArrayList arrayList = new ArrayList(lVarArr.length);
            for (C1646l lVar : lVarArr) {
                arrayList.add(lVar.f22573a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            b((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no cipher suites for cleartext connections");
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [java.lang.String[], java.io.Serializable] */
    public void d(String... strArr) {
        k.f(strArr, "tlsVersions");
        if (!this.f21730a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
            k.e(copyOf, "copyOf(...)");
            this.f21733d = (String[]) copyOf;
        } else {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
    }

    public void e(C1634S... sArr) {
        if (this.f21730a) {
            ArrayList arrayList = new ArrayList(sArr.length);
            for (C1634S s3 : sArr) {
                arrayList.add(s3.f22510a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        throw new IllegalArgumentException("no TLS versions for cleartext connections");
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.String[], java.io.Serializable] */
    public U0(C1649o oVar) {
        k.f(oVar, "connectionSpec");
        this.f21730a = oVar.f22587a;
        this.f21732c = oVar.f22589c;
        this.f21733d = oVar.f22590d;
        this.f21731b = oVar.f22588b;
    }
}
