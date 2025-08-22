package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final class DataRiwayatBottom {
    @b("Kategori")
    private ArrayList<String> Kategori;
    @b("isAturTanggal")
    private boolean isAturTanggal;
    @b("isOnlyDate")
    private boolean isOnlyDate;
    @b("isOnlyKategori")
    private boolean isOnlyKategori;
    @b("tglAwal")
    private String tglAwal;
    @b("tglEnd")
    private String tglEnd;

    public DataRiwayatBottom(String str, String str2, ArrayList<String> arrayList, boolean z9, boolean z10, boolean z11) {
        k.f(str, "tglAwal");
        k.f(str2, "tglEnd");
        k.f(arrayList, "Kategori");
        this.tglAwal = str;
        this.tglEnd = str2;
        this.Kategori = arrayList;
        this.isAturTanggal = z9;
        this.isOnlyDate = z10;
        this.isOnlyKategori = z11;
    }

    public static /* synthetic */ DataRiwayatBottom copy$default(DataRiwayatBottom dataRiwayatBottom, String str, String str2, ArrayList<String> arrayList, boolean z9, boolean z10, boolean z11, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = dataRiwayatBottom.tglAwal;
        }
        if ((i6 & 2) != 0) {
            str2 = dataRiwayatBottom.tglEnd;
        }
        String str3 = str2;
        if ((i6 & 4) != 0) {
            arrayList = dataRiwayatBottom.Kategori;
        }
        ArrayList<String> arrayList2 = arrayList;
        if ((i6 & 8) != 0) {
            z9 = dataRiwayatBottom.isAturTanggal;
        }
        boolean z12 = z9;
        if ((i6 & 16) != 0) {
            z10 = dataRiwayatBottom.isOnlyDate;
        }
        boolean z13 = z10;
        if ((i6 & 32) != 0) {
            z11 = dataRiwayatBottom.isOnlyKategori;
        }
        return dataRiwayatBottom.copy(str, str3, arrayList2, z12, z13, z11);
    }

    public final String component1() {
        return this.tglAwal;
    }

    public final String component2() {
        return this.tglEnd;
    }

    public final ArrayList<String> component3() {
        return this.Kategori;
    }

    public final boolean component4() {
        return this.isAturTanggal;
    }

    public final boolean component5() {
        return this.isOnlyDate;
    }

    public final boolean component6() {
        return this.isOnlyKategori;
    }

    public final DataRiwayatBottom copy(String str, String str2, ArrayList<String> arrayList, boolean z9, boolean z10, boolean z11) {
        k.f(str, "tglAwal");
        k.f(str2, "tglEnd");
        k.f(arrayList, "Kategori");
        return new DataRiwayatBottom(str, str2, arrayList, z9, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataRiwayatBottom)) {
            return false;
        }
        DataRiwayatBottom dataRiwayatBottom = (DataRiwayatBottom) obj;
        return k.a(this.tglAwal, dataRiwayatBottom.tglAwal) && k.a(this.tglEnd, dataRiwayatBottom.tglEnd) && k.a(this.Kategori, dataRiwayatBottom.Kategori) && this.isAturTanggal == dataRiwayatBottom.isAturTanggal && this.isOnlyDate == dataRiwayatBottom.isOnlyDate && this.isOnlyKategori == dataRiwayatBottom.isOnlyKategori;
    }

    public final ArrayList<String> getKategori() {
        return this.Kategori;
    }

    public final String getTglAwal() {
        return this.tglAwal;
    }

    public final String getTglEnd() {
        return this.tglEnd;
    }

    public int hashCode() {
        int i6;
        int i9;
        int hashCode = (this.Kategori.hashCode() + c.d(this.tglEnd, this.tglAwal.hashCode() * 31, 31)) * 31;
        int i10 = 1237;
        if (this.isAturTanggal) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i11 = (hashCode + i6) * 31;
        if (this.isOnlyDate) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i12 = (i11 + i9) * 31;
        if (this.isOnlyKategori) {
            i10 = 1231;
        }
        return i12 + i10;
    }

    public final boolean isAturTanggal() {
        return this.isAturTanggal;
    }

    public final boolean isOnlyDate() {
        return this.isOnlyDate;
    }

    public final boolean isOnlyKategori() {
        return this.isOnlyKategori;
    }

    public final void setAturTanggal(boolean z9) {
        this.isAturTanggal = z9;
    }

    public final void setKategori(ArrayList<String> arrayList) {
        k.f(arrayList, "<set-?>");
        this.Kategori = arrayList;
    }

    public final void setOnlyDate(boolean z9) {
        this.isOnlyDate = z9;
    }

    public final void setOnlyKategori(boolean z9) {
        this.isOnlyKategori = z9;
    }

    public final void setTglAwal(String str) {
        k.f(str, "<set-?>");
        this.tglAwal = str;
    }

    public final void setTglEnd(String str) {
        k.f(str, "<set-?>");
        this.tglEnd = str;
    }

    public String toString() {
        String str = this.tglAwal;
        String str2 = this.tglEnd;
        ArrayList<String> arrayList = this.Kategori;
        boolean z9 = this.isAturTanggal;
        boolean z10 = this.isOnlyDate;
        boolean z11 = this.isOnlyKategori;
        return "DataRiwayatBottom(tglAwal=" + str + ", tglEnd=" + str2 + ", Kategori=" + arrayList + ", isAturTanggal=" + z9 + ", isOnlyDate=" + z10 + ", isOnlyKategori=" + z11 + ")";
    }
}
