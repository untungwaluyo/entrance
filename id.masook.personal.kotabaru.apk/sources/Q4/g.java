package Q4;

import L7.i;
import M4.C0119a;
import M4.C0120b;
import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.k;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final C0120b f4789a;

    /* renamed from: b  reason: collision with root package name */
    public final i f4790b;

    public g(C0120b bVar, i iVar) {
        k.f(bVar, "appInfo");
        k.f(iVar, "blockingDispatcher");
        this.f4789a = bVar;
        this.f4790b = iVar;
    }

    public static final URL a(g gVar) {
        gVar.getClass();
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        C0120b bVar = gVar.f4789a;
        Uri.Builder appendPath2 = appendPath.appendPath(bVar.f4022a).appendPath("settings");
        C0119a aVar = bVar.f4025d;
        return new URL(appendPath2.appendQueryParameter("build_version", aVar.f4016c).appendQueryParameter("display_version", aVar.f4015b).build().toString());
    }
}
