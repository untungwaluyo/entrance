package com.facetec.sdk;

import V.C0204n;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.facetec.sdk.C0483j;

/* renamed from: com.facetec.sdk.l0  reason: case insensitive filesystem */
public final /* synthetic */ class C0488l0 implements C0204n, C0483j.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11958a;

    public /* synthetic */ C0488l0(int i6) {
        this.f11958a = i6;
    }

    public Object create() {
        switch (this.f11958a) {
            case 1:
                return Float.valueOf(di.bu());
            case 2:
                return Float.valueOf(di.bn());
            case 3:
                return Float.valueOf(di.bt());
            case 4:
                return Resources.getSystem();
            default:
                return dm.a().getDisplayMetrics();
        }
    }

    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        return bf.d(view, windowInsetsCompat);
    }
}
