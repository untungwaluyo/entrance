package b3;

import A1.c;
import F3.e;
import I2.D;
import android.content.Context;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import id.masook.personal.kotabaru.R;
import java.io.File;

public abstract class F0 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8077a = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f8078b = {"ad_impression"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f8079c = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f8080d = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f8081e = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f8082f = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f8083g = {"items"};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f8084h = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f8085i = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] j = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* renamed from: k  reason: collision with root package name */
    public static e f8086k;

    public static String a(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static String b(Context context, String str) {
        D.g(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = a(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static void c(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        if (r2 == false) goto L_0x003b;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007c A[Catch:{ all -> 0x00de, SQLiteException -> 0x00b1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b5 A[Catch:{ all -> 0x00de, SQLiteException -> 0x00b1 }, LOOP:1: B:35:0x00b5->B:40:0x00c7, LOOP_START, PHI: r2 
      PHI: (r2v5 int) = (r2v4 int), (r2v6 int) binds: [B:34:0x00b3, B:40:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d0 A[Catch:{ all -> 0x00de, SQLiteException -> 0x00b1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[Catch:{  }, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(b3.Y r9, android.database.sqlite.SQLiteDatabase r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String[] r14) {
        /*
            if (r9 == 0) goto L_0x00f1
            r0 = 0
            java.lang.String r2 = "SQLITE_MASTER"
            java.lang.String r1 = "name"
            java.lang.String[] r3 = new java.lang.String[]{r1}     // Catch:{ SQLiteException -> 0x002c, all -> 0x0029 }
            java.lang.String r4 = "name=?"
            java.lang.String[] r5 = new java.lang.String[]{r11}     // Catch:{ SQLiteException -> 0x002c, all -> 0x0029 }
            r8 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ SQLiteException -> 0x002c, all -> 0x0029 }
            boolean r2 = r1.moveToFirst()     // Catch:{ SQLiteException -> 0x0027 }
            r1.close()
            if (r2 != 0) goto L_0x003e
            goto L_0x003b
        L_0x0023:
            r9 = move-exception
            r0 = r1
            goto L_0x00eb
        L_0x0027:
            r2 = move-exception
            goto L_0x002f
        L_0x0029:
            r9 = move-exception
            goto L_0x00eb
        L_0x002c:
            r1 = move-exception
            r2 = r1
            r1 = r0
        L_0x002f:
            b3.W r3 = r9.j     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = "Error querying for table"
            r3.c(r11, r2, r4)     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x003b
            r1.close()
        L_0x003b:
            r10.execSQL(r12)
        L_0x003e:
            java.lang.String r12 = "Table "
            java.lang.String r1 = " is missing required column: "
            java.lang.String r2 = "SELECT * FROM "
            java.lang.String r3 = " LIMIT 0"
            java.util.HashSet r4 = new java.util.HashSet     // Catch:{ SQLiteException -> 0x00b1 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00b1 }
            int r5 = r11.length()     // Catch:{ SQLiteException -> 0x00b1 }
            int r5 = r5 + 22
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b1 }
            r6.<init>(r5)     // Catch:{ SQLiteException -> 0x00b1 }
            r6.append(r2)     // Catch:{ SQLiteException -> 0x00b1 }
            r6.append(r11)     // Catch:{ SQLiteException -> 0x00b1 }
            r6.append(r3)     // Catch:{ SQLiteException -> 0x00b1 }
            java.lang.String r2 = r6.toString()     // Catch:{ SQLiteException -> 0x00b1 }
            android.database.Cursor r0 = r10.rawQuery(r2, r0)     // Catch:{ SQLiteException -> 0x00b1 }
            java.lang.String[] r2 = r0.getColumnNames()     // Catch:{ all -> 0x00de }
            java.util.Collections.addAll(r4, r2)     // Catch:{ all -> 0x00de }
            r0.close()     // Catch:{ SQLiteException -> 0x00b1 }
            java.lang.String r0 = ","
            java.lang.String[] r13 = r13.split(r0)     // Catch:{ SQLiteException -> 0x00b1 }
            int r0 = r13.length     // Catch:{ SQLiteException -> 0x00b1 }
            r2 = 0
            r3 = 0
        L_0x007a:
            if (r3 >= r0) goto L_0x00b3
            r5 = r13[r3]     // Catch:{ SQLiteException -> 0x00b1 }
            boolean r6 = r4.remove(r5)     // Catch:{ SQLiteException -> 0x00b1 }
            if (r6 == 0) goto L_0x0087
            int r3 = r3 + 1
            goto L_0x007a
        L_0x0087:
            android.database.sqlite.SQLiteException r10 = new android.database.sqlite.SQLiteException     // Catch:{ SQLiteException -> 0x00b1 }
            int r13 = r11.length()     // Catch:{ SQLiteException -> 0x00b1 }
            int r13 = r13 + 35
            java.lang.String r14 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x00b1 }
            int r14 = r14.length()     // Catch:{ SQLiteException -> 0x00b1 }
            int r13 = r13 + r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b1 }
            r14.<init>(r13)     // Catch:{ SQLiteException -> 0x00b1 }
            r14.append(r12)     // Catch:{ SQLiteException -> 0x00b1 }
            r14.append(r11)     // Catch:{ SQLiteException -> 0x00b1 }
            r14.append(r1)     // Catch:{ SQLiteException -> 0x00b1 }
            r14.append(r5)     // Catch:{ SQLiteException -> 0x00b1 }
            java.lang.String r12 = r14.toString()     // Catch:{ SQLiteException -> 0x00b1 }
            r10.<init>(r12)     // Catch:{ SQLiteException -> 0x00b1 }
            throw r10     // Catch:{ SQLiteException -> 0x00b1 }
        L_0x00b1:
            r10 = move-exception
            goto L_0x00e3
        L_0x00b3:
            if (r14 == 0) goto L_0x00ca
        L_0x00b5:
            int r12 = r14.length     // Catch:{ SQLiteException -> 0x00b1 }
            if (r2 >= r12) goto L_0x00ca
            r12 = r14[r2]     // Catch:{ SQLiteException -> 0x00b1 }
            boolean r12 = r4.remove(r12)     // Catch:{ SQLiteException -> 0x00b1 }
            if (r12 != 0) goto L_0x00c7
            int r12 = r2 + 1
            r12 = r14[r12]     // Catch:{ SQLiteException -> 0x00b1 }
            r10.execSQL(r12)     // Catch:{ SQLiteException -> 0x00b1 }
        L_0x00c7:
            int r2 = r2 + 2
            goto L_0x00b5
        L_0x00ca:
            boolean r10 = r4.isEmpty()     // Catch:{ SQLiteException -> 0x00b1 }
            if (r10 != 0) goto L_0x00dd
            b3.W r10 = r9.j     // Catch:{ SQLiteException -> 0x00b1 }
            java.lang.String r12 = "Table has extra columns. table, columns"
            java.lang.String r13 = ", "
            java.lang.String r13 = android.text.TextUtils.join(r13, r4)     // Catch:{ SQLiteException -> 0x00b1 }
            r10.c(r11, r13, r12)     // Catch:{ SQLiteException -> 0x00b1 }
        L_0x00dd:
            return
        L_0x00de:
            r10 = move-exception
            r0.close()     // Catch:{ SQLiteException -> 0x00b1 }
            throw r10     // Catch:{ SQLiteException -> 0x00b1 }
        L_0x00e3:
            b3.W r9 = r9.f8421g
            java.lang.String r12 = "Failed to verify columns on table that was just created"
            r9.b(r11, r12)
            throw r10
        L_0x00eb:
            if (r0 == 0) goto L_0x00f0
            r0.close()
        L_0x00f0:
            throw r9
        L_0x00f1:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Monitor must not be null"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.F0.d(b3.Y, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public static Object e(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        String canonicalName2 = obj2.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder("Invalid conditional user property field type. '");
        sb.append(str);
        sb.append("' expected [");
        sb.append(canonicalName);
        sb.append("] but was [");
        throw new IllegalStateException(c.n(sb, canonicalName2, "]"));
    }

    public static void f(Y y8, SQLiteDatabase sQLiteDatabase) {
        if (y8 != null) {
            File file = new File(sQLiteDatabase.getPath());
            boolean readable = file.setReadable(false, false);
            W w7 = y8.j;
            if (!readable) {
                w7.a("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                w7.a("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                w7.a("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                w7.a("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    public static String g(String str, String[] strArr, String[] strArr2) {
        int min = Math.min(strArr.length, strArr2.length);
        for (int i6 = 0; i6 < min; i6++) {
            String str2 = strArr[i6];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i6];
            }
        }
        return null;
    }
}
