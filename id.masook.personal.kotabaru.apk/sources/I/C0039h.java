package I;

import android.app.AppOpsManager;
import android.app.Notification;
import android.content.Context;

/* renamed from: I.h  reason: case insensitive filesystem */
public abstract class C0039h {
    public static String a(Context context) {
        return context.getOpPackageName();
    }

    public static AppOpsManager b(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }

    public static void c(Notification.Builder builder, boolean z9) {
        builder.setAllowSystemGeneratedContextualActions(z9);
    }

    public static void d(Notification.Builder builder) {
        builder.setBubbleMetadata((Notification.BubbleMetadata) null);
    }

    public static void e(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }
}
