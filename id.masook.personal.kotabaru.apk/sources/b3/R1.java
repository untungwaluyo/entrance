package b3;

import I2.D;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public final class R1 extends a {
    public static final Parcelable.Creator<R1> CREATOR = new C0362j(8);

    /* renamed from: A  reason: collision with root package name */
    public final long f8347A;

    /* renamed from: B  reason: collision with root package name */
    public final String f8348B;

    /* renamed from: C  reason: collision with root package name */
    public final String f8349C;

    /* renamed from: D  reason: collision with root package name */
    public final long f8350D;

    /* renamed from: E  reason: collision with root package name */
    public final int f8351E;

    /* renamed from: a  reason: collision with root package name */
    public final String f8352a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8353b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8354c;

    /* renamed from: d  reason: collision with root package name */
    public final String f8355d;

    /* renamed from: e  reason: collision with root package name */
    public final long f8356e;

    /* renamed from: f  reason: collision with root package name */
    public final long f8357f;

    /* renamed from: g  reason: collision with root package name */
    public final String f8358g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f8359h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f8360i;
    public final long j;

    /* renamed from: k  reason: collision with root package name */
    public final String f8361k;

    /* renamed from: l  reason: collision with root package name */
    public final long f8362l;

    /* renamed from: m  reason: collision with root package name */
    public final int f8363m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f8364n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f8365o;

    /* renamed from: p  reason: collision with root package name */
    public final Boolean f8366p;

    /* renamed from: q  reason: collision with root package name */
    public final long f8367q;

    /* renamed from: r  reason: collision with root package name */
    public final List f8368r;

    /* renamed from: s  reason: collision with root package name */
    public final String f8369s;

    /* renamed from: t  reason: collision with root package name */
    public final String f8370t;

    /* renamed from: u  reason: collision with root package name */
    public final String f8371u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f8372v;

    /* renamed from: w  reason: collision with root package name */
    public final long f8373w;
    public final int x;

    /* renamed from: y  reason: collision with root package name */
    public final String f8374y;

    /* renamed from: z  reason: collision with root package name */
    public final int f8375z;

    public R1(String str, String str2, String str3, long j5, String str4, long j9, long j10, String str5, boolean z9, boolean z10, String str6, long j11, int i6, boolean z11, boolean z12, Boolean bool, long j12, List list, String str7, String str8, String str9, boolean z13, long j13, int i9, String str10, int i10, long j14, String str11, String str12, long j15, int i11) {
        D.d(str);
        this.f8352a = str;
        this.f8353b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f8354c = str3;
        this.j = j5;
        this.f8355d = str4;
        this.f8356e = j9;
        this.f8357f = j10;
        this.f8358g = str5;
        this.f8359h = z9;
        this.f8360i = z10;
        this.f8361k = str6;
        this.f8362l = j11;
        this.f8363m = i6;
        this.f8364n = z11;
        this.f8365o = z12;
        this.f8366p = bool;
        this.f8367q = j12;
        this.f8368r = list;
        this.f8369s = str7;
        this.f8370t = str8;
        this.f8371u = str9;
        this.f8372v = z13;
        this.f8373w = j13;
        this.x = i9;
        this.f8374y = str10;
        this.f8375z = i10;
        this.f8347A = j14;
        this.f8348B = str11;
        this.f8349C = str12;
        this.f8350D = j15;
        this.f8351E = i11;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.B(parcel, 2, this.f8352a);
        e.B(parcel, 3, this.f8353b);
        e.B(parcel, 4, this.f8354c);
        e.B(parcel, 5, this.f8355d);
        e.G(parcel, 6, 8);
        parcel.writeLong(this.f8356e);
        e.G(parcel, 7, 8);
        parcel.writeLong(this.f8357f);
        e.B(parcel, 8, this.f8358g);
        e.G(parcel, 9, 4);
        parcel.writeInt(this.f8359h ? 1 : 0);
        e.G(parcel, 10, 4);
        parcel.writeInt(this.f8360i ? 1 : 0);
        e.G(parcel, 11, 8);
        parcel.writeLong(this.j);
        e.B(parcel, 12, this.f8361k);
        e.G(parcel, 14, 8);
        parcel.writeLong(this.f8362l);
        e.G(parcel, 15, 4);
        parcel.writeInt(this.f8363m);
        e.G(parcel, 16, 4);
        parcel.writeInt(this.f8364n ? 1 : 0);
        e.G(parcel, 18, 4);
        parcel.writeInt(this.f8365o ? 1 : 0);
        Boolean bool = this.f8366p;
        if (bool != null) {
            e.G(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        e.G(parcel, 22, 8);
        parcel.writeLong(this.f8367q);
        List list = this.f8368r;
        if (list != null) {
            int E10 = e.E(parcel, 23);
            parcel.writeStringList(list);
            e.F(parcel, E10);
        }
        e.B(parcel, 25, this.f8369s);
        e.B(parcel, 26, this.f8370t);
        e.B(parcel, 27, this.f8371u);
        e.G(parcel, 28, 4);
        parcel.writeInt(this.f8372v ? 1 : 0);
        e.G(parcel, 29, 8);
        parcel.writeLong(this.f8373w);
        e.G(parcel, 30, 4);
        parcel.writeInt(this.x);
        e.B(parcel, 31, this.f8374y);
        e.G(parcel, 32, 4);
        parcel.writeInt(this.f8375z);
        e.G(parcel, 34, 8);
        parcel.writeLong(this.f8347A);
        e.B(parcel, 35, this.f8348B);
        e.B(parcel, 36, this.f8349C);
        e.G(parcel, 37, 8);
        parcel.writeLong(this.f8350D);
        e.G(parcel, 38, 4);
        parcel.writeInt(this.f8351E);
        e.F(parcel, E9);
    }

    public R1(String str, String str2, String str3, String str4, long j5, long j9, String str5, boolean z9, boolean z10, long j10, String str6, long j11, int i6, boolean z11, boolean z12, Boolean bool, long j12, ArrayList arrayList, String str7, String str8, String str9, boolean z13, long j13, int i9, String str10, int i10, long j14, String str11, String str12, long j15, int i11) {
        this.f8352a = str;
        this.f8353b = str2;
        this.f8354c = str3;
        this.j = j10;
        this.f8355d = str4;
        this.f8356e = j5;
        this.f8357f = j9;
        this.f8358g = str5;
        this.f8359h = z9;
        this.f8360i = z10;
        this.f8361k = str6;
        this.f8362l = j11;
        this.f8363m = i6;
        this.f8364n = z11;
        this.f8365o = z12;
        this.f8366p = bool;
        this.f8367q = j12;
        this.f8368r = arrayList;
        this.f8369s = str7;
        this.f8370t = str8;
        this.f8371u = str9;
        this.f8372v = z13;
        this.f8373w = j13;
        this.x = i9;
        this.f8374y = str10;
        this.f8375z = i10;
        this.f8347A = j14;
        this.f8348B = str11;
        this.f8349C = str12;
        this.f8350D = j15;
        this.f8351E = i11;
    }
}
