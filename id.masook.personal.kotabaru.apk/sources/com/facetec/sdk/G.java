package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.au;
import com.facetec.sdk.bf;
import com.facetec.sdk.dy;
import com.facetec.sdk.gd;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

public final /* synthetic */ class G implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9432a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9433b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9434c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f9435d;

    public /* synthetic */ G(Object obj, Object obj2, Object obj3, int i6) {
        this.f9432a = i6;
        this.f9433b = obj;
        this.f9434c = obj2;
        this.f9435d = obj3;
    }

    public final void run() {
        switch (this.f9432a) {
            case 0:
                ah.a((Timer) this.f9433b, (TimerTask) this.f9434c, (Runnable) this.f9435d);
                return;
            case 1:
                au.d((au.b) this.f9433b, (au.c) this.f9434c, (String) this.f9435d);
                return;
            case 2:
                ((ay) this.f9433b).c((Context) this.f9434c, (bf) this.f9435d);
                return;
            case 3:
                ((bf) this.f9433b).a((String) this.f9434c, (C0497q.e) this.f9435d);
                return;
            case 4:
                ((bf) this.f9433b).d((String) this.f9434c, (bf.d) this.f9435d);
                return;
            case 5:
                ((bf) this.f9433b).e((bp) this.f9434c, (String) this.f9435d);
                return;
            case 6:
                bh.b(1306710218, bw.d(), -1306710214, new Object[]{(String) this.f9433b, (Context) this.f9434c, (FaceTecSDK.InitializeCallback) this.f9435d}, bw.d(), gd.AnonymousClass34.b(), pa.e());
                return;
            case 7:
                ((C0491n) this.f9433b).e((Context) this.f9434c, (al) this.f9435d);
                return;
            case 8:
                C0497q.a((C0469c) this.f9433b, (ej) this.f9434c, (Context) this.f9435d);
                return;
            case 9:
                ((ce) this.f9433b).b((Context) (Activity) this.f9434c, (JSONObject) this.f9435d);
                return;
            default:
                ((dy) this.f9433b).d((dy.c) this.f9434c, (dz) this.f9435d);
                return;
        }
    }
}
