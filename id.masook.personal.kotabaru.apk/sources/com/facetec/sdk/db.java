package com.facetec.sdk;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class db extends AsyncTask<Void, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private static Executor f10765a;

    /* renamed from: e  reason: collision with root package name */
    private static Executor f10766e;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f10767c;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f10768d = null;

    private db(Runnable runnable) {
        this.f10767c = runnable;
    }

    private static synchronized Executor b() {
        Executor executor;
        synchronized (db.class) {
            try {
                if (f10765a == null) {
                    f10765a = Executors.newCachedThreadPool();
                }
                executor = f10765a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return executor;
    }

    private static synchronized Executor d() {
        Executor executor;
        synchronized (db.class) {
            try {
                if (f10766e == null) {
                    f10766e = Executors.newSingleThreadExecutor();
                }
                executor = f10766e;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return executor;
    }

    public static db e(Runnable runnable) {
        db dbVar = new db(runnable);
        dbVar.executeOnExecutor(d(), new Void[0]);
        return dbVar;
    }

    public final db c(Runnable runnable) {
        this.f10768d = runnable;
        return this;
    }

    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        this.f10767c.run();
        return null;
    }

    public final /* synthetic */ void onPostExecute(Object obj) {
        super.onPostExecute((Void) obj);
        Runnable runnable = this.f10768d;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static db d(Runnable runnable) {
        db dbVar = new db(runnable);
        dbVar.executeOnExecutor(b(), new Void[0]);
        return dbVar;
    }
}
