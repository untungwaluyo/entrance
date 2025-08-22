package I;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f1.h;

/* renamed from: I.a  reason: case insensitive filesystem */
public final class C0032a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2079a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2080b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2081c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2082d;

    public /* synthetic */ C0032a(int i6, int i9, Object obj, Object obj2) {
        this.f2079a = i9;
        this.f2081c = obj;
        this.f2082d = obj2;
        this.f2080b = i6;
    }

    public final void run() {
        switch (this.f2079a) {
            case 0:
                String[] strArr = (String[]) this.f2081c;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) this.f2082d;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    iArr[i6] = packageManager.checkPermission(strArr[i6], packageName);
                }
                ((C0034c) activity).onRequestPermissionsResult(this.f2080b, strArr, iArr);
                return;
            case 1:
                int i9 = this.f2080b;
                ((h) this.f2081c).b((Intent) this.f2082d, i9);
                return;
            case 2:
                ((BottomSheetBehavior) this.f2082d).K((View) this.f2081c, this.f2080b, false);
                return;
            default:
                int i10 = this.f2080b;
                ((TextView) this.f2081c).setTypeface((Typeface) this.f2082d, i10);
                return;
        }
    }

    public C0032a(BottomSheetBehavior bottomSheetBehavior, View view, int i6) {
        this.f2079a = 2;
        this.f2082d = bottomSheetBehavior;
        this.f2081c = view;
        this.f2080b = i6;
    }
}
