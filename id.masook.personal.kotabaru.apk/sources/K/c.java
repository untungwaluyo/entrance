package K;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.location.Location;
import android.os.Handler;
import android.view.MenuItem;
import android.view.ViewConfiguration;
import android.widget.TextView;

public abstract class c {
    public static Icon a(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static float b(Location location) {
        return location.getBearingAccuracyDegrees();
    }

    public static float c(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float d(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static float e(Location location) {
        return location.getSpeedAccuracyMetersPerSecond();
    }

    public static float f(Location location) {
        return location.getVerticalAccuracyMeters();
    }

    public static boolean g(Location location) {
        return location.hasBearingAccuracy();
    }

    public static boolean h(Location location) {
        return location.hasSpeedAccuracy();
    }

    public static boolean i(Location location) {
        return location.hasVerticalAccuracy();
    }

    public static Intent j(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6) {
        if ((i6 & 4) != 0 && str == null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, e.k(context), handler);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i6 & 1);
    }

    public static Intent k(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i6);
    }

    public static void l(MenuItem menuItem, char c9, int i6) {
        menuItem.setAlphabeticShortcut(c9, i6);
    }

    public static void m(TextView textView, int i6, int i9, int i10, int i11) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i9, i10, i11);
    }

    public static void n(TextView textView, int i6) {
        textView.setAutoSizeTextTypeWithDefaults(i6);
    }

    public static void o(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void p(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void q(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void r(MenuItem menuItem, char c9, int i6) {
        menuItem.setNumericShortcut(c9, i6);
    }

    public static void s(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    public static void t(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
