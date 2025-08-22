package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class r extends C1001q {

    /* renamed from: C  reason: collision with root package name */
    public static final SparseIntArray f16720C;

    /* renamed from: B  reason: collision with root package name */
    public long f16721B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16720C = sparseIntArray;
        sparseIntArray.put(R.id.clHeaderContainer, 1);
        sparseIntArray.put(R.id.ivBack, 2);
        sparseIntArray.put(R.id.tvTitle, 3);
        sparseIntArray.put(R.id.clContentContainer, 4);
        sparseIntArray.put(R.id.clAlarmPrefContainer, 5);
        sparseIntArray.put(R.id.clAlarmMainPrefContainer, 6);
        sparseIntArray.put(R.id.tvAlarmPrefTitle, 7);
        sparseIntArray.put(R.id.switchAlarmPref, 8);
        sparseIntArray.put(R.id.elAlarmSubPref, 9);
        sparseIntArray.put(R.id.clAlarmSubPref, 10);
        sparseIntArray.put(R.id.clAlarmScreenPrefContainer, 11);
        sparseIntArray.put(R.id.tvAlarmScreenTitle, 12);
        sparseIntArray.put(R.id.switch_alarm_screen_on_pref, 13);
        sparseIntArray.put(R.id.clAlarmVibratePrefContainer, 14);
        sparseIntArray.put(R.id.tvAlarmVibrateTitle, 15);
        sparseIntArray.put(R.id.switchAlarmVibratePref, 16);
        sparseIntArray.put(R.id.clAlarmSoundPrefContainer, 17);
        sparseIntArray.put(R.id.tvAlarmSoundTitle, 18);
        sparseIntArray.put(R.id.switchAlarmSoundPref, 19);
    }

    public final void A() {
        synchronized (this) {
            this.f16721B = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16721B = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16721B != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
