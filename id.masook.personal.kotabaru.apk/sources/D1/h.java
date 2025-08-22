package d1;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import c1.G;
import com.facebook.stetho.server.http.HttpStatus;
import g6.C0994j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l1.q;
import l1.r;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f15609a = 0;

    static {
        G.c("Schedulers");
    }

    public static void a(C0994j jVar, G g5, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            g5.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jVar.markWorkSpecScheduled(((q) it.next()).f20384a, currentTimeMillis);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public static void b(C0433b bVar, WorkDatabase workDatabase, List list) {
        List list2;
        if (list != null && list.size() != 0) {
            r A9 = workDatabase.A();
            workDatabase.c();
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    C0994j jVar = (C0994j) A9;
                    list2 = jVar.getEligibleWorkForSchedulingWithContentUris();
                    a(jVar, bVar.f9006d, (ArrayList) list2);
                } else {
                    list2 = null;
                }
                C0994j jVar2 = (C0994j) A9;
                List eligibleWorkForScheduling = jVar2.getEligibleWorkForScheduling(bVar.j);
                a(jVar2, bVar.f9006d, (ArrayList) eligibleWorkForScheduling);
                if (list2 != null) {
                    ((ArrayList) eligibleWorkForScheduling).addAll(list2);
                }
                List allEligibleWorkSpecsForScheduling = jVar2.getAllEligibleWorkSpecsForScheduling(HttpStatus.HTTP_OK);
                workDatabase.t();
                workDatabase.g();
                ArrayList arrayList = (ArrayList) eligibleWorkForScheduling;
                if (arrayList.size() > 0) {
                    q[] qVarArr = (q[]) arrayList.toArray(new q[arrayList.size()]);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C0838e eVar = (C0838e) it.next();
                        if (eVar.e()) {
                            eVar.c(qVarArr);
                        }
                    }
                }
                ArrayList arrayList2 = (ArrayList) allEligibleWorkSpecsForScheduling;
                if (arrayList2.size() > 0) {
                    q[] qVarArr2 = (q[]) arrayList2.toArray(new q[arrayList2.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C0838e eVar2 = (C0838e) it2.next();
                        if (!eVar2.e()) {
                            eVar2.c(qVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.g();
                throw th;
            }
        }
    }
}
