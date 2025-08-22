package io.sentry.android.replay.capture;

import D8.a;
import V7.l;
import android.app.Activity;
import android.app.job.JobParameters;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.bumptech.glide.d;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.microsoft.clarity.i.r;
import com.microsoft.clarity.k.L;
import com.microsoft.clarity.k.n;
import g6.W;
import i1.C1107a;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import io.sentry.C1198e;
import io.sentry.S1;
import io.sentry.android.core.Z;
import io.sentry.cache.e;
import io.sentry.m2;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.E;
import io.sentry.protocol.t;
import j1.C1280f;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.k;
import m1.g;
import m2.C1409d;
import n6.C1454g;
import o4.c;
import org.joda.time.DateTime;
import org.joda.time.base.BaseDateTime;
import p2.i;
import p2.p;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18702b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18703c;

    public /* synthetic */ f(Object obj, Object obj2, int i6) {
        this.f18701a = i6;
        this.f18702b = obj;
        this.f18703c = obj2;
    }

    public final void run() {
        Integer userId;
        Object obj = this.f18703c;
        Object obj2 = this.f18702b;
        switch (this.f18701a) {
            case 0:
                h hVar = (h) obj;
                k.f(hVar, "this$0");
                d.h((File) obj2);
                hVar.m(-1);
                return;
            case 1:
                Z z9 = (Z) obj2;
                m2 m2Var = (m2) obj;
                k.f(m2Var, "$options");
                try {
                    z9.run();
                    return;
                } catch (Throwable th) {
                    m2Var.getLogger().q(S1.ERROR, "Failed to execute task ".concat("ReplayIntegration.finalize_previous_replay"), th);
                    return;
                }
            case 2:
                m2 m2Var2 = (m2) obj;
                try {
                    ((Z) obj2).run();
                    return;
                } catch (Throwable th2) {
                    m2Var2.getLogger().q(S1.ERROR, "Failed to execute task ".concat("WindowRecorder.capture"), th2);
                    return;
                }
            case 3:
                e eVar = (e) obj2;
                E e9 = (E) obj;
                if (e9 == null) {
                    eVar.h("user.json");
                    return;
                } else {
                    eVar.k(e9, "user.json");
                    return;
                }
            case 4:
                C1198e eVar2 = (C1198e) obj;
                e eVar3 = (e) obj2;
                eVar3.getClass();
                try {
                    ((io.sentry.cache.tape.f) eVar3.f18864b.a()).a(eVar2);
                    return;
                } catch (IOException e10) {
                    eVar3.f18863a.getLogger().q(S1.ERROR, "Failed to add breadcrumb to file queue", e10);
                    return;
                }
            case 5:
                e eVar4 = (e) obj2;
                String str = (String) obj;
                if (str == null) {
                    eVar4.h("transaction.json");
                    return;
                } else {
                    eVar4.k(str, "transaction.json");
                    return;
                }
            case 6:
                Runnable runnable = (Runnable) obj;
                e eVar5 = (e) obj2;
                eVar5.getClass();
                try {
                    runnable.run();
                    return;
                } catch (Throwable th3) {
                    eVar5.f18863a.getLogger().q(S1.ERROR, "Serialization task failed", th3);
                    return;
                }
            case 7:
                ((e) obj2).k((t) obj, "replay.json");
                return;
            case 8:
                ((e) obj2).k((C1240c) obj, "contexts.json");
                return;
            case 9:
                for (C1107a a3 : (List) obj2) {
                    a3.a(((C1280f) obj).f19599e);
                }
                return;
            case 10:
                View findViewById = ((View) obj2).findViewById(R.id.drawer_profpict_user);
                k.e(findViewById, "findViewById(...)");
                W6.e.p((ImageView) findViewById, ((MainActivity) obj).u().j());
                return;
            case 11:
                r.a((r) obj2, (Activity) obj);
                return;
            case 12:
                r.a((r) obj2, (l) obj);
                return;
            case 13:
                String uuid = ((UUID) obj).toString();
                k.e(uuid, "id.toString()");
                g.b((d1.r) obj2, uuid);
                return;
            case 14:
                L.b((WebView) obj2, (L) obj);
                return;
            case 15:
                n.a((n) obj2, (Activity) obj);
                return;
            case 16:
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) obj2;
                tVar.f20330a = new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta"));
                C1454g gVar = (C1454g) obj;
                W w7 = gVar.f20873Z;
                k.c(w7);
                w7.f16496K.setText(W6.e.j((DateTime) tVar.f20330a));
                W w9 = gVar.f20873Z;
                k.c(w9);
                w9.f16486A.setText(W6.e.g((DateTime) tVar.f20330a));
                User i6 = gVar.g0().i();
                if (i6 != null && (userId = i6.getUserId()) != null) {
                    gVar.d0().f(userId.intValue());
                    return;
                }
                return;
            case 17:
                c cVar = (c) obj2;
                cVar.getClass();
                try {
                    a aVar = cVar.f21306h;
                    p.a().f22180d.a(((i) aVar.f671c).b(C1409d.f20552c), 1);
                } catch (Exception unused) {
                }
                ((CountDownLatch) obj).countDown();
                return;
            default:
                int i9 = JobInfoSchedulerService.f13168a;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                return;
        }
    }
}
