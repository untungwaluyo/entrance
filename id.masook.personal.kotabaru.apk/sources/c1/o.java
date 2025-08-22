package c1;

import android.app.Notification;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final int f9041a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9042b;

    /* renamed from: c  reason: collision with root package name */
    public final Notification f9043c;

    public o(int i6, Notification notification, int i9) {
        this.f9041a = i6;
        this.f9043c = notification;
        this.f9042b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f9041a == oVar.f9041a && this.f9042b == oVar.f9042b) {
            return this.f9043c.equals(oVar.f9043c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9043c.hashCode() + (((this.f9041a * 31) + this.f9042b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f9041a + ", mForegroundServiceType=" + this.f9042b + ", mNotification=" + this.f9043c + '}';
    }
}
