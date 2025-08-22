package F2;

import A3.d;
import H2.f;
import I.r;
import I.x;
import I.y;
import I2.D;
import I2.t;
import I2.u;
import M2.b;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.GoogleApiActivity;
import id.masook.personal.kotabaru.R;
import s0.C1690F;

public final class e extends f {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1141c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final e f1142d = new Object();

    public static AlertDialog d(Activity activity, int i6, u uVar, DialogInterface.OnCancelListener onCancelListener) {
        String str;
        AlertDialog.Builder builder = null;
        if (i6 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843529, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(t.b(activity, i6));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i6 == 1) {
            str = resources.getString(R.string.common_google_play_services_install_button);
        } else if (i6 == 2) {
            str = resources.getString(R.string.common_google_play_services_update_button);
        } else if (i6 != 3) {
            str = resources.getString(17039370);
        } else {
            str = resources.getString(R.string.common_google_play_services_enable_button);
        }
        if (str != null) {
            builder.setPositiveButton(str, uVar);
        }
        String c9 = t.c(activity, i6);
        if (c9 != null) {
            builder.setTitle(c9);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [F2.c, android.app.DialogFragment] */
    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                C1690F n5 = ((FragmentActivity) activity).n();
                i iVar = new i();
                D.h(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener((DialogInterface.OnCancelListener) null);
                alertDialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
                iVar.f1153A0 = alertDialog;
                if (onCancelListener != null) {
                    iVar.f1154B0 = onCancelListener;
                }
                iVar.f0(n5, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ? dialogFragment = new DialogFragment();
        D.h(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener((DialogInterface.OnCancelListener) null);
        alertDialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
        dialogFragment.f1135a = alertDialog;
        if (onCancelListener != null) {
            dialogFragment.f1136b = onCancelListener;
        }
        dialogFragment.show(fragmentManager, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i6, GoogleApiActivity googleApiActivity2) {
        AlertDialog d9 = d(googleApiActivity, i6, new u(super.a(googleApiActivity, "d", i6), googleApiActivity, 0), googleApiActivity2);
        if (d9 != null) {
            e(googleApiActivity, d9, "GooglePlayServicesErrorDialog", googleApiActivity2);
        }
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [I.v, I.y] */
    public final void f(Context context, int i6, PendingIntent pendingIntent) {
        String str;
        String str2;
        int i9;
        new IllegalArgumentException();
        if (i6 == 18) {
            new j(this, context).sendEmptyMessageDelayed(1, 120000);
        } else if (pendingIntent != null) {
            if (i6 == 6) {
                str = t.e(context, "common_google_play_services_resolution_required_title");
            } else {
                str = t.c(context, i6);
            }
            if (str == null) {
                str = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            if (i6 == 6 || i6 == 19) {
                str2 = t.d(context, "common_google_play_services_resolution_required_text", t.a(context));
            } else {
                str2 = t.b(context, i6);
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            D.g(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            x xVar = new x(context, (String) null);
            xVar.f2139m = true;
            xVar.c(true);
            xVar.f2132e = x.b(str);
            ? yVar = new y(0);
            yVar.f2127c = x.b(str2);
            xVar.e(yVar);
            PackageManager packageManager = context.getPackageManager();
            if (b.f3915c == null) {
                b.f3915c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            }
            if (b.f3915c.booleanValue()) {
                xVar.f2145s.icon = context.getApplicationInfo().icon;
                xVar.j = 2;
                if (b.c(context)) {
                    xVar.f2129b.add(new r(resources.getString(R.string.common_open_on_phone), pendingIntent));
                } else {
                    xVar.f2134g = pendingIntent;
                }
            } else {
                xVar.f2145s.icon = 17301642;
                String string = resources.getString(R.string.common_google_play_services_notification_ticker);
                xVar.f2145s.tickerText = x.b(string);
                xVar.f2145s.when = System.currentTimeMillis();
                xVar.f2134g = pendingIntent;
                xVar.f2133f = x.b(str2);
            }
            if (b.b()) {
                if (b.b()) {
                    synchronized (f1141c) {
                    }
                    NotificationChannel c9 = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                    String string2 = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
                    if (c9 == null) {
                        notificationManager.createNotificationChannel(d.e(string2));
                    } else if (!string2.contentEquals(c9.getName())) {
                        c9.setName(string2);
                        notificationManager.createNotificationChannel(c9);
                    }
                    xVar.f2143q = "com.google.android.gms.availability";
                } else {
                    throw new IllegalStateException();
                }
            }
            Notification a3 = xVar.a();
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                g.f1145a.set(false);
                i9 = 10436;
            } else {
                i9 = 39789;
            }
            notificationManager.notify(i9, a3);
        }
    }

    public final void g(Activity activity, f fVar, int i6, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog d9 = d(activity, i6, new u(super.a(activity, "d", i6), fVar, 1), onCancelListener);
        if (d9 != null) {
            e(activity, d9, "GooglePlayServicesErrorDialog", onCancelListener);
        }
    }
}
