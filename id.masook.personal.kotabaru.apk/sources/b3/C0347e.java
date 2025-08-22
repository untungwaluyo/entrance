package b3;

import I2.D;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b3.e  reason: case insensitive filesystem */
public final class C0347e extends a {
    public static final Parcelable.Creator<C0347e> CREATOR = new N5.a(29);

    /* renamed from: a  reason: collision with root package name */
    public String f8538a;

    /* renamed from: b  reason: collision with root package name */
    public String f8539b;

    /* renamed from: c  reason: collision with root package name */
    public M1 f8540c;

    /* renamed from: d  reason: collision with root package name */
    public long f8541d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8542e;

    /* renamed from: f  reason: collision with root package name */
    public String f8543f;

    /* renamed from: g  reason: collision with root package name */
    public final C0397w f8544g;

    /* renamed from: h  reason: collision with root package name */
    public long f8545h;

    /* renamed from: i  reason: collision with root package name */
    public C0397w f8546i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final C0397w f8547k;

    public C0347e(C0347e eVar) {
        D.g(eVar);
        this.f8538a = eVar.f8538a;
        this.f8539b = eVar.f8539b;
        this.f8540c = eVar.f8540c;
        this.f8541d = eVar.f8541d;
        this.f8542e = eVar.f8542e;
        this.f8543f = eVar.f8543f;
        this.f8544g = eVar.f8544g;
        this.f8545h = eVar.f8545h;
        this.f8546i = eVar.f8546i;
        this.j = eVar.j;
        this.f8547k = eVar.f8547k;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.B(parcel, 2, this.f8538a);
        e.B(parcel, 3, this.f8539b);
        e.A(parcel, 4, this.f8540c, i6);
        long j5 = this.f8541d;
        e.G(parcel, 5, 8);
        parcel.writeLong(j5);
        boolean z9 = this.f8542e;
        e.G(parcel, 6, 4);
        parcel.writeInt(z9 ? 1 : 0);
        e.B(parcel, 7, this.f8543f);
        e.A(parcel, 8, this.f8544g, i6);
        long j9 = this.f8545h;
        e.G(parcel, 9, 8);
        parcel.writeLong(j9);
        e.A(parcel, 10, this.f8546i, i6);
        e.G(parcel, 11, 8);
        parcel.writeLong(this.j);
        e.A(parcel, 12, this.f8547k, i6);
        e.F(parcel, E9);
    }

    public C0347e(String str, String str2, M1 m12, long j5, boolean z9, String str3, C0397w wVar, long j9, C0397w wVar2, long j10, C0397w wVar3) {
        this.f8538a = str;
        this.f8539b = str2;
        this.f8540c = m12;
        this.f8541d = j5;
        this.f8542e = z9;
        this.f8543f = str3;
        this.f8544g = wVar;
        this.f8545h = j9;
        this.f8546i = wVar2;
        this.j = j10;
        this.f8547k = wVar3;
    }
}
