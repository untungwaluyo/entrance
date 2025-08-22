package V3;

import B4.b;
import D8.a;
import K.e;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import b4.C0406b;
import y4.C1883b;
import z4.h;

public final /* synthetic */ class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5969b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5970c;

    public /* synthetic */ c(Context context, String str) {
        this.f5968a = 2;
        this.f5970c = context;
        this.f5969b = str;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [G4.a, java.lang.Object] */
    public final Object get() {
        boolean z9;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        switch (this.f5968a) {
            case 0:
                g gVar = (g) this.f5969b;
                String d9 = gVar.d();
                C1883b bVar = (C1883b) gVar.f5980d.a(C1883b.class);
                Context context = (Context) this.f5970c;
                ? obj = new Object();
                if (Build.VERSION.SDK_INT >= 24) {
                    context = e.b(context);
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.common.prefs:" + d9, 0);
                boolean z10 = true;
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z9 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled"))) {
                            z10 = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    z9 = z10;
                }
                obj.f1428a = z9;
                return obj;
            case 1:
                b4.e eVar = (b4.e) this.f5969b;
                eVar.getClass();
                C0406b bVar2 = (C0406b) this.f5970c;
                return bVar2.f8854f.h(new a(bVar2, (b4.c) eVar));
            default:
                return new h((Context) this.f5970c, (String) this.f5969b);
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, int i6) {
        this.f5968a = i6;
        this.f5969b = obj;
        this.f5970c = obj2;
    }
}
