package com.facetec.sdk;

import android.os.Process;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facetec.sdk.y  reason: case insensitive filesystem */
final class C0513y {

    /* renamed from: g  reason: collision with root package name */
    public static int f13116g;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    boolean f13117a = false;

    /* renamed from: b  reason: collision with root package name */
    boolean f13118b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f13119c = false;

    /* renamed from: d  reason: collision with root package name */
    C0499r f13120d = new C0499r();

    /* renamed from: e  reason: collision with root package name */
    C0505u f13121e = new C0505u();

    private ad a(int i6, int i9) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f13121e.f13070c.size(); i11++) {
            C0499r rVar = this.f13121e.f13070c.get(i11);
            int i12 = 0;
            for (int i13 = 0; i13 < rVar.f12956c.size(); i13++) {
                List list = rVar.f12956c.get(i13);
                int i14 = i9 + i12;
                if (i10 == i6 && i14 < rVar.f12958e.size()) {
                    return rVar.f12958e.get(i14);
                }
                i10++;
                i12 += list.size();
            }
        }
        return new ad();
    }

    public static int c() {
        int i6 = f13116g;
        int i9 = i6 % 8232965;
        f13116g = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int myTid = Process.myTid();
        j = myTid;
        return myTid;
    }

    public final boolean d(List<List<Integer>> list, int i6, C0511x xVar) {
        int i9;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList;
        int i10;
        int i11;
        List list2;
        List list3;
        List list4;
        int i12;
        boolean z12;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList2;
        int i17;
        ad adVar;
        int intValue;
        List<List<Integer>> list5 = list;
        int i18 = i6;
        C0511x xVar2 = xVar;
        int i19 = 1;
        int i20 = 0;
        if (list.size() <= i18) {
            return false;
        }
        List asList = Arrays.asList(ac.a(ac.f(list5.subList(0, i18))));
        int i21 = i18;
        int i22 = 0;
        while (i21 < list.size()) {
            List list6 = list5.get(i21);
            int i23 = 0;
            while (true) {
                if (i23 >= list6.size()) {
                    i9 = 0;
                    z9 = false;
                    break;
                } else if (asList.contains(list6.get(i23))) {
                    i9 = Math.max(i20, i23 - 4);
                    z9 = true;
                    break;
                } else {
                    i23 += 3;
                }
            }
            if (xVar2 == C0511x.INTRA_SESSION || z9) {
                while (i9 < list6.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    int i24 = 0;
                    while (true) {
                        int i25 = i9 + i24;
                        if (i25 >= list6.size()) {
                            break;
                        }
                        int intValue2 = ((Integer) list6.get(i25)).intValue();
                        arrayList3.add(Integer.valueOf(intValue2));
                        if (a(arrayList3)) {
                            break;
                        }
                        if (intValue2 == ((Integer) arrayList3.get(arrayList3.size() - i19)).intValue()) {
                            while (true) {
                                i25 += i19;
                                if (i25 >= list6.size() || intValue2 != (intValue = ((Integer) list6.get(i25)).intValue())) {
                                    break;
                                }
                                arrayList3.add(Integer.valueOf(intValue));
                                i24 += i19;
                            }
                        }
                        i24 += i19;
                    }
                    if (a(arrayList3)) {
                        int i26 = 0;
                        while (i26 < list.size() && (xVar2 == C0511x.INTRA_SESSION || i26 < i18)) {
                            List list7 = list5.get(i26);
                            int i27 = 0;
                            while (i27 < list7.size() - arrayList3.size()) {
                                ArrayList arrayList4 = new ArrayList();
                                int i28 = 0;
                                while (i28 < arrayList3.size()) {
                                    int intValue3 = ((Integer) list7.get(i27 + i28)).intValue();
                                    if (intValue3 == ((Integer) arrayList3.get(i28)).intValue()) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (i27 == i9 && i26 == i21) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (!z10 || z11) {
                                        break;
                                    }
                                    arrayList4.add(Integer.valueOf(intValue3));
                                    if (arrayList4.size() == arrayList3.size()) {
                                        int i29 = i22 + 1;
                                        ArrayList arrayList5 = new ArrayList();
                                        ArrayList arrayList6 = new ArrayList();
                                        if (xVar2 == C0511x.INTER_FACETEC_SESSION) {
                                            list4 = asList;
                                            int i30 = 0;
                                            while (i30 < arrayList3.size()) {
                                                int i31 = i9 + i30;
                                                List list8 = list6;
                                                List list9 = list7;
                                                int i32 = 0;
                                                int i33 = 0;
                                                while (true) {
                                                    if (i32 >= this.f13121e.f13069b.size()) {
                                                        i14 = i28;
                                                        i15 = i29;
                                                        i16 = i9;
                                                        arrayList2 = arrayList3;
                                                        i17 = 1;
                                                        adVar = new ad();
                                                        break;
                                                    }
                                                    C0499r rVar = this.f13121e.f13069b.get(i32);
                                                    i14 = i28;
                                                    i15 = i29;
                                                    i16 = i9;
                                                    int i34 = i33;
                                                    int i35 = 0;
                                                    int i36 = 0;
                                                    while (i35 < rVar.f12956c.size()) {
                                                        List list10 = rVar.f12956c.get(i35);
                                                        arrayList2 = arrayList3;
                                                        int i37 = i31 + i36;
                                                        int i38 = i31;
                                                        if (i34 == i21 && i37 < rVar.f12958e.size()) {
                                                            adVar = rVar.f12958e.get(i37);
                                                            i17 = 1;
                                                            break;
                                                        }
                                                        i34++;
                                                        i36 = list10.size() + i36;
                                                        i35++;
                                                        arrayList3 = arrayList2;
                                                        i31 = i38;
                                                    }
                                                    ArrayList arrayList7 = arrayList3;
                                                    i32++;
                                                    i33 = i34;
                                                    i28 = i14;
                                                    i29 = i15;
                                                    i9 = i16;
                                                    i31 = i31;
                                                }
                                                arrayList5.add(adVar);
                                                i30 += i17;
                                                list6 = list8;
                                                list7 = list9;
                                                i28 = i14;
                                                i29 = i15;
                                                i9 = i16;
                                                arrayList3 = arrayList2;
                                            }
                                            i11 = i28;
                                            i12 = i29;
                                            list3 = list6;
                                            i10 = i9;
                                            arrayList = arrayList3;
                                            list2 = list7;
                                            for (int i39 = 0; i39 < arrayList4.size(); i39++) {
                                                arrayList6.add(a(i26, i27 + i39));
                                            }
                                            this.f13120d.f12962i.add(new ArrayList(Arrays.asList(new List[]{arrayList5, arrayList6})));
                                            z12 = true;
                                        } else {
                                            i11 = i28;
                                            list4 = asList;
                                            i12 = i29;
                                            list3 = list6;
                                            i10 = i9;
                                            arrayList = arrayList3;
                                            list2 = list7;
                                            if (xVar2 != C0511x.INTRA_SESSION) {
                                                i13 = 0;
                                            } else {
                                                i13 = this.f13121e.f13068a;
                                            }
                                            for (int i40 = 0; i40 < arrayList.size(); i40++) {
                                                arrayList5.add(a(i13 + i21, i10 + i40));
                                            }
                                            z12 = true;
                                            for (int i41 = 0; i41 < arrayList4.size(); i41++) {
                                                arrayList6.add(a(i13 + i26, i27 + i41));
                                            }
                                            if (xVar2 == C0511x.INTRA_SESSION) {
                                                this.f13120d.f12955b.add(new ArrayList(Arrays.asList(new List[]{arrayList5, arrayList6})));
                                            } else {
                                                this.f13120d.f12957d.add(new ArrayList(Arrays.asList(new List[]{arrayList5, arrayList6})));
                                            }
                                        }
                                        i22 = i12;
                                        if (i22 == 5) {
                                            return z12;
                                        }
                                    } else {
                                        i11 = i28;
                                        list4 = asList;
                                        list3 = list6;
                                        i10 = i9;
                                        arrayList = arrayList3;
                                        list2 = list7;
                                    }
                                    i28 = i11 + 1;
                                    List<List<Integer>> list11 = list;
                                    int i42 = i6;
                                    asList = list4;
                                    list6 = list3;
                                    list7 = list2;
                                    i9 = i10;
                                    arrayList3 = arrayList;
                                }
                                i27++;
                                List<List<Integer>> list12 = list;
                                int i43 = i6;
                                asList = asList;
                                list6 = list6;
                                list7 = list7;
                                i9 = i9;
                                arrayList3 = arrayList3;
                            }
                            int i44 = i9;
                            ArrayList arrayList8 = arrayList3;
                            i26++;
                            list5 = list;
                            i18 = i6;
                            asList = asList;
                            list6 = list6;
                        }
                    }
                    i9++;
                    list5 = list;
                    i18 = i6;
                    asList = asList;
                    list6 = list6;
                    i19 = 1;
                }
            }
            i21++;
            list5 = list;
            i18 = i6;
            asList = asList;
            i19 = 1;
            i20 = 0;
        }
        if (i22 > 0) {
            return true;
        }
        return false;
    }

    private static boolean a(List<Integer> list) {
        return list.size() >= 3 && ac.h(list);
    }
}
