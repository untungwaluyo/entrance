package d5;

import C.c;
import K.e;
import N6.m;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import c5.C0459a;
import id.masook.personal.kotabaru.R;
import java.time.LocalDate;
import kotlin.jvm.internal.k;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final f f15714a;

    /* renamed from: b  reason: collision with root package name */
    public View f15715b;

    /* renamed from: c  reason: collision with root package name */
    public c f15716c;

    /* renamed from: d  reason: collision with root package name */
    public C0459a f15717d;

    public g(f fVar) {
        this.f15714a = fVar;
    }

    public final void a(C0459a aVar) {
        LocalDate localDate;
        int i6;
        this.f15717d = aVar;
        c cVar = this.f15716c;
        e eVar = this.f15714a.f15713c;
        if (cVar == null) {
            View view = this.f15715b;
            if (view != null) {
                this.f15716c = new c((m) ((K4.c) eVar).f3545b, view);
            } else {
                k.m("dateView");
                throw null;
            }
        }
        if (aVar != null) {
            localDate = aVar.f9108a;
        } else {
            localDate = null;
        }
        if (localDate != null) {
            i6 = localDate.hashCode();
        } else {
            i6 = 0;
        }
        c cVar2 = this.f15716c;
        if (cVar2 != null) {
            if (!k.a(((View) cVar2.f463b).getTag(), Integer.valueOf(i6))) {
                c cVar3 = this.f15716c;
                if (cVar3 != null) {
                    ((View) cVar3.f463b).setTag(Integer.valueOf(i6));
                } else {
                    k.m("viewContainer");
                    throw null;
                }
            }
            if (aVar != null) {
                c cVar4 = this.f15716c;
                if (cVar4 != null) {
                    if (((View) cVar4.f463b).getVisibility() != 0) {
                        c cVar5 = this.f15716c;
                        if (cVar5 != null) {
                            ((View) cVar5.f463b).setVisibility(0);
                        } else {
                            k.m("viewContainer");
                            throw null;
                        }
                    }
                    c cVar6 = this.f15716c;
                    if (cVar6 != null) {
                        K4.c cVar7 = (K4.c) eVar;
                        cVar6.f464c = aVar;
                        String valueOf = String.valueOf(aVar.f9108a.getDayOfMonth());
                        TextView textView = (TextView) cVar6.f465d;
                        textView.setText(valueOf);
                        if (aVar.f9109b == 2) {
                            LocalDate localDate2 = aVar.f9108a;
                            m mVar = (m) cVar7.f3545b;
                            if (k.a(localDate2, mVar.f4349w0)) {
                                textView.setTextColor(e.c(mVar.R(), R.color.colorWhite));
                                textView.setBackgroundResource(R.drawable.bg_primary_round_fill);
                            } else if (k.a(localDate2, mVar.v0)) {
                                textView.setTextColor(e.c(mVar.R(), R.color.colorWhite));
                                textView.setBackgroundResource(R.drawable.bg_accent_round_fill);
                            } else {
                                textView.setTextColor(e.c(mVar.R(), R.color.colorBlack));
                                textView.setBackground((Drawable) null);
                            }
                        } else {
                            textView.setTextColor(-7829368);
                            textView.setVisibility(4);
                        }
                    } else {
                        k.m("viewContainer");
                        throw null;
                    }
                } else {
                    k.m("viewContainer");
                    throw null;
                }
            } else {
                c cVar8 = this.f15716c;
                if (cVar8 == null) {
                    k.m("viewContainer");
                    throw null;
                } else if (((View) cVar8.f463b).getVisibility() != 8) {
                    c cVar9 = this.f15716c;
                    if (cVar9 != null) {
                        ((View) cVar9.f463b).setVisibility(8);
                    } else {
                        k.m("viewContainer");
                        throw null;
                    }
                }
            }
        } else {
            k.m("viewContainer");
            throw null;
        }
    }
}
