package l1;

import I0.L;
import I0.W;
import S0.h;
import c1.C0436e;
import c1.C0443l;
import kotlin.jvm.internal.j;

/* renamed from: l1.c  reason: case insensitive filesystem */
public final class C1390c extends W {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f20352d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1390c(L l5, int i6) {
        super(l5);
        this.f20352d = i6;
    }

    public final String e() {
        switch (this.f20352d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void g(h hVar, Object obj) {
        switch (this.f20352d) {
            case 0:
                C1388a aVar = (C1388a) obj;
                hVar.g(1, aVar.f20350a);
                hVar.g(2, aVar.f20351b);
                return;
            case 1:
                C1391d dVar = (C1391d) obj;
                hVar.g(1, dVar.f20353a);
                hVar.l(2, dVar.f20354b.longValue());
                return;
            case 2:
                C1394g gVar = (C1394g) obj;
                hVar.g(1, gVar.f20357a);
                hVar.l(2, (long) gVar.f20358b);
                hVar.l(3, (long) gVar.f20359c);
                return;
            case 3:
                k kVar = (k) obj;
                hVar.g(1, kVar.f20363a);
                hVar.g(2, kVar.f20364b);
                return;
            case 4:
                throw j.d(obj);
            case 5:
                q qVar = (q) obj;
                hVar.g(1, qVar.f20384a);
                hVar.l(2, (long) w.stateToInt(qVar.f20385b));
                hVar.g(3, qVar.f20386c);
                hVar.g(4, qVar.f20387d);
                hVar.B(C0443l.toByteArrayInternalV1(qVar.f20388e), 5);
                hVar.B(C0443l.toByteArrayInternalV1(qVar.f20389f), 6);
                hVar.l(7, qVar.f20390g);
                hVar.l(8, qVar.f20391h);
                hVar.l(9, qVar.f20392i);
                hVar.l(10, (long) qVar.f20393k);
                hVar.l(11, (long) w.backoffPolicyToInt(qVar.f20394l));
                hVar.l(12, qVar.f20395m);
                hVar.l(13, qVar.f20396n);
                hVar.l(14, qVar.f20397o);
                hVar.l(15, qVar.f20398p);
                hVar.l(16, qVar.f20399q ? 1 : 0);
                hVar.l(17, (long) w.outOfQuotaPolicyToInt(qVar.f20400r));
                hVar.l(18, (long) qVar.f20401s);
                hVar.l(19, (long) qVar.f20402t);
                hVar.l(20, qVar.f20403u);
                hVar.l(21, (long) qVar.f20404v);
                hVar.l(22, (long) qVar.f20405w);
                String str = qVar.x;
                if (str == null) {
                    hVar.i(23);
                } else {
                    hVar.g(23, str);
                }
                C0436e eVar = qVar.j;
                hVar.l(24, (long) w.networkTypeToInt(eVar.f9018a));
                hVar.B(w.fromNetworkRequest$work_runtime_release(eVar.f9019b), 25);
                hVar.l(26, eVar.f9020c ? 1 : 0);
                hVar.l(27, eVar.f9021d ? 1 : 0);
                hVar.l(28, eVar.f9022e ? 1 : 0);
                hVar.l(29, eVar.f9023f ? 1 : 0);
                hVar.l(30, eVar.f9024g);
                hVar.l(31, eVar.f9025h);
                hVar.B(w.setOfTriggersToByteArray(eVar.f9026i), 32);
                return;
            default:
                u uVar = (u) obj;
                hVar.g(1, uVar.f20411a);
                hVar.g(2, uVar.f20412b);
                return;
        }
    }

    public final void h(Object obj) {
        h a3 = a();
        try {
            g(a3, obj);
            a3.j0();
        } finally {
            f(a3);
        }
    }
}
