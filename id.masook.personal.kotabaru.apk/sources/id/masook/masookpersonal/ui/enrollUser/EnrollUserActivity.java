package id.masook.masookpersonal.ui.enrollUser;

import A6.f;
import G6.c;
import H6.o;
import H7.j;
import M5.b;
import P6.l;
import W6.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import com.facetec.sdk.FaceTecSDK;
import d0.C0829c;
import d7.d;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C0990f;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.masookpersonal.util.security.Security;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import y1.C1868e;

public final class EnrollUserActivity extends DaggerAppCompatActivity {

    /* renamed from: K  reason: collision with root package name */
    public static final /* synthetic */ int f17807K = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17808B;

    /* renamed from: C  reason: collision with root package name */
    public Z f17809C;

    /* renamed from: D  reason: collision with root package name */
    public final j f17810D = new j(new f(this, 5));

    /* renamed from: E  reason: collision with root package name */
    public final String f17811E = Security.f17954a.getFacetecLicenseKeyIdNative();

    /* renamed from: F  reason: collision with root package name */
    public d f17812F;

    /* renamed from: G  reason: collision with root package name */
    public final String f17813G = "https://api.masook.id/";

    /* renamed from: H  reason: collision with root package name */
    public boolean f17814H;

    /* renamed from: I  reason: collision with root package name */
    public final o f17815I = new o(this, 0);

    /* renamed from: J  reason: collision with root package name */
    public TextView f17816J;

    public final void onActivityResult(int i6, int i9, Intent intent) {
        super.onActivityResult(i6, i9, intent);
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                if (i9 != -1) {
                    String string = getResources().getString(R.string.unexpectedErrorMessage);
                    k.e(string, "getString(...)");
                    a.g(this, string);
                    U8.a.f5785a.getClass();
                    C1868e.j(new Object[0]);
                    finish();
                }
                d dVar = this.f17812F;
                if (dVar != null) {
                    dVar.a(intent, i9);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onCreate(Bundle bundle) {
        j jVar = this.f17810D;
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
                setContentView((int) R.layout.activity_enroll_user);
                C0990f fVar = (C0990f) C0829c.a((ViewGroup) getWindow().getDecorView().findViewById(16908290), 0, R.layout.activity_enroll_user);
                startService(new Intent(this, ConnectionService.class));
                TextView textView = (TextView) findViewById(R.id.infoText);
                k.f(textView, "<set-?>");
                this.f17816J = textView;
                String faceTecSDKStatus = FaceTecSDK.getStatus(this).toString();
                k.e(faceTecSDKStatus, "toString(...)");
                try {
                    if (C1393f.v(this)) {
                        r().t(C1393f.m(this));
                        runOnUiThread(new B5.d((Object) this, (Object) faceTecSDKStatus, 1));
                    }
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                ((l) jVar.getValue()).g();
                ((l) jVar.getValue()).j.d(this, new G6.d(new c(this, 2), 2));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                stopService(new Intent(getApplicationContext(), ConnectionService.class));
                L8.d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                if (aVar != null) {
                    this.f17814H = aVar.f6559a;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onStart() {
        super.onStart();
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                L8.d.b().i(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onStop() {
        super.onStop();
        try {
            if (C1393f.v(this)) {
                r().t(C1393f.m(this));
                L8.d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b r() {
        b bVar = this.f17808B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }
}
