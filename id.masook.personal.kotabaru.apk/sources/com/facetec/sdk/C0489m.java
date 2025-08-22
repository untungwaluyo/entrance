package com.facetec.sdk;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* renamed from: com.facetec.sdk.m  reason: case insensitive filesystem */
public class C0489m {

    /* renamed from: l  reason: collision with root package name */
    public static int f11961l;

    /* renamed from: m  reason: collision with root package name */
    public static int f11962m;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<String> f11963a;

    /* renamed from: b  reason: collision with root package name */
    C0501s f11964b;

    /* renamed from: c  reason: collision with root package name */
    String f11965c;

    /* renamed from: d  reason: collision with root package name */
    String f11966d;

    /* renamed from: e  reason: collision with root package name */
    String f11967e;

    /* renamed from: f  reason: collision with root package name */
    int f11968f;

    /* renamed from: g  reason: collision with root package name */
    String f11969g;

    /* renamed from: h  reason: collision with root package name */
    String f11970h;

    /* renamed from: i  reason: collision with root package name */
    boolean f11971i;
    String j;

    public /* synthetic */ C0489m() {
    }

    public static C0489m a(byte[] bArr) {
        return (C0489m) new ec().d().e().e(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8), C0489m.class);
    }

    public static int d() {
        int i6 = f11961l;
        int i9 = i6 % 6067707;
        f11961l = i6 + 1;
        if (i9 != 0) {
            return f11962m;
        }
        int priority = Thread.currentThread().getPriority();
        f11962m = priority;
        return priority;
    }

    public C0489m(String str, C0501s sVar, ArrayList<String> arrayList, String str2, String str3, String str4, String str5, boolean z9) {
        this.f11966d = str;
        this.f11964b = sVar;
        this.f11963a = arrayList;
        this.f11967e = null;
        this.f11965c = str2;
        this.f11970h = str3;
        this.f11969g = str4;
        this.j = str5;
        this.f11971i = z9;
        this.f11968f = 0;
    }
}
