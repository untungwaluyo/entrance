package com.microsoft.clarity.g;

import D1.c;
import H7.r;
import V7.a;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.g.y  reason: case insensitive filesystem */
public final class C0747y extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14913a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ A f14914b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0747y(int i6, A a3) {
        super(0);
        this.f14913a = i6;
        this.f14914b = a3;
    }

    public final Object invoke() {
        String str;
        String str2;
        if (this.f14913a == 0) {
            c cVar = (c) this.f14914b.f14728a;
            if (cVar.f608a != 2 || cVar.f610c == null || cVar.f611d == null) {
                throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
            }
            Bundle bundle = new Bundle();
            bundle.putString("package_name", cVar.f609b.getPackageName());
            try {
                Bundle d9 = ((A2.a) cVar.f610c).d(bundle);
                String string = d9.getString("install_referrer");
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
                long j = d9.getLong("referrer_click_timestamp_seconds");
                long j5 = d9.getLong("install_begin_timestamp_seconds");
                long j9 = d9.getLong("referrer_click_timestamp_server_seconds");
                long j10 = d9.getLong("install_begin_timestamp_server_seconds");
                boolean z9 = d9.getBoolean("google_play_instant");
                String string2 = d9.getString("install_version");
                if (string2 == null) {
                    str2 = "";
                } else {
                    str2 = string2;
                }
                if (!(j == 0 || j5 == 0 || d8.l.N(str))) {
                    this.f14914b.f14730c.invoke(new M(str, j, j5, j9, j10, z9, str2));
                    c cVar2 = (c) this.f14914b.f14728a;
                    cVar2.f608a = 3;
                    if (cVar2.f611d != null) {
                        Log.isLoggable("InstallReferrerClient", 2);
                        cVar2.f609b.unbindService(cVar2.f611d);
                        cVar2.f611d = null;
                    }
                    cVar2.f610c = null;
                    SharedPreferences.Editor edit = this.f14914b.f14729b.edit();
                    edit.putBoolean("INSTALL_REFERRER_DETAILS_RETRIEVED", true);
                    edit.apply();
                }
            } catch (RemoteException e9) {
                Log.isLoggable("InstallReferrerClient", 5);
                cVar.f608a = 0;
                throw e9;
            }
        }
        return r.f2055a;
    }
}
