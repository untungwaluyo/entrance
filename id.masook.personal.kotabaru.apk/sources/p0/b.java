package P0;

import A1.c;
import K5.h;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.C0310i;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0320t;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.Q;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import s0.C1709q;

public final class b implements C0320t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4531a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4532b;

    public /* synthetic */ b(Object obj, int i6) {
        this.f4531a = i6;
        this.f4532b = obj;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        View view;
        Object obj = this.f4532b;
        switch (this.f4531a) {
            case 0:
                if (nVar == C0315n.ON_CREATE) {
                    vVar.h().f(this);
                    e eVar = (e) obj;
                    Bundle p5 = eVar.a().p("androidx.savedstate.Restarter");
                    if (p5 != null) {
                        ArrayList<String> stringArrayList = p5.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            for (String next : stringArrayList) {
                                try {
                                    Class<? extends U> asSubclass = Class.forName(next, false, b.class.getClassLoader()).asSubclass(c.class);
                                    k.c(asSubclass);
                                    try {
                                        Constructor<? extends U> declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(new Object[0]);
                                            k.c(newInstance);
                                            c cVar = (c) newInstance;
                                            if (eVar instanceof b0) {
                                                a0 f9 = ((b0) eVar).f();
                                                h a3 = eVar.a();
                                                f9.getClass();
                                                LinkedHashMap linkedHashMap = f9.f7613a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str = (String) it.next();
                                                    k.f(str, "key");
                                                    X x = (X) linkedHashMap.get(str);
                                                    if (x != null) {
                                                        Q.a(x, a3, eVar.h());
                                                    }
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    a3.I();
                                                }
                                            } else {
                                                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + eVar).toString());
                                            }
                                        } catch (Exception e9) {
                                            throw new RuntimeException(c.j("Failed to instantiate ", next), e9);
                                        }
                                    } catch (NoSuchMethodException e10) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
                                    }
                                } catch (ClassNotFoundException e11) {
                                    throw new RuntimeException(c.k("Class ", next, " wasn't found"), e11);
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    return;
                }
                throw new AssertionError("Next event must be ON_CREATE");
            case 1:
                new HashMap();
                C0310i[] iVarArr = (C0310i[]) obj;
                if (iVarArr.length > 0) {
                    C0310i iVar = iVarArr[0];
                    throw null;
                } else if (iVarArr.length > 0) {
                    C0310i iVar2 = iVarArr[0];
                    throw null;
                } else {
                    return;
                }
            case 2:
                if (nVar == C0315n.ON_CREATE) {
                    vVar.h().f(this);
                    ((S) obj).b();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nVar).toString());
            case 3:
                int i6 = ComponentActivity.f6824s;
                ComponentActivity componentActivity = (ComponentActivity) obj;
                if (componentActivity.f6828e == null) {
                    d.h hVar = (d.h) componentActivity.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        componentActivity.f6828e = hVar.f15482a;
                    }
                    if (componentActivity.f6828e == null) {
                        componentActivity.f6828e = new a0();
                    }
                }
                componentActivity.f7199a.f(this);
                return;
            default:
                if (nVar == C0315n.ON_STOP && (view = ((C1709q) obj).f23076G) != null) {
                    view.cancelPendingInputEvents();
                    return;
                }
                return;
        }
    }
}
