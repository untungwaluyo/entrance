package E2;

import O2.b;
import a8.C0271a;
import a8.C0272b;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import m0.d;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public int f989a;

    /* renamed from: b  reason: collision with root package name */
    public int f990b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f991c;

    public r(Context context) {
        this.f990b = 0;
        this.f991c = context;
    }

    public void a(int i6, float f9) {
        int i9;
        float f10;
        float f11 = ((float) i6) + f9;
        WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) this.f991c;
        float size = (float) (wormDotsIndicator.f23473a.size() - 1);
        if (f11 == size) {
            f11 = size - 1.0E-4f;
        }
        int i10 = (int) f11;
        int i11 = i10 + 1;
        if (((float) i11) <= size && i10 >= 0) {
            float f12 = f11 % ((float) 1);
            ViewParent parent = ((ImageView) wormDotsIndicator.f23473a.get(i10)).getParent();
            k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            float left = (float) ((ViewGroup) parent).getLeft();
            ArrayList arrayList = wormDotsIndicator.f23473a;
            if (i11 == -1) {
                i9 = i10;
            } else {
                i9 = i11;
            }
            ViewParent parent2 = ((ImageView) arrayList.get(i9)).getParent();
            k.d(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            float left2 = (float) ((ViewGroup) parent2).getLeft();
            if (0.0f <= f12 && f12 <= 0.1f) {
                f10 = wormDotsIndicator.getDotsSize();
            } else if (0.1f > f12 || f12 > 0.9f) {
                f10 = wormDotsIndicator.getDotsSize();
                left = left2;
            } else {
                f10 = wormDotsIndicator.getDotsSize() + (left2 - left);
            }
            d dVar = wormDotsIndicator.f15465m;
            if (dVar != null) {
                dVar.a(left);
            }
            d dVar2 = wormDotsIndicator.f15466n;
            if (dVar2 != null) {
                dVar2.a(f10);
            }
            int i12 = this.f989a;
            if (i12 != -1) {
                if (i10 > i12) {
                    Iterator it = C1393f.x(i12, i10).iterator();
                    while (it.hasNext()) {
                        ((C0272b) it).a();
                    }
                }
                if (i11 < this.f990b) {
                    Iterator it2 = new C0271a(i10 + 2, this.f990b, 1).iterator();
                    while (it2.hasNext()) {
                        ((C0272b) it2).a();
                    }
                }
            }
            this.f989a = i10;
            this.f990b = i11;
        }
    }

    public synchronized int b() {
        PackageInfo packageInfo;
        if (this.f989a == 0) {
            try {
                packageInfo = b.a((Context) this.f991c).b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e9) {
                "Failed to find package ".concat(e9.toString());
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f989a = packageInfo.versionCode;
            }
        }
        return this.f989a;
    }

    public synchronized int c() {
        try {
            int i6 = this.f990b;
            if (i6 != 0) {
                return i6;
            }
            Context context = (Context) this.f991c;
            PackageManager packageManager = context.getPackageManager();
            if (b.a(context).f3693a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                return 0;
            }
            int i9 = 1;
            if (!M2.b.b()) {
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                    this.f990b = i9;
                    return i9;
                }
            }
            Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent2.setPackage("com.google.android.gms");
            List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
            if (queryBroadcastReceivers == null || queryBroadcastReceivers.isEmpty()) {
                if (true == M2.b.b()) {
                    i9 = 2;
                }
                this.f990b = i9;
                return i9;
            }
            i9 = 2;
            this.f990b = i9;
            return i9;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public r(WormDotsIndicator wormDotsIndicator) {
        this.f991c = wormDotsIndicator;
        this.f989a = -1;
        this.f990b = -1;
    }

    public r(byte[] bArr, int i6, int i9) {
        this.f991c = bArr;
        this.f989a = i6;
        this.f990b = i9;
    }

    public r() {
        this.f991c = new r[256];
        this.f989a = 0;
        this.f990b = 0;
    }

    public r(int i6, int i9) {
        this.f991c = null;
        this.f989a = i6;
        int i10 = i9 & 7;
        this.f990b = i10 == 0 ? 8 : i10;
    }
}
