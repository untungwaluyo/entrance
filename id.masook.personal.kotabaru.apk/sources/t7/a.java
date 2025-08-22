package t7;

import E7.b;
import kotlin.jvm.internal.k;
import s7.C1724b;
import s7.C1726d;
import s7.C1728f;
import s7.C1729g;
import s7.C1731i;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final C1726d f23353a;

    /* renamed from: b  reason: collision with root package name */
    public final C1728f f23354b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23355c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23356d;

    /* renamed from: e  reason: collision with root package name */
    public final C1729g f23357e;

    /* renamed from: f  reason: collision with root package name */
    public final C1724b f23358f;

    /* renamed from: g  reason: collision with root package name */
    public final Integer f23359g;

    /* renamed from: h  reason: collision with root package name */
    public final C1731i f23360h;

    /* renamed from: i  reason: collision with root package name */
    public final C1731i f23361i;

    public a(C1726d dVar, C1728f fVar, int i6, int i9, C1729g gVar, C1724b bVar, Integer num, C1731i iVar, C1731i iVar2) {
        this.f23353a = dVar;
        this.f23354b = fVar;
        this.f23355c = i6;
        this.f23356d = i9;
        this.f23357e = gVar;
        this.f23358f = bVar;
        this.f23359g = num;
        this.f23360h = iVar;
        this.f23361i = iVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!k.a(this.f23353a, aVar.f23353a) || !k.a(this.f23354b, aVar.f23354b) || this.f23355c != aVar.f23355c || this.f23356d != aVar.f23356d || !k.a(this.f23357e, aVar.f23357e) || !k.a(this.f23358f, aVar.f23358f) || !k.a(this.f23359g, aVar.f23359g) || !k.a(this.f23360h, aVar.f23360h) || !k.a(this.f23361i, aVar.f23361i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        C1726d dVar = this.f23353a;
        if (dVar != null) {
            i6 = dVar.hashCode();
        } else {
            i6 = 0;
        }
        int i15 = i6 * 31;
        C1728f fVar = this.f23354b;
        if (fVar != null) {
            i9 = fVar.hashCode();
        } else {
            i9 = 0;
        }
        int i16 = (((((i15 + i9) * 31) + this.f23355c) * 31) + this.f23356d) * 31;
        C1729g gVar = this.f23357e;
        if (gVar != null) {
            i10 = gVar.hashCode();
        } else {
            i10 = 0;
        }
        int i17 = (i16 + i10) * 31;
        C1724b bVar = this.f23358f;
        if (bVar != null) {
            i11 = bVar.hashCode();
        } else {
            i11 = 0;
        }
        int i18 = (i17 + i11) * 31;
        Integer num = this.f23359g;
        if (num != null) {
            i12 = num.hashCode();
        } else {
            i12 = 0;
        }
        int i19 = (i18 + i12) * 31;
        C1731i iVar = this.f23360h;
        if (iVar != null) {
            i13 = iVar.hashCode();
        } else {
            i13 = 0;
        }
        int i20 = (i19 + i13) * 31;
        C1731i iVar2 = this.f23361i;
        if (iVar2 != null) {
            i14 = iVar2.hashCode();
        }
        return i20 + i14;
    }

    public final String toString() {
        return "CameraParameters" + b.f1035a + "flashMode:" + b.a(this.f23353a) + "focusMode:" + b.a(this.f23354b) + "jpegQuality:" + b.a(Integer.valueOf(this.f23355c)) + "exposureCompensation:" + b.a(Integer.valueOf(this.f23356d)) + "previewFpsRange:" + b.a(this.f23357e) + "antiBandingMode:" + b.a(this.f23358f) + "sensorSensitivity:" + b.a(this.f23359g) + "pictureResolution:" + b.a(this.f23360h) + "previewResolution:" + b.a(this.f23361i);
    }
}
