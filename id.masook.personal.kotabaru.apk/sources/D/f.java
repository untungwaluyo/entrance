package d;

import K5.h;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import e.C0859a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import s0.C1709q;
import s0.s;

public final /* synthetic */ class f implements C0859a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15479b;

    public /* synthetic */ f(ComponentActivity componentActivity, int i6) {
        this.f15478a = i6;
        this.f15479b = componentActivity;
    }

    public final void a(ComponentActivity componentActivity) {
        ComponentActivity componentActivity2 = this.f15479b;
        switch (this.f15478a) {
            case 0:
                int i6 = ComponentActivity.f6824s;
                k.f(componentActivity, "it");
                Bundle p5 = ((h) componentActivity2.f6827d.f3556c).p("android:support:activity-result");
                if (p5 != null) {
                    j jVar = componentActivity2.f6832i;
                    jVar.getClass();
                    ArrayList<Integer> integerArrayList = p5.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = p5.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = p5.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            jVar.f15490d.addAll(stringArrayList2);
                        }
                        Bundle bundle = p5.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = jVar.f15493g;
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        int size = stringArrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            String str = stringArrayList.get(i9);
                            LinkedHashMap linkedHashMap = jVar.f15488b;
                            boolean containsKey = linkedHashMap.containsKey(str);
                            LinkedHashMap linkedHashMap2 = jVar.f15487a;
                            if (containsKey) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    w.a(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i9);
                            k.e(num2, "rcs[i]");
                            int intValue = num2.intValue();
                            String str2 = stringArrayList.get(i9);
                            k.e(str2, "keys[i]");
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(intValue), str3);
                            linkedHashMap.put(str3, Integer.valueOf(intValue));
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                s sVar = (s) ((FragmentActivity) componentActivity2).f7541t.f16829a;
                sVar.f23118d.b(sVar, sVar, (C1709q) null);
                return;
        }
    }
}
