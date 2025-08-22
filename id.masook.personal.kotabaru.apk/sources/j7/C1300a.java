package j7;

import B7.b;
import D7.c;
import V7.l;
import com.google.android.gms.internal.measurement.C0540e2;
import k4.u0;
import kotlin.jvm.internal.k;
import s7.C1723a;
import s7.C1727e;

/* renamed from: j7.a  reason: case insensitive filesystem */
public final class C1300a implements C1301b {

    /* renamed from: a  reason: collision with root package name */
    public final l f19722a;

    /* renamed from: b  reason: collision with root package name */
    public final l f19723b;

    /* renamed from: c  reason: collision with root package name */
    public final l f19724c;

    /* renamed from: d  reason: collision with root package name */
    public final l f19725d;

    /* renamed from: e  reason: collision with root package name */
    public final l f19726e;

    /* renamed from: f  reason: collision with root package name */
    public final l f19727f;

    /* renamed from: g  reason: collision with root package name */
    public final l f19728g;

    /* renamed from: h  reason: collision with root package name */
    public final l f19729h;

    /* renamed from: i  reason: collision with root package name */
    public final l f19730i;
    public final l j;

    public C1300a(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, l lVar7, l lVar8, int i6) {
        l lVar9;
        l lVar10;
        l lVar11;
        l lVar12;
        l lVar13;
        l lVar14;
        l lVar15;
        int i9 = i6;
        if ((i9 & 1) != 0) {
            lVar9 = C0540e2.v();
        } else {
            lVar9 = lVar;
        }
        if ((i9 & 2) != 0) {
            lVar10 = new b(new l[]{new c(C1727e.f23241c, 1), new c(C1727e.f23240b, 1), new c(C1727e.f23244f, 1), new c(C1727e.f23245g, 1)}, 1);
        } else {
            lVar10 = lVar2;
        }
        c cVar = new c(90, 1);
        if ((i9 & 8) != 0) {
            lVar11 = new c(0, 1);
        } else {
            lVar11 = lVar3;
        }
        if ((i9 & 16) != 0) {
            lVar12 = null;
        } else {
            lVar12 = lVar4;
        }
        if ((i9 & 32) != 0) {
            D7.b bVar = D7.b.f664k;
            lVar13 = new b(new l[]{u0.e(bVar, D7.b.j), u0.e(bVar, D7.b.f663i)}, 1);
        } else {
            lVar13 = lVar5;
        }
        b bVar2 = new b(new l[]{new c(C1723a.f23229b, 1), new c(C1723a.f23230c, 1), new c(C1723a.f23231d, 1), new c(C1723a.f23232e, 1)}, 1);
        if ((i9 & 128) != 0) {
            lVar14 = null;
        } else {
            lVar14 = lVar6;
        }
        int i10 = i9 & 256;
        l lVar16 = D7.b.f665l;
        if (i10 != 0) {
            lVar15 = lVar16;
        } else {
            lVar15 = lVar7;
        }
        lVar16 = (i9 & 512) == 0 ? lVar8 : lVar16;
        k.g(lVar9, "flashMode");
        k.g(lVar10, "focusMode");
        k.g(lVar11, "exposureCompensation");
        k.g(lVar13, "previewFpsRange");
        k.g(lVar15, "pictureResolution");
        k.g(lVar16, "previewResolution");
        this.f19722a = lVar9;
        this.f19723b = lVar10;
        this.f19724c = cVar;
        this.f19725d = lVar11;
        this.f19726e = lVar12;
        this.f19727f = lVar13;
        this.f19728g = bVar2;
        this.f19729h = lVar14;
        this.f19730i = lVar15;
        this.j = lVar16;
    }

    public final l a() {
        return this.f19729h;
    }

    public final l b() {
        return this.j;
    }

    public final l c() {
        return this.f19725d;
    }

    public final l d() {
        return this.f19727f;
    }

    public final l e() {
        return this.f19730i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1300a)) {
            return false;
        }
        C1300a aVar = (C1300a) obj;
        if (!k.a(this.f19722a, aVar.f19722a) || !k.a(this.f19723b, aVar.f19723b) || !k.a(this.f19724c, aVar.f19724c) || !k.a(this.f19725d, aVar.f19725d) || !k.a(this.f19726e, aVar.f19726e) || !k.a(this.f19727f, aVar.f19727f) || !k.a(this.f19728g, aVar.f19728g) || !k.a(this.f19729h, aVar.f19729h) || !k.a(this.f19730i, aVar.f19730i) || !k.a(this.j, aVar.j)) {
            return false;
        }
        return true;
    }

    public final l f() {
        return this.f19722a;
    }

    public final l g() {
        return this.f19723b;
    }

    public final l h() {
        return this.f19726e;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        l lVar = this.f19722a;
        if (lVar != null) {
            i6 = lVar.hashCode();
        } else {
            i6 = 0;
        }
        int i18 = i6 * 31;
        l lVar2 = this.f19723b;
        if (lVar2 != null) {
            i9 = lVar2.hashCode();
        } else {
            i9 = 0;
        }
        int i19 = (i18 + i9) * 31;
        l lVar3 = this.f19724c;
        if (lVar3 != null) {
            i10 = lVar3.hashCode();
        } else {
            i10 = 0;
        }
        int i20 = (i19 + i10) * 31;
        l lVar4 = this.f19725d;
        if (lVar4 != null) {
            i11 = lVar4.hashCode();
        } else {
            i11 = 0;
        }
        int i21 = (i20 + i11) * 31;
        l lVar5 = this.f19726e;
        if (lVar5 != null) {
            i12 = lVar5.hashCode();
        } else {
            i12 = 0;
        }
        int i22 = (i21 + i12) * 31;
        l lVar6 = this.f19727f;
        if (lVar6 != null) {
            i13 = lVar6.hashCode();
        } else {
            i13 = 0;
        }
        int i23 = (i22 + i13) * 31;
        l lVar7 = this.f19728g;
        if (lVar7 != null) {
            i14 = lVar7.hashCode();
        } else {
            i14 = 0;
        }
        int i24 = (i23 + i14) * 31;
        l lVar8 = this.f19729h;
        if (lVar8 != null) {
            i15 = lVar8.hashCode();
        } else {
            i15 = 0;
        }
        int i25 = (i24 + i15) * 31;
        l lVar9 = this.f19730i;
        if (lVar9 != null) {
            i16 = lVar9.hashCode();
        } else {
            i16 = 0;
        }
        int i26 = (i25 + i16) * 31;
        l lVar10 = this.j;
        if (lVar10 != null) {
            i17 = lVar10.hashCode();
        }
        return i26 + i17;
    }

    public final String toString() {
        return "CameraConfiguration(flashMode=" + this.f19722a + ", focusMode=" + this.f19723b + ", jpegQuality=" + this.f19724c + ", exposureCompensation=" + this.f19725d + ", frameProcessor=" + this.f19726e + ", previewFpsRange=" + this.f19727f + ", antiBandingMode=" + this.f19728g + ", sensorSensitivity=" + this.f19729h + ", pictureResolution=" + this.f19730i + ", previewResolution=" + this.j + ")";
    }
}
