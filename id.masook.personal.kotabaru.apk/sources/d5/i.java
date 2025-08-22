package d5;

import H0.o0;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final class i extends o0 {

    /* renamed from: u  reason: collision with root package name */
    public final ArrayList f15718u;

    /* renamed from: v  reason: collision with root package name */
    public final View f15719v;

    /* renamed from: w  reason: collision with root package name */
    public final View f15720w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(C0850c cVar, ViewGroup viewGroup, ArrayList arrayList) {
        super(viewGroup);
        k.f(cVar, "adapter");
        this.f15718u = arrayList;
        this.f15719v = viewGroup.findViewById(cVar.f15705g);
        this.f15720w = viewGroup.findViewById(cVar.f15706h);
    }
}
