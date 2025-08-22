package l1;

import androidx.lifecycle.C;
import c1.C0443l;
import c1.I;
import i8.C1136g;
import java.util.List;

public interface r {
    int countNonFinishedContentUriTriggerWorkers();

    void delete(String str);

    List<q> getAllEligibleWorkSpecsForScheduling(int i6);

    List<String> getAllUnfinishedWork();

    List<String> getAllWorkSpecIds();

    C getAllWorkSpecIdsLiveData();

    List<q> getEligibleWorkForScheduling(int i6);

    List<q> getEligibleWorkForSchedulingWithContentUris();

    List<C0443l> getInputsFromPrerequisites(String str);

    List<q> getRecentlyCompletedWork(long j);

    List<q> getRunningWork();

    C getScheduleRequestedAtLiveData(String str);

    List<q> getScheduledWork();

    I getState(String str);

    List<String> getUnfinishedWorkWithName(String str);

    List<String> getUnfinishedWorkWithTag(String str);

    q getWorkSpec(String str);

    List<o> getWorkSpecIdAndStatesForName(String str);

    C1136g getWorkStatusPojoFlowDataForIds(List<String> list);

    C1136g getWorkStatusPojoFlowForName(String str);

    C1136g getWorkStatusPojoFlowForTag(String str);

    p getWorkStatusPojoForId(String str);

    List<p> getWorkStatusPojoForIds(List<String> list);

    List<p> getWorkStatusPojoForName(String str);

    List<p> getWorkStatusPojoForTag(String str);

    C getWorkStatusPojoLiveDataForIds(List<String> list);

    C getWorkStatusPojoLiveDataForName(String str);

    C getWorkStatusPojoLiveDataForTag(String str);

    C1136g hasUnfinishedWorkFlow();

    void incrementGeneration(String str);

    void incrementPeriodCount(String str);

    int incrementWorkSpecRunAttemptCount(String str);

    void insertWorkSpec(q qVar);

    int markWorkSpecScheduled(String str, long j);

    void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();

    int resetScheduledState();

    void resetWorkSpecNextScheduleTimeOverride(String str, int i6);

    int resetWorkSpecRunAttemptCount(String str);

    int setCancelledState(String str);

    void setLastEnqueueTime(String str, long j);

    void setNextScheduleTimeOverride(String str, long j);

    void setOutput(String str, C0443l lVar);

    int setState(I i6, String str);

    void setStopReason(String str, int i6);

    void updateWorkSpec(q qVar);
}
