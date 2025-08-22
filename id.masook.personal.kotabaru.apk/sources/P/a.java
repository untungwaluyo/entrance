package P;

import android.app.job.JobParameters;
import android.location.Location;
import androidx.work.impl.background.systemjob.SystemJobService;

public abstract class a {
    public static int a(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        int i6 = SystemJobService.f7966e;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }

    public static boolean b(Location location) {
        return location.isMock();
    }
}
