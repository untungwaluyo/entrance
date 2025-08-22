package V;

import A1.c;
import M2.b;
import V3.g;
import V3.i;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.List;
import java.util.Locale;

/* renamed from: V.d  reason: case insensitive filesystem */
public final class C0194d implements C0193c, C0195e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5833a;

    /* renamed from: b  reason: collision with root package name */
    public Object f5834b;

    /* renamed from: c  reason: collision with root package name */
    public int f5835c;

    /* renamed from: d  reason: collision with root package name */
    public int f5836d;

    /* renamed from: e  reason: collision with root package name */
    public Comparable f5837e;

    /* renamed from: f  reason: collision with root package name */
    public Object f5838f;

    public /* synthetic */ C0194d() {
        this.f5833a = 0;
    }

    public static String d(g gVar) {
        gVar.a();
        i iVar = gVar.f5979c;
        String str = iVar.f5995e;
        if (str != null) {
            return str;
        }
        gVar.a();
        String str2 = iVar.f5992b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public synchronized String a() {
        try {
            if (((String) this.f5837e) == null) {
                f();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return (String) this.f5837e;
    }

    public synchronized String b() {
        try {
            if (((String) this.f5838f) == null) {
                f();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return (String) this.f5838f;
    }

    public C0196f build() {
        return new C0196f(new C0194d(this));
    }

    public ClipData c() {
        return (ClipData) this.f5834b;
    }

    public boolean e() {
        int i6;
        synchronized (this) {
            i6 = this.f5836d;
            if (i6 == 0) {
                PackageManager packageManager = ((Context) this.f5834b).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    i6 = 0;
                } else {
                    if (!b.b()) {
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            this.f5836d = 1;
                            i6 = 1;
                        }
                    }
                    Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                    if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
                        if (b.b()) {
                            this.f5836d = 2;
                        } else {
                            this.f5836d = 1;
                        }
                        i6 = this.f5836d;
                    } else {
                        this.f5836d = 2;
                        i6 = 2;
                    }
                }
            }
        }
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public synchronized void f() {
        PackageInfo packageInfo;
        try {
            packageInfo = ((Context) this.f5834b).getPackageManager().getPackageInfo(((Context) this.f5834b).getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e9) {
            e9.toString();
            packageInfo = null;
        }
        if (packageInfo != null) {
            this.f5837e = Integer.toString(packageInfo.versionCode);
            this.f5838f = packageInfo.versionName;
        }
    }

    public int k() {
        return this.f5836d;
    }

    public ContentInfo l() {
        return null;
    }

    public void q(Uri uri) {
        this.f5837e = uri;
    }

    public int r() {
        return this.f5835c;
    }

    public void setExtras(Bundle bundle) {
        this.f5838f = bundle;
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        switch (this.f5833a) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f5834b).getDescription());
                sb.append(", source=");
                int i6 = this.f5835c;
                if (i6 == 0) {
                    str = "SOURCE_APP";
                } else if (i6 == 1) {
                    str = "SOURCE_CLIPBOARD";
                } else if (i6 == 2) {
                    str = "SOURCE_INPUT_METHOD";
                } else if (i6 == 3) {
                    str = "SOURCE_DRAG_AND_DROP";
                } else if (i6 == 4) {
                    str = "SOURCE_AUTOFILL";
                } else if (i6 != 5) {
                    str = String.valueOf(i6);
                } else {
                    str = "SOURCE_PROCESS_TEXT";
                }
                sb.append(str);
                sb.append(", flags=");
                int i9 = this.f5836d;
                if ((i9 & 1) != 0) {
                    str2 = "FLAG_CONVERT_TO_PLAIN_TEXT";
                } else {
                    str2 = String.valueOf(i9);
                }
                sb.append(str2);
                String str4 = "";
                Uri uri = (Uri) this.f5837e;
                if (uri == null) {
                    str3 = str4;
                } else {
                    str3 = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str3);
                if (((Bundle) this.f5838f) != null) {
                    str4 = ", hasExtras";
                }
                return c.n(sb, str4, "}");
            default:
                return super.toString();
        }
    }

    public void u(int i6) {
        this.f5836d = i6;
    }

    public C0194d(Context context) {
        this.f5833a = 2;
        this.f5836d = 0;
        this.f5834b = context;
    }

    public C0194d(C0194d dVar) {
        this.f5833a = 1;
        ClipData clipData = (ClipData) dVar.f5834b;
        clipData.getClass();
        this.f5834b = clipData;
        int i6 = dVar.f5835c;
        if (i6 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        } else if (i6 <= 5) {
            this.f5835c = i6;
            int i9 = dVar.f5836d;
            if ((i9 & 1) == i9) {
                this.f5836d = i9;
                this.f5837e = (Uri) dVar.f5837e;
                this.f5838f = (Bundle) dVar.f5838f;
                return;
            }
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i9) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        } else {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
    }
}
