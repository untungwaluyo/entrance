package J1;

import B1.j;
import C.c;
import H1.h;
import com.bumptech.glide.load.data.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final c f3098a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3099b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3100c;

    public x(Class cls, Class cls2, Class cls3, List list, c cVar) {
        this.f3098a = cVar;
        if (!list.isEmpty()) {
            this.f3099b = list;
            this.f3100c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final z a(int i6, int i9, j jVar, h hVar, g gVar) {
        z zVar;
        c cVar = this.f3098a;
        List list = (List) cVar.j();
        try {
            List list2 = this.f3099b;
            int size = list2.size();
            zVar = null;
            for (int i10 = 0; i10 < size; i10++) {
                zVar = ((l) list2.get(i10)).a(i6, i9, jVar, hVar, gVar);
                if (zVar != null) {
                    break;
                }
            }
        } catch (v e9) {
            list.add(e9);
        } catch (Throwable th) {
            cVar.A(list);
            throw th;
        }
        if (zVar != null) {
            cVar.A(list);
            return zVar;
        }
        throw new v(this.f3100c, new ArrayList(list));
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3099b.toArray()) + '}';
    }
}
