package b3;

import F3.e;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import d4.C0846b;
import io.sentry.hints.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import y2.C1870b;
import y2.C1871c;
import y3.w;
import z4.d;

public abstract class H {

    /* renamed from: A  reason: collision with root package name */
    public static final G f8098A = a("measurement.sgtm.upload.max_queued_batches", 5000, C0846b.f15696k, false);

    /* renamed from: A0  reason: collision with root package name */
    public static final G f8099A0;

    /* renamed from: B  reason: collision with root package name */
    public static final G f8100B = a("measurement.sgtm.upload.batches_retrieval_limit", 5, i.f18979l, false);

    /* renamed from: B0  reason: collision with root package name */
    public static final G f8101B0;

    /* renamed from: C  reason: collision with root package name */
    public static final G f8102C = a("measurement.sgtm.upload.min_delay_after_startup", 5000L, d.f24694p, false);

    /* renamed from: C0  reason: collision with root package name */
    public static final G f8103C0 = a("measurement.rb.attribution.notify_app_delay_millis", 3000, C.f8041m, false);

    /* renamed from: D  reason: collision with root package name */
    public static final G f8104D = a("measurement.sgtm.upload.min_delay_after_broadcast", 1000L, e.f1189i, false);

    /* renamed from: D0  reason: collision with root package name */
    public static final G f8105D0;

    /* renamed from: E  reason: collision with root package name */
    public static final G f8106E = a("measurement.sgtm.upload.min_delay_after_background", 600000L, C0846b.f15697l, false);

    /* renamed from: E0  reason: collision with root package name */
    public static final G f8107E0;

    /* renamed from: F  reason: collision with root package name */
    public static final G f8108F = a("measurement.sgtm.batch.long_queuing_threshold", 14400000L, i.f18980m, false);

    /* renamed from: F0  reason: collision with root package name */
    public static final G f8109F0;

    /* renamed from: G  reason: collision with root package name */
    public static final G f8110G = a("measurement.upload.backoff_period", 43200000L, e.j, false);

    /* renamed from: G0  reason: collision with root package name */
    public static final G f8111G0;

    /* renamed from: H  reason: collision with root package name */
    public static final G f8112H = a("measurement.upload.window_interval", 3600000L, C1870b.f24378a, false);

    /* renamed from: H0  reason: collision with root package name */
    public static final G f8113H0;

    /* renamed from: I  reason: collision with root package name */
    public static final G f8114I = a("measurement.upload.interval", 3600000L, C1871c.f24379a, false);

    /* renamed from: I0  reason: collision with root package name */
    public static final G f8115I0;

    /* renamed from: J  reason: collision with root package name */
    public static final G f8116J = a("measurement.upload.realtime_upload_interval", 10000L, w.f24513a, false);

    /* renamed from: J0  reason: collision with root package name */
    public static final G f8117J0;

    /* renamed from: K  reason: collision with root package name */
    public static final G f8118K = a("measurement.upload.debug_upload_interval", 1000L, C0403z.f8818b, false);

    /* renamed from: K0  reason: collision with root package name */
    public static final G f8119K0 = a("measurement.service.storage_consent_support_version", 203600, C.f8043o, false);

    /* renamed from: L  reason: collision with root package name */
    public static final G f8120L = a("measurement.upload.minimum_delay", 500L, C0334A.f7982b, false);

    /* renamed from: L0  reason: collision with root package name */
    public static final G f8121L0;

    /* renamed from: M  reason: collision with root package name */
    public static final G f8122M = a("measurement.alarm_manager.minimum_interval", 60000L, B.f8005b, false);

    /* renamed from: M0  reason: collision with root package name */
    public static final G f8123M0;

    /* renamed from: N  reason: collision with root package name */
    public static final G f8124N = a("measurement.upload.stale_data_deletion_interval", 86400000L, C.f8031b, false);

    /* renamed from: N0  reason: collision with root package name */
    public static final G f8125N0;

    /* renamed from: O  reason: collision with root package name */
    public static final G f8126O = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, C0403z.f8819c, false);

    /* renamed from: O0  reason: collision with root package name */
    public static final G f8127O0;

    /* renamed from: P  reason: collision with root package name */
    public static final G f8128P = a("measurement.upload.initial_upload_delay_time", 15000L, C0334A.f7983c, false);

    /* renamed from: P0  reason: collision with root package name */
    public static final G f8129P0;
    public static final G Q = a("measurement.upload.retry_time", 1800000L, C.f8032c, false);

    /* renamed from: Q0  reason: collision with root package name */
    public static final G f8130Q0;

    /* renamed from: R  reason: collision with root package name */
    public static final G f8131R = a("measurement.upload.retry_count", 6, C0403z.f8820d, false);

    /* renamed from: R0  reason: collision with root package name */
    public static final G f8132R0;

    /* renamed from: S  reason: collision with root package name */
    public static final G f8133S = a("measurement.upload.max_queue_time", 518400000L, C0334A.f7984d, false);

    /* renamed from: S0  reason: collision with root package name */
    public static final G f8134S0;

    /* renamed from: T  reason: collision with root package name */
    public static final G f8135T = a("measurement.upload.google_signal_max_queue_time", 300000L, B.f8007d, false);

    /* renamed from: T0  reason: collision with root package name */
    public static final G f8136T0;

    /* renamed from: U  reason: collision with root package name */
    public static final G f8137U = a("measurement.lifetimevalue.max_currency_tracked", 4, C.f8033d, false);

    /* renamed from: U0  reason: collision with root package name */
    public static final G f8138U0;

    /* renamed from: V  reason: collision with root package name */
    public static final G f8139V = a("measurement.audience.filter_result_max_count", Integer.valueOf(HttpStatus.HTTP_OK), C0403z.f8821e, false);

    /* renamed from: V0  reason: collision with root package name */
    public static final G f8140V0;

    /* renamed from: W  reason: collision with root package name */
    public static final G f8141W = a("measurement.upload.max_public_user_properties", 100, (C0399x) null, false);

    /* renamed from: W0  reason: collision with root package name */
    public static final G f8142W0;

    /* renamed from: X  reason: collision with root package name */
    public static final G f8143X = a("measurement.upload.max_event_name_cardinality", 2000, (C0399x) null, false);

    /* renamed from: X0  reason: collision with root package name */
    public static final G f8144X0;

    /* renamed from: Y  reason: collision with root package name */
    public static final G f8145Y = a("measurement.upload.max_public_event_params", 100, (C0399x) null, false);

    /* renamed from: Y0  reason: collision with root package name */
    public static final G f8146Y0;

    /* renamed from: Z  reason: collision with root package name */
    public static final G f8147Z = a("measurement.service_client.idle_disconnect_millis", 5000L, C0334A.f7985e, false);
    public static final G Z0;

    /* renamed from: a  reason: collision with root package name */
    public static final List f8148a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a0  reason: collision with root package name */
    public static final G f8149a0 = a("measurement.service_client.reconnect_millis", 1000L, B.f8008e, false);

    /* renamed from: a1  reason: collision with root package name */
    public static final G f8150a1;

    /* renamed from: b  reason: collision with root package name */
    public static final G f8151b = a("measurement.ad_id_cache_time", 10000L, C0334A.f7999t, false);

    /* renamed from: b0  reason: collision with root package name */
    public static final G f8152b0;

    /* renamed from: b1  reason: collision with root package name */
    public static final G f8153b1;

    /* renamed from: c  reason: collision with root package name */
    public static final G f8154c = a("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, d.j, false);

    /* renamed from: c0  reason: collision with root package name */
    public static final G f8155c0 = a("measurement.test.string_flag", "---", C0403z.f8822f, false);

    /* renamed from: c1  reason: collision with root package name */
    public static final G f8156c1;

    /* renamed from: d  reason: collision with root package name */
    public static final G f8157d = a("measurement.monitoring.sample_period_millis", 86400000L, e.f1187g, false);

    /* renamed from: d0  reason: collision with root package name */
    public static final G f8158d0 = a("measurement.test.long_flag", -1L, B.f8009f, false);

    /* renamed from: d1  reason: collision with root package name */
    public static final G f8159d1;

    /* renamed from: e  reason: collision with root package name */
    public static final G f8160e = a("measurement.config.cache_time", 86400000L, d.f24695q, false);
    public static final G e0 = a("measurement.test.int_flag", -2, C0403z.f8823g, false);

    /* renamed from: e1  reason: collision with root package name */
    public static final G f8161e1;

    /* renamed from: f  reason: collision with root package name */
    public static final G f8162f = a("measurement.config.url_scheme", "https", B.f8006c, false);

    /* renamed from: f0  reason: collision with root package name */
    public static final G f8163f0 = a("measurement.test.double_flag", Double.valueOf(-3.0d), C0334A.f7987g, false);

    /* renamed from: f1  reason: collision with root package name */
    public static final G f8164f1;

    /* renamed from: g  reason: collision with root package name */
    public static final G f8165g = a("measurement.config.url_authority", "app-measurement.com", C0334A.f7986f, false);
    public static final G g0 = a("measurement.experiment.max_ids", 50, B.f8010g, false);

    /* renamed from: g1  reason: collision with root package name */
    public static final G f8166g1;

    /* renamed from: h  reason: collision with root package name */
    public static final G f8167h = a("measurement.upload.max_bundles", 100, C0403z.f8825i, false);

    /* renamed from: h0  reason: collision with root package name */
    public static final G f8168h0 = a("measurement.upload.max_item_scoped_custom_parameters", 27, C.f8036g, false);

    /* renamed from: h1  reason: collision with root package name */
    public static final G f8169h1;

    /* renamed from: i  reason: collision with root package name */
    public static final G f8170i = a("measurement.upload.max_batch_size", 65536, C.f8039k, false);

    /* renamed from: i0  reason: collision with root package name */
    public static final G f8171i0 = a("measurement.upload.max_event_parameter_value_length", Integer.valueOf(HttpStatus.HTTP_INTERNAL_SERVER_ERROR), C0403z.f8824h, true);

    /* renamed from: i1  reason: collision with root package name */
    public static final G f8172i1 = a("measurement.gbraid_compaign.compaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid", e.f1184d, false);
    public static final G j = a("measurement.upload.max_bundle_size", 65536, B.f8016n, false);

    /* renamed from: j0  reason: collision with root package name */
    public static final G f8173j0 = a("measurement.max_bundles_per_iteration", 100, C0334A.f7988h, false);

    /* renamed from: j1  reason: collision with root package name */
    public static final G f8174j1;

    /* renamed from: k  reason: collision with root package name */
    public static final G f8175k;

    /* renamed from: k0  reason: collision with root package name */
    public static final G f8176k0 = a("measurement.sdk.attribution.cache.ttl", 604800000L, B.f8011h, false);

    /* renamed from: k1  reason: collision with root package name */
    public static final G f8177k1 = a("measurement.edpb.events_cached_in_no_data_mode", "_f,_v,_cmp", C0846b.f15693g, false);

    /* renamed from: l  reason: collision with root package name */
    public static final G f8178l = a("measurement.upload.max_events_per_day", 100000, C0403z.f8835t, false);

    /* renamed from: l0  reason: collision with root package name */
    public static final G f8179l0 = a("measurement.redaction.app_instance_id.ttl", 7200000L, C.f8037h, false);

    /* renamed from: m  reason: collision with root package name */
    public static final G f8180m;

    /* renamed from: m0  reason: collision with root package name */
    public static final G f8181m0 = a("measurement.rb.attribution.client.min_ad_services_version", 7, C0334A.f7989i, false);

    /* renamed from: n  reason: collision with root package name */
    public static final G f8182n = a("measurement.upload.max_public_events_per_day", 50000, d.f24690l, false);

    /* renamed from: n0  reason: collision with root package name */
    public static final G f8183n0 = a("measurement.dma_consent.max_daily_dcu_realtime_events", 1, B.f8012i, false);

    /* renamed from: o  reason: collision with root package name */
    public static final G f8184o = a("measurement.upload.max_conversions_per_day", 10000, e.f1185e, false);

    /* renamed from: o0  reason: collision with root package name */
    public static final G f8185o0 = a("measurement.rb.attribution.uri_scheme", "https", C.f8038i, false);

    /* renamed from: p  reason: collision with root package name */
    public static final G f8186p = a("measurement.upload.max_realtime_events_per_day", 10, C0846b.f15694h, false);

    /* renamed from: p0  reason: collision with root package name */
    public static final G f8187p0 = a("measurement.rb.attribution.uri_authority", "google-analytics.com", C0403z.j, false);

    /* renamed from: q  reason: collision with root package name */
    public static final G f8188q = a("measurement.store.max_stored_events_per_app", 100000, i.f18977i, false);

    /* renamed from: q0  reason: collision with root package name */
    public static final G f8189q0 = a("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", C0334A.j, false);

    /* renamed from: r  reason: collision with root package name */
    public static final G f8190r = a("measurement.upload.url", "https://app-measurement.com/a", d.f24691m, false);

    /* renamed from: r0  reason: collision with root package name */
    public static final G f8191r0 = a("measurement.session.engagement_interval", 3600000L, B.j, false);

    /* renamed from: s  reason: collision with root package name */
    public static final G f8192s = a("measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d", e.f1186f, false);

    /* renamed from: s0  reason: collision with root package name */
    public static final G f8193s0 = a("measurement.rb.attribution.app_allowlist", "com.labpixies.flood", C.j, false);

    /* renamed from: t  reason: collision with root package name */
    public static final G f8194t = a("measurement.sgtm.service_upload_apps_list", "", C0846b.f15695i, false);

    /* renamed from: t0  reason: collision with root package name */
    public static final G f8195t0 = a("measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot", C0403z.f8826k, false);

    /* renamed from: u  reason: collision with root package name */
    public static final G f8196u = a("measurement.sgtm.upload.backoff_http_codes", "404,429,503,504", i.j, false);

    /* renamed from: u0  reason: collision with root package name */
    public static final G f8197u0 = a("measurement.rb.attribution.event_params", "value|currency", C0334A.f7990k, false);

    /* renamed from: v  reason: collision with root package name */
    public static final G f8198v = a("measurement.sgtm.upload.retry_interval", 600000L, d.f24692n, false);
    public static final G v0 = a("measurement.rb.attribution.query_parameters_to_remove", "", B.f8013k, false);

    /* renamed from: w  reason: collision with root package name */
    public static final G f8199w = a("measurement.sgtm.upload.retry_max_wait", 21600000L, C0846b.j, false);

    /* renamed from: w0  reason: collision with root package name */
    public static final G f8200w0 = a("measurement.rb.attribution.max_queue_time", 864000000L, C0403z.f8827l, false);
    public static final G x = a("measurement.sgtm.batch.retry_interval", 1800000L, i.f18978k, false);

    /* renamed from: x0  reason: collision with root package name */
    public static final G f8201x0 = a("measurement.rb.attribution.max_retry_delay_seconds", 16, C0334A.f7991l, false);

    /* renamed from: y  reason: collision with root package name */
    public static final G f8202y = a("measurement.sgtm.batch.retry_max_wait", 21600000L, d.f24693o, false);

    /* renamed from: y0  reason: collision with root package name */
    public static final G f8203y0 = a("measurement.rb.attribution.client.min_time_after_boot_seconds", 90, B.f8014l, false);

    /* renamed from: z  reason: collision with root package name */
    public static final G f8204z = a("measurement.sgtm.batch.retry_max_count", 10, e.f1188h, false);
    public static final G z0;

    static {
        Collections.synchronizedSet(new HashSet());
        Integer valueOf = Integer.valueOf(CloseCodes.NORMAL_CLOSURE);
        f8175k = a("measurement.upload.max_events_per_bundle", valueOf, C0334A.f7996q, false);
        f8180m = a("measurement.upload.max_error_events_per_day", valueOf, i.f18976h, false);
        Boolean bool = Boolean.FALSE;
        f8152b0 = a("measurement.test.boolean_flag", bool, C.f8034e, false);
        a("measurement.test.cached_long_flag", -1L, C.f8035f, true);
        a("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0, C.f8040l, false);
        z0 = a("measurement.rb.max_trigger_registrations_per_day", valueOf, C0403z.f8828m, false);
        Boolean bool2 = Boolean.TRUE;
        f8099A0 = a("measurement.config.bundle_for_all_apps_on_backgrounded", bool2, C0334A.f7992m, false);
        f8101B0 = a("measurement.config.notify_trigger_uris_on_backgrounded", bool2, B.f8015m, false);
        f8105D0 = a("measurement.quality.checksum", bool, (C0399x) null, false);
        f8107E0 = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, C0403z.f8829n, false);
        f8109F0 = a("measurement.audience.refresh_event_count_filters_timestamp", bool, C0334A.f7993n, false);
        f8111G0 = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, C.f8042n, true);
        f8113H0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, C0403z.f8830o, false);
        f8115I0 = a("measurement.integration.disable_firebase_instance_id", bool, C0334A.f7994o, false);
        f8117J0 = a("measurement.collection.service.update_with_analytics_fix", bool, B.f8017o, false);
        f8121L0 = a("measurement.service.store_null_safelist", bool2, C0403z.f8831p, false);
        f8123M0 = a("measurement.service.store_safelist", bool2, C0334A.f7995p, false);
        f8125N0 = a("measurement.session_stitching_token_enabled", bool, B.f8018p, false);
        f8127O0 = a("measurement.sgtm.client.upload_on_backgrounded.dev", bool, C.f8044p, true);
        f8129P0 = a("measurement.gmscore_client_telemetry", bool, C.f8048t, false);
        f8130Q0 = a("measurement.rb.attribution.service", bool2, C0403z.f8832q, true);
        f8132R0 = a("measurement.rb.attribution.client2", bool2, B.f8019q, true);
        f8134S0 = a("measurement.rb.attribution.uuid_generation", bool2, C.f8045q, false);
        f8136T0 = a("measurement.rb.attribution.enable_trigger_redaction", bool2, C0403z.f8833r, false);
        a("measurement.rb.attribution.followup1.service", bool, C0334A.f7997r, false);
        f8138U0 = a("measurement.rb.attribution.retry_disposition", bool, B.f8020r, false);
        f8140V0 = a("measurement.client.sessions.enable_fix_background_engagement", bool, C0403z.f8836u, false);
        f8142W0 = a("measurement.set_default_event_parameters_propagate_clear.service.dev", bool2, C.f8046r, false);
        f8144X0 = a("measurement.set_default_event_parameters_propagate_clear.client.dev", bool2, C0403z.f8834s, false);
        f8146Y0 = a("measurement.service.ad_impression.convert_value_to_double", bool2, C0334A.f7998s, false);
        a("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", bool2, B.f8021s, false);
        a("measurement.remove_conflicting_first_party_apis.dev", bool, C.f8047s, false);
        Z0 = a("measurement.rb.attribution.service.trigger_uris_high_priority", bool2, e.f1183c, false);
        f8150a1 = a("measurement.tcf.consent_fix", bool, C0846b.f15692f, false);
        f8153b1 = a("measurement.tcf.empty_pref_fix", bool2, i.f18975g, false);
        f8156c1 = a("measurement.experiment.enable_phenotype_experiment_reporting", bool2, d.f24689k, false);
        f8159d1 = a("measurement.set_default_event_parameters.fix_service_request_ordering", bool, d.f24688i, false);
        f8161e1 = a("measurement.set_default_event_parameters.fix_app_update_logging", bool2, i.f18973e, false);
        f8164f1 = a("measurement.service.fix_stop_bundling_bug", bool2, i.f18974f, false);
        f8166g1 = a("measurement.fix_params_logcat_spam", bool2, C0846b.f15691e, false);
        f8169h1 = a("measurement.gbraid_campaign.stop_lgclid", bool, B.f8022t, false);
        f8174j1 = a("measurement.edpb.service", bool, e.f1182b, false);
    }

    public static G a(String str, Object obj, C0399x xVar, boolean z9) {
        G g5 = new G(str, obj, xVar);
        if (z9) {
            f8148a.add(g5);
        }
        return g5;
    }
}
