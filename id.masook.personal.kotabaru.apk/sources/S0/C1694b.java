package s0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b3.C0362j;
import java.util.ArrayList;

/* renamed from: s0.b  reason: case insensitive filesystem */
public final class C1694b implements Parcelable {
    public static final Parcelable.Creator<C1694b> CREATOR = new C0362j(25);

    /* renamed from: a  reason: collision with root package name */
    public final int[] f23006a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f23007b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f23008c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f23009d;

    /* renamed from: e  reason: collision with root package name */
    public final int f23010e;

    /* renamed from: f  reason: collision with root package name */
    public final String f23011f;

    /* renamed from: g  reason: collision with root package name */
    public final int f23012g;

    /* renamed from: h  reason: collision with root package name */
    public final int f23013h;

    /* renamed from: i  reason: collision with root package name */
    public final CharSequence f23014i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final CharSequence f23015k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f23016l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f23017m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f23018n;

    public C1694b(C1693a aVar) {
        int size = aVar.f22989a.size();
        this.f23006a = new int[(size * 6)];
        if (aVar.f22995g) {
            this.f23007b = new ArrayList(size);
            this.f23008c = new int[size];
            this.f23009d = new int[size];
            int i6 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                L l5 = (L) aVar.f22989a.get(i9);
                int i10 = i6 + 1;
                this.f23006a[i6] = l5.f22964a;
                ArrayList arrayList = this.f23007b;
                C1709q qVar = l5.f22965b;
                arrayList.add(qVar != null ? qVar.f23094f : null);
                int[] iArr = this.f23006a;
                iArr[i10] = l5.f22966c;
                iArr[i6 + 2] = l5.f22967d;
                iArr[i6 + 3] = l5.f22968e;
                int i11 = i6 + 5;
                iArr[i6 + 4] = l5.f22969f;
                i6 += 6;
                iArr[i11] = l5.f22970g;
                this.f23008c[i9] = l5.f22971h.ordinal();
                this.f23009d[i9] = l5.f22972i.ordinal();
            }
            this.f23010e = aVar.f22994f;
            this.f23011f = aVar.f22996h;
            this.f23012g = aVar.f23005r;
            this.f23013h = aVar.f22997i;
            this.f23014i = aVar.j;
            this.j = aVar.f22998k;
            this.f23015k = aVar.f22999l;
            this.f23016l = aVar.f23000m;
            this.f23017m = aVar.f23001n;
            this.f23018n = aVar.f23002o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f23006a);
        parcel.writeStringList(this.f23007b);
        parcel.writeIntArray(this.f23008c);
        parcel.writeIntArray(this.f23009d);
        parcel.writeInt(this.f23010e);
        parcel.writeString(this.f23011f);
        parcel.writeInt(this.f23012g);
        parcel.writeInt(this.f23013h);
        TextUtils.writeToParcel(this.f23014i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.f23015k, parcel, 0);
        parcel.writeStringList(this.f23016l);
        parcel.writeStringList(this.f23017m);
        parcel.writeInt(this.f23018n ? 1 : 0);
    }

    public C1694b(Parcel parcel) {
        this.f23006a = parcel.createIntArray();
        this.f23007b = parcel.createStringArrayList();
        this.f23008c = parcel.createIntArray();
        this.f23009d = parcel.createIntArray();
        this.f23010e = parcel.readInt();
        this.f23011f = parcel.readString();
        this.f23012g = parcel.readInt();
        this.f23013h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f23014i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.f23015k = (CharSequence) creator.createFromParcel(parcel);
        this.f23016l = parcel.createStringArrayList();
        this.f23017m = parcel.createStringArrayList();
        this.f23018n = parcel.readInt() != 0;
    }
}
