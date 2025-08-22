package I7;

import H7.g;
import a.C0252a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public abstract class w extends C0252a {
    public static Object F(LinkedHashMap linkedHashMap, Object obj) {
        k.f(linkedHashMap, "<this>");
        Object obj2 = linkedHashMap.get(obj);
        if (obj2 != null || linkedHashMap.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap G(g... gVarArr) {
        HashMap hashMap = new HashMap(H(gVarArr.length));
        K(hashMap, gVarArr);
        return hashMap;
    }

    public static int H(int i6) {
        if (i6 < 0) {
            return i6;
        }
        if (i6 < 3) {
            return i6 + 1;
        }
        if (i6 < 1073741824) {
            return (int) ((((float) i6) / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map I(g gVar) {
        k.f(gVar, "pair");
        Map singletonMap = Collections.singletonMap(gVar.f2047a, gVar.f2048b);
        k.e(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static LinkedHashMap J(g... gVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(H(gVarArr.length));
        K(linkedHashMap, gVarArr);
        return linkedHashMap;
    }

    public static final void K(HashMap hashMap, g[] gVarArr) {
        for (g gVar : gVarArr) {
            hashMap.put(gVar.f2047a, gVar.f2048b);
        }
    }

    public static Map L(ArrayList arrayList) {
        t tVar = t.f2837a;
        int size = arrayList.size();
        if (size == 0) {
            return tVar;
        }
        if (size == 1) {
            return I((g) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(H(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            linkedHashMap.put(gVar.f2047a, gVar.f2048b);
        }
        return linkedHashMap;
    }

    public static Map M(Map map) {
        k.f(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return t.f2837a;
        }
        if (size != 1) {
            return N(map);
        }
        k.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        k.e(singletonMap, "with(...)");
        return singletonMap;
    }

    public static LinkedHashMap N(Map map) {
        k.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
