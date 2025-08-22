package l1;

import I0.L;
import I0.W;
import S0.h;
import c1.C0436e;
import c1.C0443l;

public final class i extends W {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f20360d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(L l5, int i6) {
        super(l5);
        this.f20360d = i6;
    }

    public final String e() {
        switch (this.f20360d) {
            case 0:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case 1:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 2:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 3:
                return "DELETE FROM WorkProgress";
            case 4:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 5:
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            case 6:
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            case 7:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 8:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 9:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 10:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 11:
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            case 12:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            case 13:
                return "DELETE FROM workspec WHERE id=?";
            case 14:
                return "UPDATE workspec SET state=? WHERE id=?";
            case 15:
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            case 16:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            case 17:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 18:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case 19:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            default:
                return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public void g(h hVar, Object obj) {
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
        hVar.g(33, qVar.f20384a);
    }
}
