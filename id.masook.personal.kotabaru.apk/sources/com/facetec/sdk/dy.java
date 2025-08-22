package com.facetec.sdk;

import android.app.Activity;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.os.Build;
import com.facetec.sdk.dz;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public final class dy {

    /* renamed from: l  reason: collision with root package name */
    private static int f10989l = 10000;

    /* renamed from: m  reason: collision with root package name */
    private static /* synthetic */ boolean f10990m = true;

    /* renamed from: a  reason: collision with root package name */
    private IsoDep f10991a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<Activity> f10992b;

    /* renamed from: c  reason: collision with root package name */
    public final NfcAdapter f10993c;

    /* renamed from: d  reason: collision with root package name */
    private Exception f10994d = null;

    /* renamed from: e  reason: collision with root package name */
    public String f10995e;

    /* renamed from: f  reason: collision with root package name */
    private String f10996f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f10997g;

    /* renamed from: h  reason: collision with root package name */
    private e f10998h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f10999i;
    private dz j = null;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f11000a;

        /* renamed from: b  reason: collision with root package name */
        public static int f11001b;

        /* renamed from: e  reason: collision with root package name */
        public final JSONObject f11002e;

        public a(JSONObject jSONObject) {
            this.f11002e = jSONObject;
        }

        public static int d() {
            int i6 = f11000a;
            int i9 = i6 % 6488327;
            f11000a = i6 + 1;
            if (i9 != 0) {
                return f11001b;
            }
            int priority = Thread.currentThread().getPriority();
            f11001b = priority;
            return priority;
        }
    }

    public interface c {
        void a(a aVar);

        void a(dz dzVar, String str);
    }

    public static class e {

        /* renamed from: b  reason: collision with root package name */
        public static int f11003b;

        /* renamed from: e  reason: collision with root package name */
        public static int f11004e;

        /* renamed from: a  reason: collision with root package name */
        public final String f11005a;

        /* renamed from: c  reason: collision with root package name */
        public final String f11006c;

        /* renamed from: d  reason: collision with root package name */
        public final String f11007d;

        public static int c() {
            int i6 = f11004e;
            int i9 = i6 % 8188171;
            f11004e = i6 + 1;
            if (i9 != 0) {
                return f11003b;
            }
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            f11003b = maxMemory;
            return maxMemory;
        }
    }

    private dy(NfcAdapter nfcAdapter, Activity activity, boolean z9) {
        this.f10993c = nfcAdapter;
        this.f10992b = new WeakReference<>(activity);
        this.f10999i = z9;
    }

    public static dy d(Activity activity, boolean z9, boolean z10) {
        NfcAdapter c9 = c(activity);
        if (c9 == null) {
            return null;
        }
        if (z10) {
            f10989l = 60000;
        }
        return new dy(c9, activity, z9);
    }

    public static boolean e(Activity activity) {
        NfcAdapter c9;
        if (K.e.a(activity, "android.permission.NFC") == 0 && (c9 = c(activity)) != null && c9.isEnabled()) {
            return true;
        }
        return false;
    }

    public final native String nativeStartReading(String str, String str2, String str3, String str4, boolean z9);

    public final native String nativeStartReadingWithKey(String str, String str2, boolean z9);

    public final native void nativeUpdateErrorHistory(String str, String str2);

    public final byte[] sendCommand(byte[] bArr) {
        this.f10994d = null;
        try {
            if (!this.f10991a.isConnected()) {
                this.f10991a.connect();
            }
            return this.f10991a.transceive(bArr);
        } catch (IOException e9) {
            if (f10989l <= 10000) {
                f10989l = 20000;
            }
            this.f10994d = e9;
            throw e9;
        }
    }

    public final void setNativeError(int i6, String str) {
        this.f10996f = str;
        switch (i6) {
            case 1:
                this.j = dz.Unknown;
                return;
            case 2:
                this.j = dz.InvalidMrzKey;
                return;
            case 3:
                this.j = dz.ResponseError;
                return;
            case 4:
                this.j = dz.UnknownRetry;
                return;
            case 5:
                this.j = dz.IncompatibleDoc;
                return;
            case 6:
                this.j = dz.ConnectionError;
                return;
            default:
                if (f10990m) {
                    this.j = dz.Unknown;
                    return;
                }
                throw new AssertionError();
        }
    }

    public static boolean b(Activity activity) {
        if (K.e.a(activity, "android.permission.NFC") == 0 && c(activity) != null) {
            return true;
        }
        return false;
    }

    private static NfcAdapter c(Activity activity) {
        NfcManager nfcManager = (NfcManager) activity.getSystemService("nfc");
        if (nfcManager == null) {
            return null;
        }
        return nfcManager.getDefaultAdapter();
    }

    public static int b() {
        return Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(c cVar, dz dzVar) {
        cVar.a(dzVar, this.f10996f);
    }

    public final boolean d(Intent intent, c cVar) {
        if (!"android.nfc.action.TECH_DISCOVERED".equals(intent.getAction())) {
            return false;
        }
        this.f10991a = IsoDep.get((Tag) intent.getExtras().getParcelable("android.nfc.extra.TAG"));
        new Thread(new D(this, cVar, 22)).start();
        return true;
    }

    public final void d() {
        Activity activity = this.f10992b.get();
        if (activity != null) {
            this.f10993c.disableForegroundDispatch(activity);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(c cVar) {
        dz dzVar;
        String str;
        String str2;
        Activity activity = this.f10992b.get();
        if (activity != null) {
            this.f10994d = null;
            this.j = null;
            this.f10996f = "";
            this.f10991a.setTimeout(f10989l);
            try {
                String str3 = this.f10995e;
                if (str3 == null || str3.isEmpty()) {
                    e eVar = this.f10998h;
                    str2 = nativeStartReading(eVar.f11006c, eVar.f11005a, eVar.f11007d, this.f10997g, this.f10999i);
                } else {
                    str2 = nativeStartReadingWithKey(this.f10995e, this.f10997g, this.f10999i);
                }
                if (str2 != null) {
                    activity.runOnUiThread(new D(cVar, new a(new JSONObject(str2)), 21));
                    return;
                }
                if (this.f10994d != null) {
                    dzVar = dz.ConnectionError;
                } else {
                    dzVar = this.j;
                    if (dzVar == null) {
                        dzVar = dz.Unknown;
                    }
                }
                int i6 = dz.AnonymousClass2.f11014a[dzVar.ordinal()];
                if (i6 == 2) {
                    str = "InvalidMrzKey";
                } else if (i6 == 3) {
                    str = "ResponseError";
                } else if (i6 == 4) {
                    str = "ConnectionError";
                } else if (i6 == 5) {
                    str = "UnknownRetry";
                } else if (i6 != 6) {
                    str = "Unknown";
                } else {
                    str = "IncompatibleDoc";
                }
                nativeUpdateErrorHistory(str, this.f10996f);
                activity.runOnUiThread(new G(this, cVar, dzVar, 10));
            } catch (Throwable unused) {
                dzVar = dz.Unknown;
            }
        }
    }
}
