package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import id.masook.masookpersonal.data.remote.models.KuesionersItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class GetAllKuesionerResponse implements Parcelable {
    public static final Parcelable.Creator<GetAllKuesionerResponse> CREATOR = new Creator();
    @b("code")
    private final int code;
    @b("data")
    private List<KuesionersItem> kuesioners;
    @b("message")
    private final String message;
    @b("status")
    private final boolean status;

    public static final class Creator implements Parcelable.Creator<GetAllKuesionerResponse> {
        public final GetAllKuesionerResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            k.f(parcel, "parcel");
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            boolean z9 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt2);
                for (int i6 = 0; i6 != readInt2; i6++) {
                    arrayList2.add(KuesionersItem.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new GetAllKuesionerResponse(readInt, readString, z9, arrayList);
        }

        public final GetAllKuesionerResponse[] newArray(int i6) {
            return new GetAllKuesionerResponse[i6];
        }
    }

    public GetAllKuesionerResponse(int i6, String str, boolean z9, List<KuesionersItem> list) {
        k.f(str, "message");
        this.code = i6;
        this.message = str;
        this.status = z9;
        this.kuesioners = list;
    }

    public static /* synthetic */ GetAllKuesionerResponse copy$default(GetAllKuesionerResponse getAllKuesionerResponse, int i6, String str, boolean z9, List<KuesionersItem> list, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i6 = getAllKuesionerResponse.code;
        }
        if ((i9 & 2) != 0) {
            str = getAllKuesionerResponse.message;
        }
        if ((i9 & 4) != 0) {
            z9 = getAllKuesionerResponse.status;
        }
        if ((i9 & 8) != 0) {
            list = getAllKuesionerResponse.kuesioners;
        }
        return getAllKuesionerResponse.copy(i6, str, z9, list);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final boolean component3() {
        return this.status;
    }

    public final List<KuesionersItem> component4() {
        return this.kuesioners;
    }

    public final GetAllKuesionerResponse copy(int i6, String str, boolean z9, List<KuesionersItem> list) {
        k.f(str, "message");
        return new GetAllKuesionerResponse(i6, str, z9, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAllKuesionerResponse)) {
            return false;
        }
        GetAllKuesionerResponse getAllKuesionerResponse = (GetAllKuesionerResponse) obj;
        return this.code == getAllKuesionerResponse.code && k.a(this.message, getAllKuesionerResponse.message) && this.status == getAllKuesionerResponse.status && k.a(this.kuesioners, getAllKuesionerResponse.kuesioners);
    }

    public final int getCode() {
        return this.code;
    }

    public final List<KuesionersItem> getKuesioners() {
        return this.kuesioners;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i6;
        int i9;
        int d9 = c.d(this.message, this.code * 31, 31);
        if (this.status) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i10 = (d9 + i6) * 31;
        List<KuesionersItem> list = this.kuesioners;
        if (list == null) {
            i9 = 0;
        } else {
            i9 = list.hashCode();
        }
        return i10 + i9;
    }

    public final void setKuesioners(List<KuesionersItem> list) {
        this.kuesioners = list;
    }

    public String toString() {
        int i6 = this.code;
        String str = this.message;
        boolean z9 = this.status;
        List<KuesionersItem> list = this.kuesioners;
        return "GetAllKuesionerResponse(code=" + i6 + ", message=" + str + ", status=" + z9 + ", kuesioners=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeInt(this.code);
        parcel.writeString(this.message);
        parcel.writeInt(this.status ? 1 : 0);
        List<KuesionersItem> list = this.kuesioners;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (KuesionersItem writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i6);
        }
    }
}
