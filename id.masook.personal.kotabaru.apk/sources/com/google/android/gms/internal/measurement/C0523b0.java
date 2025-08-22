package com.google.android.gms.internal.measurement;

import I2.D;
import P2.b;
import Q2.a;
import Q2.c;
import Q2.d;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import b3.F0;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.b0  reason: case insensitive filesystem */
public final class C0523b0 extends C0553h0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f13420e = 3;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f13421f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f13422g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f13423h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0523b0(C0568k0 k0Var, Activity activity, G g5) {
        super(k0Var.f13569a, true);
        this.f13422g = activity;
        this.f13423h = g5;
        this.f13421f = k0Var;
    }

    public final void a() {
        Boolean bool;
        boolean z9;
        boolean z10;
        c cVar;
        Boolean bool2;
        Bundle bundle;
        switch (this.f13420e) {
            case 0:
                try {
                    Context context = (Context) this.f13422g;
                    D.g(context);
                    String a3 = F0.a(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(a3)) {
                        a3 = F0.a(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", a3);
                    J j = null;
                    if (identifier == 0) {
                        bool2 = null;
                    } else {
                        try {
                            bool2 = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            bool = null;
                        }
                    }
                    bool = bool2;
                    C0573l0 l0Var = (C0573l0) this.f13421f;
                    if (bool == null || !bool.booleanValue()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    l0Var.getClass();
                    if (z9) {
                        try {
                            cVar = d.f4751c;
                        } catch (a e9) {
                            l0Var.b(e9, true, false);
                        }
                    } else {
                        cVar = d.f4750b;
                    }
                    j = I.asInterface(d.c(context, cVar, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    l0Var.f13580f = j;
                    if (l0Var.f13580f != null) {
                        int a7 = d.a(context, ModuleDescriptor.MODULE_ID);
                        int d9 = d.d(context, false, ModuleDescriptor.MODULE_ID);
                        int max = Math.max(a7, d9);
                        if (Boolean.TRUE.equals(bool) || d9 < a7) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        U u9 = new U(130000, (long) max, z10, (Bundle) this.f13423h, F0.a(context));
                        J j5 = l0Var.f13580f;
                        D.g(j5);
                        j5.initialize(new b(context), u9, this.f13548a);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    ((C0573l0) this.f13421f).b(e10, true, false);
                    return;
                }
            case 1:
                J j9 = ((C0573l0) this.f13421f).f13580f;
                D.g(j9);
                j9.getMaxUserProperties((String) this.f13422g, (G) this.f13423h);
                return;
            case 2:
                Bundle bundle2 = (Bundle) this.f13423h;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                } else {
                    bundle = null;
                }
                J j10 = ((C0568k0) this.f13421f).f13569a.f13580f;
                D.g(j10);
                j10.onActivityCreatedByScionActivityInfo(W.a((Activity) this.f13422g), bundle, this.f13549b);
                return;
            default:
                J j11 = ((C0568k0) this.f13421f).f13569a.f13580f;
                D.g(j11);
                j11.onActivitySaveInstanceStateByScionActivityInfo(W.a((Activity) this.f13422g), (G) this.f13423h, this.f13549b);
                return;
        }
    }

    public void b() {
        switch (this.f13420e) {
            case 1:
                ((G) this.f13423h).p((Bundle) null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0523b0(C0568k0 k0Var, Bundle bundle, Activity activity) {
        super(k0Var.f13569a, true);
        this.f13423h = bundle;
        this.f13422g = activity;
        this.f13421f = k0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0523b0(C0573l0 l0Var, Context context, Bundle bundle) {
        super(l0Var, true);
        this.f13422g = context;
        this.f13423h = bundle;
        Objects.requireNonNull(l0Var);
        this.f13421f = l0Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0523b0(C0573l0 l0Var, String str, G g5) {
        super(l0Var, true);
        this.f13422g = str;
        this.f13423h = g5;
        this.f13421f = l0Var;
    }
}
