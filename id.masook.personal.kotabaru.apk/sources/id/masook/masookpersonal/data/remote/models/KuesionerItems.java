package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class KuesionerItems implements Parcelable {
    public static final Parcelable.Creator<KuesionerItems> CREATOR = new Creator();
    @b("nomor")
    private Integer nomor;
    @b("pertanyaan")
    private String pertanyaan;
    @b("pilihan")
    private List<PilihanJawaban> pilihan;

    public static final class Creator implements Parcelable.Creator<KuesionerItems> {
        public final KuesionerItems createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            ArrayList arrayList = null;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i6 = 0; i6 != readInt; i6++) {
                    arrayList2.add(PilihanJawaban.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new KuesionerItems(valueOf, readString, arrayList);
        }

        public final KuesionerItems[] newArray(int i6) {
            return new KuesionerItems[i6];
        }
    }

    public KuesionerItems(Integer num, String str, List<PilihanJawaban> list) {
        this.nomor = num;
        this.pertanyaan = str;
        this.pilihan = list;
    }

    public static /* synthetic */ KuesionerItems copy$default(KuesionerItems kuesionerItems, Integer num, String str, List<PilihanJawaban> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = kuesionerItems.nomor;
        }
        if ((i6 & 2) != 0) {
            str = kuesionerItems.pertanyaan;
        }
        if ((i6 & 4) != 0) {
            list = kuesionerItems.pilihan;
        }
        return kuesionerItems.copy(num, str, list);
    }

    public final Integer component1() {
        return this.nomor;
    }

    public final String component2() {
        return this.pertanyaan;
    }

    public final List<PilihanJawaban> component3() {
        return this.pilihan;
    }

    public final KuesionerItems copy(Integer num, String str, List<PilihanJawaban> list) {
        return new KuesionerItems(num, str, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuesionerItems)) {
            return false;
        }
        KuesionerItems kuesionerItems = (KuesionerItems) obj;
        return k.a(this.nomor, kuesionerItems.nomor) && k.a(this.pertanyaan, kuesionerItems.pertanyaan) && k.a(this.pilihan, kuesionerItems.pilihan);
    }

    public final Integer getNomor() {
        return this.nomor;
    }

    public final String getPertanyaan() {
        return this.pertanyaan;
    }

    public final List<PilihanJawaban> getPilihan() {
        return this.pilihan;
    }

    public int hashCode() {
        Integer num = this.nomor;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.pertanyaan;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<PilihanJawaban> list = this.pilihan;
        if (list != null) {
            i6 = list.hashCode();
        }
        return hashCode2 + i6;
    }

    public final void setNomor(Integer num) {
        this.nomor = num;
    }

    public final void setPertanyaan(String str) {
        this.pertanyaan = str;
    }

    public final void setPilihan(List<PilihanJawaban> list) {
        this.pilihan = list;
    }

    public String toString() {
        Integer num = this.nomor;
        String str = this.pertanyaan;
        List<PilihanJawaban> list = this.pilihan;
        return "KuesionerItems(nomor=" + num + ", pertanyaan=" + str + ", pilihan=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.nomor;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.pertanyaan);
        List<PilihanJawaban> list = this.pilihan;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (PilihanJawaban writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i6);
        }
    }
}
