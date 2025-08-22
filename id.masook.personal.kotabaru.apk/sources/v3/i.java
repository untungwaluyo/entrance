package V3;

import I2.C0083o;
import I2.D;
import M2.c;
import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f5991a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5992b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5993c;

    /* renamed from: d  reason: collision with root package name */
    public final String f5994d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5995e;

    /* renamed from: f  reason: collision with root package name */
    public final String f5996f;

    /* renamed from: g  reason: collision with root package name */
    public final String f5997g;

    public i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        boolean z9;
        int i6 = c.f3922a;
        if (str == null || str.trim().isEmpty()) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.i("ApplicationId must be set.", true ^ z9);
        this.f5992b = str;
        this.f5991a = str2;
        this.f5993c = str3;
        this.f5994d = str4;
        this.f5995e = str5;
        this.f5996f = str6;
        this.f5997g = str7;
    }

    public static i a(Context context) {
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(context);
        String r7 = cVar.r("google_app_id");
        if (TextUtils.isEmpty(r7)) {
            return null;
        }
        return new i(r7, cVar.r("google_api_key"), cVar.r("firebase_database_url"), cVar.r("ga_trackingId"), cVar.r("gcm_defaultSenderId"), cVar.r("google_storage_bucket"), cVar.r("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!D.j(this.f5992b, iVar.f5992b) || !D.j(this.f5991a, iVar.f5991a) || !D.j(this.f5993c, iVar.f5993c) || !D.j(this.f5994d, iVar.f5994d) || !D.j(this.f5995e, iVar.f5995e) || !D.j(this.f5996f, iVar.f5996f) || !D.j(this.f5997g, iVar.f5997g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f5996f;
        String str2 = this.f5997g;
        return Arrays.hashCode(new Object[]{this.f5992b, this.f5991a, this.f5993c, this.f5994d, this.f5995e, str, str2});
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        oVar.a(this.f5992b, "applicationId");
        oVar.a(this.f5991a, "apiKey");
        oVar.a(this.f5993c, "databaseUrl");
        oVar.a(this.f5995e, "gcmSenderId");
        oVar.a(this.f5996f, "storageBucket");
        oVar.a(this.f5997g, "projectId");
        return oVar.toString();
    }
}
