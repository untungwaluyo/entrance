package f7;

import E7.b;
import a8.C0273c;
import java.util.Set;
import kotlin.jvm.internal.k;
import s7.C1724b;
import s7.C1726d;
import s7.C1728f;
import s7.C1729g;
import s7.C1731i;
import s7.q;

/* renamed from: f7.a  reason: case insensitive filesystem */
public final class C0943a {

    /* renamed from: a  reason: collision with root package name */
    public final q f16183a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f16184b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f16185c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f16186d;

    /* renamed from: e  reason: collision with root package name */
    public final int f16187e;

    /* renamed from: f  reason: collision with root package name */
    public final int f16188f;

    /* renamed from: g  reason: collision with root package name */
    public final C0273c f16189g;

    /* renamed from: h  reason: collision with root package name */
    public final C0273c f16190h;

    /* renamed from: i  reason: collision with root package name */
    public final Set f16191i;
    public final Set j;

    /* renamed from: k  reason: collision with root package name */
    public final Set f16192k;

    /* renamed from: l  reason: collision with root package name */
    public final Set f16193l;

    /* renamed from: m  reason: collision with root package name */
    public final Set f16194m;

    public C0943a(q qVar, Set set, Set set2, boolean z9, int i6, int i9, C0273c cVar, C0273c cVar2, Set set3, Set set4, Set set5, Set set6, Set set7) {
        k.g(qVar, "zoom");
        k.g(cVar, "jpegQualityRange");
        k.g(cVar2, "exposureCompensationRange");
        this.f16183a = qVar;
        this.f16184b = set;
        this.f16185c = set2;
        this.f16186d = z9;
        this.f16187e = i6;
        this.f16188f = i9;
        this.f16189g = cVar;
        this.f16190h = cVar2;
        this.f16191i = set3;
        this.j = set4;
        this.f16192k = set5;
        this.f16193l = set6;
        this.f16194m = set7;
        if (set.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + C1726d.class.getSimpleName() + ">.");
        } else if (set2.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + C1728f.class.getSimpleName() + ">.");
        } else if (set4.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + C1724b.class.getSimpleName() + ">.");
        } else if (!set3.isEmpty()) {
            Class<C1731i> cls = C1731i.class;
            if (set5.isEmpty()) {
                throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + cls.getSimpleName() + ">.");
            } else if (set6.isEmpty()) {
                throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + cls.getSimpleName() + ">.");
            }
        } else {
            throw new IllegalArgumentException("Capabilities cannot have an empty Set<" + C1729g.class.getSimpleName() + ">.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0943a)) {
            return false;
        }
        C0943a aVar = (C0943a) obj;
        if (!k.a(this.f16183a, aVar.f16183a) || !k.a(this.f16184b, aVar.f16184b) || !k.a(this.f16185c, aVar.f16185c) || this.f16186d != aVar.f16186d || this.f16187e != aVar.f16187e || this.f16188f != aVar.f16188f || !k.a(this.f16189g, aVar.f16189g) || !k.a(this.f16190h, aVar.f16190h) || !k.a(this.f16191i, aVar.f16191i) || !k.a(this.j, aVar.j) || !k.a(this.f16192k, aVar.f16192k) || !k.a(this.f16193l, aVar.f16193l) || !k.a(this.f16194m, aVar.f16194m)) {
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
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        q qVar = this.f16183a;
        if (qVar != null) {
            i6 = qVar.hashCode();
        } else {
            i6 = 0;
        }
        int i18 = i6 * 31;
        Set set = this.f16184b;
        if (set != null) {
            i9 = set.hashCode();
        } else {
            i9 = 0;
        }
        int i19 = (i18 + i9) * 31;
        Set set2 = this.f16185c;
        if (set2 != null) {
            i10 = set2.hashCode();
        } else {
            i10 = 0;
        }
        int i20 = (i19 + i10) * 31;
        boolean z9 = this.f16186d;
        if (z9) {
            z9 = true;
        }
        int i21 = (((((i20 + (z9 ? 1 : 0)) * 31) + this.f16187e) * 31) + this.f16188f) * 31;
        C0273c cVar = this.f16189g;
        if (cVar != null) {
            i11 = cVar.hashCode();
        } else {
            i11 = 0;
        }
        int i22 = (i21 + i11) * 31;
        C0273c cVar2 = this.f16190h;
        if (cVar2 != null) {
            i12 = cVar2.hashCode();
        } else {
            i12 = 0;
        }
        int i23 = (i22 + i12) * 31;
        Set set3 = this.f16191i;
        if (set3 != null) {
            i13 = set3.hashCode();
        } else {
            i13 = 0;
        }
        int i24 = (i23 + i13) * 31;
        Set set4 = this.j;
        if (set4 != null) {
            i14 = set4.hashCode();
        } else {
            i14 = 0;
        }
        int i25 = (i24 + i14) * 31;
        Set set5 = this.f16192k;
        if (set5 != null) {
            i15 = set5.hashCode();
        } else {
            i15 = 0;
        }
        int i26 = (i25 + i15) * 31;
        Set set6 = this.f16193l;
        if (set6 != null) {
            i16 = set6.hashCode();
        } else {
            i16 = 0;
        }
        int i27 = (i26 + i16) * 31;
        Set set7 = this.f16194m;
        if (set7 != null) {
            i17 = set7.hashCode();
        }
        return i27 + i17;
    }

    public final String toString() {
        return "Capabilities" + b.f1035a + "zoom:" + b.a(this.f16183a) + "flashModes:" + b.b(this.f16184b) + "focusModes:" + b.b(this.f16185c) + "canSmoothZoom:" + b.a(Boolean.valueOf(this.f16186d)) + "maxFocusAreas:" + b.a(Integer.valueOf(this.f16187e)) + "maxMeteringAreas:" + b.a(Integer.valueOf(this.f16188f)) + "jpegQualityRange:" + b.a(this.f16189g) + "exposureCompensationRange:" + b.a(this.f16190h) + "antiBandingModes:" + b.b(this.j) + "previewFpsRanges:" + b.b(this.f16191i) + "pictureResolutions:" + b.b(this.f16192k) + "previewResolutions:" + b.b(this.f16193l) + "sensorSensitivities:" + b.b(this.f16194m);
    }
}
