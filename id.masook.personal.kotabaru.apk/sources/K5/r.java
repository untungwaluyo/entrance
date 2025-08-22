package K5;

import L5.i;
import L7.d;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import java.util.List;

public interface r {
    Object deleteAllUserManual(d<? super H7.r> dVar);

    Object deleteRowUserManual(long j, d<? super H7.r> dVar);

    List<i> getAllAbsensiManual();

    Object getAllAbsensiManualsus(d<? super List<i>> dVar);

    Object getPhotoPath(int i6, d<? super String> dVar);

    Object getPresensiWithAktivitas(d<? super List<AktivitasPresensiManual>> dVar);

    Object getRecentAbsensiManual(d<? super List<i>> dVar);

    Object insert(i iVar, d<? super Long> dVar);
}
