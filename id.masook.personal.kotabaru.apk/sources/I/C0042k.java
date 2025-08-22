package I;

import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* renamed from: I.k  reason: case insensitive filesystem */
public final class C0042k extends AsyncTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobIntentService f2104a;

    public C0042k(JobIntentService jobIntentService) {
        this.f2104a = jobIntentService;
    }

    public final Object doInBackground(Object[] objArr) {
        n nVar;
        Void[] voidArr = (Void[]) objArr;
        while (true) {
            JobIntentService jobIntentService = this.f2104a;
            p pVar = jobIntentService.f7202a;
            if (pVar != null) {
                nVar = pVar.a();
            } else {
                synchronized (jobIntentService.f7206e) {
                    try {
                        if (jobIntentService.f7206e.size() > 0) {
                            nVar = (n) jobIntentService.f7206e.remove(0);
                        } else {
                            nVar = null;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
            }
            if (nVar == null) {
                return null;
            }
            JobIntentService jobIntentService2 = this.f2104a;
            nVar.getIntent();
            jobIntentService2.b();
            nVar.a();
        }
    }

    public final void onCancelled(Object obj) {
        Void voidR = (Void) obj;
        this.f2104a.c();
    }

    public final void onPostExecute(Object obj) {
        Void voidR = (Void) obj;
        this.f2104a.c();
    }
}
