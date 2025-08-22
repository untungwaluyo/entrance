package q8;

import K7.a;
import V3.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;
import p.U0;
import r8.C1681c;

/* renamed from: q8.o  reason: case insensitive filesystem */
public final class C1649o {

    /* renamed from: e  reason: collision with root package name */
    public static final List f22582e;

    /* renamed from: f  reason: collision with root package name */
    public static final List f22583f;

    /* renamed from: g  reason: collision with root package name */
    public static final C1649o f22584g;

    /* renamed from: h  reason: collision with root package name */
    public static final C1649o f22585h;

    /* renamed from: i  reason: collision with root package name */
    public static final C1649o f22586i = new C1649o(false, false, (String[]) null, (String[]) null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22587a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f22588b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f22589c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f22590d;

    static {
        C1646l lVar = C1646l.f22570r;
        C1646l lVar2 = C1646l.f22571s;
        C1646l lVar3 = C1646l.f22572t;
        C1646l lVar4 = C1646l.f22564l;
        C1646l lVar5 = C1646l.f22566n;
        C1646l lVar6 = C1646l.f22565m;
        C1646l lVar7 = C1646l.f22567o;
        C1646l lVar8 = C1646l.f22569q;
        C1646l lVar9 = C1646l.f22568p;
        List G9 = b.G(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9);
        f22582e = G9;
        List G10 = b.G(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, C1646l.j, C1646l.f22563k, C1646l.f22561h, C1646l.f22562i, C1646l.f22559f, C1646l.f22560g, C1646l.f22558e);
        f22583f = G10;
        U0 u02 = new U0();
        C1646l[] lVarArr = (C1646l[]) G9.toArray(new C1646l[0]);
        u02.c((C1646l[]) Arrays.copyOf(lVarArr, lVarArr.length));
        C1634S s3 = C1634S.TLS_1_3;
        C1634S s9 = C1634S.TLS_1_2;
        u02.e(s3, s9);
        if (u02.f21730a) {
            u02.f21731b = true;
            u02.a();
            U0 u03 = new U0();
            C1646l[] lVarArr2 = (C1646l[]) G10.toArray(new C1646l[0]);
            u03.c((C1646l[]) Arrays.copyOf(lVarArr2, lVarArr2.length));
            u03.e(s3, s9);
            if (u03.f21730a) {
                u03.f21731b = true;
                f22584g = u03.a();
                U0 u04 = new U0();
                C1646l[] lVarArr3 = (C1646l[]) G10.toArray(new C1646l[0]);
                u04.c((C1646l[]) Arrays.copyOf(lVarArr3, lVarArr3.length));
                u04.e(s3, s9, C1634S.TLS_1_1, C1634S.TLS_1_0);
                if (u04.f21730a) {
                    u04.f21731b = true;
                    f22585h = u04.a();
                    return;
                }
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        throw new IllegalArgumentException("no TLS extensions for cleartext connections");
    }

    public C1649o(boolean z9, boolean z10, String[] strArr, String[] strArr2) {
        this.f22587a = z9;
        this.f22588b = z10;
        this.f22589c = strArr;
        this.f22590d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z9) {
        String[] strArr;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        k.c(enabledCipherSuites);
        String[] strArr2 = this.f22589c;
        if (strArr2 != null) {
            enabledCipherSuites = C1681c.k(C1646l.f22556c, strArr2, enabledCipherSuites);
        }
        String[] strArr3 = this.f22590d;
        if (strArr3 != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            k.e(enabledProtocols, "getEnabledProtocols(...)");
            strArr = C1681c.k(a.f3607b, enabledProtocols, strArr3);
        } else {
            strArr = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        k.c(supportedCipherSuites);
        C1645k kVar = C1646l.f22556c;
        byte[] bArr = C1681c.f22883a;
        int length = supportedCipherSuites.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                i6 = -1;
                break;
            } else if (kVar.compare(supportedCipherSuites[i6], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i6++;
            }
        }
        if (z9 && i6 != -1) {
            String str = supportedCipherSuites[i6];
            k.e(str, "get(...)");
            k.f(enabledCipherSuites, "<this>");
            Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            k.e(copyOf, "copyOf(...)");
            enabledCipherSuites = (String[]) copyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        U0 u02 = new U0(this);
        u02.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        u02.d((String[]) Arrays.copyOf(strArr, strArr.length));
        C1649o a3 = u02.a();
        if (a3.c() != null) {
            sSLSocket.setEnabledProtocols(a3.f22590d);
        }
        if (a3.b() != null) {
            sSLSocket.setEnabledCipherSuites(a3.f22589c);
        }
    }

    public final ArrayList b() {
        String[] strArr = this.f22589c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String c9 : strArr) {
            arrayList.add(C1646l.f22555b.c(c9));
        }
        return arrayList;
    }

    public final ArrayList c() {
        String[] strArr = this.f22590d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String d9 : strArr) {
            C1634S.f22503b.getClass();
            arrayList.add(C1651q.d(d9));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1649o)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1649o oVar = (C1649o) obj;
        boolean z9 = oVar.f22587a;
        boolean z10 = this.f22587a;
        if (z10 != z9) {
            return false;
        }
        if (!z10 || (Arrays.equals(this.f22589c, oVar.f22589c) && Arrays.equals(this.f22590d, oVar.f22590d) && this.f22588b == oVar.f22588b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        if (!this.f22587a) {
            return 17;
        }
        int i9 = 0;
        String[] strArr = this.f22589c;
        if (strArr != null) {
            i6 = Arrays.hashCode(strArr);
        } else {
            i6 = 0;
        }
        int i10 = (527 + i6) * 31;
        String[] strArr2 = this.f22590d;
        if (strArr2 != null) {
            i9 = Arrays.hashCode(strArr2);
        }
        return ((i10 + i9) * 31) + (this.f22588b ^ true ? 1 : 0);
    }

    public final String toString() {
        if (!this.f22587a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(b(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f22588b + ')';
    }
}
