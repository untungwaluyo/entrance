package b3;

import A1.c;
import I2.D;
import J2.a;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b3.w  reason: case insensitive filesystem */
public final class C0397w extends a {
    public static final Parcelable.Creator<C0397w> CREATOR = new C0362j(2);

    /* renamed from: a  reason: collision with root package name */
    public final String f8794a;

    /* renamed from: b  reason: collision with root package name */
    public final C0395v f8795b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8796c;

    /* renamed from: d  reason: collision with root package name */
    public final long f8797d;

    public C0397w(C0397w wVar, long j) {
        D.g(wVar);
        this.f8794a = wVar.f8794a;
        this.f8795b = wVar.f8795b;
        this.f8796c = wVar.f8796c;
        this.f8797d = j;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f8795b);
        String str = this.f8796c;
        int length = String.valueOf(str).length();
        String str2 = this.f8794a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        c.p(sb, "origin=", str, ",name=", str2);
        return c.n(sb, ",params=", valueOf);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        C0362j.a(this, parcel, i6);
    }

    public C0397w(String str, C0395v vVar, String str2, long j) {
        this.f8794a = str;
        this.f8795b = vVar;
        this.f8796c = str2;
        this.f8797d = j;
    }
}
