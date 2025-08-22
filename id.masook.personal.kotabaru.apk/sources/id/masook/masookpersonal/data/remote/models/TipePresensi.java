package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class TipePresensi implements Parcelable {
    public static final Parcelable.Creator<TipePresensi> CREATOR = new Creator();
    @b("color")
    private String color;
    @b("deskripsi")
    private String deskripsi;
    @b("icon")
    private String icon;
    @b("is_visible")
    private boolean isVisible;
    @b("key")
    private String key;
    @b("label")
    private String label;
    @b("status")
    private String status;

    public static final class Creator implements Parcelable.Creator<TipePresensi> {
        public final TipePresensi createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new TipePresensi(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        public final TipePresensi[] newArray(int i6) {
            return new TipePresensi[i6];
        }
    }

    public TipePresensi(boolean z9, String str, String str2, String str3, String str4, String str5, String str6) {
        this.isVisible = z9;
        this.icon = str;
        this.color = str2;
        this.key = str3;
        this.label = str4;
        this.deskripsi = str5;
        this.status = str6;
    }

    public static /* synthetic */ TipePresensi copy$default(TipePresensi tipePresensi, boolean z9, String str, String str2, String str3, String str4, String str5, String str6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z9 = tipePresensi.isVisible;
        }
        if ((i6 & 2) != 0) {
            str = tipePresensi.icon;
        }
        String str7 = str;
        if ((i6 & 4) != 0) {
            str2 = tipePresensi.color;
        }
        String str8 = str2;
        if ((i6 & 8) != 0) {
            str3 = tipePresensi.key;
        }
        String str9 = str3;
        if ((i6 & 16) != 0) {
            str4 = tipePresensi.label;
        }
        String str10 = str4;
        if ((i6 & 32) != 0) {
            str5 = tipePresensi.deskripsi;
        }
        String str11 = str5;
        if ((i6 & 64) != 0) {
            str6 = tipePresensi.status;
        }
        return tipePresensi.copy(z9, str7, str8, str9, str10, str11, str6);
    }

    public final boolean component1() {
        return this.isVisible;
    }

    public final String component2() {
        return this.icon;
    }

    public final String component3() {
        return this.color;
    }

    public final String component4() {
        return this.key;
    }

    public final String component5() {
        return this.label;
    }

    public final String component6() {
        return this.deskripsi;
    }

    public final String component7() {
        return this.status;
    }

    public final TipePresensi copy(boolean z9, String str, String str2, String str3, String str4, String str5, String str6) {
        return new TipePresensi(z9, str, str2, str3, str4, str5, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TipePresensi)) {
            return false;
        }
        TipePresensi tipePresensi = (TipePresensi) obj;
        return this.isVisible == tipePresensi.isVisible && k.a(this.icon, tipePresensi.icon) && k.a(this.color, tipePresensi.color) && k.a(this.key, tipePresensi.key) && k.a(this.label, tipePresensi.label) && k.a(this.deskripsi, tipePresensi.deskripsi) && k.a(this.status, tipePresensi.status);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (this.isVisible) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i14 = i6 * 31;
        String str = this.icon;
        int i15 = 0;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i16 = (i14 + i9) * 31;
        String str2 = this.color;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i17 = (i16 + i10) * 31;
        String str3 = this.key;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i18 = (i17 + i11) * 31;
        String str4 = this.label;
        if (str4 == null) {
            i12 = 0;
        } else {
            i12 = str4.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str5 = this.deskripsi;
        if (str5 == null) {
            i13 = 0;
        } else {
            i13 = str5.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str6 = this.status;
        if (str6 != null) {
            i15 = str6.hashCode();
        }
        return i20 + i15;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setDeskripsi(String str) {
        this.deskripsi = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setVisible(boolean z9) {
        this.isVisible = z9;
    }

    public String toString() {
        boolean z9 = this.isVisible;
        String str = this.icon;
        String str2 = this.color;
        String str3 = this.key;
        String str4 = this.label;
        String str5 = this.deskripsi;
        String str6 = this.status;
        StringBuilder sb = new StringBuilder("TipePresensi(isVisible=");
        sb.append(z9);
        sb.append(", icon=");
        sb.append(str);
        sb.append(", color=");
        c.p(sb, str2, ", key=", str3, ", label=");
        c.p(sb, str4, ", deskripsi=", str5, ", status=");
        return c.n(sb, str6, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeInt(this.isVisible ? 1 : 0);
        parcel.writeString(this.icon);
        parcel.writeString(this.color);
        parcel.writeString(this.key);
        parcel.writeString(this.label);
        parcel.writeString(this.deskripsi);
        parcel.writeString(this.status);
    }
}
