package j1;

import I4.w;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import c1.G;

/* renamed from: j1.a  reason: case insensitive filesystem */
public final class C1275a extends C1278d {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f19590g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1275a(Context context, w wVar, int i6) {
        super(context, wVar);
        this.f19590g = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a() {
        /*
            r8 = this;
            r0 = -1
            java.lang.String r1 = "status"
            java.lang.String r2 = "android.intent.action.BATTERY_CHANGED"
            r3 = 0
            r4 = 1
            r5 = 0
            android.content.Context r6 = r8.f19596b
            int r7 = r8.f19590g
            switch(r7) {
                case 0: goto L_0x0084;
                case 1: goto L_0x004b;
                default: goto L_0x000f;
            }
        L_0x000f:
            android.content.IntentFilter r0 = r8.e()
            android.content.Intent r0 = r6.registerReceiver(r5, r0)
            if (r0 == 0) goto L_0x003e
            java.lang.String r1 = r0.getAction()
            if (r1 != 0) goto L_0x0020
            goto L_0x003e
        L_0x0020:
            java.lang.String r0 = r0.getAction()
            if (r0 == 0) goto L_0x0046
            int r1 = r0.hashCode()
            r2 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r1 == r2) goto L_0x0040
            r2 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r1 == r2) goto L_0x0035
            goto L_0x0046
        L_0x0035:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003e
            goto L_0x0046
        L_0x003e:
            r3 = 1
            goto L_0x0046
        L_0x0040:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L_0x0046:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L_0x004b:
            android.content.IntentFilter r7 = new android.content.IntentFilter
            r7.<init>(r2)
            android.content.Intent r2 = r6.registerReceiver(r5, r7)
            if (r2 != 0) goto L_0x0062
            c1.G r0 = c1.G.b()
            int r1 = j1.C1277c.f19592a
            r0.getClass()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x0083
        L_0x0062:
            int r1 = r2.getIntExtra(r1, r0)
            java.lang.String r5 = "level"
            int r5 = r2.getIntExtra(r5, r0)
            java.lang.String r6 = "scale"
            int r0 = r2.getIntExtra(r6, r0)
            float r2 = (float) r5
            float r0 = (float) r0
            float r2 = r2 / r0
            if (r1 == r4) goto L_0x007e
            r0 = 1041865114(0x3e19999a, float:0.15)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x007f
        L_0x007e:
            r3 = 1
        L_0x007f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
        L_0x0083:
            return r0
        L_0x0084:
            android.content.IntentFilter r7 = new android.content.IntentFilter
            r7.<init>(r2)
            android.content.Intent r2 = r6.registerReceiver(r5, r7)
            if (r2 != 0) goto L_0x009b
            c1.G r0 = c1.G.b()
            int r1 = j1.C1276b.f19591a
            r0.getClass()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x00ba
        L_0x009b:
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 23
            if (r5 < r6) goto L_0x00ad
            int r0 = r2.getIntExtra(r1, r0)
            r1 = 2
            if (r0 == r1) goto L_0x00ab
            r1 = 5
            if (r0 != r1) goto L_0x00b6
        L_0x00ab:
            r3 = 1
            goto L_0x00b6
        L_0x00ad:
            java.lang.String r0 = "plugged"
            int r0 = r2.getIntExtra(r0, r3)
            if (r0 == 0) goto L_0x00b6
            goto L_0x00ab
        L_0x00b6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
        L_0x00ba:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.C1275a.a():java.lang.Object");
    }

    public final IntentFilter e() {
        switch (this.f19590g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                if (Build.VERSION.SDK_INT >= 23) {
                    intentFilter.addAction("android.os.action.CHARGING");
                    intentFilter.addAction("android.os.action.DISCHARGING");
                } else {
                    intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
                    intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                }
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    public final void f(Intent intent) {
        switch (this.f19590g) {
            case 0:
                String action = intent.getAction();
                if (action != null) {
                    G b9 = G.b();
                    int i6 = C1276b.f19591a;
                    b9.getClass();
                    switch (action.hashCode()) {
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                b(Boolean.FALSE);
                                return;
                            }
                            return;
                        case -54942926:
                            if (action.equals("android.os.action.DISCHARGING")) {
                                b(Boolean.FALSE);
                                return;
                            }
                            return;
                        case 948344062:
                            if (action.equals("android.os.action.CHARGING")) {
                                b(Boolean.TRUE);
                                return;
                            }
                            return;
                        case 1019184907:
                            if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                b(Boolean.TRUE);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } else {
                    return;
                }
            case 1:
                if (intent.getAction() != null) {
                    G b10 = G.b();
                    int i9 = C1277c.f19592a;
                    intent.getAction();
                    b10.getClass();
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        int hashCode = action2.hashCode();
                        if (hashCode != -1980154005) {
                            if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                b(Boolean.FALSE);
                                return;
                            }
                            return;
                        } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                            b(Boolean.TRUE);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                if (intent.getAction() != null) {
                    G b11 = G.b();
                    int i10 = C1285k.f19605a;
                    intent.getAction();
                    b11.getClass();
                    String action3 = intent.getAction();
                    if (action3 != null) {
                        int hashCode2 = action3.hashCode();
                        if (hashCode2 != -1181163412) {
                            if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                b(Boolean.TRUE);
                                return;
                            }
                            return;
                        } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                            b(Boolean.FALSE);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
