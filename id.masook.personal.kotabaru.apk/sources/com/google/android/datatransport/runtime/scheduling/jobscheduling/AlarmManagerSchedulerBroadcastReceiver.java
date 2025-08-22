package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import g6.V;
import io.sentry.android.core.internal.util.c;
import p2.i;
import p2.p;
import v2.C1790e;
import v2.C1793h;
import z2.C1907a;

public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f13167a = 0;

    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i6 = intent.getExtras().getInt("attemptNumber");
        p.b(context);
        V a3 = i.a();
        a3.c0(queryParameter);
        a3.f16484d = C1907a.b(intValue);
        if (queryParameter2 != null) {
            a3.f16483c = Base64.decode(queryParameter2, 0);
        }
        C1793h hVar = p.a().f22180d;
        i K9 = a3.K();
        c cVar = new c(2);
        hVar.getClass();
        hVar.f23652e.execute(new C1790e(hVar, K9, i6, cVar));
    }
}
