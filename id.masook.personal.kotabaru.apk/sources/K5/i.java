package K5;

import H7.r;
import L5.f;
import L7.d;
import java.util.ArrayList;
import java.util.List;

public interface i {
    Object checkVersion(String str, d<? super f> dVar);

    Object delete(f fVar, d<? super r> dVar);

    Object deleteAllJadwal(d<? super r> dVar);

    Object getAll(d<? super List<f>> dVar);

    Object getJadwalReguler(d<? super f> dVar);

    Object getJadwalUser(int i6, d<? super f> dVar);

    Object insert(ArrayList<f> arrayList, d<? super r> dVar);

    Object update(f fVar, d<? super r> dVar);
}
