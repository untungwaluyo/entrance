package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class FacetecData implements Parcelable {
    public static final Parcelable.Creator<FacetecData> CREATOR = new Creator();
    @b("success")
    private boolean success;

    public static final class Creator implements Parcelable.Creator<FacetecData> {
        public final FacetecData createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new FacetecData(parcel.readInt() != 0);
        }

        public final FacetecData[] newArray(int i6) {
            return new FacetecData[i6];
        }
    }

    public FacetecData(boolean z9) {
        this.success = z9;
    }

    public static /* synthetic */ FacetecData copy$default(FacetecData facetecData, boolean z9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z9 = facetecData.success;
        }
        return facetecData.copy(z9);
    }

    public final boolean component1() {
        return this.success;
    }

    public final FacetecData copy(boolean z9) {
        return new FacetecData(z9);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FacetecData) && this.success == ((FacetecData) obj).success;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return this.success ? 1231 : 1237;
    }

    public final void setSuccess(boolean z9) {
        this.success = z9;
    }

    public String toString() {
        boolean z9 = this.success;
        return "FacetecData(success=" + z9 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeInt(this.success ? 1 : 0);
    }
}
