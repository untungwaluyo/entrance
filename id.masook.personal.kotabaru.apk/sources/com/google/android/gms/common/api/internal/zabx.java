package com.google.android.gms.common.api.internal;

import H2.l;
import S2.e;
import U3.a;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import io.sentry.internal.debugmeta.c;

public final class zabx extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public Context f13191a;

    /* renamed from: b  reason: collision with root package name */
    public final c f13192b;

    public zabx(c cVar) {
        this.f13192b = cVar;
    }

    public final void onReceive(Context context, Intent intent) {
        String str;
        Uri data = intent.getData();
        if (data != null) {
            str = data.getSchemeSpecificPart();
        } else {
            str = null;
        }
        if ("com.google.android.gms".equals(str)) {
            c cVar = this.f13192b;
            l lVar = (l) ((a) cVar.f18996c).f5571c;
            lVar.f1926c.set((Object) null);
            e eVar = lVar.f1930g.f1917n;
            eVar.sendMessage(eVar.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) cVar.f18995b;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f13191a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f13191a = null;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }
}
