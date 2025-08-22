package id.masook.masookpersonal.data.remote.responses;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class DataAuthenticate2D implements Parcelable {
    public static final Parcelable.Creator<DataAuthenticate2D> CREATOR = new Creator();
    @b("facetec")
    private FacetecData facetec;
    @b("message")
    private String message;
    @b("wtk_server")
    private String wtkServer;

    public static final class Creator implements Parcelable.Creator<DataAuthenticate2D> {
        public final DataAuthenticate2D createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new DataAuthenticate2D(parcel.readString(), parcel.readInt() == 0 ? null : FacetecData.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        public final DataAuthenticate2D[] newArray(int i6) {
            return new DataAuthenticate2D[i6];
        }
    }

    public DataAuthenticate2D(String str, FacetecData facetecData, String str2) {
        this.wtkServer = str;
        this.facetec = facetecData;
        this.message = str2;
    }

    public static /* synthetic */ DataAuthenticate2D copy$default(DataAuthenticate2D dataAuthenticate2D, String str, FacetecData facetecData, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = dataAuthenticate2D.wtkServer;
        }
        if ((i6 & 2) != 0) {
            facetecData = dataAuthenticate2D.facetec;
        }
        if ((i6 & 4) != 0) {
            str2 = dataAuthenticate2D.message;
        }
        return dataAuthenticate2D.copy(str, facetecData, str2);
    }

    public final String component1() {
        return this.wtkServer;
    }

    public final FacetecData component2() {
        return this.facetec;
    }

    public final String component3() {
        return this.message;
    }

    public final DataAuthenticate2D copy(String str, FacetecData facetecData, String str2) {
        return new DataAuthenticate2D(str, facetecData, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataAuthenticate2D)) {
            return false;
        }
        DataAuthenticate2D dataAuthenticate2D = (DataAuthenticate2D) obj;
        return k.a(this.wtkServer, dataAuthenticate2D.wtkServer) && k.a(this.facetec, dataAuthenticate2D.facetec) && k.a(this.message, dataAuthenticate2D.message);
    }

    public final FacetecData getFacetec() {
        return this.facetec;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getWtkServer() {
        return this.wtkServer;
    }

    public int hashCode() {
        String str = this.wtkServer;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        FacetecData facetecData = this.facetec;
        int hashCode2 = (hashCode + (facetecData == null ? 0 : facetecData.hashCode())) * 31;
        String str2 = this.message;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return hashCode2 + i6;
    }

    public final void setFacetec(FacetecData facetecData) {
        this.facetec = facetecData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setWtkServer(String str) {
        this.wtkServer = str;
    }

    public String toString() {
        String str = this.wtkServer;
        FacetecData facetecData = this.facetec;
        String str2 = this.message;
        StringBuilder sb = new StringBuilder("DataAuthenticate2D(wtkServer=");
        sb.append(str);
        sb.append(", facetec=");
        sb.append(facetecData);
        sb.append(", message=");
        return c.n(sb, str2, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.wtkServer);
        FacetecData facetecData = this.facetec;
        if (facetecData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            facetecData.writeToParcel(parcel, i6);
        }
        parcel.writeString(this.message);
    }
}
