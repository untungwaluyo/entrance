package d;

import D8.a;
import H7.g;
import I7.w;
import P0.d;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0315n;
import com.bumptech.glide.c;
import i8.C1127F;
import i8.C1154y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import s0.C1690F;

public final /* synthetic */ class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15476a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15477b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f15476a = i6;
        this.f15477b = obj;
    }

    public final Bundle a() {
        g[] gVarArr;
        Object obj = this.f15477b;
        switch (this.f15476a) {
            case 0:
                int i6 = ComponentActivity.f6824s;
                Bundle bundle = new Bundle();
                j jVar = ((ComponentActivity) obj).f6832i;
                jVar.getClass();
                LinkedHashMap linkedHashMap = jVar.f15488b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(jVar.f15490d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(jVar.f15493g));
                return bundle;
            case 1:
                int i9 = FragmentActivity.f7540y;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                do {
                } while (FragmentActivity.o(fragmentActivity.n()));
                fragmentActivity.f7542u.d(C0315n.ON_STOP);
                return new Bundle();
            case 2:
                return ((C1690F) obj).T();
            default:
                a aVar = (a) obj;
                for (Map.Entry entry : w.M((LinkedHashMap) aVar.f674f).entrySet()) {
                    aVar.w(((C1127F) ((C1154y) entry.getValue())).h(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : w.M((LinkedHashMap) aVar.f672d).entrySet()) {
                    aVar.w(((d) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) aVar.f671c;
                if (linkedHashMap2.isEmpty()) {
                    gVarArr = new g[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        arrayList.add(new g((String) entry3.getKey(), entry3.getValue()));
                    }
                    gVarArr = (g[]) arrayList.toArray(new g[0]);
                }
                return c.c((g[]) Arrays.copyOf(gVarArr, gVarArr.length));
        }
    }
}
