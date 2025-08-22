package Y0;

import A1.c;
import android.os.Parcel;
import android.util.SparseIntArray;
import u.e;
import u.i;

public final class b extends a {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f6439d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f6440e;

    /* renamed from: f  reason: collision with root package name */
    public final int f6441f;

    /* renamed from: g  reason: collision with root package name */
    public final int f6442g;

    /* renamed from: h  reason: collision with root package name */
    public final String f6443h;

    /* renamed from: i  reason: collision with root package name */
    public int f6444i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f6445k;

    /* JADX WARNING: type inference failed for: r5v0, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r6v0, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r7v0, types: [u.i, u.e] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new i(0), new i(0), new i(0));
    }

    public final b a() {
        Parcel parcel = this.f6440e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.j;
        if (i6 == this.f6441f) {
            i6 = this.f6442g;
        }
        return new b(parcel, dataPosition, i6, c.n(new StringBuilder(), this.f6443h, "  "), this.f6436a, this.f6437b, this.f6438c);
    }

    public final boolean e(int i6) {
        while (this.j < this.f6442g) {
            int i9 = this.f6445k;
            if (i9 == i6) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i6)) > 0) {
                return false;
            }
            int i10 = this.j;
            Parcel parcel = this.f6440e;
            parcel.setDataPosition(i10);
            int readInt = parcel.readInt();
            this.f6445k = parcel.readInt();
            this.j += readInt;
        }
        if (this.f6445k == i6) {
            return true;
        }
        return false;
    }

    public final void i(int i6) {
        int i9 = this.f6444i;
        SparseIntArray sparseIntArray = this.f6439d;
        Parcel parcel = this.f6440e;
        if (i9 >= 0) {
            int i10 = sparseIntArray.get(i9);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i10);
            parcel.writeInt(dataPosition - i10);
            parcel.setDataPosition(dataPosition);
        }
        this.f6444i = i6;
        sparseIntArray.put(i6, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i6);
    }

    public b(Parcel parcel, int i6, int i9, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f6439d = new SparseIntArray();
        this.f6444i = -1;
        this.f6445k = -1;
        this.f6440e = parcel;
        this.f6441f = i6;
        this.f6442g = i9;
        this.j = i6;
        this.f6443h = str;
    }
}
