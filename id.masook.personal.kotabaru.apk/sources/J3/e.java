package J3;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import h1.C1037l;
import p.C1555v0;
import p.Q0;

public final class e extends DataSetObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3109a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3110b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f3109a = i6;
        this.f3110b = obj;
    }

    public final void onChanged() {
        switch (this.f3109a) {
            case 0:
                ((TabLayout) this.f3110b).e();
                return;
            case 1:
                Q0 q02 = (Q0) this.f3110b;
                q02.f6571a = true;
                q02.notifyDataSetChanged();
                return;
            case 2:
                ((ViewPager) this.f3110b).f();
                return;
            case 3:
                C1555v0 v0Var = (C1555v0) this.f3110b;
                if (v0Var.f21934z.isShowing()) {
                    v0Var.c();
                    return;
                }
                return;
            default:
                super.onChanged();
                ((C1037l) this.f3110b).invoke();
                return;
        }
    }

    public void onInvalidated() {
        switch (this.f3109a) {
            case 0:
                ((TabLayout) this.f3110b).e();
                return;
            case 1:
                Q0 q02 = (Q0) this.f3110b;
                q02.f6571a = false;
                q02.notifyDataSetInvalidated();
                return;
            case 2:
                ((ViewPager) this.f3110b).f();
                return;
            case 3:
                ((C1555v0) this.f3110b).dismiss();
                return;
            default:
                super.onInvalidated();
                return;
        }
    }
}
