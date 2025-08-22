package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PilihanJawaban implements Parcelable {
    public static final Parcelable.Creator<PilihanJawaban> CREATOR = new Creator();
    @b("color")
    private String color;
    @b("icon")
    private String icon;
    @b("label")
    private String label;

    public static final class Creator implements Parcelable.Creator<PilihanJawaban> {
        public final PilihanJawaban createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new PilihanJawaban(parcel.readString(), parcel.readString(), parcel.readString());
        }

        public final PilihanJawaban[] newArray(int i6) {
            return new PilihanJawaban[i6];
        }
    }

    public PilihanJawaban(String str, String str2, String str3) {
        this.label = str;
        this.color = str2;
        this.icon = str3;
    }

    public static /* synthetic */ PilihanJawaban copy$default(PilihanJawaban pilihanJawaban, String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = pilihanJawaban.label;
        }
        if ((i6 & 2) != 0) {
            str2 = pilihanJawaban.color;
        }
        if ((i6 & 4) != 0) {
            str3 = pilihanJawaban.icon;
        }
        return pilihanJawaban.copy(str, str2, str3);
    }

    public final String component1() {
        return this.label;
    }

    public final String component2() {
        return this.color;
    }

    public final String component3() {
        return this.icon;
    }

    public final PilihanJawaban copy(String str, String str2, String str3) {
        return new PilihanJawaban(str, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PilihanJawaban)) {
            return false;
        }
        PilihanJawaban pilihanJawaban = (PilihanJawaban) obj;
        return k.a(this.label, pilihanJawaban.label) && k.a(this.color, pilihanJawaban.color) && k.a(this.icon, pilihanJawaban.icon);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        String str = this.label;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return hashCode2 + i6;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public String toString() {
        String str = this.label;
        String str2 = this.color;
        String str3 = this.icon;
        StringBuilder sb = new StringBuilder("PilihanJawaban(label=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(", icon=");
        return c.n(sb, str3, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.label);
        parcel.writeString(this.color);
        parcel.writeString(this.icon);
    }
}
