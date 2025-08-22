package I6;

import F6.a;
import L8.d;
import S6.b;
import android.app.DatePickerDialog;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import g6.C0981a;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.k;
import s0.C1690F;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2744a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f2745b;

    public /* synthetic */ q(r rVar, int i6) {
        this.f2744a = i6;
        this.f2745b = rVar;
    }

    public final void onClick(View view) {
        C1690F n5;
        C1690F n9;
        switch (this.f2744a) {
            case 0:
                f fVar = new f();
                FragmentActivity l5 = this.f2745b.l();
                if (l5 != null && (n5 = l5.n()) != null) {
                    fVar.f0(n5, "BottomSheetFragment");
                    return;
                }
                return;
            case 1:
                f fVar2 = new f();
                FragmentActivity l7 = this.f2745b.l();
                if (l7 != null && (n9 = l7.n()) != null) {
                    fVar2.f0(n9, "BottomSheetFragment");
                    return;
                }
                return;
            case 2:
                r rVar = this.f2745b;
                C0981a aVar = rVar.f2747X;
                k.c(aVar);
                Calendar instance = Calendar.getInstance();
                DatePickerDialog datePickerDialog = new DatePickerDialog(rVar.R(), R.style.CalendarTheme, new a(instance, (TextView) aVar.j, rVar, 1), instance.get(1), instance.get(2), instance.get(5));
                datePickerDialog.getDatePicker().setMaxDate(new Date().getTime());
                datePickerDialog.show();
                return;
            default:
                d b9 = d.b();
                C0981a aVar2 = this.f2745b.f2747X;
                k.c(aVar2);
                b9.e(new b(((TextView) aVar2.j).getText().toString()));
                return;
        }
    }
}
