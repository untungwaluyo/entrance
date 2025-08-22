package F6;

import I6.r;
import W6.e;
import android.app.DatePickerDialog;
import android.text.SpannableStringBuilder;
import android.widget.DatePicker;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputEditText;
import f2.C0923a;
import id.masook.personal.kotabaru.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import s0.C1709q;

public final /* synthetic */ class a implements DatePickerDialog.OnDateSetListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Calendar f1332b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f1333c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1709q f1334d;

    public /* synthetic */ a(Calendar calendar, TextView textView, C1709q qVar, int i6) {
        this.f1331a = i6;
        this.f1332b = calendar;
        this.f1333c = textView;
        this.f1334d = qVar;
    }

    public final void onDateSet(DatePicker datePicker, int i6, int i9, int i10) {
        TextView textView = this.f1333c;
        C1709q qVar = this.f1334d;
        Calendar calendar = this.f1332b;
        switch (this.f1331a) {
            case 0:
                calendar.set(1, i6);
                calendar.set(2, i9);
                calendar.set(5, i10);
                TextInputEditText textInputEditText = (TextInputEditText) textView;
                int id2 = textInputEditText.getId();
                e eVar = (e) qVar;
                if (id2 == R.id.etTanggalAwal) {
                    g g0 = eVar.g0();
                    Date time = calendar.getTime();
                    k.e(time, "getTime(...)");
                    String d9 = org.joda.time.format.a.a("yyyy-MM-dd").d(C0923a.b(time));
                    k.e(d9, "toString(...)");
                    g0.f1350c.k(d9);
                } else if (id2 == R.id.etTanggalAkhir) {
                    g g02 = eVar.g0();
                    Date time2 = calendar.getTime();
                    k.e(time2, "getTime(...)");
                    String d10 = org.joda.time.format.a.a("yyyy-MM-dd").d(C0923a.b(time2));
                    k.e(d10, "toString(...)");
                    g02.f1351d.k(d10);
                }
                Date time3 = calendar.getTime();
                k.e(time3, "getTime(...)");
                int i11 = C0923a.f16149a;
                textInputEditText.setText(new SpannableStringBuilder(e.r(new DateTime(time3.getTime()))));
                textInputEditText.clearFocus();
                return;
            default:
                calendar.set(1, i6);
                calendar.set(2, i9);
                calendar.set(5, i10);
                Date time4 = calendar.getTime();
                k.e(time4, "getTime(...)");
                ((r) qVar).getClass();
                String format = new SimpleDateFormat("yyyy-MM-dd").format(time4);
                k.e(format, "format(...)");
                textView.setText(format);
                return;
        }
    }
}
