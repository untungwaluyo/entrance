package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final MediaController f6819a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6820b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6821c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f6822d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final MediaSessionCompat$Token f6823e;

    /* JADX WARNING: type inference failed for: r3v2, types: [android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver, android.os.ResultReceiver] */
    public e(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f6823e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.f6795a);
        this.f6819a = mediaController;
        if (mediaSessionCompat$Token.f6796b == null) {
            ? resultReceiver = new ResultReceiver((Handler) null);
            resultReceiver.f6791a = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", (Bundle) null, resultReceiver);
        }
    }

    public final void a() {
        if (this.f6823e.f6796b != null) {
            ArrayList arrayList = this.f6821c;
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                arrayList.clear();
            } else if (it.next() == null) {
                this.f6822d.put((Object) null, new d());
                throw null;
            } else {
                throw new ClassCastException();
            }
        }
    }
}
