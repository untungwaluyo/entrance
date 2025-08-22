package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.vendor.gson.stream.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import w.C1807a;

/* renamed from: io.sentry.d1  reason: case insensitive filesystem */
public final class C1196d1 implements C1269y0 {

    /* renamed from: A  reason: collision with root package name */
    public final HashMap f18901A;

    /* renamed from: B  reason: collision with root package name */
    public String f18902B = null;

    /* renamed from: C  reason: collision with root package name */
    public ConcurrentHashMap f18903C;

    /* renamed from: a  reason: collision with root package name */
    public final File f18904a;

    /* renamed from: b  reason: collision with root package name */
    public final Callable f18905b;

    /* renamed from: c  reason: collision with root package name */
    public int f18906c;

    /* renamed from: d  reason: collision with root package name */
    public String f18907d;

    /* renamed from: e  reason: collision with root package name */
    public String f18908e;

    /* renamed from: f  reason: collision with root package name */
    public String f18909f;

    /* renamed from: g  reason: collision with root package name */
    public String f18910g;

    /* renamed from: h  reason: collision with root package name */
    public String f18911h;

    /* renamed from: i  reason: collision with root package name */
    public String f18912i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public String f18913k;

    /* renamed from: l  reason: collision with root package name */
    public List f18914l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    public String f18915m;

    /* renamed from: n  reason: collision with root package name */
    public String f18916n;

    /* renamed from: o  reason: collision with root package name */
    public String f18917o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f18918p;

    /* renamed from: q  reason: collision with root package name */
    public String f18919q;

    /* renamed from: r  reason: collision with root package name */
    public String f18920r;

    /* renamed from: s  reason: collision with root package name */
    public String f18921s;

    /* renamed from: t  reason: collision with root package name */
    public String f18922t;

    /* renamed from: u  reason: collision with root package name */
    public String f18923u;

    /* renamed from: v  reason: collision with root package name */
    public String f18924v;

    /* renamed from: w  reason: collision with root package name */
    public String f18925w;
    public String x;

    /* renamed from: y  reason: collision with root package name */
    public String f18926y;

    /* renamed from: z  reason: collision with root package name */
    public Date f18927z;

    public C1196d1(File file, Date date, ArrayList arrayList, String str, String str2, String str3, String str4, int i6, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, HashMap hashMap) {
        String str14;
        String str15;
        String str16 = str13;
        this.f18904a = file;
        this.f18927z = date;
        this.f18913k = str5;
        this.f18905b = callable;
        this.f18906c = i6;
        this.f18907d = Locale.getDefault().toString();
        String str17 = "";
        this.f18908e = str6 != null ? str6 : str17;
        this.f18909f = str7 != null ? str7 : str17;
        this.f18912i = str8 != null ? str8 : str17;
        this.j = bool != null ? bool.booleanValue() : false;
        if (str9 != null) {
            str14 = str9;
        } else {
            str14 = "0";
        }
        this.f18915m = str14;
        this.f18910g = str17;
        this.f18911h = "android";
        this.f18916n = "android";
        this.f18917o = str10 != null ? str10 : str17;
        this.f18918p = arrayList;
        this.f18919q = str.isEmpty() ? "unknown" : str;
        this.f18920r = str4;
        this.f18921s = str17;
        this.f18922t = str11 != null ? str11 : str17;
        this.f18923u = str2;
        this.f18924v = str3;
        this.f18925w = C1807a.m();
        if (str12 != null) {
            str15 = str12;
        } else {
            str15 = "production";
        }
        this.x = str15;
        this.f18926y = str16;
        if (!str16.equals("normal") && !this.f18926y.equals("timeout") && !this.f18926y.equals("backgrounded")) {
            this.f18926y = "normal";
        }
        this.f18901A = hashMap;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("android_api_level");
        nVar.E(iLogger, Integer.valueOf(this.f18906c));
        nVar.p("device_locale");
        nVar.E(iLogger, this.f18907d);
        nVar.p("device_manufacturer");
        nVar.H(this.f18908e);
        nVar.p("device_model");
        nVar.H(this.f18909f);
        nVar.p("device_os_build_number");
        nVar.H(this.f18910g);
        nVar.p("device_os_name");
        nVar.H(this.f18911h);
        nVar.p("device_os_version");
        nVar.H(this.f18912i);
        nVar.p("device_is_emulator");
        nVar.I(this.j);
        nVar.p("architecture");
        nVar.E(iLogger, this.f18913k);
        nVar.p("device_cpu_frequencies");
        nVar.E(iLogger, this.f18914l);
        nVar.p("device_physical_memory_bytes");
        nVar.H(this.f18915m);
        nVar.p("platform");
        nVar.H(this.f18916n);
        nVar.p("build_id");
        nVar.H(this.f18917o);
        nVar.p("transaction_name");
        nVar.H(this.f18919q);
        nVar.p("duration_ns");
        nVar.H(this.f18920r);
        nVar.p("version_name");
        nVar.H(this.f18922t);
        nVar.p("version_code");
        nVar.H(this.f18921s);
        ArrayList arrayList = this.f18918p;
        if (!arrayList.isEmpty()) {
            nVar.p("transactions");
            nVar.E(iLogger, arrayList);
        }
        nVar.p("transaction_id");
        nVar.H(this.f18923u);
        nVar.p("trace_id");
        nVar.H(this.f18924v);
        nVar.p("profile_id");
        nVar.H(this.f18925w);
        nVar.p("environment");
        nVar.H(this.x);
        nVar.p("truncation_reason");
        nVar.H(this.f18926y);
        if (this.f18902B != null) {
            nVar.p("sampled_profile");
            nVar.H(this.f18902B);
        }
        String str = ((c) nVar.f5930b).f19512d;
        nVar.z("");
        nVar.p("measurements");
        nVar.E(iLogger, this.f18901A);
        nVar.z(str);
        nVar.p("timestamp");
        nVar.E(iLogger, this.f18927z);
        ConcurrentHashMap concurrentHashMap = this.f18903C;
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                h.y(this.f18903C, str2, nVar, str2, iLogger);
            }
        }
        nVar.f();
    }
}
