package com.facetec.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

final class cq extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<bg> f10601b;

    public cq(Activity activity) {
        this.f10601b = new WeakReference<>((bg) activity);
    }

    public final void onReceive(Context context, Intent intent) {
        if (bh.c()) {
            C0497q.d((Context) this.f10601b.get(), C0469c.POWER_BUTTON_PRESSED, (String) null, (Throwable) null);
        }
    }
}
