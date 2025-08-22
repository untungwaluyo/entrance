package id.masook.masookpersonal.data.remote.models.cuti;

import T4.b;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class MStatusDaftarCuti {
    @b("k_status")
    private final Integer kStatus;
    @b("status")
    private final String status;

    public MStatusDaftarCuti() {
        this((Integer) null, (String) null, 3, (e) null);
    }

    public static /* synthetic */ MStatusDaftarCuti copy$default(MStatusDaftarCuti mStatusDaftarCuti, Integer num, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = mStatusDaftarCuti.kStatus;
        }
        if ((i6 & 2) != 0) {
            str = mStatusDaftarCuti.status;
        }
        return mStatusDaftarCuti.copy(num, str);
    }

    public final Integer component1() {
        return this.kStatus;
    }

    public final String component2() {
        return this.status;
    }

    public final MStatusDaftarCuti copy(Integer num, String str) {
        return new MStatusDaftarCuti(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MStatusDaftarCuti)) {
            return false;
        }
        MStatusDaftarCuti mStatusDaftarCuti = (MStatusDaftarCuti) obj;
        return k.a(this.kStatus, mStatusDaftarCuti.kStatus) && k.a(this.status, mStatusDaftarCuti.status);
    }

    public final Integer getKStatus() {
        return this.kStatus;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.kStatus;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.status;
        if (str != null) {
            i6 = str.hashCode();
        }
        return hashCode + i6;
    }

    public String toString() {
        Integer num = this.kStatus;
        String str = this.status;
        return "MStatusDaftarCuti(kStatus=" + num + ", status=" + str + ")";
    }

    public MStatusDaftarCuti(Integer num, String str) {
        this.kStatus = num;
        this.status = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MStatusDaftarCuti(Integer num, String str, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : str);
    }
}
