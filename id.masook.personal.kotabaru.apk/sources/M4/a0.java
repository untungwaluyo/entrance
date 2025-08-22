package M4;

import I0.N;
import L7.d;
import L7.i;
import android.content.DialogInterface;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.e;
import androidx.media.f;
import androidx.media.g;
import androidx.media.h;
import c.C0426d;
import f8.C0965v;
import f8.C0966w;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import y1.C1867d;
import y1.C1868e;

public final class a0 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4020a = 2;

    /* renamed from: b  reason: collision with root package name */
    public Object f4021b;

    public /* synthetic */ a0() {
    }

    public void a(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    public final void handleMessage(Message message) {
        String str;
        Message message2 = message;
        switch (this.f4020a) {
            case 0:
                k.f(message2, "msg");
                if (message2.what == 3) {
                    Bundle data = message.getData();
                    if (data == null || (str = data.getString("SessionUpdateExtra")) == null) {
                        str = "";
                    }
                    C0966w.q(C0966w.b((i) this.f4021b), (i) null, (C0965v) null, new Z(str, (d) null), 3);
                    return;
                }
                message.toString();
                super.handleMessage(message);
                return;
            case 1:
                Bundle data2 = message.getData();
                int i6 = message2.what;
                C1867d dVar = (C1867d) this.f4021b;
                switch (i6) {
                    case 1:
                        Bundle bundle = data2.getBundle("data_root_hints");
                        android.support.v4.media.session.i.o(bundle);
                        String string = data2.getString("data_package_name");
                        int i9 = data2.getInt("data_calling_pid");
                        int i10 = data2.getInt("data_calling_uid");
                        C1868e eVar = new C1868e(message2.replyTo, 18);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) dVar.f24375b;
                        if (string != null) {
                            for (String equals : mediaBrowserServiceCompat.getPackageManager().getPackagesForUid(i10)) {
                                if (equals.equals(string)) {
                                    mediaBrowserServiceCompat.f7660c.a(new e(dVar, eVar, string, i9, i10, bundle, 0));
                                    return;
                                }
                            }
                        }
                        throw new IllegalArgumentException("Package/uid mismatch: uid=" + i10 + " package=" + string);
                    case 2:
                        ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new f(dVar, new C1868e(message2.replyTo, 18), 0));
                        return;
                    case 3:
                        Bundle bundle2 = data2.getBundle("data_options");
                        android.support.v4.media.session.i.o(bundle2);
                        ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new g(dVar, new C1868e(message2.replyTo, 18), data2.getString("data_media_item_id"), data2.getBinder("data_callback_token"), bundle2, 0));
                        return;
                    case 4:
                        ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new N(dVar, new C1868e(message2.replyTo, 18), data2.getString("data_media_item_id"), data2.getBinder("data_callback_token"), 2, false));
                        return;
                    case 5:
                        String string2 = data2.getString("data_media_item_id");
                        C0426d dVar2 = (C0426d) data2.getParcelable("data_result_receiver");
                        C1868e eVar2 = new C1868e(message2.replyTo, 18);
                        dVar.getClass();
                        if (!TextUtils.isEmpty(string2) && dVar2 != null) {
                            ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new h(dVar, eVar2, string2, dVar2));
                            return;
                        }
                        return;
                    case 6:
                        Bundle bundle3 = data2.getBundle("data_root_hints");
                        android.support.v4.media.session.i.o(bundle3);
                        ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new e(dVar, new C1868e(message2.replyTo, 18), data2.getString("data_package_name"), data2.getInt("data_calling_pid"), data2.getInt("data_calling_uid"), bundle3, 1));
                        return;
                    case 7:
                        ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new f(dVar, new C1868e(message2.replyTo, 18), 1));
                        return;
                    case 8:
                        Bundle bundle4 = data2.getBundle("data_search_extras");
                        android.support.v4.media.session.i.o(bundle4);
                        String string3 = data2.getString("data_search_query");
                        C0426d dVar3 = (C0426d) data2.getParcelable("data_result_receiver");
                        C1868e eVar3 = new C1868e(message2.replyTo, 18);
                        dVar.getClass();
                        if (!TextUtils.isEmpty(string3) && dVar3 != null) {
                            ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new h(dVar, eVar3, string3, bundle4, dVar3));
                            return;
                        }
                        return;
                    case 9:
                        Bundle bundle5 = data2.getBundle("data_custom_action_extras");
                        android.support.v4.media.session.i.o(bundle5);
                        String string4 = data2.getString("data_custom_action");
                        C0426d dVar4 = (C0426d) data2.getParcelable("data_result_receiver");
                        C1868e eVar4 = new C1868e(message2.replyTo, 18);
                        dVar.getClass();
                        if (!TextUtils.isEmpty(string4) && dVar4 != null) {
                            ((MediaBrowserServiceCompat) dVar.f24375b).f7660c.a(new N(dVar, eVar4, string4, bundle5, dVar4));
                            return;
                        }
                        return;
                    default:
                        message.toString();
                        return;
                }
            default:
                int i11 = message2.what;
                if (i11 == -3 || i11 == -2 || i11 == -1) {
                    ((DialogInterface.OnClickListener) message2.obj).onClick((DialogInterface) ((WeakReference) this.f4021b).get(), message2.what);
                    return;
                } else if (i11 == 1) {
                    ((DialogInterface) message2.obj).dismiss();
                    return;
                } else {
                    return;
                }
        }
    }

    public boolean sendMessageAtTime(Message message, long j) {
        switch (this.f4020a) {
            case 1:
                Bundle data = message.getData();
                data.setClassLoader(android.support.v4.media.e.class.getClassLoader());
                data.putInt("data_calling_uid", Binder.getCallingUid());
                data.putInt("data_calling_pid", Binder.getCallingPid());
                return super.sendMessageAtTime(message, j);
            default:
                return super.sendMessageAtTime(message, j);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0(i iVar) {
        super(Looper.getMainLooper());
        k.f(iVar, "backgroundDispatcher");
        this.f4021b = iVar;
    }

    public a0(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f4021b = new C1867d(mediaBrowserServiceCompat, 20);
    }
}
