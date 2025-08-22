package com.facetec.sdk;

import android.os.Process;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;

final class ac {

    /* renamed from: a  reason: collision with root package name */
    public static int f9579a;

    /* renamed from: d  reason: collision with root package name */
    public static int f9580d;

    public static Integer[] a(List<Integer> list) {
        return (Integer[]) new HashSet(list).toArray(new Integer[0]);
    }

    public static List<List<Integer>> b(List<C0499r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            arrayList.addAll(list.get(i6).f12956c);
        }
        return arrayList;
    }

    public static JSONArray c(List<List<ad>> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i6 = 0; i6 < list.size(); i6++) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i9 = 0; i9 < list.get(i6).size(); i9++) {
                jSONArray2.put(((ad) list.get(i6).get(i9)).e());
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    public static C0499r d(List<C0499r> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            arrayList.addAll(list.get(i6).f12956c);
            arrayList2.addAll(list.get(i6).f12958e);
        }
        C0499r rVar = new C0499r();
        rVar.f12956c = arrayList;
        rVar.f12958e = arrayList2;
        return rVar;
    }

    public static JSONArray e(List<List<List<ad>>> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i6 = 0; i6 < list.size(); i6++) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i9 = 0; i9 < list.get(i6).size(); i9++) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i10 = 0; i10 < list.get(i6).size(); i10++) {
                    jSONArray3.put(((ad) ((List) list.get(i6).get(i9)).get(i10)).e());
                }
                jSONArray2.put(jSONArray3);
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    public static List f(List list) {
        ArrayList arrayList = list;
        int i6 = 0;
        while (i6 <= 0) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    if (arrayList.get(i9) instanceof List) {
                        arrayList2.addAll((Collection) arrayList.get(i9));
                    } else {
                        arrayList2.add(arrayList.get(i9));
                    }
                }
                i6++;
                arrayList = arrayList2;
            } catch (Exception unused) {
                return list;
            }
        }
        return arrayList;
    }

    public static boolean h(List<Integer> list) {
        if (a(list).length >= 3) {
            return true;
        }
        return false;
    }

    public static int a() {
        int i6 = f9579a;
        int i9 = i6 % 9600886;
        f9579a = i6 + 1;
        if (i9 != 0) {
            return f9580d;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f9580d = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public static int b(String str) {
        return Math.round(((float) str.getBytes(StandardCharsets.UTF_8).length) / 1000.0f);
    }
}
