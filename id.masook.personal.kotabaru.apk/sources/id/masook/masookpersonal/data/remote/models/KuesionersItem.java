package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class KuesionersItem implements Parcelable {
    public static final Parcelable.Creator<KuesionersItem> CREATOR = new Creator();
    @b("deskripsi")
    private final String deskripsi;
    @b("is_required")
    private Integer isRequired;
    @b("is_sebelum_presensi")
    private Integer isSebelumPresensi;
    @b("mode_kuesioner")
    private String modeKuesioner;
    @b("nama")
    private final String nama;
    @b("periode_id")
    private final Integer periodeId;
    @b("persentase")
    private String persentase;
    @b("url")
    private final String url;
    @b("wkt_selesai")
    private final String wktSelesai;

    public static final class Creator implements Parcelable.Creator<KuesionersItem> {
        public final KuesionersItem createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new KuesionersItem(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        public final KuesionersItem[] newArray(int i6) {
            return new KuesionersItem[i6];
        }
    }

    public KuesionersItem() {
        this((String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 511, (e) null);
    }

    public static /* synthetic */ KuesionersItem copy$default(KuesionersItem kuesionersItem, String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3, int i6, Object obj) {
        KuesionersItem kuesionersItem2 = kuesionersItem;
        int i9 = i6;
        return kuesionersItem.copy((i9 & 1) != 0 ? kuesionersItem2.nama : str, (i9 & 2) != 0 ? kuesionersItem2.periodeId : num, (i9 & 4) != 0 ? kuesionersItem2.wktSelesai : str2, (i9 & 8) != 0 ? kuesionersItem2.deskripsi : str3, (i9 & 16) != 0 ? kuesionersItem2.url : str4, (i9 & 32) != 0 ? kuesionersItem2.persentase : str5, (i9 & 64) != 0 ? kuesionersItem2.modeKuesioner : str6, (i9 & 128) != 0 ? kuesionersItem2.isRequired : num2, (i9 & 256) != 0 ? kuesionersItem2.isSebelumPresensi : num3);
    }

    public final String component1() {
        return this.nama;
    }

    public final Integer component2() {
        return this.periodeId;
    }

    public final String component3() {
        return this.wktSelesai;
    }

    public final String component4() {
        return this.deskripsi;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.persentase;
    }

    public final String component7() {
        return this.modeKuesioner;
    }

    public final Integer component8() {
        return this.isRequired;
    }

    public final Integer component9() {
        return this.isSebelumPresensi;
    }

    public final KuesionersItem copy(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3) {
        return new KuesionersItem(str, num, str2, str3, str4, str5, str6, num2, num3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuesionersItem)) {
            return false;
        }
        KuesionersItem kuesionersItem = (KuesionersItem) obj;
        return k.a(this.nama, kuesionersItem.nama) && k.a(this.periodeId, kuesionersItem.periodeId) && k.a(this.wktSelesai, kuesionersItem.wktSelesai) && k.a(this.deskripsi, kuesionersItem.deskripsi) && k.a(this.url, kuesionersItem.url) && k.a(this.persentase, kuesionersItem.persentase) && k.a(this.modeKuesioner, kuesionersItem.modeKuesioner) && k.a(this.isRequired, kuesionersItem.isRequired) && k.a(this.isSebelumPresensi, kuesionersItem.isSebelumPresensi);
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getModeKuesioner() {
        return this.modeKuesioner;
    }

    public final String getNama() {
        return this.nama;
    }

    public final Integer getPeriodeId() {
        return this.periodeId;
    }

    public final String getPersentase() {
        return this.persentase;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWktSelesai() {
        return this.wktSelesai;
    }

    public int hashCode() {
        String str = this.nama;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.periodeId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.wktSelesai;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deskripsi;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.persentase;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.modeKuesioner;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.isRequired;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.isSebelumPresensi;
        if (num3 != null) {
            i6 = num3.hashCode();
        }
        return hashCode8 + i6;
    }

    public final Integer isRequired() {
        return this.isRequired;
    }

    public final Integer isSebelumPresensi() {
        return this.isSebelumPresensi;
    }

    public final void setModeKuesioner(String str) {
        this.modeKuesioner = str;
    }

    public final void setPersentase(String str) {
        this.persentase = str;
    }

    public final void setRequired(Integer num) {
        this.isRequired = num;
    }

    public final void setSebelumPresensi(Integer num) {
        this.isSebelumPresensi = num;
    }

    public String toString() {
        String str = this.nama;
        Integer num = this.periodeId;
        String str2 = this.wktSelesai;
        String str3 = this.deskripsi;
        String str4 = this.url;
        String str5 = this.persentase;
        String str6 = this.modeKuesioner;
        Integer num2 = this.isRequired;
        Integer num3 = this.isSebelumPresensi;
        StringBuilder sb = new StringBuilder("KuesionersItem(nama=");
        sb.append(str);
        sb.append(", periodeId=");
        sb.append(num);
        sb.append(", wktSelesai=");
        c.p(sb, str2, ", deskripsi=", str3, ", url=");
        c.p(sb, str4, ", persentase=", str5, ", modeKuesioner=");
        sb.append(str6);
        sb.append(", isRequired=");
        sb.append(num2);
        sb.append(", isSebelumPresensi=");
        sb.append(num3);
        sb.append(")");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.nama);
        Integer num = this.periodeId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.wktSelesai);
        parcel.writeString(this.deskripsi);
        parcel.writeString(this.url);
        parcel.writeString(this.persentase);
        parcel.writeString(this.modeKuesioner);
        Integer num2 = this.isRequired;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Integer num3 = this.isSebelumPresensi;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
    }

    public KuesionersItem(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3) {
        this.nama = str;
        this.periodeId = num;
        this.wktSelesai = str2;
        this.deskripsi = str3;
        this.url = str4;
        this.persentase = str5;
        this.modeKuesioner = str6;
        this.isRequired = num2;
        this.isSebelumPresensi = num3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ KuesionersItem(java.lang.String r11, java.lang.Integer r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Integer r18, java.lang.Integer r19, int r20, kotlin.jvm.internal.e r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.KuesionersItem.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.e):void");
    }
}
