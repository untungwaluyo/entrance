package com.facetec.sdk;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.du;

class cr extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    ci f10602a = ci.FACE_NOT_FOUND;

    /* renamed from: b  reason: collision with root package name */
    TextView f10603b;

    /* renamed from: c  reason: collision with root package name */
    View f10604c;

    /* renamed from: d  reason: collision with root package name */
    int f10605d = 0;

    /* renamed from: e  reason: collision with root package name */
    co f10606e = co.FRAME_YOUR_FACE;

    /* renamed from: f  reason: collision with root package name */
    final C0471d f10607f = new Z(this, 2);

    /* renamed from: g  reason: collision with root package name */
    Handler f10608g;

    /* renamed from: h  reason: collision with root package name */
    boolean f10609h = false;

    /* renamed from: i  reason: collision with root package name */
    Animator f10610i;
    Animator j;

    /* renamed from: k  reason: collision with root package name */
    private final int f10611k = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;

    /* renamed from: m  reason: collision with root package name */
    private Animation f10612m;

    /* renamed from: com.facetec.sdk.cr$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10613a;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f10614e;

        /* JADX WARNING: Can't wrap try/catch for region: R(59:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(61:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(62:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(63:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(65:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(67:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(69:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|48|49|50|51|52|53|54|(2:55|56)|57|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|(3:81|82|84)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00dd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00e7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x00f1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x00fb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0105 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x010f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0119 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x0123 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x012d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x0137 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x0141 */
        static {
            /*
                com.facetec.sdk.ci[] r0 = com.facetec.sdk.ci.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10613a = r0
                r1 = 1
                com.facetec.sdk.ci r2 = com.facetec.sdk.ci.HOLD_STEADY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10613a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.ci r3 = com.facetec.sdk.ci.FACE_NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10613a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.ci r4 = com.facetec.sdk.ci.MOVE_FACE_CLOSER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10613a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.ci r5 = com.facetec.sdk.ci.MOVE_FACE_EVEN_CLOSER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f10613a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.ci r6 = com.facetec.sdk.ci.MOVE_FACE_FURTHER_AWAY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = f10613a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.ci r7 = com.facetec.sdk.ci.MOVE_FACE_AWAY_A_LITTLE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = f10613a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.ci r8 = com.facetec.sdk.ci.FACE_CENTERED_TOO_FAR_TOP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = f10613a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.ci r9 = com.facetec.sdk.ci.FACE_CENTERED_TOO_FAR_BOTTOM     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                r8 = 9
                int[] r9 = f10613a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.facetec.sdk.ci r10 = com.facetec.sdk.ci.FACE_CENTERED_TOO_FAR_LEFT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r9[r10] = r8     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                r9 = 10
                int[] r10 = f10613a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.facetec.sdk.ci r11 = com.facetec.sdk.ci.FACE_CENTERED_TOO_FAR_RIGHT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r10[r11] = r9     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                r10 = 11
                int[] r11 = f10613a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.facetec.sdk.ci r12 = com.facetec.sdk.ci.FACE_ROTATED_TOO_FAR_LEFT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r11[r12] = r10     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                r11 = 12
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.FACE_ROTATED_TOO_FAR_RIGHT     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r12[r13] = r11     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.MOVE_PHONE_TO_EYE_LEVEL     // Catch:{ NoSuchFieldError -> 0x009c }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r14 = 13
                r12[r13] = r14     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.FACE_LOOKING_TOO_FAR_LEFT     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r14 = 14
                r12[r13] = r14     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.FACE_LOOKING_TOO_FAR_RIGHT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r14 = 15
                r12[r13] = r14     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.FACE_NOT_LOOKING_STRAIGHT_AHEAD     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r14 = 16
                r12[r13] = r14     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r12 = f10613a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.facetec.sdk.ci r13 = com.facetec.sdk.ci.USE_EVEN_LIGHTING     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r14 = 17
                r12[r13] = r14     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                com.facetec.sdk.co[] r12 = com.facetec.sdk.co.values()
                int r12 = r12.length
                int[] r12 = new int[r12]
                f10614e = r12
                com.facetec.sdk.co r13 = com.facetec.sdk.co.NONE     // Catch:{ NoSuchFieldError -> 0x00dd }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00dd }
                r12[r13] = r1     // Catch:{ NoSuchFieldError -> 0x00dd }
            L_0x00dd:
                int[] r1 = f10614e     // Catch:{ NoSuchFieldError -> 0x00e7 }
                com.facetec.sdk.co r12 = com.facetec.sdk.co.FRAME_YOUR_FACE     // Catch:{ NoSuchFieldError -> 0x00e7 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e7 }
                r1[r12] = r0     // Catch:{ NoSuchFieldError -> 0x00e7 }
            L_0x00e7:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x00f1 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.WEARING_SUNGLASSES     // Catch:{ NoSuchFieldError -> 0x00f1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f1 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f1 }
            L_0x00f1:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x00fb }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.BAD_POSE     // Catch:{ NoSuchFieldError -> 0x00fb }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fb }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x00fb }
            L_0x00fb:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x0105 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.TOO_BRIGHT     // Catch:{ NoSuchFieldError -> 0x0105 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0105 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0105 }
            L_0x0105:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x010f }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.TOO_DARK     // Catch:{ NoSuchFieldError -> 0x010f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x010f }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x010f }
            L_0x010f:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x0119 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.MAKING_FACE     // Catch:{ NoSuchFieldError -> 0x0119 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0119 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x0119 }
            L_0x0119:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x0123 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.HOLD_STEADY_3     // Catch:{ NoSuchFieldError -> 0x0123 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0123 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x0123 }
            L_0x0123:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x012d }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.HOLD_STEADY_2     // Catch:{ NoSuchFieldError -> 0x012d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012d }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x012d }
            L_0x012d:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x0137 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.HOLD_STEADY_1     // Catch:{ NoSuchFieldError -> 0x0137 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0137 }
                r0[r1] = r9     // Catch:{ NoSuchFieldError -> 0x0137 }
            L_0x0137:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x0141 }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.MOVE_CLOSER     // Catch:{ NoSuchFieldError -> 0x0141 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0141 }
                r0[r1] = r10     // Catch:{ NoSuchFieldError -> 0x0141 }
            L_0x0141:
                int[] r0 = f10614e     // Catch:{ NoSuchFieldError -> 0x014b }
                com.facetec.sdk.co r1 = com.facetec.sdk.co.MOVE_AWAY     // Catch:{ NoSuchFieldError -> 0x014b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x014b }
                r0[r1] = r11     // Catch:{ NoSuchFieldError -> 0x014b }
            L_0x014b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cr.AnonymousClass5.<clinit>():void");
        }
    }

    public cr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (!du.f10948a && this.f10605d == R.string.FaceTec_feedback_move_phone_closer) {
            du.a(getContext(), du.d.FACE_CAPTURE_MOVE_CLOSER_DELAYED);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        this.f10609h = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(int i6) {
        float y8 = getY();
        setVisibility(0);
        setAlpha(0.0f);
        setY(y8 - ((float) (this.f10604c.getHeight() / 2)));
        animate().setDuration((long) i6).alpha(1.0f).y(y8).setListener((Animator.AnimatorListener) null).start();
    }

    public final void b() {
        postDelayed(new a1(this, 0), 50);
    }

    public final void c() {
        if (this.f10605d == R.string.FaceTec_feedback_move_phone_closer) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.15f, 1.0f, 1.15f, 1, 0.5f, 1, 0.5f);
            this.f10612m = scaleAnimation;
            scaleAnimation.setDuration(1000);
            this.f10612m.setRepeatMode(2);
            this.f10612m.setRepeatCount(-1);
            this.f10603b.startAnimation(this.f10612m);
            if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode != FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE && FaceTecSDK.f9398a.vocalGuidanceCustomization.mode != FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE) {
                Handler handler = new Handler();
                this.f10608g = handler;
                handler.postDelayed(new a1(this, 1), 1000);
            }
        }
    }

    public static int a(co coVar) {
        int i6 = R.string.FaceTec_presession_frame_your_face;
        switch (AnonymousClass5.f10614e[coVar.ordinal()]) {
            case 1:
                return R.string.FaceTec_presession_frame_your_face;
            case 2:
                return R.string.FaceTec_presession_frame_your_face;
            case 3:
                return R.string.FaceTec_presession_remove_dark_glasses;
            case 4:
                return R.string.FaceTec_presession_position_face_straight_in_oval;
            case 5:
                return R.string.FaceTec_presession_conditions_too_bright;
            case 6:
                return R.string.FaceTec_presession_brighten_your_environment;
            case 7:
                return R.string.FaceTec_presession_neutral_expression;
            case 8:
                return R.string.FaceTec_presession_hold_steady_3;
            case 9:
                return R.string.FaceTec_presession_hold_steady_2;
            case 10:
                return R.string.FaceTec_presession_hold_steady_1;
            case 11:
                return R.string.FaceTec_feedback_move_phone_closer;
            case 12:
                return R.string.FaceTec_feedback_move_phone_away;
            default:
                return i6;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Animator animator) {
        dg.c(this.f10603b, this.f10605d);
        Animation animation = this.f10612m;
        if (animation != null) {
            animation.cancel();
            this.f10612m = null;
            this.f10603b.setScaleX(1.0f);
            this.f10603b.setScaleY(1.0f);
        }
        this.j.start();
    }

    public final void c(int i6) {
        if (!this.f10609h && i6 != this.f10605d) {
            this.f10605d = i6;
            this.f10609h = true;
            du.e(i6);
            this.f10610i.start();
            postDelayed(new a1(this, 2), 1000);
        }
    }

    public static int a(ci ciVar) {
        boolean d9 = du.d();
        int i6 = R.string.FaceTec_feedback_face_not_found;
        switch (AnonymousClass5.f10613a[ciVar.ordinal()]) {
            case 1:
                return R.string.FaceTec_feedback_hold_steady;
            case 2:
                int i9 = R.string.FaceTec_feedback_face_not_found;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_not_on_camera;
                }
                return i9;
            case 3:
                int i10 = R.string.FaceTec_feedback_move_phone_closer;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_move_phone_closer;
                }
                return i10;
            case 4:
                int i11 = R.string.FaceTec_feedback_move_phone_closer;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_move_phone_closer;
                }
                return i11;
            case 5:
                int i12 = R.string.FaceTec_feedback_move_phone_away;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_move_phone_away;
                }
                return i12;
            case 6:
                int i13 = R.string.FaceTec_feedback_move_phone_away;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_move_phone_away;
                }
                return i13;
            case 7:
                int i14 = R.string.FaceTec_feedback_center_face;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_too_high;
                }
                return i14;
            case 8:
                int i15 = R.string.FaceTec_feedback_center_face;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_too_low;
                }
                return i15;
            case 9:
                int i16 = R.string.FaceTec_feedback_center_face;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_too_far_left;
                }
                return i16;
            case 10:
                int i17 = R.string.FaceTec_feedback_center_face;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_too_far_right;
                }
                return i17;
            case 11:
                int i18 = R.string.FaceTec_feedback_face_not_upright;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_rotated_too_far_left;
                }
                return i18;
            case 12:
                int i19 = R.string.FaceTec_feedback_face_not_upright;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_rotated_too_far_right;
                }
                return i19;
            case 13:
                int i20 = R.string.FaceTec_feedback_move_phone_to_eye_level;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_hold_device_to_eye_level;
                }
                return i20;
            case 14:
                int i21 = R.string.FaceTec_feedback_face_not_looking_straight_ahead;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_pointing_too_far_left;
                }
                return i21;
            case 15:
                int i22 = R.string.FaceTec_feedback_face_not_looking_straight_ahead;
                if (d9) {
                    return R.string.FaceTec_accessibility_feedback_face_pointing_too_far_right;
                }
                return i22;
            case 16:
                return R.string.FaceTec_feedback_face_not_looking_straight_ahead;
            case 17:
                return R.string.FaceTec_feedback_use_even_lighting;
            default:
                return i6;
        }
    }
}
