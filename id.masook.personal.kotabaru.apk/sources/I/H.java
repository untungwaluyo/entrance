package I;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.C0327a;
import b.C0328b;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class H implements Handler.Callback, ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2068a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f2069b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f2070c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public HashSet f2071d = new HashSet();

    public H(Context context) {
        this.f2068a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f2069b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(G g5) {
        boolean z9;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = g5.f2063a;
        if (isLoggable) {
            Objects.toString(componentName);
            g5.f2066d.size();
        }
        if (!g5.f2066d.isEmpty()) {
            if (g5.f2064b) {
                z9 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f2068a;
                boolean bindService = context.bindService(component, this, 33);
                g5.f2064b = bindService;
                if (bindService) {
                    g5.f2067e = 0;
                } else {
                    Objects.toString(componentName);
                    context.unbindService(this);
                }
                z9 = g5.f2064b;
            }
            if (!z9 || g5.f2065c == null) {
                b(g5);
                return;
            }
            while (true) {
                arrayDeque = g5.f2066d;
                E e9 = (E) arrayDeque.peek();
                if (e9 == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        e9.toString();
                    }
                    C0328b bVar = g5.f2065c;
                    ((C0327a) bVar).d(e9.f2059a, e9.f2060b);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(componentName);
                }
            }
            if (!arrayDeque.isEmpty()) {
                b(g5);
            }
        }
    }

    public final void b(G g5) {
        Handler handler = this.f2069b;
        ComponentName componentName = g5.f2063a;
        if (!handler.hasMessages(3, componentName)) {
            int i6 = g5.f2067e;
            int i9 = i6 + 1;
            g5.f2067e = i9;
            if (i9 > 6) {
                ArrayDeque arrayDeque = g5.f2066d;
                arrayDeque.size();
                Objects.toString(componentName);
                arrayDeque.clear();
                return;
            }
            int i10 = (1 << i6) * CloseCodes.NORMAL_CLOSURE;
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (long) i10);
        }
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [b.a, java.lang.Object] */
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i6 = message.what;
        C0328b bVar = null;
        if (i6 == 0) {
            E e9 = (E) message.obj;
            String string = Settings.Secure.getString(this.f2068a.getContentResolver(), "enabled_notification_listeners");
            synchronized (I.f2072b) {
                if (string != null) {
                    try {
                        if (!string.equals(I.f2073c)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String unflattenFromString : split) {
                                ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                                if (unflattenFromString2 != null) {
                                    hashSet2.add(unflattenFromString2.getPackageName());
                                }
                            }
                            I.f2074d = hashSet2;
                            I.f2073c = string;
                        }
                    } finally {
                        while (true) {
                        }
                    }
                }
                hashSet = I.f2074d;
            }
            if (!hashSet.equals(this.f2071d)) {
                this.f2071d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f2068a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo next : queryIntentServices) {
                    if (hashSet.contains(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (next.serviceInfo.permission != null) {
                            componentName.toString();
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f2070c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.f2070c.put(componentName2, new G(componentName2));
                    }
                }
                Iterator it2 = this.f2070c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        G g5 = (G) entry.getValue();
                        if (g5.f2064b) {
                            this.f2068a.unbindService(this);
                            g5.f2064b = false;
                        }
                        g5.f2065c = null;
                        it2.remove();
                    }
                }
            }
            for (G g9 : this.f2070c.values()) {
                g9.f2066d.add(e9);
                a(g9);
            }
            return true;
        } else if (i6 == 1) {
            F f9 = (F) message.obj;
            ComponentName componentName3 = f9.f2061a;
            IBinder iBinder = f9.f2062b;
            G g10 = (G) this.f2070c.get(componentName3);
            if (g10 != null) {
                int i9 = D.f2058g;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(C0328b.f7978e);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof C0328b)) {
                        ? obj = new Object();
                        obj.f7977g = iBinder;
                        bVar = obj;
                    } else {
                        bVar = (C0328b) queryLocalInterface;
                    }
                }
                g10.f2065c = bVar;
                g10.f2067e = 0;
                a(g10);
            }
            return true;
        } else if (i6 == 2) {
            G g11 = (G) this.f2070c.get((ComponentName) message.obj);
            if (g11 != null) {
                if (g11.f2064b) {
                    this.f2068a.unbindService(this);
                    g11.f2064b = false;
                }
                g11.f2065c = null;
            }
            return true;
        } else if (i6 != 3) {
            return false;
        } else {
            G g12 = (G) this.f2070c.get((ComponentName) message.obj);
            if (g12 != null) {
                a(g12);
            }
            return true;
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f2069b.obtainMessage(1, new F(componentName, iBinder)).sendToTarget();
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f2069b.obtainMessage(2, componentName).sendToTarget();
    }
}
