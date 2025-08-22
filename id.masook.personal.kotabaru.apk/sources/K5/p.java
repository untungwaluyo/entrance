package K5;

import H7.r;
import L5.h;
import L7.d;
import java.util.ArrayList;
import java.util.List;

public interface p {
    Object delete(h hVar, d<? super r> dVar);

    Object deleteAllLokasi(d<? super r> dVar);

    Object getAll(d<? super List<h>> dVar);

    Object insert(ArrayList<h> arrayList, d<? super r> dVar);

    Object searchLokasi(String str, d<? super List<h>> dVar);

    Object update(h hVar, d<? super r> dVar);
}
