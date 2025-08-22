package android.support.v4.media;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.i;
import java.lang.ref.WeakReference;

public final class a extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f6778a;

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f6779b;

    public a(b bVar) {
        this.f6778a = new WeakReference(bVar);
    }

    public final void handleMessage(Message message) {
        WeakReference weakReference = this.f6779b;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference weakReference2 = this.f6778a;
            if (weakReference2.get() != null) {
                Bundle data = message.getData();
                i.o(data);
                b bVar = (b) weakReference2.get();
                Messenger messenger = (Messenger) this.f6779b.get();
                try {
                    int i6 = message.what;
                    if (i6 == 1) {
                        i.o(data.getBundle("data_root_hints"));
                        data.getString("data_media_item_id");
                        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) data.getParcelable("data_media_session_token");
                        bVar.getClass();
                    } else if (i6 == 2) {
                        bVar.getClass();
                    } else if (i6 != 3) {
                        message.toString();
                    } else {
                        i.o(data.getBundle("data_options"));
                        i.o(data.getBundle("data_notify_children_changed_options"));
                        String string = data.getString("data_media_item_id");
                        data.getParcelableArrayList("data_media_item_list");
                        if (bVar.f6786g == messenger) {
                            if (bVar.f6784e.get(string) == null) {
                                int i9 = e.f6788b;
                                return;
                            }
                            throw new ClassCastException();
                        }
                    }
                } catch (BadParcelableException unused) {
                    if (message.what == 1) {
                        bVar.getClass();
                    }
                }
            }
        }
    }
}
