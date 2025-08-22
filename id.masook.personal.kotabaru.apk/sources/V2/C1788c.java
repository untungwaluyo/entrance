package v2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import m2.C1409d;
import p2.i;
import v7.C1806a;
import w2.d;
import w2.h;
import z2.C1907a;

/* renamed from: v2.c  reason: case insensitive filesystem */
public final class C1788c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f23631a;

    /* renamed from: b  reason: collision with root package name */
    public final d f23632b;

    /* renamed from: c  reason: collision with root package name */
    public final C1786a f23633c;

    public C1788c(Context context, d dVar, C1786a aVar) {
        this.f23631a = context;
        this.f23632b = dVar;
        this.f23633c = aVar;
    }

    /* JADX INFO: finally extract failed */
    public final void a(i iVar, int i6, boolean z9) {
        Long l5;
        i iVar2 = iVar;
        int i9 = i6;
        Context context = this.f23631a;
        ComponentName componentName = new ComponentName(context, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(Utf8Charset.NAME)));
        adler32.update(iVar2.f22165a.getBytes(Charset.forName(Utf8Charset.NAME)));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        C1409d dVar = iVar2.f22167c;
        adler32.update(allocate.putInt(C1907a.a(dVar)).array());
        byte[] bArr = iVar2.f22166b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z9) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i10 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i10 >= i9) {
                        C1806a.d(iVar2, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        SQLiteDatabase b9 = ((h) this.f23632b).b();
        String valueOf = String.valueOf(C1907a.a(dVar));
        String str = iVar2.f22165a;
        Cursor rawQuery = b9.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, valueOf});
        try {
            if (rawQuery.moveToNext()) {
                l5 = Long.valueOf(rawQuery.getLong(0));
            } else {
                l5 = 0L;
            }
            rawQuery.close();
            long longValue = l5.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C1786a aVar = this.f23633c;
            Long l7 = l5;
            builder.setMinimumLatency(aVar.a(dVar, longValue, i9));
            Set set = ((C1787b) aVar.f23627b.get(dVar)).f23630c;
            if (set.contains(C1789d.f23634a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(C1789d.f23636c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(C1789d.f23635b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i9);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", C1907a.a(dVar));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar2, Integer.valueOf(value), Long.valueOf(aVar.a(dVar, longValue, i9)), l7, Integer.valueOf(i6)};
            if (Log.isLoggable(C1806a.h("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }
}
