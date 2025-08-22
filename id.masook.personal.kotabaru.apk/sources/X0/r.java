package X0;

import android.view.ViewGroup;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import u.e;
import u.i;

public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final C0244a f6360a = new C0244a();

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadLocal f6361b = new ThreadLocal();

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayList f6362c = new ArrayList();

    /* JADX WARNING: type inference failed for: r0v6, types: [X0.q, android.view.ViewTreeObserver$OnPreDrawListener, java.lang.Object, android.view.View$OnAttachStateChangeListener] */
    public static void a(ViewGroup viewGroup, n nVar) {
        ArrayList arrayList = f6362c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (nVar == null) {
                nVar = f6360a;
            }
            n i6 = nVar.clone();
            ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).y(viewGroup);
                }
            }
            i6.g(viewGroup, true);
            if (viewGroup.getTag(R.id.transition_current_scene) == null) {
                viewGroup.setTag(R.id.transition_current_scene, (Object) null);
                ? obj = new Object();
                obj.f6358a = i6;
                obj.f6359b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(obj);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(obj);
                return;
            }
            throw new ClassCastException();
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [u.i, java.lang.Object, u.e] */
    public static e b() {
        e eVar;
        ThreadLocal threadLocal = f6361b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (eVar = (e) weakReference.get()) != null) {
            return eVar;
        }
        ? iVar = new i(0);
        threadLocal.set(new WeakReference(iVar));
        return iVar;
    }
}
