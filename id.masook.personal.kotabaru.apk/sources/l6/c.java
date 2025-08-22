package l6;

import B5.d;
import H7.r;
import K6.f;
import L8.h;
import M5.b;
import V3.g;
import V7.l;
import W6.a;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.C0933j;
import g6.C0995k;
import id.masook.masookpersonal.data.remote.models.Token;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f20446b;

    public /* synthetic */ c(LoginActivity loginActivity, int i6) {
        this.f20445a = i6;
        this.f20446b = loginActivity;
    }

    public final Object invoke(Object obj) {
        FirebaseMessaging instance;
        switch (this.f20445a) {
            case 0:
                LoginActivity loginActivity = this.f20446b;
                Token token = (Token) obj;
                C0995k kVar = loginActivity.f17664D;
                if (kVar != null) {
                    kVar.f16626t.c(new C1399a(loginActivity, 1));
                    String accessToken = token.getAccessToken();
                    if (accessToken == null || d8.l.N(accessToken)) {
                        String string = loginActivity.getString(R.string.loginGagal);
                        k.e(string, "getString(...)");
                        a.h(loginActivity, string);
                    } else {
                        b bVar = loginActivity.f17662B;
                        if (bVar != null) {
                            SharedPreferences.Editor editor = bVar.f4131d;
                            editor.putBoolean("isLoggedIn", true);
                            editor.commit();
                            h hVar = FirebaseMessaging.f14325k;
                            synchronized (FirebaseMessaging.class) {
                                instance = FirebaseMessaging.getInstance(g.c());
                            }
                            instance.getClass();
                            C0933j jVar = new C0933j();
                            instance.f14333f.execute(new d((Object) instance, (Object) jVar, 4));
                            jVar.f16151a.a(new d(loginActivity, 0));
                            boolean z9 = loginActivity.f17667G;
                            f fVar = new f();
                            try {
                                Bundle bundle = new Bundle();
                                bundle.putString("intentName", "homeFragment");
                                bundle.putBoolean("isInternetAvailable", z9);
                                fVar.V(bundle);
                            } catch (Exception e9) {
                                e9.printStackTrace();
                            }
                            a.s(loginActivity, fVar);
                        } else {
                            k.m("sessionManager");
                            throw null;
                        }
                    }
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                String str = (String) obj;
                LoginActivity loginActivity2 = this.f20446b;
                C0995k kVar2 = loginActivity2.f17664D;
                if (kVar2 != null) {
                    kVar2.f16626t.c(new C1399a(loginActivity2, 2));
                    k.c(str);
                    if (str.length() > 0) {
                        C0995k kVar3 = loginActivity2.f17664D;
                        if (kVar3 != null) {
                            kVar3.f16631z.setVisibility(0);
                            C0995k kVar4 = loginActivity2.f17664D;
                            if (kVar4 != null) {
                                kVar4.f16630y.setText(str);
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        String string2 = loginActivity2.getString(R.string.loginSukses);
                        k.e(string2, "getString(...)");
                        a.i(loginActivity2, string2);
                    }
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
