package g6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import kotlin.jvm.internal.j;
import p2.h;
import p2.k;

/* renamed from: g6.a  reason: case insensitive filesystem */
public final class C0981a {

    /* renamed from: a  reason: collision with root package name */
    public Object f16513a;

    /* renamed from: b  reason: collision with root package name */
    public Object f16514b;

    /* renamed from: c  reason: collision with root package name */
    public Object f16515c;

    /* renamed from: d  reason: collision with root package name */
    public Object f16516d;

    /* renamed from: e  reason: collision with root package name */
    public Object f16517e;

    /* renamed from: f  reason: collision with root package name */
    public Object f16518f;

    /* renamed from: g  reason: collision with root package name */
    public Object f16519g;

    /* renamed from: h  reason: collision with root package name */
    public Object f16520h;

    /* renamed from: i  reason: collision with root package name */
    public Object f16521i;
    public Object j;

    /* JADX WARNING: type inference failed for: r0v22, types: [java.lang.Object, g6.a] */
    public static C0981a c(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_aktivasi_akun, (ViewGroup) null, false);
        int i6 = R.id.btnSimpan;
        CircularProgressButton circularProgressButton = (CircularProgressButton) C0540e2.n(inflate, R.id.btnSimpan);
        if (circularProgressButton != null) {
            i6 = R.id.clContainer;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainer)) != null) {
                i6 = R.id.clFormContainer;
                ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clFormContainer);
                if (constraintLayout != null) {
                    i6 = R.id.clSuccessInfoContainer;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clSuccessInfoContainer);
                    if (constraintLayout2 != null) {
                        i6 = R.id.etAktivasiPassword;
                        TextInputEditText textInputEditText = (TextInputEditText) C0540e2.n(inflate, R.id.etAktivasiPassword);
                        if (textInputEditText != null) {
                            i6 = R.id.etAktivasiPasswordConfirmation;
                            TextInputEditText textInputEditText2 = (TextInputEditText) C0540e2.n(inflate, R.id.etAktivasiPasswordConfirmation);
                            if (textInputEditText2 != null) {
                                i6 = R.id.etAktivasiUsername;
                                TextInputEditText textInputEditText3 = (TextInputEditText) C0540e2.n(inflate, R.id.etAktivasiUsername);
                                if (textInputEditText3 != null) {
                                    i6 = R.id.ivIkonAktivasi2;
                                    if (((ImageView) C0540e2.n(inflate, R.id.ivIkonAktivasi2)) != null) {
                                        i6 = R.id.ivIkonAktivasi3;
                                        if (((ImageView) C0540e2.n(inflate, R.id.ivIkonAktivasi3)) != null) {
                                            i6 = R.id.ivLogo;
                                            if (((ImageView) C0540e2.n(inflate, R.id.ivLogo)) != null) {
                                                i6 = R.id.ivLogoSuccess;
                                                if (((ImageView) C0540e2.n(inflate, R.id.ivLogoSuccess)) != null) {
                                                    i6 = R.id.tiAktivasiPassword;
                                                    if (((TextInputLayout) C0540e2.n(inflate, R.id.tiAktivasiPassword)) != null) {
                                                        i6 = R.id.tiAktivasiPasswordConfirmation;
                                                        if (((TextInputLayout) C0540e2.n(inflate, R.id.tiAktivasiPasswordConfirmation)) != null) {
                                                            i6 = R.id.tiAktivasiUsername;
                                                            if (((TextInputLayout) C0540e2.n(inflate, R.id.tiAktivasiUsername)) != null) {
                                                                i6 = R.id.tvAktivasiAkunDesc;
                                                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvAktivasiAkunDesc);
                                                                if (textView != null) {
                                                                    i6 = R.id.tvAktivasiAkunTitle;
                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvAktivasiAkunTitle)) != null) {
                                                                        i6 = R.id.tvBackToLoginLink;
                                                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvBackToLoginLink);
                                                                        if (textView2 != null) {
                                                                            i6 = R.id.tvSuccessAktivasiAkunDesc;
                                                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvSuccessAktivasiAkunDesc);
                                                                            if (textView3 != null) {
                                                                                i6 = R.id.tvSuccessAktivasiAkunTitle;
                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvSuccessAktivasiAkunTitle)) != null) {
                                                                                    ? obj = new Object();
                                                                                    obj.f16517e = (ScrollView) inflate;
                                                                                    obj.f16518f = circularProgressButton;
                                                                                    obj.f16514b = constraintLayout;
                                                                                    obj.f16519g = constraintLayout2;
                                                                                    obj.f16520h = textInputEditText;
                                                                                    obj.f16521i = textInputEditText2;
                                                                                    obj.j = textInputEditText3;
                                                                                    obj.f16513a = textView;
                                                                                    obj.f16515c = textView2;
                                                                                    obj.f16516d = textView3;
                                                                                    return obj;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f16521i;
        if (hashMap != null) {
            hashMap.put(str, str2);
            return;
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }

    public h b() {
        String str;
        if (((String) this.f16517e) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((k) this.f16514b) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f16519g) == null) {
            str = j.f(str, " eventMillis");
        }
        if (((Long) this.f16520h) == null) {
            str = j.f(str, " uptimeMillis");
        }
        if (((HashMap) this.f16521i) == null) {
            str = j.f(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new h((String) this.f16517e, (Integer) this.f16518f, (k) this.f16514b, ((Long) this.f16519g).longValue(), ((Long) this.f16520h).longValue(), (HashMap) this.f16521i, (Integer) this.j, (String) this.f16513a, (byte[]) this.f16515c, (byte[]) this.f16516d);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
