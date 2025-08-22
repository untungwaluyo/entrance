package j3;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.Locale;

/* renamed from: j3.b  reason: case insensitive filesystem */
public final class C1289b implements Parcelable {
    public static final Parcelable.Creator<C1289b> CREATOR = new C0362j(20);

    /* renamed from: A  reason: collision with root package name */
    public Integer f19628A;

    /* renamed from: B  reason: collision with root package name */
    public Integer f19629B;

    /* renamed from: C  reason: collision with root package name */
    public Integer f19630C;

    /* renamed from: D  reason: collision with root package name */
    public Boolean f19631D;

    /* renamed from: a  reason: collision with root package name */
    public int f19632a;

    /* renamed from: b  reason: collision with root package name */
    public Integer f19633b;

    /* renamed from: c  reason: collision with root package name */
    public Integer f19634c;

    /* renamed from: d  reason: collision with root package name */
    public Integer f19635d;

    /* renamed from: e  reason: collision with root package name */
    public Integer f19636e;

    /* renamed from: f  reason: collision with root package name */
    public Integer f19637f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f19638g;

    /* renamed from: h  reason: collision with root package name */
    public Integer f19639h;

    /* renamed from: i  reason: collision with root package name */
    public int f19640i = 255;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public int f19641k = -2;

    /* renamed from: l  reason: collision with root package name */
    public int f19642l = -2;

    /* renamed from: m  reason: collision with root package name */
    public int f19643m = -2;

    /* renamed from: n  reason: collision with root package name */
    public Locale f19644n;

    /* renamed from: o  reason: collision with root package name */
    public String f19645o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f19646p;

    /* renamed from: q  reason: collision with root package name */
    public int f19647q;

    /* renamed from: r  reason: collision with root package name */
    public int f19648r;

    /* renamed from: s  reason: collision with root package name */
    public Integer f19649s;

    /* renamed from: t  reason: collision with root package name */
    public Boolean f19650t = Boolean.TRUE;

    /* renamed from: u  reason: collision with root package name */
    public Integer f19651u;

    /* renamed from: v  reason: collision with root package name */
    public Integer f19652v;

    /* renamed from: w  reason: collision with root package name */
    public Integer f19653w;
    public Integer x;

    /* renamed from: y  reason: collision with root package name */
    public Integer f19654y;

    /* renamed from: z  reason: collision with root package name */
    public Integer f19655z;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        String str;
        parcel.writeInt(this.f19632a);
        parcel.writeSerializable(this.f19633b);
        parcel.writeSerializable(this.f19634c);
        parcel.writeSerializable(this.f19635d);
        parcel.writeSerializable(this.f19636e);
        parcel.writeSerializable(this.f19637f);
        parcel.writeSerializable(this.f19638g);
        parcel.writeSerializable(this.f19639h);
        parcel.writeInt(this.f19640i);
        parcel.writeString(this.j);
        parcel.writeInt(this.f19641k);
        parcel.writeInt(this.f19642l);
        parcel.writeInt(this.f19643m);
        String str2 = this.f19645o;
        String str3 = null;
        if (str2 != null) {
            str = str2.toString();
        } else {
            str = null;
        }
        parcel.writeString(str);
        CharSequence charSequence = this.f19646p;
        if (charSequence != null) {
            str3 = charSequence.toString();
        }
        parcel.writeString(str3);
        parcel.writeInt(this.f19647q);
        parcel.writeSerializable(this.f19649s);
        parcel.writeSerializable(this.f19651u);
        parcel.writeSerializable(this.f19652v);
        parcel.writeSerializable(this.f19653w);
        parcel.writeSerializable(this.x);
        parcel.writeSerializable(this.f19654y);
        parcel.writeSerializable(this.f19655z);
        parcel.writeSerializable(this.f19630C);
        parcel.writeSerializable(this.f19628A);
        parcel.writeSerializable(this.f19629B);
        parcel.writeSerializable(this.f19650t);
        parcel.writeSerializable(this.f19644n);
        parcel.writeSerializable(this.f19631D);
    }
}
