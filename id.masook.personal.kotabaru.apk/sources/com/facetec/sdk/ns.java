package com.facetec.sdk;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

public final class ns {

    /* renamed from: b  reason: collision with root package name */
    public static final ns f12048b = new a(false).e();

    /* renamed from: e  reason: collision with root package name */
    public static final ns f12049e;

    /* renamed from: f  reason: collision with root package name */
    private static final nt[] f12050f;
    private static final nt[] j;

    /* renamed from: a  reason: collision with root package name */
    final boolean f12051a;

    /* renamed from: c  reason: collision with root package name */
    final String[] f12052c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f12053d;

    /* renamed from: i  reason: collision with root package name */
    final String[] f12054i;

    static {
        nt ntVar = nt.f12073o;
        nt ntVar2 = nt.f12076s;
        nt ntVar3 = nt.f12074p;
        nt ntVar4 = nt.f12077t;
        nt ntVar5 = nt.f12075q;
        nt ntVar6 = nt.f12067h;
        nt ntVar7 = nt.f12072n;
        nt ntVar8 = nt.f12068i;
        nt ntVar9 = nt.f12069k;
        nt ntVar10 = nt.f12070l;
        nt ntVar11 = nt.f12071m;
        nt[] ntVarArr = {ntVar, ntVar2, ntVar3, ntVar4, ntVar5, ntVar6, ntVar7, ntVar8, ntVar9, ntVar10, ntVar11};
        f12050f = ntVarArr;
        nt[] ntVarArr2 = {ntVar, ntVar2, ntVar3, ntVar4, ntVar5, ntVar6, ntVar7, ntVar8, ntVar9, ntVar10, ntVar11, nt.f12066g, nt.j, nt.f12062c, nt.f12065f, nt.f12060a, nt.f12061b, nt.f12063d};
        j = ntVarArr2;
        a d9 = new a(true).d(ntVarArr);
        ot otVar = ot.TLS_1_3;
        ot otVar2 = ot.TLS_1_2;
        d9.c(otVar, otVar2).c().e();
        a d10 = new a(true).d(ntVarArr2);
        ot otVar3 = ot.TLS_1_0;
        f12049e = d10.c(otVar, otVar2, ot.TLS_1_1, otVar3).c().e();
        new a(true).d(ntVarArr2).c(otVar3).c().e();
    }

    public ns(a aVar) {
        this.f12053d = aVar.f12058d;
        this.f12052c = aVar.f12057c;
        this.f12054i = aVar.f12056a;
        this.f12051a = aVar.f12059e;
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f12053d) {
            return false;
        }
        String[] strArr = this.f12054i;
        if (strArr != null && !or.e(or.f12342f, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f12052c;
        if (strArr2 == null || or.e(nt.f12064e, strArr2, sSLSocket.getEnabledCipherSuites())) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        return this.f12051a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ns)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ns nsVar = (ns) obj;
        boolean z9 = this.f12053d;
        if (z9 != nsVar.f12053d) {
            return false;
        }
        if (!z9 || (Arrays.equals(this.f12052c, nsVar.f12052c) && Arrays.equals(this.f12054i, nsVar.f12054i) && this.f12051a == nsVar.f12051a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f12053d) {
            return ((((Arrays.hashCode(this.f12052c) + 527) * 31) + Arrays.hashCode(this.f12054i)) * 31) + (this.f12051a ^ true ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        String str;
        List<nt> list;
        if (!this.f12053d) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f12052c;
        String str2 = "[all enabled]";
        List<ot> list2 = null;
        if (strArr != null) {
            if (strArr != null) {
                list = nt.b(strArr);
            } else {
                list = null;
            }
            str = list.toString();
        } else {
            str = str2;
        }
        String[] strArr2 = this.f12054i;
        if (strArr2 != null) {
            if (strArr2 != null) {
                list2 = ot.e(strArr2);
            }
            str2 = list2.toString();
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(str);
        sb.append(", tlsVersions=");
        sb.append(str2);
        sb.append(", supportsTlsExtensions=");
        sb.append(this.f12051a);
        sb.append(")");
        return sb.toString();
    }

    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        public static int f12055b;
        public static int j;

        /* renamed from: a  reason: collision with root package name */
        String[] f12056a;

        /* renamed from: c  reason: collision with root package name */
        String[] f12057c;

        /* renamed from: d  reason: collision with root package name */
        boolean f12058d;

        /* renamed from: e  reason: collision with root package name */
        boolean f12059e;

        public a(boolean z9) {
            this.f12058d = z9;
        }

        public final a c(String... strArr) {
            if (!this.f12058d) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12057c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public final a d(nt... ntVarArr) {
            if (this.f12058d) {
                String[] strArr = new String[ntVarArr.length];
                for (int i6 = 0; i6 < ntVarArr.length; i6++) {
                    strArr[i6] = ntVarArr[i6].f12078r;
                }
                return c(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final a e(String... strArr) {
            if (!this.f12058d) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12056a = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public a(ns nsVar) {
            this.f12058d = nsVar.f12053d;
            this.f12057c = nsVar.f12052c;
            this.f12056a = nsVar.f12054i;
            this.f12059e = nsVar.f12051a;
        }

        public final a c(ot... otVarArr) {
            if (this.f12058d) {
                String[] strArr = new String[otVarArr.length];
                for (int i6 = 0; i6 < otVarArr.length; i6++) {
                    strArr[i6] = otVarArr[i6].f12367e;
                }
                return e(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public final ns e() {
            return new ns(this);
        }

        public static int d() {
            int i6 = f12055b;
            int i9 = i6 % 9962428;
            f12055b = i6 + 1;
            if (i9 != 0) {
                return j;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            j = uptimeMillis;
            return uptimeMillis;
        }

        public final a c() {
            if (this.f12058d) {
                this.f12059e = true;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
    }
}
