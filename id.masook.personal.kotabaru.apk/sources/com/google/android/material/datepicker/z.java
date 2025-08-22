package com.google.android.material.datepicker;

import U.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b3.C0362j;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;

public final class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new C0362j(14);

    /* renamed from: a  reason: collision with root package name */
    public String f14059a;

    /* renamed from: b  reason: collision with root package name */
    public Long f14060b = null;

    /* renamed from: c  reason: collision with root package name */
    public Long f14061c = null;

    /* renamed from: d  reason: collision with root package name */
    public Long f14062d = null;

    /* renamed from: e  reason: collision with root package name */
    public Long f14063e = null;

    public static void a(z zVar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, o oVar) {
        Long l5 = zVar.f14062d;
        if (l5 == null || zVar.f14063e == null) {
            if (textInputLayout.getError() != null && zVar.f14059a.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError((CharSequence) null);
            }
            if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError((CharSequence) null);
            }
            oVar.a();
        } else if (l5.longValue() <= zVar.f14063e.longValue()) {
            Long l7 = zVar.f14062d;
            zVar.f14060b = l7;
            Long l8 = zVar.f14063e;
            zVar.f14061c = l8;
            oVar.b(new b(l7, l8));
        } else {
            textInputLayout.setError(zVar.f14059a);
            textInputLayout2.setError(" ");
            oVar.a();
        }
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            textInputLayout.getError();
        } else if (!TextUtils.isEmpty(textInputLayout2.getError())) {
            textInputLayout2.getError();
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        Long l5 = this.f14060b;
        if (l5 != null) {
            arrayList.add(l5);
        }
        Long l7 = this.f14061c;
        if (l7 != null) {
            arrayList.add(l7);
        }
        return arrayList;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(this.f14060b, this.f14061c));
        return arrayList;
    }

    public final boolean d() {
        Long l5 = this.f14060b;
        if (l5 == null || this.f14061c == null || l5.longValue() > this.f14061c.longValue()) {
            return false;
        }
        return true;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(this.f14060b);
        parcel.writeValue(this.f14061c);
    }
}
