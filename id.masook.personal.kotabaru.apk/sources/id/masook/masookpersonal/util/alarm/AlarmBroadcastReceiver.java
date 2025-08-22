package id.masook.masookpersonal.util.alarm;

import A3.u;
import B1.i;
import B5.d;
import H7.g;
import I.x;
import K.e;
import M5.a;
import M5.b;
import M5.c;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.facebook.stetho.websocket.CloseCodes;
import d8.s;
import f8.C0965v;
import f8.C0966w;
import f8.S;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class AlarmBroadcastReceiver extends BroadcastReceiver implements MediaPlayer.OnPreparedListener {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f17948d = 0;

    /* renamed from: a  reason: collision with root package name */
    public b f17949a;

    /* renamed from: b  reason: collision with root package name */
    public a f17950b;

    /* renamed from: c  reason: collision with root package name */
    public MediaPlayer f17951c;

    public final void onPrepared(MediaPlayer mediaPlayer) {
        k.f(mediaPlayer, "player");
        mediaPlayer.start();
        new Handler(Looper.getMainLooper()).postDelayed(new u((Object) mediaPlayer, 14), (long) mediaPlayer.getDuration());
    }

    public final void onReceive(Context context, Intent intent) {
        String str;
        PendingIntent pendingIntent;
        PowerManager.WakeLock wakeLock;
        long j;
        Vibrator vibrator;
        Intent intent2;
        String str2;
        String str3;
        Integer num;
        Long l5;
        Context context2 = context;
        Intent intent3 = intent;
        long j5 = 0;
        U8.a.f5785a.getClass();
        C1868e.j(new Object[0]);
        if (intent3 != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (s.w(str, "android.intent.action.BOOT_COMPLETED", false)) {
            if (context2 != null) {
                if (intent3 != null) {
                    str2 = intent3.getStringExtra("alarmTitle");
                } else {
                    str2 = null;
                }
                g gVar = new g("alarmTitle", str2);
                if (intent3 != null) {
                    str3 = intent3.getStringExtra("alarmBody");
                } else {
                    str3 = null;
                }
                g gVar2 = new g("alarmBody", str3);
                if (intent3 != null) {
                    num = Integer.valueOf(intent3.getIntExtra("triggerRequestCode", 0));
                } else {
                    num = null;
                }
                g gVar3 = new g("triggerRequestCode", num);
                if (intent3 != null) {
                    l5 = Long.valueOf(intent3.getLongExtra("triggerTime", 0));
                } else {
                    l5 = null;
                }
                intent2 = V3.b.f(context2, AlarmService.class, new g[]{gVar, gVar2, gVar3, new g("triggerTime", l5)});
            } else {
                intent2 = null;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                new Handler(Looper.getMainLooper()).post(new d(context2, intent2));
            } else if (context2 != null) {
                context2.startService(intent2);
            }
        } else {
            if (intent3 != null) {
                j5 = intent3.getLongExtra("triggerTime", 0);
            }
            if (j5 > 1 && context2 != null && intent3 != null) {
                this.f17949a = new b(context2, new c(context2));
                this.f17950b = new a(context2);
                b bVar = this.f17949a;
                if (bVar != null && !bVar.f4130c.getBoolean("alarmStatus", false)) {
                    b bVar2 = this.f17949a;
                    if (bVar2 != null) {
                        SharedPreferences.Editor edit = bVar2.f4130c.edit();
                        edit.putBoolean("alarmStatus", true);
                        edit.apply();
                    }
                    Object systemService = context2.getSystemService("notification");
                    k.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    NotificationManager notificationManager = (NotificationManager) systemService;
                    int i6 = Build.VERSION.SDK_INT;
                    Class<MainActivity> cls = MainActivity.class;
                    if (i6 >= 31) {
                        Intent f9 = V3.b.f(context2, cls, new g[0]);
                        f9.addFlags(32768);
                        f9.addFlags(268435456);
                        pendingIntent = PendingIntent.getActivity(context2, 0, f9, 67108864);
                    } else {
                        Intent f10 = V3.b.f(context2, cls, new g[0]);
                        f10.addFlags(32768);
                        f10.addFlags(268435456);
                        pendingIntent = PendingIntent.getActivity(context2, 0, f10, 134217728);
                    }
                    x xVar = new x(context2, "MasooKPersonalAlarm");
                    Notification notification = xVar.f2145s;
                    notification.icon = R.mipmap.ic_launcher;
                    xVar.f2132e = x.b(intent3.getStringExtra("alarmTitle"));
                    xVar.f2133f = x.b(intent3.getStringExtra("alarmBody"));
                    xVar.f2134g = pendingIntent;
                    xVar.j = 1;
                    xVar.c(true);
                    notification.ledARGB = e.c(context2, R.color.colorAccent);
                    notification.ledOnMS = CloseCodes.NORMAL_CLOSURE;
                    notification.ledOffMS = 2000;
                    notification.flags = (notification.flags & -2) | 1;
                    notificationManager.notify(0, xVar.a());
                    a aVar = this.f17950b;
                    if (aVar != null && aVar.f4127e) {
                        MediaPlayer mediaPlayer = new MediaPlayer();
                        this.f17951c = mediaPlayer;
                        mediaPlayer.setDataSource(context2, RingtoneManager.getDefaultUri(4));
                        MediaPlayer mediaPlayer2 = this.f17951c;
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.setVolume(100.0f, 100.0f);
                        }
                        MediaPlayer mediaPlayer3 = this.f17951c;
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.setLooping(false);
                        }
                        MediaPlayer mediaPlayer4 = this.f17951c;
                        if (mediaPlayer4 != null) {
                            mediaPlayer4.setOnPreparedListener(this);
                        }
                        MediaPlayer mediaPlayer5 = this.f17951c;
                        if (mediaPlayer5 != null) {
                            mediaPlayer5.prepareAsync();
                        }
                    }
                    a aVar2 = this.f17950b;
                    if (aVar2 != null && aVar2.f4126d) {
                        if (i6 >= 31) {
                            Object systemService2 = context2.getSystemService("vibrator_manager");
                            k.d(systemService2, "null cannot be cast to non-null type android.os.VibratorManager");
                            vibrator = i.j(systemService2).getDefaultVibrator();
                        } else {
                            Object systemService3 = context2.getSystemService("vibrator");
                            k.d(systemService3, "null cannot be cast to non-null type android.os.Vibrator");
                            vibrator = (Vibrator) systemService3;
                        }
                        long[] jArr = {0, 500, 110, 500, 110, 450, 110, 200, 110, 170, 40, 450, 110, 200, 110, 170, 40, 500};
                        if (i6 >= 26) {
                            if (vibrator != null) {
                                vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                            }
                        } else if (vibrator != null) {
                            vibrator.vibrate(jArr, -1);
                        }
                    }
                    a aVar3 = this.f17950b;
                    if (aVar3 != null && aVar3.f4125c) {
                        Object systemService4 = context2.getSystemService("power");
                        k.d(systemService4, "null cannot be cast to non-null type android.os.PowerManager");
                        PowerManager powerManager = (PowerManager) systemService4;
                        if (!powerManager.isInteractive()) {
                            if (i6 >= 23) {
                                wakeLock = powerManager.newWakeLock(128, "masook:notificationLock");
                            } else {
                                wakeLock = powerManager.newWakeLock(6, "masook:notificationLock");
                            }
                            MediaPlayer mediaPlayer6 = this.f17951c;
                            if (mediaPlayer6 != null) {
                                j = (long) mediaPlayer6.getDuration();
                            } else {
                                j = 10000;
                            }
                            wakeLock.acquire(j);
                        }
                    }
                }
                C0966w.q(S.f16216a, (L7.i) null, (C0965v) null, new X6.a(this, (L7.d) null), 3);
            }
        }
    }
}
