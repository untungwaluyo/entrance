package com.facetec.sdk;

import android.support.v4.media.session.h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facetec.sdk.u  reason: case insensitive filesystem */
final class C0505u {

    /* renamed from: g  reason: collision with root package name */
    public static int f13067g;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    int f13068a = 0;

    /* renamed from: b  reason: collision with root package name */
    List<C0499r> f13069b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    List<C0499r> f13070c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    List<List<Integer>> f13071d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    List<List<Integer>> f13072e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    List<List<Integer>> f13073f = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    List<List<List<Integer>>> f13074h = new ArrayList();

    public static int a() {
        int i6 = f13067g;
        int i9 = i6 % 6918074;
        f13067g = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int i10 = h.i(1217067624);
        j = i10;
        return i10;
    }
}
