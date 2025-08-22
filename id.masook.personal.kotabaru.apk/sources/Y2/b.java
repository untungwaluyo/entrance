package Y2;

import F2.d;
import com.google.android.gms.location.LocationResult;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final d[] f6465a = {new d(1, "name_ulr_private"), new d(1, "name_sleep_segment_request"), new d(1, "get_last_activity_feature_id"), new d(1, "support_context_feature_id"), new d(2, "get_current_location"), new d(1, "get_last_location_with_request"), new d(1, "set_mock_mode_with_callback"), new d(1, "set_mock_location_with_callback"), new d(1, "inject_location_with_callback"), new d(1, "location_updates_with_callback"), new d(1, "use_safe_parcelable_in_intents"), new d(1, "flp_debug_updates"), new d(1, "google_location_accuracy_enabled"), new d(1, "geofences_with_callback"), new d(1, "location_enabled")};

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(int r3) {
        /*
            r0 = 0
            r1 = 100
            r2 = 1
            if (r3 == r1) goto L_0x0014
            r1 = 102(0x66, float:1.43E-43)
            if (r3 == r1) goto L_0x0014
            r1 = 104(0x68, float:1.46E-43)
            if (r3 == r1) goto L_0x0014
            r1 = 105(0x69, float:1.47E-43)
            if (r3 != r1) goto L_0x0016
            r3 = 105(0x69, float:1.47E-43)
        L_0x0014:
            r1 = 1
            goto L_0x0017
        L_0x0016:
            r1 = 0
        L_0x0017:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r0] = r3
            if (r1 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "priority %d must be a Priority.PRIORITY_* constant"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y2.b.b(int):void");
    }

    public static String c(int i6) {
        if (i6 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i6 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i6 == 104) {
            return "LOW_POWER";
        }
        if (i6 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public abstract void a(LocationResult locationResult);
}
