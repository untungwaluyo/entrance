package com.google.firebase.iid;

import B8.g;
import E2.a;
import I4.k;
import a.C0252a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import java.util.concurrent.ExecutionException;

public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    public final int a(Context context, a aVar) {
        try {
            return ((Integer) C0252a.e(new k(context).b(aVar.f937a))).intValue();
        } catch (InterruptedException | ExecutionException unused) {
            return HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        }
    }

    public final void b(Bundle bundle) {
        Intent putExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (g.u(putExtras)) {
            g.o("_nd", putExtras.getExtras());
        }
    }
}
