package id.masook.masookpersonal.data.remote.models;

import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Kuesioner implements Parcelable {
    public static final Parcelable.Creator<Kuesioner> CREATOR = new Creator();
    @b("items")
    private List<KuesionerItems> items;
    @b("judul")
    private String judul;
    @b("kode")
    private String kode;

    public static final class Creator implements Parcelable.Creator<Kuesioner> {
        public final Kuesioner createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            k.f(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i6 = 0; i6 != readInt; i6++) {
                    arrayList2.add(KuesionerItems.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new Kuesioner(readString, readString2, arrayList);
        }

        public final Kuesioner[] newArray(int i6) {
            return new Kuesioner[i6];
        }
    }

    public Kuesioner(String str, String str2, List<KuesionerItems> list) {
        this.judul = str;
        this.kode = str2;
        this.items = list;
    }

    public static /* synthetic */ Kuesioner copy$default(Kuesioner kuesioner, String str, String str2, List<KuesionerItems> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = kuesioner.judul;
        }
        if ((i6 & 2) != 0) {
            str2 = kuesioner.kode;
        }
        if ((i6 & 4) != 0) {
            list = kuesioner.items;
        }
        return kuesioner.copy(str, str2, list);
    }

    public final String component1() {
        return this.judul;
    }

    public final String component2() {
        return this.kode;
    }

    public final List<KuesionerItems> component3() {
        return this.items;
    }

    public final Kuesioner copy(String str, String str2, List<KuesionerItems> list) {
        return new Kuesioner(str, str2, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kuesioner)) {
            return false;
        }
        Kuesioner kuesioner = (Kuesioner) obj;
        return k.a(this.judul, kuesioner.judul) && k.a(this.kode, kuesioner.kode) && k.a(this.items, kuesioner.items);
    }

    public final List<KuesionerItems> getItems() {
        return this.items;
    }

    public final String getJudul() {
        return this.judul;
    }

    public final String getKode() {
        return this.kode;
    }

    public int hashCode() {
        String str = this.judul;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.kode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<KuesionerItems> list = this.items;
        if (list != null) {
            i6 = list.hashCode();
        }
        return hashCode2 + i6;
    }

    public final void setItems(List<KuesionerItems> list) {
        this.items = list;
    }

    public final void setJudul(String str) {
        this.judul = str;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public String toString() {
        String str = this.judul;
        String str2 = this.kode;
        List<KuesionerItems> list = this.items;
        return "Kuesioner(judul=" + str + ", kode=" + str2 + ", items=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.judul);
        parcel.writeString(this.kode);
        List<KuesionerItems> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (KuesionerItems writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i6);
        }
    }
}
