package A3;

import android.app.NotificationChannel;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;

public abstract /* synthetic */ class d {
    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("MasooKPersonalAlarm", "Alarm Masook Personal", 4);
    }

    public static /* synthetic */ NotificationChannel e(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(MethodInlineVisitor.java:57)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(MethodInlineVisitor.java:47)
        */
    public static /* synthetic */ void l() {
        /*
            android.app.NotificationChannel r0 = new android.app.NotificationChannel
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.d.l():void");
    }

    public static /* bridge */ /* synthetic */ boolean t(Drawable drawable) {
        return drawable instanceof AdaptiveIconDrawable;
    }

    public static /* synthetic */ NotificationChannel u() {
        return new NotificationChannel("MasooKPersonalNotif", "Notifikasi Masook Personal", 4);
    }

    public static /* synthetic */ NotificationChannel w(String str) {
        return new NotificationChannel("fcm_fallback_notification_channel", str, 3);
    }
}
