package q8;

import A6.f;
import H7.j;
import I7.o;
import V7.a;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: q8.s  reason: case insensitive filesystem */
public final class C1653s {

    /* renamed from: a  reason: collision with root package name */
    public final C1634S f22609a;

    /* renamed from: b  reason: collision with root package name */
    public final C1646l f22610b;

    /* renamed from: c  reason: collision with root package name */
    public final List f22611c;

    /* renamed from: d  reason: collision with root package name */
    public final j f22612d;

    public C1653s(C1634S s3, C1646l lVar, List list, a aVar) {
        this.f22609a = s3;
        this.f22610b = lVar;
        this.f22611c = list;
        this.f22612d = new j(new f(aVar, 22));
    }

    public final List a() {
        return (List) this.f22612d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1653s) {
            C1653s sVar = (C1653s) obj;
            if (sVar.f22609a != this.f22609a || !k.a(sVar.f22610b, this.f22610b) || !k.a(sVar.a(), a()) || !k.a(sVar.f22611c, this.f22611c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f22610b.hashCode();
        int hashCode2 = a().hashCode();
        return this.f22611c.hashCode() + ((hashCode2 + ((hashCode + ((this.f22609a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        List<Certificate> a3 = a();
        ArrayList arrayList = new ArrayList(o.L(a3));
        for (Certificate certificate : a3) {
            if (certificate instanceof X509Certificate) {
                str2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                str2 = certificate.getType();
                k.e(str2, "getType(...)");
            }
            arrayList.add(str2);
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f22609a);
        sb.append(" cipherSuite=");
        sb.append(this.f22610b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f22611c;
        ArrayList arrayList2 = new ArrayList(o.L(list));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                str = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                str = certificate2.getType();
                k.e(str, "getType(...)");
            }
            arrayList2.add(str);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
