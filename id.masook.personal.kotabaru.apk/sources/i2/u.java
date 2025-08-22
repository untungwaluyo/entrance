package I2;

import android.content.DialogInterface;
import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

public final class u implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2554a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f2555b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2556c;

    public /* synthetic */ u(Intent intent, Object obj, int i6) {
        this.f2554a = i6;
        this.f2555b = intent;
        this.f2556c = obj;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [H2.f, java.lang.Object] */
    public final void a() {
        switch (this.f2554a) {
            case 0:
                Intent intent = this.f2555b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f2556c).startActivityForResult(intent, 2);
                    return;
                }
                return;
            default:
                Intent intent2 = this.f2555b;
                if (intent2 != null) {
                    this.f2556c.startActivityForResult(intent2, 2);
                    return;
                }
                return;
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0006 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.content.DialogInterface r2, int r3) {
        /*
            r1 = this;
            r1.a()     // Catch:{ ActivityNotFoundException -> 0x0006 }
            goto L_0x000d
        L_0x0004:
            r3 = move-exception
            goto L_0x0011
        L_0x0006:
            java.lang.String r3 = android.os.Build.FINGERPRINT     // Catch:{ all -> 0x0004 }
            java.lang.String r0 = "generic"
            r3.contains(r0)     // Catch:{ all -> 0x0004 }
        L_0x000d:
            r2.dismiss()
            return
        L_0x0011:
            r2.dismiss()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.u.onClick(android.content.DialogInterface, int):void");
    }
}
