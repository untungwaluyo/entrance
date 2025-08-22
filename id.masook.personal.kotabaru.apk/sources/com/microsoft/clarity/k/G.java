package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.webkit.WebMessage;
import com.microsoft.clarity.i.C0750b;
import com.microsoft.clarity.models.observers.SerializedWebViewEvent;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class G extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L f15062a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebMessage f15063b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z f15064c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f15065d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(L l5, WebMessage webMessage, z zVar, int i6) {
        super(0);
        this.f15062a = l5;
        this.f15063b = webMessage;
        this.f15064c = zVar;
        this.f15065d = i6;
    }

    public final Object invoke() {
        String str;
        if (!this.f15062a.f15085o) {
            WebMessage webMessage = this.f15063b;
            if (webMessage != null) {
                str = webMessage.getData();
            } else {
                str = null;
            }
            if (str != null) {
                SerializedWebViewEvent create = SerializedWebViewEvent.Companion.create(str, this.f15064c.f15160b, this.f15065d);
                Iterator it = this.f15062a.f15073b.iterator();
                while (it.hasNext()) {
                    C0750b bVar = (C0750b) it.next();
                    bVar.getClass();
                    k.f(create, "events");
                    bVar.f14978a.f15030o.add(create);
                }
            }
        }
        return r.f2055a;
    }
}
