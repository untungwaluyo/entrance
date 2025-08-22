package id.masook.masookpersonal.data.remote.models;

import L5.a;
import L5.i;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class AktivitasPresensiManual implements Parcelable {
    public static final Parcelable.Creator<AktivitasPresensiManual> CREATOR = new Creator();
    @b("aktivitas")
    private final List<a> aktivitas;
    private final i presensiManual;

    public static final class Creator implements Parcelable.Creator<AktivitasPresensiManual> {
        public final AktivitasPresensiManual createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            i createFromParcel = i.CREATOR.createFromParcel(parcel);
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i6 = 0; i6 != readInt; i6++) {
                arrayList.add(a.CREATOR.createFromParcel(parcel));
            }
            return new AktivitasPresensiManual(createFromParcel, arrayList);
        }

        public final AktivitasPresensiManual[] newArray(int i6) {
            return new AktivitasPresensiManual[i6];
        }
    }

    public AktivitasPresensiManual(i iVar, List<a> list) {
        k.f(iVar, "presensiManual");
        k.f(list, "aktivitas");
        this.presensiManual = iVar;
        this.aktivitas = list;
    }

    public static /* synthetic */ AktivitasPresensiManual copy$default(AktivitasPresensiManual aktivitasPresensiManual, i iVar, List<a> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            iVar = aktivitasPresensiManual.presensiManual;
        }
        if ((i6 & 2) != 0) {
            list = aktivitasPresensiManual.aktivitas;
        }
        return aktivitasPresensiManual.copy(iVar, list);
    }

    public final i component1() {
        return this.presensiManual;
    }

    public final List<a> component2() {
        return this.aktivitas;
    }

    public final AktivitasPresensiManual copy(i iVar, List<a> list) {
        k.f(iVar, "presensiManual");
        k.f(list, "aktivitas");
        return new AktivitasPresensiManual(iVar, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AktivitasPresensiManual)) {
            return false;
        }
        AktivitasPresensiManual aktivitasPresensiManual = (AktivitasPresensiManual) obj;
        return k.a(this.presensiManual, aktivitasPresensiManual.presensiManual) && k.a(this.aktivitas, aktivitasPresensiManual.aktivitas);
    }

    public final List<a> getAktivitas() {
        return this.aktivitas;
    }

    public final i getPresensiManual() {
        return this.presensiManual;
    }

    public int hashCode() {
        return this.aktivitas.hashCode() + (this.presensiManual.hashCode() * 31);
    }

    public String toString() {
        i iVar = this.presensiManual;
        List<a> list = this.aktivitas;
        return "AktivitasPresensiManual(presensiManual=" + iVar + ", aktivitas=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        this.presensiManual.writeToParcel(parcel, i6);
        List<a> list = this.aktivitas;
        parcel.writeInt(list.size());
        for (a writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i6);
        }
    }
}
