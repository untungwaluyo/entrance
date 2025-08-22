package c1;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.concurrent.atomic.AtomicInteger;
import y.C1860l;

public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9053a;

    /* renamed from: b  reason: collision with root package name */
    public final WorkerParameters f9054b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f9055c = new AtomicInteger(-256);

    /* renamed from: d  reason: collision with root package name */
    public boolean f9056d;

    public w(Context context, WorkerParameters workerParameters) {
        this.f9053a = context;
        this.f9054b = workerParameters;
    }

    public abstract C1860l a();

    public abstract C1860l b();
}
