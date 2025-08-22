package j3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.bumptech.glide.d;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import y3.D;

/* renamed from: j3.c  reason: case insensitive filesystem */
public final class C1290c {

    /* renamed from: a  reason: collision with root package name */
    public final C1289b f19656a;

    /* renamed from: b  reason: collision with root package name */
    public final C1289b f19657b = new C1289b();

    /* renamed from: c  reason: collision with root package name */
    public final float f19658c;

    /* renamed from: d  reason: collision with root package name */
    public final float f19659d;

    /* renamed from: e  reason: collision with root package name */
    public final float f19660e;

    /* renamed from: f  reason: collision with root package name */
    public final float f19661f;

    /* renamed from: g  reason: collision with root package name */
    public final float f19662g;

    /* renamed from: h  reason: collision with root package name */
    public final float f19663h;

    /* renamed from: i  reason: collision with root package name */
    public final int f19664i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f19665k;

    public C1290c(Context context, C1289b bVar) {
        C1289b bVar2;
        AttributeSet attributeSet;
        int i6;
        int i9;
        boolean z9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z10;
        Locale locale;
        int next;
        Context context2 = context;
        if (bVar == null) {
            bVar2 = new C1289b();
        } else {
            bVar2 = bVar;
        }
        int i26 = bVar2.f19632a;
        if (i26 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i26);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                } else if (TextUtils.equals(xml.getName(), "badge")) {
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    i6 = asAttributeSet.getStyleAttribute();
                    attributeSet = asAttributeSet;
                } else {
                    throw new XmlPullParserException("Must have a <" + "badge" + "> start tag");
                }
            } catch (IOException | XmlPullParserException e9) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i26));
                notFoundException.initCause(e9);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i6 = 0;
        }
        if (i6 == 0) {
            i9 = 2131887123;
        } else {
            i9 = i6;
        }
        TypedArray h5 = D.h(context, attributeSet, C0975a.f16319a, R.attr.badgeStyle, i9, new int[0]);
        Resources resources = context.getResources();
        this.f19658c = (float) h5.getDimensionPixelSize(4, -1);
        this.f19664i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f19659d = (float) h5.getDimensionPixelSize(14, -1);
        int i27 = 12;
        this.f19660e = h5.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f19662g = h5.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f19661f = h5.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f19663h = h5.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f19665k = h5.getInt(24, 1);
        C1289b bVar3 = this.f19657b;
        int i28 = bVar2.f19640i;
        bVar3.f19640i = i28 == -2 ? 255 : i28;
        int i29 = bVar2.f19641k;
        if (i29 != -2) {
            bVar3.f19641k = i29;
        } else if (h5.hasValue(23)) {
            this.f19657b.f19641k = h5.getInt(23, 0);
        } else {
            this.f19657b.f19641k = -1;
        }
        String str = bVar2.j;
        if (str != null) {
            this.f19657b.j = str;
        } else if (h5.hasValue(7)) {
            this.f19657b.j = h5.getString(7);
        }
        C1289b bVar4 = this.f19657b;
        bVar4.f19645o = bVar2.f19645o;
        CharSequence charSequence = bVar2.f19646p;
        bVar4.f19646p = charSequence == null ? context2.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C1289b bVar5 = this.f19657b;
        int i30 = bVar2.f19647q;
        bVar5.f19647q = i30 == 0 ? R.plurals.mtrl_badge_content_description : i30;
        int i31 = bVar2.f19648r;
        bVar5.f19648r = i31 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i31;
        Boolean bool = bVar2.f19650t;
        if (bool == null || bool.booleanValue()) {
            z9 = true;
        } else {
            z9 = false;
        }
        bVar5.f19650t = Boolean.valueOf(z9);
        C1289b bVar6 = this.f19657b;
        int i32 = bVar2.f19642l;
        bVar6.f19642l = i32 == -2 ? h5.getInt(21, -2) : i32;
        C1289b bVar7 = this.f19657b;
        int i33 = bVar2.f19643m;
        bVar7.f19643m = i33 == -2 ? h5.getInt(22, -2) : i33;
        C1289b bVar8 = this.f19657b;
        Integer num = bVar2.f19636e;
        if (num == null) {
            i10 = h5.getResourceId(5, 2131886462);
        } else {
            i10 = num.intValue();
        }
        bVar8.f19636e = Integer.valueOf(i10);
        C1289b bVar9 = this.f19657b;
        Integer num2 = bVar2.f19637f;
        if (num2 == null) {
            i11 = h5.getResourceId(6, 0);
        } else {
            i11 = num2.intValue();
        }
        bVar9.f19637f = Integer.valueOf(i11);
        C1289b bVar10 = this.f19657b;
        Integer num3 = bVar2.f19638g;
        if (num3 == null) {
            i12 = h5.getResourceId(15, 2131886462);
        } else {
            i12 = num3.intValue();
        }
        bVar10.f19638g = Integer.valueOf(i12);
        C1289b bVar11 = this.f19657b;
        Integer num4 = bVar2.f19639h;
        if (num4 == null) {
            i13 = h5.getResourceId(16, 0);
        } else {
            i13 = num4.intValue();
        }
        bVar11.f19639h = Integer.valueOf(i13);
        C1289b bVar12 = this.f19657b;
        Integer num5 = bVar2.f19633b;
        if (num5 == null) {
            i14 = d.j(context2, h5, 1).getDefaultColor();
        } else {
            i14 = num5.intValue();
        }
        bVar12.f19633b = Integer.valueOf(i14);
        C1289b bVar13 = this.f19657b;
        Integer num6 = bVar2.f19635d;
        if (num6 == null) {
            i15 = h5.getResourceId(8, 2131886611);
        } else {
            i15 = num6.intValue();
        }
        bVar13.f19635d = Integer.valueOf(i15);
        Integer num7 = bVar2.f19634c;
        if (num7 != null) {
            this.f19657b.f19634c = num7;
        } else if (h5.hasValue(9)) {
            this.f19657b.f19634c = Integer.valueOf(d.j(context2, h5, 9).getDefaultColor());
        } else {
            int intValue = this.f19657b.f19635d.intValue();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(intValue, C0975a.f16315K);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList j5 = d.j(context2, obtainStyledAttributes, 3);
            d.j(context2, obtainStyledAttributes, 4);
            d.j(context2, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            i27 = !obtainStyledAttributes.hasValue(12) ? 10 : i27;
            obtainStyledAttributes.getResourceId(i27, 0);
            obtainStyledAttributes.getString(i27);
            obtainStyledAttributes.getBoolean(14, false);
            d.j(context2, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(intValue, C0975a.x);
            obtainStyledAttributes2.hasValue(0);
            obtainStyledAttributes2.getFloat(0, 0.0f);
            obtainStyledAttributes2.recycle();
            this.f19657b.f19634c = Integer.valueOf(j5.getDefaultColor());
        }
        C1289b bVar14 = this.f19657b;
        Integer num8 = bVar2.f19649s;
        if (num8 == null) {
            i16 = h5.getInt(2, 8388661);
        } else {
            i16 = num8.intValue();
        }
        bVar14.f19649s = Integer.valueOf(i16);
        C1289b bVar15 = this.f19657b;
        Integer num9 = bVar2.f19651u;
        if (num9 == null) {
            i17 = h5.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        } else {
            i17 = num9.intValue();
        }
        bVar15.f19651u = Integer.valueOf(i17);
        C1289b bVar16 = this.f19657b;
        Integer num10 = bVar2.f19652v;
        if (num10 == null) {
            i18 = h5.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding));
        } else {
            i18 = num10.intValue();
        }
        bVar16.f19652v = Integer.valueOf(i18);
        C1289b bVar17 = this.f19657b;
        Integer num11 = bVar2.f19653w;
        if (num11 == null) {
            i19 = h5.getDimensionPixelOffset(18, 0);
        } else {
            i19 = num11.intValue();
        }
        bVar17.f19653w = Integer.valueOf(i19);
        C1289b bVar18 = this.f19657b;
        Integer num12 = bVar2.x;
        if (num12 == null) {
            i20 = h5.getDimensionPixelOffset(25, 0);
        } else {
            i20 = num12.intValue();
        }
        bVar18.x = Integer.valueOf(i20);
        C1289b bVar19 = this.f19657b;
        Integer num13 = bVar2.f19654y;
        if (num13 == null) {
            i21 = h5.getDimensionPixelOffset(19, bVar19.f19653w.intValue());
        } else {
            i21 = num13.intValue();
        }
        bVar19.f19654y = Integer.valueOf(i21);
        C1289b bVar20 = this.f19657b;
        Integer num14 = bVar2.f19655z;
        if (num14 == null) {
            i22 = h5.getDimensionPixelOffset(26, bVar20.x.intValue());
        } else {
            i22 = num14.intValue();
        }
        bVar20.f19655z = Integer.valueOf(i22);
        C1289b bVar21 = this.f19657b;
        Integer num15 = bVar2.f19630C;
        if (num15 == null) {
            i23 = h5.getDimensionPixelOffset(20, 0);
        } else {
            i23 = num15.intValue();
        }
        bVar21.f19630C = Integer.valueOf(i23);
        C1289b bVar22 = this.f19657b;
        Integer num16 = bVar2.f19628A;
        if (num16 == null) {
            i24 = 0;
        } else {
            i24 = num16.intValue();
        }
        bVar22.f19628A = Integer.valueOf(i24);
        C1289b bVar23 = this.f19657b;
        Integer num17 = bVar2.f19629B;
        if (num17 == null) {
            i25 = 0;
        } else {
            i25 = num17.intValue();
        }
        bVar23.f19629B = Integer.valueOf(i25);
        C1289b bVar24 = this.f19657b;
        Boolean bool2 = bVar2.f19631D;
        if (bool2 == null) {
            z10 = h5.getBoolean(0, false);
        } else {
            z10 = bool2.booleanValue();
        }
        bVar24.f19631D = Boolean.valueOf(z10);
        h5.recycle();
        Locale locale2 = bVar2.f19644n;
        if (locale2 == null) {
            C1289b bVar25 = this.f19657b;
            if (Build.VERSION.SDK_INT >= 24) {
                locale = Locale.getDefault(Locale.Category.FORMAT);
            } else {
                locale = Locale.getDefault();
            }
            bVar25.f19644n = locale;
        } else {
            this.f19657b.f19644n = locale2;
        }
        this.f19656a = bVar2;
    }
}
