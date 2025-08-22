package I;

import I4.w;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

public final class u extends y {

    /* renamed from: c  reason: collision with root package name */
    public IconCompat f2124c;

    /* renamed from: d  reason: collision with root package name */
    public IconCompat f2125d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2126e;

    public final void j(w wVar) {
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) wVar.f2684c).setBigContentTitle((CharSequence) null);
        IconCompat iconCompat = this.f2124c;
        Context context = (Context) wVar.f2683b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                t.a(bigContentTitle, iconCompat.g(context));
            } else if (iconCompat.e() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.f2124c.c());
            }
        }
        if (this.f2126e) {
            IconCompat iconCompat2 = this.f2125d;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else if (Build.VERSION.SDK_INT >= 23) {
                s.a(bigContentTitle, iconCompat2.g(context));
            } else if (iconCompat2.e() == 1) {
                bigContentTitle.bigLargeIcon(this.f2125d.c());
            } else {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            t.c(bigContentTitle, false);
            t.b(bigContentTitle, (CharSequence) null);
        }
    }

    public final String k() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
