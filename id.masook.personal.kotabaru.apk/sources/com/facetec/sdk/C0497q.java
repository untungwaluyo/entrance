package com.facetec.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.C0477g;
import com.facetec.sdk.ao;
import com.facetec.sdk.au;
import com.facetec.sdk.bn;
import com.facetec.sdk.cu;
import com.facetec.sdk.du;
import com.facetec.sdk.dy;
import com.facetec.sdk.gd;
import com.facetec.sdk.oi;
import com.facetec.sdk.ps;
import com.facetec.sdk.qw;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;

/* renamed from: com.facetec.sdk.q  reason: case insensitive filesystem */
final class C0497q {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    static boolean f12652a = true;

    /* renamed from: b  reason: collision with root package name */
    static String f12653b = "";

    /* renamed from: c  reason: collision with root package name */
    static String f12654c = as.f9823q;

    /* renamed from: d  reason: collision with root package name */
    static boolean f12655d = false;

    /* renamed from: e  reason: collision with root package name */
    static int f12656e = 0;

    /* renamed from: f  reason: collision with root package name */
    static int f12657f = 0;

    /* renamed from: g  reason: collision with root package name */
    static boolean f12658g = true;

    /* renamed from: h  reason: collision with root package name */
    private static long f12659h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static df f12660i = df.CAMERA_PERMISSION;
    private static /* synthetic */ boolean j = true;

    /* renamed from: k  reason: collision with root package name */
    private static char f12661k;

    /* renamed from: l  reason: collision with root package name */
    private static char f12662l;

    /* renamed from: m  reason: collision with root package name */
    private static long f12663m;

    /* renamed from: n  reason: collision with root package name */
    private static char[] f12664n;

    /* renamed from: o  reason: collision with root package name */
    private static char f12665o;

    /* renamed from: p  reason: collision with root package name */
    private static int f12666p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static int f12667q;

    /* renamed from: r  reason: collision with root package name */
    private static int f12668r = 0;

    /* renamed from: s  reason: collision with root package name */
    private static int f12669s;

    /* renamed from: t  reason: collision with root package name */
    private static char f12670t;

    /* renamed from: com.facetec.sdk.q$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f12673b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f12674c;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f12675e;

        /* JADX WARNING: Can't wrap try/catch for region: R(194:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|(2:63|64)|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|(3:221|222|224)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(195:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|(2:63|64)|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|(3:221|222|224)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(196:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|(2:63|64)|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|(3:221|222|224)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(198:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|(2:63|64)|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(199:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|(2:63|64)|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(201:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(202:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(203:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(204:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(205:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(206:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(208:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(209:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|(2:45|46)|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Can't wrap try/catch for region: R(210:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|198|199|200|201|202|203|204|205|206|207|208|209|210|211|212|213|214|215|216|217|218|219|220|221|222|224) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:101:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:103:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:105:0x01b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:107:0x01bc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:109:0x01c8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:111:0x01d4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:113:0x01e0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:115:0x01ec */
        /* JADX WARNING: Missing exception handler attribute for start block: B:117:0x01f8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:119:0x0204 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:121:0x0210 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x021c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:125:0x0228 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:127:0x0234 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x0240 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x024c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x0258 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:135:0x0264 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:137:0x0270 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:139:0x027c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:141:0x0288 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:143:0x0294 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x02a0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:147:0x02ac */
        /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x02b8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x02c4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:153:0x02d0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x02dc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x02e8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:159:0x02f4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:161:0x0300 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:163:0x030c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:165:0x0318 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:167:0x0324 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:169:0x0330 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x033c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:173:0x0348 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:175:0x0354 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:177:0x0360 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:179:0x036c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:181:0x0378 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:183:0x0384 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:185:0x0390 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:187:0x039c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:189:0x03a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:191:0x03b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:193:0x03c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:195:0x03cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:197:0x03d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:199:0x03e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:201:0x03f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:203:0x03fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:205:0x0408 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:207:0x0414 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:209:0x0420 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:211:0x042c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:213:0x0438 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:215:0x0444 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:217:0x0450 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:219:0x045c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:221:0x0468 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00ad */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00b7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00c1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00cb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00d5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x00fa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0104 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x010e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x0118 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x0122 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x0136 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x0140 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x014a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x0154 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x015e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:99:0x018c */
        static {
            /*
                com.facetec.sdk.df[] r0 = com.facetec.sdk.df.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f12674c = r0
                r1 = 1
                com.facetec.sdk.df r2 = com.facetec.sdk.df.CAMERA_PERMISSION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f12674c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.df r3 = com.facetec.sdk.df.INITIAL_FACE_SCAN_GET_READY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f12674c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.df r4 = com.facetec.sdk.df.FACE_SCAN_ZOOMED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f12674c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.df r5 = com.facetec.sdk.df.FACE_SCAN_UNZOOMED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f12674c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.df r6 = com.facetec.sdk.df.RETRY_SIDE_BY_SIDE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = f12674c     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.df r7 = com.facetec.sdk.df.RETRY_GET_READY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = f12674c     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.df r8 = com.facetec.sdk.df.RESULT_UPLOAD     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = f12674c     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.df r9 = com.facetec.sdk.df.ID_SCAN_START     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                r8 = 9
                int[] r9 = f12674c     // Catch:{ NoSuchFieldError -> 0x006c }
                com.facetec.sdk.df r10 = com.facetec.sdk.df.NFC_START     // Catch:{ NoSuchFieldError -> 0x006c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r9[r10] = r8     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                r9 = 10
                int[] r10 = f12674c     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.facetec.sdk.df r11 = com.facetec.sdk.df.RESULT_OCR     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r10[r11] = r9     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                r10 = 11
                int[] r11 = f12674c     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.facetec.sdk.df r12 = com.facetec.sdk.df.SECURING_CAMERA     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r11[r12] = r10     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                r11 = 12
                int[] r12 = f12674c     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.facetec.sdk.df r13 = com.facetec.sdk.df.RESULT_ID_FEEDBACK     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r12[r13] = r11     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                r12 = 13
                int[] r13 = f12674c     // Catch:{ NoSuchFieldError -> 0x009c }
                com.facetec.sdk.df r14 = com.facetec.sdk.df.RESULT_ADDITIONAL_REVIEW     // Catch:{ NoSuchFieldError -> 0x009c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r13[r14] = r12     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                com.facetec.sdk.dz[] r13 = com.facetec.sdk.dz.values()
                int r13 = r13.length
                int[] r13 = new int[r13]
                f12673b = r13
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.Unknown     // Catch:{ NoSuchFieldError -> 0x00ad }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ad }
                r13[r14] = r1     // Catch:{ NoSuchFieldError -> 0x00ad }
            L_0x00ad:
                int[] r13 = f12673b     // Catch:{ NoSuchFieldError -> 0x00b7 }
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.InvalidMrzKey     // Catch:{ NoSuchFieldError -> 0x00b7 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b7 }
                r13[r14] = r0     // Catch:{ NoSuchFieldError -> 0x00b7 }
            L_0x00b7:
                int[] r13 = f12673b     // Catch:{ NoSuchFieldError -> 0x00c1 }
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.ResponseError     // Catch:{ NoSuchFieldError -> 0x00c1 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c1 }
                r13[r14] = r2     // Catch:{ NoSuchFieldError -> 0x00c1 }
            L_0x00c1:
                int[] r13 = f12673b     // Catch:{ NoSuchFieldError -> 0x00cb }
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.ConnectionError     // Catch:{ NoSuchFieldError -> 0x00cb }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cb }
                r13[r14] = r3     // Catch:{ NoSuchFieldError -> 0x00cb }
            L_0x00cb:
                int[] r13 = f12673b     // Catch:{ NoSuchFieldError -> 0x00d5 }
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.UnknownRetry     // Catch:{ NoSuchFieldError -> 0x00d5 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d5 }
                r13[r14] = r4     // Catch:{ NoSuchFieldError -> 0x00d5 }
            L_0x00d5:
                int[] r13 = f12673b     // Catch:{ NoSuchFieldError -> 0x00df }
                com.facetec.sdk.dz r14 = com.facetec.sdk.dz.IncompatibleDoc     // Catch:{ NoSuchFieldError -> 0x00df }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00df }
                r13[r14] = r5     // Catch:{ NoSuchFieldError -> 0x00df }
            L_0x00df:
                com.facetec.sdk.c[] r13 = com.facetec.sdk.C0469c.values()
                int r13 = r13.length
                int[] r13 = new int[r13]
                f12675e = r13
                com.facetec.sdk.c r14 = com.facetec.sdk.C0469c.FACESCAN_CALLBACK_CALLED     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r13[r14] = r1     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r1 = f12675e     // Catch:{ NoSuchFieldError -> 0x00fa }
                com.facetec.sdk.c r13 = com.facetec.sdk.C0469c.ID_SCAN_CALLBACK_CALLED     // Catch:{ NoSuchFieldError -> 0x00fa }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fa }
                r1[r13] = r0     // Catch:{ NoSuchFieldError -> 0x00fa }
            L_0x00fa:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0104 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DEVELOPER_USED_FACESCAN_CALLBACK     // Catch:{ NoSuchFieldError -> 0x0104 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0104 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0104 }
            L_0x0104:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x010e }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DEVELOPER_USED_ID_SCAN_CALLBACK     // Catch:{ NoSuchFieldError -> 0x010e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x010e }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x010e }
            L_0x010e:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0118 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DOCUMENT_TYPE_PRESSED     // Catch:{ NoSuchFieldError -> 0x0118 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0118 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0118 }
            L_0x0118:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0122 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FULL_SESSION_START     // Catch:{ NoSuchFieldError -> 0x0122 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0122 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0122 }
            L_0x0122:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x012c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.GET_READY_IM_READY_SHOWN_AND_READY     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0136 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.GET_READY_IM_READY_PRESSED     // Catch:{ NoSuchFieldError -> 0x0136 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0136 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x0136 }
            L_0x0136:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0140 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.GET_READY_IM_READY_SHOWN_AND_READY_RETRY     // Catch:{ NoSuchFieldError -> 0x0140 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0140 }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x0140 }
            L_0x0140:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x014a }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.GET_READY_IM_READY_PRESSED_RETRY     // Catch:{ NoSuchFieldError -> 0x014a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x014a }
                r0[r1] = r9     // Catch:{ NoSuchFieldError -> 0x014a }
            L_0x014a:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0154 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA2_ERROR     // Catch:{ NoSuchFieldError -> 0x0154 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0154 }
                r0[r1] = r10     // Catch:{ NoSuchFieldError -> 0x0154 }
            L_0x0154:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x015e }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ NoSuchFieldError -> 0x015e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015e }
                r0[r1] = r11     // Catch:{ NoSuchFieldError -> 0x015e }
            L_0x015e:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r0[r1] = r12     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.VOCAL_GUIDANCE_STARTED     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_LEGACY_ERROR     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x018c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_ERROR     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NFC_ERROR     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NFC_USER_MOVED_DEVICE     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DEFINITELY_BUG_IF_SEEN     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.STARTPREVIEW_EXCEPTION     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01c8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.UNEXPECTED_NULL     // Catch:{ NoSuchFieldError -> 0x01c8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c8 }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01c8 }
            L_0x01c8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01d4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.EXIT_SCREEN_TYPE     // Catch:{ NoSuchFieldError -> 0x01d4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d4 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01d4 }
            L_0x01d4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01e0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.EXIT_SCREEN_ELAPSED_TIME     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01ec }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SESSION_RESULT_UNEXPECTED_NULL     // Catch:{ NoSuchFieldError -> 0x01ec }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ec }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ec }
            L_0x01ec:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x01f8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.PHOENIX_HANDLER_UNEXPECTED_NULL     // Catch:{ NoSuchFieldError -> 0x01f8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f8 }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01f8 }
            L_0x01f8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0204 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ROOT_DEVICE_DETECTED     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0210 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DEVICE_SYSTEM_PROPERTY_ANNOTATION_ERROR     // Catch:{ NoSuchFieldError -> 0x0210 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0210 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0210 }
            L_0x0210:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x021c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CANCEL_BUTTON_RESOURCE_ID_ERROR     // Catch:{ NoSuchFieldError -> 0x021c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0228 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.LOW_MEMORY_ERROR     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0234 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.LOW_MEMORY_WARNING     // Catch:{ NoSuchFieldError -> 0x0234 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0234 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0234 }
            L_0x0234:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0240 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_ALREADY_CLOSED     // Catch:{ NoSuchFieldError -> 0x0240 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0240 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0240 }
            L_0x0240:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x024c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.F2F_ERROR     // Catch:{ NoSuchFieldError -> 0x024c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x024c }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x024c }
            L_0x024c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0258 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.IMAGE_DATA_UNEXPECTED_NULL     // Catch:{ NoSuchFieldError -> 0x0258 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0258 }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0258 }
            L_0x0258:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0264 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DIAGNOSTIC_WAIT_TIME     // Catch:{ NoSuchFieldError -> 0x0264 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0264 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0264 }
            L_0x0264:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0270 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.DIAGNOSTIC_UPLOAD_ERROR     // Catch:{ NoSuchFieldError -> 0x0270 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0270 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0270 }
            L_0x0270:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x027c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ON_RESUME_ERROR     // Catch:{ NoSuchFieldError -> 0x027c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x027c }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x027c }
            L_0x027c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0288 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.UNEXPECTED_EARLY_EXIT_FACESCAN     // Catch:{ NoSuchFieldError -> 0x0288 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0288 }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0288 }
            L_0x0288:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0294 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.UNEXPECTED_EARLY_EXIT_IDSCAN     // Catch:{ NoSuchFieldError -> 0x0294 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0294 }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0294 }
            L_0x0294:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02a0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_CAPTURE_FAILED_DEFAULT     // Catch:{ NoSuchFieldError -> 0x02a0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02a0 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02a0 }
            L_0x02a0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02ac }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_CONFIGURE_FAILED_DEFAULT     // Catch:{ NoSuchFieldError -> 0x02ac }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02ac }
                r2 = 40
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02ac }
            L_0x02ac:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02b8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_CAPTURE_FAILED_ATTEMPT_FALLBACK     // Catch:{ NoSuchFieldError -> 0x02b8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02b8 }
                r2 = 41
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02b8 }
            L_0x02b8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02c4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_START     // Catch:{ NoSuchFieldError -> 0x02c4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02c4 }
                r2 = 42
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02c4 }
            L_0x02c4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02d0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_SKIPPED_APP_VALIDATED     // Catch:{ NoSuchFieldError -> 0x02d0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02d0 }
                r2 = 43
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02d0 }
            L_0x02d0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02dc }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_PUBLIC_KEY     // Catch:{ NoSuchFieldError -> 0x02dc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02dc }
                r2 = 44
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02dc }
            L_0x02dc:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02e8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_DEVICE_NOT_SUPPORTED     // Catch:{ NoSuchFieldError -> 0x02e8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02e8 }
                r2 = 45
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02e8 }
            L_0x02e8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x02f4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_VERSION_DEPRECATED     // Catch:{ NoSuchFieldError -> 0x02f4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02f4 }
                r2 = 46
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02f4 }
            L_0x02f4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0300 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_DEVICE_KEY_REJECTED     // Catch:{ NoSuchFieldError -> 0x0300 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0300 }
                r2 = 47
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0300 }
            L_0x0300:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x030c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FAIL_NETWORK_ERROR     // Catch:{ NoSuchFieldError -> 0x030c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x030c }
                r2 = 48
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x030c }
            L_0x030c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0318 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.INIT_FINISH     // Catch:{ NoSuchFieldError -> 0x0318 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0318 }
                r2 = 49
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0318 }
            L_0x0318:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0324 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ID_FEEDBACK_SHOWN     // Catch:{ NoSuchFieldError -> 0x0324 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0324 }
                r2 = 50
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0324 }
            L_0x0324:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0330 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ADDITIONAL_REVIEW_BUTTON_PRESSED     // Catch:{ NoSuchFieldError -> 0x0330 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0330 }
                r2 = 51
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0330 }
            L_0x0330:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x033c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FACETEC_SESSION_ACTIVITY_ON_RESUME     // Catch:{ NoSuchFieldError -> 0x033c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x033c }
                r2 = 52
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x033c }
            L_0x033c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0348 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FACETEC_SESSION_ACTIVITY_ON_PAUSE     // Catch:{ NoSuchFieldError -> 0x0348 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0348 }
                r2 = 53
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0348 }
            L_0x0348:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0354 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FACETEC_SESSION_ACTIVITY_ON_WINDOW_FOCUS_CHANGED     // Catch:{ NoSuchFieldError -> 0x0354 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0354 }
                r2 = 54
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0354 }
            L_0x0354:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0360 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FACETEC_SDK_ACTIVITY_CONTEXT_SWITCH_TRIGGERED     // Catch:{ NoSuchFieldError -> 0x0360 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0360 }
                r2 = 55
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0360 }
            L_0x0360:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x036c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.OPEN_FRONT_CAMERA2     // Catch:{ NoSuchFieldError -> 0x036c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x036c }
                r2 = 56
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x036c }
            L_0x036c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0378 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.OPEN_FRONT_CAMERA1     // Catch:{ NoSuchFieldError -> 0x0378 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0378 }
                r2 = 57
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0378 }
            L_0x0378:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0384 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CALCULATE_FRONT_CAMERA_SIZE_START     // Catch:{ NoSuchFieldError -> 0x0384 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0384 }
                r2 = 58
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0384 }
            L_0x0384:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0390 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CALCULATE_FRONT_CAMERA_SIZE_EXCEPTION     // Catch:{ NoSuchFieldError -> 0x0390 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0390 }
                r2 = 59
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0390 }
            L_0x0390:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x039c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SELECTED_FRONT_CAMERA_SIZE     // Catch:{ NoSuchFieldError -> 0x039c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x039c }
                r2 = 60
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x039c }
            L_0x039c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03a8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_PERMISSION_SHOWN     // Catch:{ NoSuchFieldError -> 0x03a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03a8 }
                r2 = 61
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03a8 }
            L_0x03a8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03b4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.PRE_SESSION_PHASE_2_START     // Catch:{ NoSuchFieldError -> 0x03b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03b4 }
                r2 = 62
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03b4 }
            L_0x03b4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03c0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.PRE_SESSION_START_ERROR     // Catch:{ NoSuchFieldError -> 0x03c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03c0 }
                r2 = 63
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03c0 }
            L_0x03c0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03cc }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.RESULT_SCREEN_SHOWN     // Catch:{ NoSuchFieldError -> 0x03cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03cc }
                r2 = 64
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03cc }
            L_0x03cc:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03d8 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.CAMERA_EVICTED_CONTEXT_SWITCH     // Catch:{ NoSuchFieldError -> 0x03d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03d8 }
                r2 = 65
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03d8 }
            L_0x03d8:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03e4 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.FACESCAN_CAMERA_CREATED     // Catch:{ NoSuchFieldError -> 0x03e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03e4 }
                r2 = 66
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03e4 }
            L_0x03e4:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03f0 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SESSION_CAMERA_CLEANUP_CALLED     // Catch:{ NoSuchFieldError -> 0x03f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03f0 }
                r2 = 67
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03f0 }
            L_0x03f0:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x03fc }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NATIVE_AUDIT_TRAIL_METHOD_RETURNS_NULL     // Catch:{ NoSuchFieldError -> 0x03fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x03fc }
                r2 = 68
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x03fc }
            L_0x03fc:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0408 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SCAN_RESULT_BLOB_DECODE_ERROR     // Catch:{ NoSuchFieldError -> 0x0408 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0408 }
                r2 = 69
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0408 }
            L_0x0408:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0414 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.UNEXPECTED_ACTIVITY_WINDOW_SIZE     // Catch:{ NoSuchFieldError -> 0x0414 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0414 }
                r2 = 70
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0414 }
            L_0x0414:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0420 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ASYNC_FACE_SCAN_SUCCESS_TASK_ERROR     // Catch:{ NoSuchFieldError -> 0x0420 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0420 }
                r2 = 71
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0420 }
            L_0x0420:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x042c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.LOG_SUCCESSFUL_ENROLLMENT_ERROR     // Catch:{ NoSuchFieldError -> 0x042c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x042c }
                r2 = 72
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x042c }
            L_0x042c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0438 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.VG_PLAY_SOUND_ERROR     // Catch:{ NoSuchFieldError -> 0x0438 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0438 }
                r2 = 73
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0438 }
            L_0x0438:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0444 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.VG_TEXT_TO_SPEECH_ERROR     // Catch:{ NoSuchFieldError -> 0x0444 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0444 }
                r2 = 74
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0444 }
            L_0x0444:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0450 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.POWER_BUTTON_PRESSED     // Catch:{ NoSuchFieldError -> 0x0450 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0450 }
                r2 = 75
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0450 }
            L_0x0450:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x045c }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.UNEXPECTED_HOOK_CHECK_ERROR     // Catch:{ NoSuchFieldError -> 0x045c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x045c }
                r2 = 76
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x045c }
            L_0x045c:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0468 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_RESOLUTION     // Catch:{ NoSuchFieldError -> 0x0468 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0468 }
                r2 = 77
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0468 }
            L_0x0468:
                int[] r0 = f12675e     // Catch:{ NoSuchFieldError -> 0x0474 }
                com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_ELAPSED_TIME     // Catch:{ NoSuchFieldError -> 0x0474 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0474 }
                r2 = 78
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0474 }
            L_0x0474:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.AnonymousClass3.<clinit>():void");
        }
    }

    /* renamed from: com.facetec.sdk.q$e */
    public enum e {
        USER_CANCELLED,
        USER_FAILED,
        USER_WAS_SUCCESSFUL,
        PRE_SESSION_PHASE_1_TIMEOUT,
        PRE_SESSION_PHASE_2_TIMEOUT,
        SESSION_TIMEOUT,
        SESSION_CONTEXT_SWITCH,
        WAYPOINT_UPLOAD
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 + 107
            byte[] r0 = $$a
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r4 = r8
            r3 = 0
            r8 = r7
            goto L_0x0028
        L_0x0015:
            r3 = 0
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x0019:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0024:
            int r3 = r3 + 1
            byte r4 = r0[r8]
        L_0x0028:
            int r7 = r7 + r4
            int r8 = r8 + 1
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        f12669s = 0;
        f12667q = 1;
        a();
        d();
        Process.getGidForName("");
        ViewConfiguration.getScrollDefaultDelay();
        Color.rgb(0, 0, 0);
        f12669s = (f12667q + 13) % 128;
        int i6 = f12669s + 55;
        f12667q = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public static void a(Context context, dz dzVar, String str) {
        C0469c cVar;
        int i6 = f12666p + 25;
        f12668r = i6 % 128;
        if (i6 % 2 != 0) {
            bh.c();
            throw null;
        } else if (bh.c()) {
            if (dzVar == dz.ConnectionError) {
                int i9 = f12668r + 123;
                f12666p = i9 % 128;
                if (i9 % 2 == 0) {
                    cVar = C0469c.NFC_USER_MOVED_DEVICE;
                    int i10 = 75 / 0;
                } else {
                    cVar = C0469c.NFC_USER_MOVED_DEVICE;
                }
            } else {
                cVar = C0469c.NFC_ERROR;
            }
            eo eoVar = new eo();
            eoVar.b(c(cVar), a(dzVar));
            Object[] objArr = new Object[1];
            u(107 - (ViewConfiguration.getScrollBarSize() >> 8), 4 - TextUtils.lastIndexOf("", '0', 0, 0), (char) Color.argb(0, 0, 0, 0), objArr);
            eoVar.b(((String) objArr[0]).intern(), str);
            b(context, cVar, (ej) eoVar);
            f12668r = (f12666p + 119) % 128;
        }
    }

    public static /* synthetic */ Object b(int i6, int i9, int i10, int i11, Object[] objArr, int i12, int i13) {
        int i14 = ~i13;
        int i15 = ~i6;
        int i16 = ~(i14 | i15);
        int i17 = i14 | i11;
        int i18 = (~i17) | i16;
        int i19 = ~i11;
        int i20 = (~(i6 | i17)) | (~(i19 | i13)) | (~(i15 | i19));
        int i21 = (1912995840 * i10) + (-1727660032 * i12) + (1065222144 * i9) + (-1616703077 * i16) + (i20 * -1616703077) + (-1061561142 * i18) + (-1613042074 * i11) + (-551480932 * i13) + 431816704;
        int i22 = (461141949 * i10) + (-1017789379 * i12) + i13 + i11 + i9;
        int i23 = i22 * i22;
        int i24 = i20 * 489;
        int i25 = i16 * 489;
        int i26 = i9 * -1063000885;
        int i27 = i12 * -90181537;
        int i28 = i10 * -1548859681;
        int i29 = i23 * 816250880;
        int i30 = i29 + i28 + i27 + i26 + i25 + i24 + (i18 * -978) + (i11 * -1063001374) + ((i13 * -1063000396) - 360994079);
        int i31 = (i30 * i30 * 1493368832) + (-1005256704 * i23) + i21;
        if (i31 == 1) {
            return c(objArr);
        }
        if (i31 == 2) {
            return b(objArr);
        }
        if (i31 == 3) {
            Context context = objArr[0];
            C0489m mVar = objArr[1];
            f12668r = (f12666p + 47) % 128;
            if (bh.c()) {
                db.e(new D(context, mVar, 15));
                f12668r = (f12666p + 47) % 128;
            }
            return null;
        } else if (i31 != 4) {
            return i31 != 5 ? e(objArr) : d(objArr);
        } else {
            return a(objArr);
        }
    }

    public static void init$0() {
        $$a = new byte[]{68, -56, 111, -20};
        $$b = 102;
    }

    private static void u(int i6, int i9, char c9, Object[] objArr) {
        Class<Object> cls;
        int i10 = i9;
        gx gxVar = new gx();
        long[] jArr = new long[i10];
        gxVar.f11764b = 0;
        while (true) {
            int i11 = gxVar.f11764b;
            cls = Object.class;
            if (i11 >= i10) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(f12664n[i6 + i11])};
                Object c10 = jf.c(-1537301439);
                if (c10 == null) {
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    c10 = jf.c(24 - ExpandableListView.getPackedPositionType(0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 856 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 1959125103, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                }
                Long l5 = (Long) ((Method) c10).invoke((Object) null, objArr2);
                l5.longValue();
                long j5 = (long) i11;
                long j9 = f12663m;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c9);
                objArr3[2] = Long.valueOf(j9);
                objArr3[1] = Long.valueOf(j5);
                objArr3[0] = l5;
                Object c11 = jf.c(-1648189374);
                if (c11 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    String $$c = $$c(b11, b12, (byte) (b12 + 5));
                    Class cls2 = Long.TYPE;
                    c11 = jf.c(23 - Color.argb(0, 0, 0, 0), (char) (-1 - MotionEvent.axisFromString("")), 1900 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1297736812, false, $$c, new Class[]{cls2, cls2, cls2, Integer.TYPE});
                }
                jArr[i11] = ((Long) ((Method) c11).invoke((Object) null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[1] = gxVar;
                objArr4[0] = gxVar;
                Object c12 = jf.c(-16574455);
                if (c12 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) b13;
                    c12 = jf.c(25 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 44502), (KeyEvent.getMaxKeyCode() >> 16) + 1662, 798514215, false, $$c(b13, b14, (byte) (b14 | 9)), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr4);
                $10 = ($11 + 47) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr = new char[i10];
        gxVar.f11764b = 0;
        $11 = ($10 + 13) % 128;
        while (true) {
            int i12 = gxVar.f11764b;
            if (i12 < i10) {
                cArr[i12] = (char) ((int) jArr[i12]);
                Object[] objArr5 = new Object[2];
                objArr5[1] = gxVar;
                objArr5[0] = gxVar;
                Object c13 = jf.c(-16574455);
                if (c13 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = (byte) b15;
                    c13 = jf.c(-16777192 - Color.rgb(0, 0, 0), (char) (TextUtils.lastIndexOf("", '0') + 44503), ((Process.getThreadPriority(0) + 20) >> 6) + 1662, 798514215, false, $$c(b15, b16, (byte) (b16 | 9)), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr5);
            } else {
                objArr[0] = new String(cArr);
                return;
            }
        }
    }

    private static void v(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = hiVar.f11810a;
            if (i10 < cArr.length) {
                cArr3[0] = cArr[i10];
                cArr3[i9] = cArr[i10 + i9];
                int i11 = 58224;
                int i12 = 0;
                while (i12 < 16) {
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) f12665o) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12670t);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int gidForName = 23 - Process.getGidForName("");
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(gidForName, (char) (TextUtils.lastIndexOf("", '0', 0) + 637), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 96, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i15 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f12662l) ^ -3091661611424409753L))));
                        int i16 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f12661k);
                        objArr3[2] = Integer.valueOf(i16);
                        objArr3[1] = Integer.valueOf(i15);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int lastIndexOf = TextUtils.lastIndexOf("", '0') + 25;
                            char normalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 636);
                            int i17 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 96;
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(lastIndexOf, normalizeMetaState, i17, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i11 -= 40503;
                        i9 = 1;
                        i12++;
                        cArr = cArr4;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                char[] cArr5 = cArr;
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    int deadChar = 24 - KeyEvent.getDeadChar(0, 0);
                    char threadPriority = (char) (11927 - ((Process.getThreadPriority(0) + 20) >> 6));
                    int i19 = 1972 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1));
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) (b10 | 10));
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(deadChar, threadPriority, i19, 1924013808, false, $$c, new Class[]{cls3, cls3});
                }
                ((Method) c14).invoke((Object) null, objArr4);
                cArr = cArr5;
                i9 = 1;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    private static String c(C0469c cVar) {
        int i6 = AnonymousClass3.f12675e[cVar.ordinal()];
        if (i6 == 1) {
            Object[] objArr = new Object[1];
            u(KeyEvent.keyCodeFromString(""), Gravity.getAbsoluteGravity(0, 0) + 21, (char) (-1 - TextUtils.indexOf("", '0', 0, 0)), objArr);
            String intern = ((String) objArr[0]).intern();
            f12668r = (f12666p + 97) % 128;
            return intern;
        } else if (i6 == 2) {
            Object[] objArr2 = new Object[1];
            u(21 - View.resolveSize(0, 0), 19 - (KeyEvent.getMaxKeyCode() >> 16), (char) (21831 - (ViewConfiguration.getPressedStateDuration() >> 16)), objArr2);
            return ((String) objArr2[0]).intern();
        } else if (i6 == 3) {
            Object[] objArr3 = new Object[1];
            u(40 - TextUtils.indexOf("", "", 0), 16 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr3);
            String intern2 = ((String) objArr3[0]).intern();
            f12668r = (f12666p + 77) % 128;
            return intern2;
        } else if (i6 == 4) {
            Object[] objArr4 = new Object[1];
            u((ViewConfiguration.getPressedStateDuration() >> 16) + 56, TextUtils.indexOf("", '0') + 15, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 1596), objArr4);
            return ((String) objArr4[0]).intern();
        } else if (i6 != 5) {
            return e(cVar);
        } else {
            Object[] objArr5 = new Object[1];
            u((ViewConfiguration.getLongPressTimeout() >> 16) + 70, (ViewConfiguration.getEdgeSlop() >> 16) + 12, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 56715), objArr5);
            return ((String) objArr5[0]).intern();
        }
    }

    public static /* synthetic */ void d(Context context, boolean z9, C0489m mVar) {
        f12668r = (f12666p + 115) % 128;
        b(context, z9, mVar);
        int i6 = f12668r + 77;
        f12666p = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 57 / 0;
        }
    }

    public static void e(Context context, al alVar, boolean z9, bn.c cVar, String str) {
        byte[][] bArr;
        String str2;
        boolean z10;
        Context context2 = context;
        al alVar2 = alVar;
        int i6 = f12668r + 103;
        f12666p = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        } else if (context2 != null && e()) {
            f12668r = (f12666p + 21) % 128;
            if (alVar2 != null) {
                int i9 = alVar2.f9707c;
                int i10 = alVar2.f9706b;
                eo eoVar = new eo();
                if (!z9) {
                    Object[] objArr = new Object[1];
                    u(230 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 11, (char) View.getDefaultSize(0, 0), objArr);
                    str2 = ((String) objArr[0]).intern();
                    if (cVar == bn.c.FRONT) {
                        bArr = cp.p();
                    } else {
                        bArr = cp.t();
                        f12666p = (f12668r + 11) % 128;
                    }
                } else {
                    try {
                        z10 = ah.e(context).booleanValue();
                    } catch (am e9) {
                        e9.printStackTrace();
                        C0469c cVar2 = C0469c.CAMERA_ERROR;
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr2 = new Object[1];
                        u(TextUtils.indexOf("", "", 0) + 187, 39 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (28116 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), objArr2);
                        sb.append(((String) objArr2[0]).intern());
                        sb.append(e9);
                        d(context2, cVar2, sb.toString(), (Throwable) e9);
                        z10 = true;
                    }
                    Object[] objArr3 = new Object[1];
                    u(224 - MotionEvent.axisFromString(""), 6 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), objArr3);
                    String intern = ((String) objArr3[0]).intern();
                    bArr = cp.T(z10, i9, i10);
                    str2 = intern;
                }
                if (bArr.length != 0) {
                    f12658g = false;
                    if (j || bArr[0].length == ((i9 * i10) << 2)) {
                        Object[] objArr4 = new Object[1];
                        u(241 - ((Process.getThreadPriority(0) + 20) >> 6), 1 - TextUtils.indexOf("", '0'), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 21346), objArr4);
                        String intern2 = ((String) objArr4[0]).intern();
                        Object[] objArr5 = new Object[1];
                        u(TextUtils.indexOf("", '0', 0) + 244, 3 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                        eoVar.b(intern2, ((String) objArr5[0]).intern());
                        Object[] objArr6 = new Object[1];
                        u((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 244, 8 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) Color.green(0), objArr6);
                        eoVar.b(((String) objArr6[0]).intern(), str2);
                        Object[] objArr7 = new Object[1];
                        u((ViewConfiguration.getWindowTouchSlop() >> 8) + 254, 14 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 19154), objArr7);
                        eoVar.b(((String) objArr7[0]).intern(), bh.e(context2, false));
                        Object[] objArr8 = new Object[1];
                        u((ViewConfiguration.getWindowTouchSlop() >> 8) + 268, TextUtils.indexOf("", '0') + 13, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr8);
                        eoVar.b(((String) objArr8[0]).intern(), str);
                        eo eoVar2 = new eo();
                        Object[] objArr9 = new Object[1];
                        u(ExpandableListView.getPackedPositionChild(0) + 281, 1 - TextUtils.indexOf("", "", 0, 0), (char) Color.blue(0), objArr9);
                        eoVar2.e(((String) objArr9[0]).intern(), Integer.valueOf(i9));
                        Object[] objArr10 = new Object[1];
                        u(281 - (ViewConfiguration.getTapTimeout() >> 16), 1 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), objArr10);
                        eoVar2.e(((String) objArr10[0]).intern(), Integer.valueOf(i10));
                        Object[] objArr11 = new Object[1];
                        u(TextUtils.getOffsetAfter("", 0) + 282, KeyEvent.normalizeMetaState(0) + 2, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 26073), objArr11);
                        eoVar.d(((String) objArr11[0]).intern(), eoVar2);
                        oi.e eVar = new oi.e();
                        og ogVar = oi.f12240d;
                        if (ogVar == null) {
                            throw new NullPointerException("type == null");
                        } else if (ogVar.f12228b.equals("multipart")) {
                            eVar.f12255d = ogVar;
                            String c9 = new ec().d().e().c((ej) eoVar);
                            Object[] objArr12 = new Object[1];
                            u(284 - (ViewConfiguration.getFadingEdgeLength() >> 16), 9 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (49663 - Color.red(0)), objArr12);
                            eVar.b(oi.c.e(((String) objArr12[0]).intern(), (String) null, om.a((og) null, c9)));
                            for (int i11 = 1; i11 <= bArr.length; i11++) {
                                byte[] bArr2 = bArr[i11 - 1];
                                Bitmap createBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr2));
                                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(i11);
                                Object[] objArr13 = new Object[1];
                                u(TextUtils.lastIndexOf("", '0', 0, 0) + 295, 4 - KeyEvent.getDeadChar(0, 0), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), objArr13);
                                sb2.append(((String) objArr13[0]).intern());
                                String obj = sb2.toString();
                                Object[] objArr14 = new Object[1];
                                u(297 - ImageFormat.getBitsPerPixel(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 9, (char) (43174 - (ViewConfiguration.getTouchSlop() >> 8)), objArr14);
                                eVar.b(oi.c.e(str2, obj, om.b(og.a(((String) objArr14[0]).intern()), byteArray)));
                            }
                            of d9 = au.d(context);
                            TextUtils.indexOf("", '0');
                            ViewConfiguration.getLongPressTimeout();
                            ViewConfiguration.getEdgeSlop();
                            Arrays.fill(bArr, (Object) null);
                            try {
                                if (!eVar.f12256e.isEmpty()) {
                                    oi oiVar = new oi(eVar.f12254b, eVar.f12255d, eVar.f12256e);
                                    Object[] objArr15 = new Object[1];
                                    u(View.resolveSizeAndState(0, 0, 0) + 307, View.combineMeasuredStates(0, 0) + 52, (char) (26510 - (ViewConfiguration.getTouchSlop() >> 8)), objArr15);
                                    d9.b(C0477g.d(context2, ((String) objArr15[0]).intern(), Boolean.TRUE).e(oiVar).a()).d(new nu() {

                                        /* renamed from: a  reason: collision with root package name */
                                        public static int f12671a;

                                        /* renamed from: d  reason: collision with root package name */
                                        public static int f12672d;

                                        public static int a() {
                                            int i6 = f12672d;
                                            int i9 = i6 % 7349329;
                                            f12672d = i6 + 1;
                                            if (i9 != 0) {
                                                return f12671a;
                                            }
                                            int h5 = h.h();
                                            f12671a = h5;
                                            return h5;
                                        }

                                        public final void b(IOException iOException) {
                                        }

                                        public final void b(oo ooVar) {
                                            C0497q.f12658g = true;
                                            ooVar.a();
                                        }
                                    });
                                    return;
                                }
                                throw new IllegalStateException("Multipart body must have at least one part.");
                            } catch (C0477g.b e10) {
                                e10.printStackTrace();
                            }
                        } else {
                            throw new IllegalArgumentException("multipart != ".concat(String.valueOf(ogVar)));
                        }
                    } else {
                        throw new AssertionError();
                    }
                }
            }
        }
    }

    /* renamed from: com.facetec.sdk.q$b */
    public static class b extends au.e {

        /* renamed from: d  reason: collision with root package name */
        public static int f12681d;

        /* renamed from: e  reason: collision with root package name */
        public static int f12682e;

        /* renamed from: a  reason: collision with root package name */
        private final Context f12683a;

        /* renamed from: g  reason: collision with root package name */
        private final C0489m f12684g;

        public b(Context context, C0489m mVar) {
            this.f12683a = context.getApplicationContext();
            this.f12684g = mVar;
        }

        public final void c(boolean z9) {
            C0489m mVar = this.f12684g;
            int i6 = mVar.f11968f + 1;
            mVar.f11968f = i6;
            if (i6 < 3) {
                C0497q.d(this.f12683a, z9, mVar);
            } else if (!z9) {
                C0497q.b(this.f12683a, mVar);
            }
        }

        public final void e() {
            C0497q.e(this.f12683a);
        }

        public static int c() {
            int i6 = f12682e;
            int i9 = i6 % 5292296;
            f12682e = i6 + 1;
            if (i9 != 0) {
                return f12681d;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f12681d = elapsedRealtime;
            return elapsedRealtime;
        }
    }

    public static void d(Context context, du.d dVar) {
        f12666p = (f12668r + 125) % 128;
        if (!bh.c()) {
            int i6 = f12666p + 65;
            f12668r = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            return;
        }
        eo eoVar = new eo();
        Object[] objArr = new Object[1];
        u(View.MeasureSpec.getMode(0) + 82, View.MeasureSpec.getMode(0) + 14, (char) (ViewConfiguration.getScrollBarSize() >> 8), objArr);
        eoVar.b(((String) objArr[0]).intern(), dVar.f10980q);
        Object[] objArr2 = new Object[1];
        u((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 96, MotionEvent.axisFromString("") + 12, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
        eoVar.b(((String) objArr2[0]).intern(), FaceTecSDK.f9398a.vocalGuidanceCustomization.mode.toString());
        b(context, C0469c.VOCAL_GUIDANCE_STARTED, (ej) eoVar);
    }

    public static /* synthetic */ void b(Context context, C0489m mVar) {
        f12666p = (f12668r + 31) % 128;
        int a3 = ps.f.a();
        int a7 = ft.a();
        b(a3, a7, dy.a.d(), 1364177317, new Object[]{context, mVar}, FaceTecFeedbackCustomization.c(), -1364177314);
        int i6 = f12666p + 65;
        f12668r = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static void b(Context context, C0469c cVar, ej ejVar) {
        int i6 = f12666p + 45;
        f12668r = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        } else if (context == null || !bh.c()) {
            int i9 = f12666p + 63;
            f12668r = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
        } else {
            db.d(new G(cVar, ejVar, context, 8));
        }
    }

    private static String a(dz dzVar) {
        switch (AnonymousClass3.f12673b[dzVar.ordinal()]) {
            case 1:
                Object[] objArr = new Object[1];
                u((ViewConfiguration.getWindowTouchSlop() >> 8) + 112, 6 - Process.getGidForName(""), (char) (ViewConfiguration.getEdgeSlop() >> 16), objArr);
                return ((String) objArr[0]).intern();
            case 2:
                Object[] objArr2 = new Object[1];
                u((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 119, TextUtils.indexOf("", "", 0) + 13, (char) (1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), objArr2);
                String intern = ((String) objArr2[0]).intern();
                f12666p = (f12668r + 113) % 128;
                return intern;
            case 3:
                Object[] objArr3 = new Object[1];
                u(132 - Color.red(0), 13 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) View.getDefaultSize(0, 0), objArr3);
                return ((String) objArr3[0]).intern();
            case 4:
                Object[] objArr4 = new Object[1];
                u(145 - ExpandableListView.getPackedPositionType(0), 14 - TextUtils.lastIndexOf("", '0', 0), (char) (View.resolveSizeAndState(0, 0, 0) + 19453), objArr4);
                return ((String) objArr4[0]).intern();
            case 5:
                Object[] objArr5 = new Object[1];
                u((ViewConfiguration.getLongPressTimeout() >> 16) + 160, 12 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                return ((String) objArr5[0]).intern();
            case 6:
                Object[] objArr6 = new Object[1];
                u((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 172, View.resolveSize(0, 0) + 15, (char) ((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 32622), objArr6);
                return ((String) objArr6[0]).intern();
            default:
                String valueOf = String.valueOf(dzVar);
                int i6 = f12668r + 63;
                f12666p = i6 % 128;
                if (i6 % 2 != 0) {
                    return valueOf;
                }
                throw null;
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        String e9 = ba.e(22, 22);
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        u(502 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 15 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (TextUtils.getOffsetBefore("", 0) + 65331), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(e9);
        String obj = sb.toString();
        int i6 = f12668r + 47;
        f12666p = i6 % 128;
        if (i6 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        String str;
        Context context = objArr[0];
        ArrayList arrayList = objArr[1];
        String str2 = objArr[2];
        C0501s sVar = objArr[3];
        String str3 = objArr[4];
        String str4 = objArr[5];
        boolean booleanValue = objArr[6].booleanValue();
        f12666p = (f12668r + 95) % 128;
        if (!e()) {
            return null;
        }
        Object[] objArr2 = new Object[1];
        u(TextUtils.getTrimmedLength("") + 487, 14 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) Color.alpha(0), objArr2);
        cp.E(((String) objArr2[0]).intern(), 2);
        String x = cp.x(C0473e.c());
        if (x.equals("")) {
            int i6 = f12668r + 43;
            f12666p = i6 % 128;
            if (i6 % 2 == 0) {
                str2.equals("");
                throw null;
            } else if (str2.equals("") && sVar == C0501s.FACE_SCAN) {
                f12668r = (f12666p + 113) % 128;
                return null;
            }
        }
        if (sVar == C0501s.ID_SCAN_ONLY) {
            f12668r = (f12666p + 27) % 128;
            str = str4;
        } else {
            str = str3;
        }
        f12652a = false;
        b(context.getApplicationContext(), false, new C0489m(x, sVar, d((ArrayList<String>) arrayList), str2, ch.f10490c, str, str4, booleanValue));
        return null;
    }

    public static void d(Context context, Throwable th, C0469c cVar, String str, boolean z9, int i6) {
        String str2;
        StringBuilder sb;
        if (th != null) {
            int i9 = f12668r + 81;
            f12666p = i9 % 128;
            if (i9 % 2 != 0) {
                C0493o.d(th);
                f12666p = (f12668r + 63) % 128;
            } else {
                C0493o.d(th);
                throw null;
            }
        }
        if (bh.c()) {
            C0469c cVar2 = z9 ? C0469c.UNEXPECTED_EARLY_EXIT_FACESCAN : C0469c.UNEXPECTED_EARLY_EXIT_IDSCAN;
            if (cVar != cVar2) {
                d(context, cVar, str, th);
            }
            if (z9) {
                try {
                    sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    u((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 359, 21 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1), objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(FaceTecSessionStatus.values()[i6].toString());
                } catch (Exception unused) {
                    if (j) {
                        str2 = "";
                    } else {
                        throw new AssertionError();
                    }
                }
            } else {
                sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                u((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 380, (Process.myPid() >> 22) + 20, (char) (32423 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(FaceTecIDScanStatus.values()[i6].toString());
            }
            str2 = sb.toString();
            StringBuilder b9 = z.e.b(str);
            Object[] objArr3 = new Object[1];
            u(401 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 2 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (TextUtils.indexOf("", '0') + 1), objArr3);
            b9.append(((String) objArr3[0]).intern());
            b9.append(ah.l());
            Object[] objArr4 = new Object[1];
            u(400 - ((Process.getThreadPriority(0) + 20) >> 6), 3 - TextUtils.indexOf("", "", 0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), objArr4);
            b9.append(((String) objArr4[0]).intern());
            b9.append(str2);
            d(context, cVar2, b9.toString(), th);
        }
    }

    public static void a(Context context, e eVar) {
        int i6 = f12668r + 109;
        f12666p = i6 % 128;
        if (i6 % 2 == 0) {
            bh.c();
            throw null;
        } else if (bh.c() && eVar != e.USER_WAS_SUCCESSFUL) {
            int i9 = f12666p;
            f12668r = (i9 + 19) % 128;
            f12668r = (i9 + 25) % 128;
            try {
                Object[] objArr = new Object[1];
                v("蠉㋆铤銚獶ᏹ鋀駨驷퓽앩뛢⢌", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 17, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                v("쉖韛쐥ក氡훓狺먿璘헂耭蜂㬑뤧⼯㤳ܨ?", 17 - (ViewConfiguration.getScrollBarSize() >> 8), objArr2);
                long longValue = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
                C0469c cVar = C0469c.EXIT_SCREEN_TYPE;
                Object[] objArr3 = {f12660i};
                d(context, cVar, (String) b(ft.a(), gd.AnonymousClass30.a(), FaceTecVocalGuidanceCustomization.a(), -1692413467, objArr3, dy.a.d(), 1692413472), (Throwable) null);
                d(context, C0469c.EXIT_SCREEN_ELAPSED_TIME, String.valueOf(((double) (longValue - f12659h)) / 1000.0d), (Throwable) null);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0054, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
        if (com.facetec.sdk.bh.c() == false) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (com.facetec.sdk.bh.c() == false) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        r7 = new java.lang.Object[]{new com.facetec.sdk.s1(r10.getApplicationContext(), r10, r12, r11)};
        b(com.facetec.sdk.qw.AnonymousClass2.e(), com.facetec.sdk.oq.e(), com.facetec.sdk.dy.a.d(), 1717238482, r7, com.facetec.sdk.oq.e(), -1717238482);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void b(android.content.Context r10, boolean r11, com.facetec.sdk.C0489m r12) {
        /*
            r0 = 0
            int r1 = f12666p
            int r1 = r1 + 49
            int r2 = r1 % 128
            f12668r = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0017
            boolean r1 = com.facetec.sdk.bh.c()
            r2 = 25
            int r2 = r2 / r0
            if (r1 != 0) goto L_0x002d
            goto L_0x001d
        L_0x0017:
            boolean r1 = com.facetec.sdk.bh.c()
            if (r1 != 0) goto L_0x002d
        L_0x001d:
            int r10 = f12668r
            int r10 = r10 + 31
            int r11 = r10 % 128
            f12666p = r11
            int r10 = r10 % 2
            if (r10 != 0) goto L_0x002c
            r10 = 86
            int r10 = r10 / r0
        L_0x002c:
            return
        L_0x002d:
            android.content.Context r1 = r10.getApplicationContext()
            com.facetec.sdk.s1 r2 = new com.facetec.sdk.s1
            r2.<init>(r1, r10, r12, r11)
            r10 = 1
            java.lang.Object[] r7 = new java.lang.Object[r10]
            r7[r0] = r2
            int r3 = com.facetec.sdk.qw.AnonymousClass2.e()
            int r4 = com.facetec.sdk.oq.e()
            int r8 = com.facetec.sdk.oq.e()
            int r5 = com.facetec.sdk.dy.a.d()
            r9 = -1717238482(0xffffffff99a5052e, float:-1.7062692E-23)
            r6 = 1717238482(0x665afad2, float:2.5852568E23)
            b((int) r3, (int) r4, (int) r5, (int) r6, (java.lang.Object[]) r7, (int) r8, (int) r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.b(android.content.Context, boolean, com.facetec.sdk.m):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00c9, code lost:
        if (r12 == com.facetec.sdk.C0469c.UNEXPECTED_EARLY_EXIT_IDSCAN) goto L_0x00cb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(android.content.Context r11, com.facetec.sdk.C0469c r12, java.lang.String r13, java.lang.Throwable r14) {
        /*
            int r0 = f12666p
            int r0 = r0 + 87
            int r1 = r0 % 128
            f12668r = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x00fe
            if (r11 == 0) goto L_0x00fd
            boolean r0 = com.facetec.sdk.bh.c()
            if (r0 != 0) goto L_0x0016
            goto L_0x00fd
        L_0x0016:
            com.facetec.sdk.eo r0 = new com.facetec.sdk.eo
            r0.<init>()
            boolean r1 = r11 instanceof android.app.Activity
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x005f
            int r1 = f12668r
            int r1 = r1 + 89
            int r1 = r1 % 128
            f12666p = r1
            r1 = r11
            android.app.Activity r1 = (android.app.Activity) r1
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r4 = r4 >> 8
            int r4 = r4 + 430
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r5 = r5 >> 8
            int r5 = 19 - r5
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r6 = r6 >> 16
            char r6 = (char) r6
            java.lang.Object[] r7 = new java.lang.Object[r2]
            u(r4, r5, r6, r7)
            r4 = r7[r3]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.String r1 = e((android.app.Activity) r1)
            r0.b(r4, r1)
            int r1 = f12668r
            int r1 = r1 + 125
            int r1 = r1 % 128
            f12666p = r1
        L_0x005f:
            r4 = 0
            if (r13 == 0) goto L_0x008e
            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r1 = r1 + 449
            double r6 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r10 = r10 + 15
            r6 = 16818127(0x1009fcf, float:2.3624544E-38)
            int r7 = android.graphics.Color.rgb(r3, r3, r3)
            int r7 = r7 + r6
            char r6 = (char) r7
            java.lang.Object[] r7 = new java.lang.Object[r2]
            u(r1, r10, r6, r7)
            r1 = r7[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.b(r1, r13)
        L_0x008e:
            if (r14 == 0) goto L_0x00bb
            java.lang.String r13 = com.facetec.sdk.C0495p.e(r14)
            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r14 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r14 = 464 - r14
            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r1 = 11 - r1
            int r4 = android.view.KeyEvent.normalizeMetaState(r3)
            int r4 = 31602 - r4
            char r4 = (char) r4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            u(r14, r1, r4, r5)
            r14 = r5[r3]
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r14 = r14.intern()
            r0.b(r14, r13)
        L_0x00bb:
            com.facetec.sdk.c r13 = com.facetec.sdk.C0469c.UNEXPECTED_EARLY_EXIT_FACESCAN
            if (r12 == r13) goto L_0x00cb
            int r13 = f12666p
            int r13 = r13 + 47
            int r13 = r13 % 128
            f12668r = r13
            com.facetec.sdk.c r13 = com.facetec.sdk.C0469c.UNEXPECTED_EARLY_EXIT_IDSCAN
            if (r12 != r13) goto L_0x00fa
        L_0x00cb:
            int r13 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r13 = r13 >> 16
            int r13 = r13 + 475
            java.lang.String r14 = ""
            int r1 = android.text.TextUtils.getTrimmedLength(r14)
            int r1 = r1 + 12
            r4 = 48
            int r14 = android.text.TextUtils.indexOf(r14, r4, r3, r3)
            r4 = 34500(0x86c4, float:4.8345E-41)
            int r4 = r4 - r14
            char r14 = (char) r4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            u(r13, r1, r14, r2)
            r13 = r2[r3]
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r13 = r13.intern()
            java.lang.String r14 = b((android.content.Context) r11)
            r0.b(r13, r14)
        L_0x00fa:
            b((android.content.Context) r11, (com.facetec.sdk.C0469c) r12, (com.facetec.sdk.ej) r0)
        L_0x00fd:
            return
        L_0x00fe:
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.d(android.content.Context, com.facetec.sdk.c, java.lang.String, java.lang.Throwable):void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(C0469c cVar, ej ejVar, Context context) {
        ej ejVar2 = ejVar;
        eo eoVar = new eo();
        Object[] objArr = new Object[1];
        u(241 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 2 - TextUtils.getCapsMode("", 0, 0), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 21346), objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        u(2570 - (Process.myPid() >> 22), Color.red(0) + 2, (char) (TextUtils.indexOf("", '0') + 1), objArr2);
        eoVar.b(intern, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        u((ViewConfiguration.getTapTimeout() >> 16) + 2572, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 9, (char) (10298 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), objArr3);
        eoVar.b(((String) objArr3[0]).intern(), f12653b);
        Object[] objArr4 = new Object[1];
        u(TextUtils.indexOf("", '0', 0, 0) + 2582, 7 - (Process.myPid() >> 22), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr4);
        eoVar.b(((String) objArr4[0]).intern(), UUID.randomUUID().toString());
        Object[] objArr5 = new Object[1];
        u(KeyEvent.keyCodeFromString("") + 2588, AndroidCharacter.getMirror('0') - 29, (char) (34761 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), objArr5);
        eoVar.b(((String) objArr5[0]).intern(), ch.f10490c);
        Object[] objArr6 = new Object[1];
        u(2607 - KeyEvent.keyCodeFromString(""), 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), objArr6);
        eoVar.b(((String) objArr6[0]).intern(), e(cVar));
        Object[] objArr7 = new Object[1];
        u((ViewConfiguration.getScrollDefaultDelay() >> 16) + 2608, 9 - ExpandableListView.getPackedPositionType(0), (char) (5091 - (Process.myTid() >> 22)), objArr7);
        String intern2 = ((String) objArr7[0]).intern();
        f12666p = (f12668r + 95) % 128;
        try {
            Object[] objArr8 = new Object[1];
            v("蠉㋆铤銚獶ᏹ鋀駨驷퓽앩뛢⢌", 16 - ExpandableListView.getPackedPositionGroup(0), objArr8);
            Class<?> cls = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            v("쉖韛쐥ក氡훓狺먿璘헂耭蜂㬑뤧⼯㤳ܨ?", 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr9);
            eoVar.e(intern2, Integer.valueOf((int) (((Long) cls.getMethod((String) objArr9[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000)));
            Object[] objArr10 = new Object[1];
            u((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2617, '9' - AndroidCharacter.getMirror('0'), (char) (KeyEvent.normalizeMetaState(0) + 58907), objArr10);
            String intern3 = ((String) objArr10[0]).intern();
            Object[] objArr11 = new Object[1];
            v("蠉㋆铤銚獶ᏹ鋀駨驷퓽앩뛢⢌", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 15, objArr11);
            Class<?> cls2 = Class.forName((String) objArr11[0]);
            Object[] objArr12 = new Object[1];
            v("쉖韛쐥ក氡훓狺먿璘헂耭蜂㬑뤧⼯㤳ܨ?", TextUtils.getCapsMode("", 0, 0) + 17, objArr12);
            Long l5 = (Long) cls2.getMethod((String) objArr12[0], (Class[]) null).invoke((Object) null, (Object[]) null);
            l5.longValue();
            eoVar.e(intern3, l5);
            if (ejVar2 != null) {
                f12666p = (f12668r + 33) % 128;
                Object[] objArr13 = new Object[1];
                u(2626 - ExpandableListView.getPackedPositionType(0), 4 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), objArr13);
                eoVar.d(((String) objArr13[0]).intern(), ejVar2);
            }
            of d9 = au.d(context);
            Object[] objArr14 = new Object[1];
            u((ViewConfiguration.getEdgeSlop() >> 16) + 2630, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 46, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 65154), objArr14);
            try {
                d9.b(C0477g.d(context, ((String) objArr14[0]).intern(), eoVar, Boolean.FALSE)).d(new nu() {

                    /* renamed from: c  reason: collision with root package name */
                    public static int f12679c;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f12680e;

                    public static int c() {
                        int i6 = f12680e;
                        int i9 = i6 % 8473363;
                        f12680e = i6 + 1;
                        if (i9 != 0) {
                            return f12679c;
                        }
                        int myTid = Process.myTid();
                        f12679c = myTid;
                        return myTid;
                    }

                    public final void b(IOException iOException) {
                    }

                    public final void b(oo ooVar) {
                        ooVar.a();
                    }
                });
                int i6 = f12666p + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                f12668r = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            } catch (C0477g.b e9) {
                e9.printStackTrace();
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void b(df dfVar) {
        int i6 = f12666p;
        int i9 = i6 + 25;
        f12668r = i9 % 128;
        if (i9 % 2 == 0) {
            f12660i = dfVar;
            f12668r = (i6 + 105) % 128;
            try {
                Object[] objArr = new Object[1];
                v("蠉㋆铤銚獶ᏹ鋀駨驷퓽앩뛢⢌", 16 - View.MeasureSpec.getMode(0), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                v("쉖韛쐥ក氡훓狺먿璘헂耭蜂㬑뤧⼯㤳ܨ?", TextUtils.indexOf("", "") + 17, objArr2);
                f12659h = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } else {
            f12660i = dfVar;
            throw null;
        }
    }

    private static String b(Context context) {
        f12666p = (f12668r + HttpStatus.HTTP_SWITCHING_PROTOCOLS) % 128;
        if (!(context instanceof FaceTecSessionActivity)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        u(Color.argb(0, 0, 0, 0) + 2424, 38 - Process.getGidForName(""), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(((bf) context).s());
        Object[] objArr2 = new Object[1];
        u(2462 - TextUtils.indexOf("", '0'), 18 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (50693 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(ap.d() - 1);
        Object[] objArr3 = new Object[1];
        u(2529 - AndroidCharacter.getMirror('0'), (Process.myPid() >> 22) + 3, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 8256), objArr3);
        sb.append(((String) objArr3[0]).intern());
        String obj = sb.toString();
        f12668r = (f12666p + 51) % 128;
        return obj;
    }

    private static String b() {
        int c9 = FaceTecFeedbackCustomization.c();
        int e9 = qw.AnonymousClass2.e();
        int e10 = pe.e();
        return (String) b(c9, e9, gd.AnonymousClass30.a(), 2119981779, new Object[0], e10, -2119981778);
    }

    public static void b(Context context, ArrayList<String> arrayList, String str, C0501s sVar, String str2, String str3, boolean z9) {
        int c9 = FaceTecFeedbackCustomization.c();
        int b9 = ao.AnonymousClass4.b();
        b(c9, b9, ps.f.a(), 1571055529, new Object[]{context, arrayList, str, sVar, str2, str3, Boolean.valueOf(z9)}, FaceTecVocalGuidanceCustomization.a(), -1571055527);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r7 != null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r7 != null) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void d(android.content.Context r7, com.facetec.sdk.C0489m r8) {
        /*
            boolean r0 = j
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x0021
            int r0 = f12666p
            int r0 = r0 + 67
            int r1 = r0 % 128
            f12668r = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0018
            r0 = 89
            int r0 = r0 / r2
            if (r7 == 0) goto L_0x001b
            goto L_0x0021
        L_0x0018:
            if (r7 == 0) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L_0x0021:
            java.lang.Object[] r4 = new java.lang.Object[r2]
            int r0 = com.facetec.sdk.FaceTecFeedbackCustomization.c()
            int r1 = com.facetec.sdk.qw.AnonymousClass2.e()
            int r5 = com.facetec.sdk.pe.e()
            int r2 = com.facetec.sdk.gd.AnonymousClass30.a()
            r6 = -2119981778(0xffffffff81a3a52e, float:-6.0113765E-38)
            r3 = 2119981779(0x7e5c5ad3, float:7.3225436E37)
            java.lang.Object r0 = b((int) r0, (int) r1, (int) r2, (int) r3, (java.lang.Object[]) r4, (int) r5, (int) r6)
            java.lang.String r0 = (java.lang.String) r0
            java.io.File r1 = new java.io.File
            java.io.File r2 = r7.getCacheDir()
            r1.<init>(r2, r0)
            com.facetec.sdk.ec r2 = new com.facetec.sdk.ec     // Catch:{ Exception -> 0x0075 }
            r2.<init>()     // Catch:{ Exception -> 0x0075 }
            com.facetec.sdk.ec r2 = r2.d()     // Catch:{ Exception -> 0x0075 }
            com.facetec.sdk.ea r2 = r2.e()     // Catch:{ Exception -> 0x0075 }
            java.lang.String r8 = r2.c((java.lang.Object) r8)     // Catch:{ Exception -> 0x0075 }
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x0075 }
            byte[] r8 = r8.getBytes(r2)     // Catch:{ Exception -> 0x0075 }
            byte[] r7 = e(r7, r0)     // Catch:{ Exception -> 0x0075 }
            com.facetec.sdk.bi.b(r1, r7, r8)     // Catch:{ Exception -> 0x0075 }
            int r7 = f12668r
            int r7 = r7 + 69
            int r8 = r7 % 128
            f12666p = r8
            int r7 = r7 % 2
            if (r7 == 0) goto L_0x0073
            return
        L_0x0073:
            r7 = 0
            throw r7
        L_0x0075:
            r7 = move-exception
            r7.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.d(android.content.Context, com.facetec.sdk.m):void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) {
        boolean z9;
        int i6 = f12668r + 103;
        f12666p = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        } else if (j || context != null) {
            Context applicationContext = context.getApplicationContext();
            C0489m d9 = d(applicationContext);
            if (d9 != null) {
                int i9 = f12666p + 115;
                f12668r = i9 % 128;
                if (i9 % 2 != 0) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                b(applicationContext, z9, d9);
            }
        } else {
            throw new AssertionError();
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        Context context = objArr[0];
        C0489m mVar = objArr[2];
        boolean booleanValue = objArr[3].booleanValue();
        au.e(context).a(objArr[1], mVar, booleanValue, new b(context, mVar));
        int i6 = f12668r + 119;
        f12666p = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        if (r1 != null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        r4 = r1.length;
        f12668r = (f12666p + 83) % 128;
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r5 >= r4) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
        r6 = r1[r5];
        r7 = r6.getName();
        r11 = new java.lang.Object[1];
        u(android.text.TextUtils.lastIndexOf("", '0') + 502, 15 - (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (android.widget.ExpandableListView.getPackedPositionGroup(0) + 65331), r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0073, code lost:
        if (r7.startsWith(((java.lang.String) r11[0]).intern()) == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0075, code lost:
        f12666p = (f12668r + 19) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007e, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r1 != null) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized com.facetec.sdk.C0489m d(android.content.Context r14) {
        /*
            java.lang.Class<com.facetec.sdk.q> r0 = com.facetec.sdk.C0497q.class
            monitor-enter(r0)
            int r1 = f12668r     // Catch:{ all -> 0x0023 }
            int r1 = r1 + 69
            int r2 = r1 % 128
            f12666p = r2     // Catch:{ all -> 0x0023 }
            int r1 = r1 % 2
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x0026
            java.io.File r1 = r14.getCacheDir()     // Catch:{ all -> 0x0023 }
            java.io.File[] r1 = r1.listFiles()     // Catch:{ all -> 0x0023 }
            r4 = 31
            int r4 = r4 / r2
            if (r1 == 0) goto L_0x001f
            goto L_0x0030
        L_0x001f:
            r6 = r3
            goto L_0x0081
        L_0x0021:
            r14 = move-exception
            throw r14     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r14 = move-exception
            goto L_0x00ac
        L_0x0026:
            java.io.File r1 = r14.getCacheDir()     // Catch:{ all -> 0x0023 }
            java.io.File[] r1 = r1.listFiles()     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x001f
        L_0x0030:
            int r4 = r1.length     // Catch:{ all -> 0x0023 }
            int r5 = f12666p     // Catch:{ all -> 0x0023 }
            int r5 = r5 + 83
            int r5 = r5 % 128
            f12668r = r5     // Catch:{ all -> 0x0023 }
            r5 = 0
        L_0x003a:
            if (r5 >= r4) goto L_0x001f
            r6 = r1[r5]     // Catch:{ all -> 0x0023 }
            java.lang.String r7 = r6.getName()     // Catch:{ all -> 0x0023 }
            java.lang.String r8 = ""
            r9 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r8, r9)     // Catch:{ all -> 0x0023 }
            int r8 = r8 + 502
            double r9 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)     // Catch:{ all -> 0x0023 }
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = 15 - r13
            r10 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x0023 }
            r11 = 65331(0xff33, float:9.1548E-41)
            int r10 = r10 + r11
            char r10 = (char) r10     // Catch:{ all -> 0x0023 }
            r11 = 1
            java.lang.Object[] r11 = new java.lang.Object[r11]     // Catch:{ all -> 0x0023 }
            u(r8, r9, r10, r11)     // Catch:{ all -> 0x0023 }
            r8 = r11[r2]     // Catch:{ all -> 0x0023 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0023 }
            java.lang.String r8 = r8.intern()     // Catch:{ all -> 0x0023 }
            boolean r7 = r7.startsWith(r8)     // Catch:{ all -> 0x0023 }
            if (r7 == 0) goto L_0x007e
            int r1 = f12668r     // Catch:{ all -> 0x0023 }
            int r1 = r1 + 19
            int r1 = r1 % 128
            f12666p = r1     // Catch:{ all -> 0x0023 }
            goto L_0x0081
        L_0x007e:
            int r5 = r5 + 1
            goto L_0x003a
        L_0x0081:
            if (r6 == 0) goto L_0x00aa
            int r1 = f12668r     // Catch:{ all -> 0x0023 }
            int r1 = r1 + 89
            int r1 = r1 % 128
            f12666p = r1     // Catch:{ all -> 0x0023 }
            java.lang.String r1 = r6.getName()     // Catch:{ Exception -> 0x00a1 }
            byte[] r14 = e(r14, r1)     // Catch:{ Exception -> 0x00a1 }
            byte[] r14 = com.facetec.sdk.bi.d(r6, r14)     // Catch:{ Exception -> 0x00a1 }
            com.facetec.sdk.m r3 = com.facetec.sdk.C0489m.a(r14)     // Catch:{ Exception -> 0x00a1 }
        L_0x009b:
            r6.delete()     // Catch:{ all -> 0x0023 }
            goto L_0x00aa
        L_0x009f:
            r14 = move-exception
            goto L_0x00a6
        L_0x00a1:
            r14 = move-exception
            r14.printStackTrace()     // Catch:{ all -> 0x009f }
            goto L_0x009b
        L_0x00a6:
            r6.delete()     // Catch:{ all -> 0x0023 }
            throw r14     // Catch:{ all -> 0x0023 }
        L_0x00aa:
            monitor-exit(r0)
            return r3
        L_0x00ac:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.d(android.content.Context):com.facetec.sdk.m");
    }

    public static void a() {
        f12662l = 53192;
        f12661k = 6416;
        f12665o = 11583;
        f12670t = 55624;
    }

    private static void a(Runnable runnable) {
        int e9 = qw.AnonymousClass2.e();
        int e10 = oq.e();
        b(e9, e10, dy.a.d(), 1717238482, new Object[]{runnable}, oq.e(), -1717238482);
    }

    private static void a(Context context, C0489m mVar) {
        int a3 = ps.f.a();
        int a7 = ft.a();
        b(a3, a7, dy.a.d(), 1364177317, new Object[]{context, mVar}, FaceTecFeedbackCustomization.c(), -1364177314);
    }

    public static void e(Context context, String str, int i6) {
        f12666p = (f12668r + 99) % 128;
        if (bh.c()) {
            eo eoVar = new eo();
            Object[] objArr = new Object[1];
            u((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 403, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (char) (TextUtils.indexOf("", "", 0) + 3543), objArr);
            eoVar.b(((String) objArr[0]).intern(), str);
            Object[] objArr2 = new Object[1];
            u(405 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), 13 - Color.red(0), (char) View.combineMeasuredStates(0, 0), objArr2);
            eoVar.e(((String) objArr2[0]).intern(), 300);
            Object[] objArr3 = new Object[1];
            u(418 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), 13 - Color.red(0), (char) Color.red(0), objArr3);
            eoVar.e(((String) objArr3[0]).intern(), Integer.valueOf(i6));
            b(context, C0469c.DIAGNOSTIC_WAIT_TIME, (ej) eoVar);
            f12666p = (f12668r + 55) % 128;
        }
    }

    public static void e(Context context, C0469c cVar, cu.e eVar) {
        f12666p = (f12668r + 77) % 128;
        if (bh.c()) {
            d(context, cVar, String.valueOf(eVar), (Throwable) null);
            int i6 = f12666p + 103;
            f12668r = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }
    }

    public static void e(Context context) {
        f12668r = (f12666p + 113) % 128;
        if (!bh.c()) {
            int i6 = f12668r + 9;
            f12666p = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
            return;
        }
        db.e(new L(context, 12));
    }

    private static ArrayList<String> d(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            f12666p = (f12668r + 57) % 128;
            arrayList2.add(cd.a(it.next()));
            f12666p = (f12668r + 115) % 128;
        }
        return arrayList2;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        final Runnable runnable = objArr[0];
        AnonymousClass4 r02 = new Thread() {

            /* renamed from: b  reason: collision with root package name */
            public static int f12676b;

            /* renamed from: e  reason: collision with root package name */
            public static int f12677e;

            public static int d() {
                int i6 = f12676b;
                int i9 = i6 % 6103518;
                f12676b = i6 + 1;
                if (i9 != 0) {
                    return f12677e;
                }
                int i10 = (int) Runtime.getRuntime().totalMemory();
                f12677e = i10;
                return i10;
            }

            public final void run() {
                setPriority(1);
                Process.setThreadPriority(19);
                runnable.run();
            }
        };
        r02.setPriority(1);
        r02.start();
        int i6 = f12666p + 45;
        f12668r = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        df dfVar = objArr[0];
        f12666p = (f12668r + 91) % 128;
        switch (AnonymousClass3.f12674c[dfVar.ordinal()]) {
            case 1:
                Object[] objArr2 = new Object[1];
                u(Gravity.getAbsoluteGravity(0, 0) + 539, MotionEvent.axisFromString("") + 17, (char) (40493 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), objArr2);
                return ((String) objArr2[0]).intern();
            case 2:
                Object[] objArr3 = new Object[1];
                u(Gravity.getAbsoluteGravity(0, 0) + 555, 23 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (12374 - TextUtils.getOffsetAfter("", 0)), objArr3);
                return ((String) objArr3[0]).intern();
            case 3:
                Object[] objArr4 = new Object[1];
                u(578 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), AndroidCharacter.getMirror('0') - '\"', (char) (ViewConfiguration.getFadingEdgeLength() >> 16), objArr4);
                return ((String) objArr4[0]).intern();
            case 4:
                Object[] objArr5 = new Object[1];
                u((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 592, 17 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (47131 - TextUtils.indexOf("", '0', 0, 0)), objArr5);
                return ((String) objArr5[0]).intern();
            case 5:
                Object[] objArr6 = new Object[1];
                u((Process.myTid() >> 22) + 608, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 14, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 15648), objArr6);
                String intern = ((String) objArr6[0]).intern();
                f12668r = (f12666p + 75) % 128;
                return intern;
            case 6:
                Object[] objArr7 = new Object[1];
                u(623 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 13 - ExpandableListView.getPackedPositionType(0), (char) (15544 - Color.argb(0, 0, 0, 0)), objArr7);
                return ((String) objArr7[0]).intern();
            case 7:
                Object[] objArr8 = new Object[1];
                u((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 635, (ViewConfiguration.getWindowTouchSlop() >> 8) + 12, (char) Color.red(0), objArr8);
                return ((String) objArr8[0]).intern();
            case 8:
                Object[] objArr9 = new Object[1];
                u(648 - TextUtils.getCapsMode("", 0, 0), TextUtils.getCapsMode("", 0, 0) + 11, (char) (23771 - (ViewConfiguration.getJumpTapTimeout() >> 16)), objArr9);
                return ((String) objArr9[0]).intern();
            case 9:
                Object[] objArr10 = new Object[1];
                u(660 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (Color.rgb(0, 0, 0) + 16841403), objArr10);
                String intern2 = ((String) objArr10[0]).intern();
                f12666p = (f12668r + 69) % 128;
                return intern2;
            case 10:
                Object[] objArr11 = new Object[1];
                u(667 - TextUtils.getTrimmedLength(""), 9 - Color.blue(0), (char) (ExpandableListView.getPackedPositionChild(0) + 1), objArr11);
                String intern3 = ((String) objArr11[0]).intern();
                int i6 = f12666p + 65;
                f12668r = i6 % 128;
                if (i6 % 2 == 0) {
                    return intern3;
                }
                throw null;
            case 11:
                Object[] objArr12 = new Object[1];
                u(View.resolveSize(0, 0) + 676, KeyEvent.keyCodeFromString("") + 14, (char) (37586 - KeyEvent.normalizeMetaState(0)), objArr12);
                String intern4 = ((String) objArr12[0]).intern();
                int i9 = f12666p + 5;
                f12668r = i9 % 128;
                if (i9 % 2 == 0) {
                    return intern4;
                }
                throw null;
            case 12:
                Object[] objArr13 = new Object[1];
                u((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 689, TextUtils.indexOf("", "", 0) + 16, (char) Color.alpha(0), objArr13);
                return ((String) objArr13[0]).intern();
            case 13:
                Object[] objArr14 = new Object[1];
                u(View.combineMeasuredStates(0, 0) + 706, TextUtils.indexOf("", "") + 22, (char) KeyEvent.keyCodeFromString(""), objArr14);
                return ((String) objArr14[0]).intern();
            default:
                return String.valueOf(dfVar);
        }
    }

    public static boolean e() {
        f12668r = (f12666p + 23) % 128;
        boolean d9 = C0473e.d();
        int i6 = f12668r + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        f12666p = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 99 / 0;
        }
        return d9;
    }

    private static byte[] e(Context context, String str) {
        byte[] c9 = C0473e.c(context);
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        u(515 - Process.getGidForName(""), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 23, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 63939), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(str);
        byte[] d9 = bk.d(c9, sb.toString());
        int i6 = f12666p + 49;
        f12668r = i6 % 128;
        if (i6 % 2 == 0) {
            return d9;
        }
        throw null;
    }

    private static String e(C0469c cVar) {
        switch (AnonymousClass3.f12675e[cVar.ordinal()]) {
            case 1:
                Object[] objArr = new Object[1];
                u(794 - Drawable.resolveOpacity(0, 0), TextUtils.getOffsetBefore("", 0) + 22, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), objArr);
                return ((String) objArr[0]).intern();
            case 2:
                Object[] objArr2 = new Object[1];
                u((ViewConfiguration.getPressedStateDuration() >> 16) + 924, 20 - View.combineMeasuredStates(0, 0), (char) (60863 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), objArr2);
                return ((String) objArr2[0]).intern();
            case 3:
                Object[] objArr3 = new Object[1];
                u(KeyEvent.keyCodeFromString("") + 876, KeyEvent.keyCodeFromString("") + 29, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), objArr3);
                return ((String) objArr3[0]).intern();
            case 4:
                Object[] objArr4 = new Object[1];
                u(View.MeasureSpec.getSize(0) + 944, 27 - Drawable.resolveOpacity(0, 0), (char) KeyEvent.keyCodeFromString(""), objArr4);
                return ((String) objArr4[0]).intern();
            case 5:
                Object[] objArr5 = new Object[1];
                u(905 - View.MeasureSpec.getMode(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (31577 - View.MeasureSpec.getMode(0)), objArr5);
                return ((String) objArr5[0]).intern();
            case 6:
                Object[] objArr6 = new Object[1];
                u(727 - MotionEvent.axisFromString(""), (Process.myPid() >> 22) + 16, (char) (45729 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), objArr6);
                return ((String) objArr6[0]).intern();
            case 7:
                Object[] objArr7 = new Object[1];
                u(744 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 28 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 34202), objArr7);
                return ((String) objArr7[0]).intern();
            case 8:
                Object[] objArr8 = new Object[1];
                u(MotionEvent.axisFromString("") + 773, TextUtils.lastIndexOf("", '0') + 23, (char) (44757 - AndroidCharacter.getMirror('0')), objArr8);
                return ((String) objArr8[0]).intern();
            case 9:
                Object[] objArr9 = new Object[1];
                u(816 - TextUtils.indexOf("", ""), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32, (char) (Process.getGidForName("") + 1), objArr9);
                return ((String) objArr9[0]).intern();
            case 10:
                Object[] objArr10 = new Object[1];
                u(848 - MotionEvent.axisFromString(""), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 26, (char) (60733 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), objArr10);
                return ((String) objArr10[0]).intern();
            case 11:
                Object[] objArr11 = new Object[1];
                u(Color.rgb(0, 0, 0) + 16778187, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1), objArr11);
                return ((String) objArr11[0]).intern();
            case 12:
                Object[] objArr12 = new Object[1];
                u(983 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 13, (char) (55411 - Color.red(0)), objArr12);
                return ((String) objArr12[0]).intern();
            case 13:
                Object[] objArr13 = new Object[1];
                u((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 995, 11 - TextUtils.getOffsetBefore("", 0), (char) (TextUtils.lastIndexOf("", '0') + 17888), objArr13);
                return ((String) objArr13[0]).intern();
            case 14:
                Object[] objArr14 = new Object[1];
                u((KeyEvent.getMaxKeyCode() >> 16) + 1007, 20 - KeyEvent.keyCodeFromString(""), (char) Gravity.getAbsoluteGravity(0, 0), objArr14);
                return ((String) objArr14[0]).intern();
            case 15:
                Object[] objArr15 = new Object[1];
                u((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1027, 17 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (TextUtils.indexOf("", '0', 0) + 42453), objArr15);
                return ((String) objArr15[0]).intern();
            case 16:
                Object[] objArr16 = new Object[1];
                u((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1044, 11 - Color.alpha(0), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr16);
                return ((String) objArr16[0]).intern();
            case 17:
                Object[] objArr17 = new Object[1];
                u(1056 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0) + 9, (char) View.combineMeasuredStates(0, 0), objArr17);
                return ((String) objArr17[0]).intern();
            case 18:
                Object[] objArr18 = new Object[1];
                u(1063 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf("", "", 0, 0) + 18, (char) (TextUtils.getCapsMode("", 0, 0) + 17390), objArr18);
                return ((String) objArr18[0]).intern();
            case 19:
                Object[] objArr19 = new Object[1];
                u((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1081, TextUtils.lastIndexOf("", '0') + 20, (char) (9023 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), objArr19);
                return ((String) objArr19[0]).intern();
            case 20:
                Object[] objArr20 = new Object[1];
                u(1100 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 20 - TextUtils.lastIndexOf("", '0', 0), (char) (44085 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), objArr20);
                return ((String) objArr20[0]).intern();
            case 21:
                Object[] objArr21 = new Object[1];
                u(Color.red(0) + 1121, 14 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr21);
                String intern = ((String) objArr21[0]).intern();
                int i6 = f12668r + 111;
                f12666p = i6 % 128;
                if (i6 % 2 == 0) {
                    int i9 = 73 / 0;
                }
                return intern;
            case 22:
                Object[] objArr22 = new Object[1];
                u(1136 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 13 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (Process.myPid() >> 22), objArr22);
                return ((String) objArr22[0]).intern();
            case 23:
                Object[] objArr23 = new Object[1];
                u(1150 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 20, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), objArr23);
                return ((String) objArr23[0]).intern();
            case 24:
                Object[] objArr24 = new Object[1];
                u(1171 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), View.MeasureSpec.getSize(0) + 27, (char) (55373 - (ViewConfiguration.getPressedStateDuration() >> 16)), objArr24);
                return ((String) objArr24[0]).intern();
            case 25:
                Object[] objArr25 = new Object[1];
                u((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 1196, 28 - TextUtils.indexOf("", "", 0), (char) ((Process.myPid() >> 22) + 13940), objArr25);
                return ((String) objArr25[0]).intern();
            case 26:
                Object[] objArr26 = new Object[1];
                u((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 1225, 4 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (MotionEvent.axisFromString("") + 7352), objArr26);
                return ((String) objArr26[0]).intern();
            case 27:
                Object[] objArr27 = new Object[1];
                u(1229 - Color.argb(0, 0, 0, 0), View.resolveSizeAndState(0, 0, 0) + 3, (char) (22404 - (Process.myTid() >> 22)), objArr27);
                return ((String) objArr27[0]).intern();
            case 28:
                Object[] objArr28 = new Object[1];
                u(MotionEvent.axisFromString("") + 1233, 5 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 29388), objArr28);
                return ((String) objArr28[0]).intern();
            case 29:
                Object[] objArr29 = new Object[1];
                u(View.MeasureSpec.getSize(0) + 1237, (Process.myPid() >> 22) + 3, (char) (15907 - (ViewConfiguration.getEdgeSlop() >> 16)), objArr29);
                return ((String) objArr29[0]).intern();
            case 30:
                Object[] objArr30 = new Object[1];
                u(1240 - (ViewConfiguration.getEdgeSlop() >> 16), 3 - Color.green(0), (char) ExpandableListView.getPackedPositionType(0), objArr30);
                return ((String) objArr30[0]).intern();
            case 31:
                Object[] objArr31 = new Object[1];
                u(TextUtils.lastIndexOf("", '0', 0, 0) + 1244, View.combineMeasuredStates(0, 0) + 3, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 34733), objArr31);
                return ((String) objArr31[0]).intern();
            case 32:
                Object[] objArr32 = new Object[1];
                u((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1246, 7 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr32);
                return ((String) objArr32[0]).intern();
            case 33:
                Object[] objArr33 = new Object[1];
                u(Color.argb(0, 0, 0, 0) + 1254, TextUtils.indexOf("", "", 0, 0) + 21, (char) (11510 - (Process.myTid() >> 22)), objArr33);
                return ((String) objArr33[0]).intern();
            case 34:
                Object[] objArr34 = new Object[1];
                u(1276 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 3, (char) Color.alpha(0), objArr34);
                return ((String) objArr34[0]).intern();
            case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                Object[] objArr35 = new Object[1];
                u(View.resolveSize(0, 0) + 1278, (ViewConfiguration.getLongPressTimeout() >> 16) + 3, (char) Color.alpha(0), objArr35);
                return ((String) objArr35[0]).intern();
            case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                Object[] objArr36 = new Object[1];
                u(1280 - TextUtils.lastIndexOf("", '0', 0), 3 - TextUtils.getCapsMode("", 0, 0), (char) (Color.rgb(0, 0, 0) + 16777456), objArr36);
                return ((String) objArr36[0]).intern();
            case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                Object[] objArr37 = new Object[1];
                u(1284 - Gravity.getAbsoluteGravity(0, 0), 34 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 12135), objArr37);
                return ((String) objArr37[0]).intern();
            case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                Object[] objArr38 = new Object[1];
                u((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 1317, 32 - TextUtils.getCapsMode("", 0, 0), (char) (-16757652 - Color.rgb(0, 0, 0)), objArr38);
                return ((String) objArr38[0]).intern();
            case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                Object[] objArr39 = new Object[1];
                u(View.MeasureSpec.getSize(0) + 1350, 26 - KeyEvent.keyCodeFromString(""), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), objArr39);
                return ((String) objArr39[0]).intern();
            case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                Object[] objArr40 = new Object[1];
                u(1376 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), Process.getGidForName("") + 29, (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10751), objArr40);
                return ((String) objArr40[0]).intern();
            case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                Object[] objArr41 = new Object[1];
                u((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1404, 34 - TextUtils.indexOf("", "", 0, 0), (char) TextUtils.getTrimmedLength(""), objArr41);
                return ((String) objArr41[0]).intern();
            case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                Object[] objArr42 = new Object[1];
                u((ViewConfiguration.getScrollBarSize() >> 8) + 1438, ((Process.getThreadPriority(0) + 20) >> 6) + 16, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr42);
                return ((String) objArr42[0]).intern();
            case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                Object[] objArr43 = new Object[1];
                u(Color.alpha(0) + 1454, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 30, (char) (34707 - ExpandableListView.getPackedPositionGroup(0)), objArr43);
                String intern2 = ((String) objArr43[0]).intern();
                f12666p = (f12668r + 31) % 128;
                return intern2;
            case 44:
                Object[] objArr44 = new Object[1];
                u(-16775732 - Color.rgb(0, 0, 0), 23 - TextUtils.lastIndexOf("", '0', 0), (char) KeyEvent.keyCodeFromString(""), objArr44);
                return ((String) objArr44[0]).intern();
            case 45:
                Object[] objArr45 = new Object[1];
                u(1508 - (ViewConfiguration.getFadingEdgeLength() >> 16), 33 - KeyEvent.keyCodeFromString(""), (char) (-1 - TextUtils.lastIndexOf("", '0', 0, 0)), objArr45);
                return ((String) objArr45[0]).intern();
            case 46:
                Object[] objArr46 = new Object[1];
                u(1541 - View.getDefaultSize(0, 0), ExpandableListView.getPackedPositionType(0) + 32, (char) (View.combineMeasuredStates(0, 0) + 53672), objArr46);
                return ((String) objArr46[0]).intern();
            case 47:
                Object[] objArr47 = new Object[1];
                u((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 1573, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 32, (char) (TextUtils.indexOf("", '0', 0) + 1), objArr47);
                return ((String) objArr47[0]).intern();
            case 48:
                Object[] objArr48 = new Object[1];
                u(1606 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 28 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), objArr48);
                return ((String) objArr48[0]).intern();
            case 49:
                Object[] objArr49 = new Object[1];
                u((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 1631, 17 - View.MeasureSpec.getMode(0), (char) (-16777216 - Color.rgb(0, 0, 0)), objArr49);
                return ((String) objArr49[0]).intern();
            case 50:
                Object[] objArr50 = new Object[1];
                u(1649 - TextUtils.getOffsetBefore("", 0), MotionEvent.axisFromString("") + 16, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), objArr50);
                return ((String) objArr50[0]).intern();
            case 51:
                Object[] objArr51 = new Object[1];
                u(1664 - (ViewConfiguration.getFadingEdgeLength() >> 16), 27 - TextUtils.indexOf("", "", 0), (char) (KeyEvent.getMaxKeyCode() >> 16), objArr51);
                return ((String) objArr51[0]).intern();
            case 52:
                Object[] objArr52 = new Object[1];
                u(1691 - (ViewConfiguration.getKeyRepeatDelay() >> 16), View.resolveSizeAndState(0, 0, 0) + 30, (char) KeyEvent.getDeadChar(0, 0), objArr52);
                return ((String) objArr52[0]).intern();
            case 53:
                Object[] objArr53 = new Object[1];
                u(1721 - KeyEvent.normalizeMetaState(0), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 28, (char) (20720 - TextUtils.lastIndexOf("", '0')), objArr53);
                return ((String) objArr53[0]).intern();
            case 54:
                Object[] objArr54 = new Object[1];
                u(1750 - Gravity.getAbsoluteGravity(0, 0), Color.rgb(0, 0, 0) + 16777255, (char) (TextUtils.indexOf("", '0') + 1), objArr54);
                return ((String) objArr54[0]).intern();
            case 55:
                Object[] objArr55 = new Object[1];
                u(View.MeasureSpec.makeMeasureSpec(0, 0) + 1789, TextUtils.indexOf("", "", 0) + 48, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), objArr55);
                return ((String) objArr55[0]).intern();
            case 56:
                Object[] objArr56 = new Object[1];
                u(1837 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), ImageFormat.getBitsPerPixel(0) + 17, (char) (TextUtils.indexOf("", '0') + 1), objArr56);
                return ((String) objArr56[0]).intern();
            case 57:
                Object[] objArr57 = new Object[1];
                u(1901 - AndroidCharacter.getMirror('0'), Color.rgb(0, 0, 0) + 16777232, (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), objArr57);
                return ((String) objArr57[0]).intern();
            case 58:
                Object[] objArr58 = new Object[1];
                u(1869 - TextUtils.getCapsMode("", 0, 0), TextUtils.indexOf("", "", 0, 0) + 29, (char) View.MeasureSpec.makeMeasureSpec(0, 0), objArr58);
                return ((String) objArr58[0]).intern();
            case 59:
                Object[] objArr59 = new Object[1];
                u((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1898, View.combineMeasuredStates(0, 0) + 33, (char) (ViewConfiguration.getTouchSlop() >> 8), objArr59);
                return ((String) objArr59[0]).intern();
            case 60:
                Object[] objArr60 = new Object[1];
                u((ViewConfiguration.getTapTimeout() >> 16) + 1931, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 23, (char) (53293 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), objArr60);
                return ((String) objArr60[0]).intern();
            case 61:
                Object[] objArr61 = new Object[1];
                u(AndroidCharacter.getMirror('0') + 1906, 22 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) Color.alpha(0), objArr61);
                return ((String) objArr61[0]).intern();
            case 62:
                Object[] objArr62 = new Object[1];
                u(1975 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), TextUtils.indexOf("", "", 0, 0) + 21, (char) (976 - (KeyEvent.getMaxKeyCode() >> 16)), objArr62);
                return ((String) objArr62[0]).intern();
            case 63:
                Object[] objArr63 = new Object[1];
                u((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1996, 27 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), objArr63);
                return ((String) objArr63[0]).intern();
            case 64:
                Object[] objArr64 = new Object[1];
                u(TextUtils.getOffsetBefore("", 0) + 2023, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, (char) (63525 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), objArr64);
                return ((String) objArr64[0]).intern();
            case 65:
                Object[] objArr65 = new Object[1];
                u((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 2047, 26 - View.combineMeasuredStates(0, 0), (char) (-16777216 - Color.rgb(0, 0, 0)), objArr65);
                return ((String) objArr65[0]).intern();
            case 66:
                Object[] objArr66 = new Object[1];
                u(2073 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 21 - KeyEvent.getDeadChar(0, 0), (char) (42532 - Color.argb(0, 0, 0, 0)), objArr66);
                return ((String) objArr66[0]).intern();
            case 67:
                Object[] objArr67 = new Object[1];
                u((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2093, View.resolveSize(0, 0) + 26, (char) KeyEvent.normalizeMetaState(0), objArr67);
                return ((String) objArr67[0]).intern();
            case 68:
                Object[] objArr68 = new Object[1];
                u(TextUtils.indexOf("", "", 0) + 2120, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33, (char) Color.argb(0, 0, 0, 0), objArr68);
                return ((String) objArr68[0]).intern();
            case 69:
                Object[] objArr69 = new Object[1];
                u(2153 - View.resolveSize(0, 0), TextUtils.getTrimmedLength("") + 25, (char) TextUtils.getOffsetBefore("", 0), objArr69);
                return ((String) objArr69[0]).intern();
            case 70:
                Object[] objArr70 = new Object[1];
                u(Process.getGidForName("") + 2179, View.resolveSize(0, 0) + 28, (char) View.MeasureSpec.getSize(0), objArr70);
                return ((String) objArr70[0]).intern();
            case 71:
                Object[] objArr71 = new Object[1];
                u(TextUtils.getOffsetBefore("", 0) + 2206, 29 - (ViewConfiguration.getScrollBarSize() >> 8), (char) Color.alpha(0), objArr71);
                return ((String) objArr71[0]).intern();
            case 72:
                Object[] objArr72 = new Object[1];
                u(-16774981 - Color.rgb(0, 0, 0), 27 - MotionEvent.axisFromString(""), (char) Drawable.resolveOpacity(0, 0), objArr72);
                return ((String) objArr72[0]).intern();
            case 73:
                Object[] objArr73 = new Object[1];
                u(Color.alpha(0) + 2263, 16 - Color.green(0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 6165), objArr73);
                return ((String) objArr73[0]).intern();
            case 74:
                Object[] objArr74 = new Object[1];
                u(2279 - Drawable.resolveOpacity(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) + 19, (char) (14920 - Process.getGidForName("")), objArr74);
                return ((String) objArr74[0]).intern();
            case 75:
                Object[] objArr75 = new Object[1];
                u((ViewConfiguration.getFadingEdgeLength() >> 16) + 2298, 'B' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getScrollBarSize() >> 8), objArr75);
                return ((String) objArr75[0]).intern();
            case 76:
                Object[] objArr76 = new Object[1];
                u(2316 - Gravity.getAbsoluteGravity(0, 0), 31 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (-1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))), objArr76);
                return ((String) objArr76[0]).intern();
            case 77:
                Object[] objArr77 = new Object[1];
                u(2346 - TextUtils.lastIndexOf("", '0', 0), View.MeasureSpec.getMode(0) + 38, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), objArr77);
                return ((String) objArr77[0]).intern();
            case 78:
                Object[] objArr78 = new Object[1];
                u(2384 - ImageFormat.getBitsPerPixel(0), TextUtils.indexOf("", "") + 39, (char) (Color.red(0) + 43385), objArr78);
                return ((String) objArr78[0]).intern();
            default:
                return String.valueOf(cVar);
        }
    }

    public static void d() {
        char[] cArr = new char[2676];
        ByteBuffer.wrap("¶dÁ\u0005»Y¥ÑÛ\u0015Àiá­÷áú%\ny\u0007½\u0014ñ?5\u001c\t'ME_År\u0019fã,ØÕþPú\fôÈï¾@<ø¥´¸pK,Pès¤x`z\\p\u0018\u001dÔ\u0019¶dÁ\u0005»Y¥ÑÛ\u0015Àiá­÷áæ%\u0012y\u0010½\u0007ñ95%°W®Ç\u0003_×Å\u0013óoò«ÆçÔ##-»1kíP\u0012\u001c\u0002Ø 4@(\f_ÈQ´}pd<qø¶qÁ\u0005°Y¶ÑÔ\u0015Êiã­õáþ%\u0017y\u001d½\b¶aÁ\u0005¬Y·¨ÑÎ\u0015ãiÍ­òáï¶fÁ\u0005«Yµ¶WÁ\u0005°Y½±ÑÔ¶KÁ\u0005¿Y¾¯ÑÞ\u0015ãiÐ­ìáÁ%\u001by\u000b¶PÁ\u0005®Y½¨ÑÉ\u0015Ëiç­äáø%\u0011y\u0000ý¼ÆdyNM\u0012JÖX3^:\"0æ\u0005ª2nñ2ýöôºÕ¶WÁ\u0005°Y½±ÑÔ\u0015üiÇ­âáø%\u0007É$ò÷¾æzÞ&ÐâÙ®´jµ\u0016¤ÒZt\u0006YÂfVÛàP¬Lhe4tð2¼\tx\u001f\u0004\u0002À67HÄ\u0014ÁÐÍXûdû ì¨«tô0òý]¹OEF\u0001rÍq\u0018U\u0012\u0011RÝ=.¥7aÖ-Ëéùµ¼q²¶dÁ\u0005°Yµ¶dÁ£\u0005Y¥ÑÛ\u0015ÀiÒ­øáíå\u0012Þà¶k¶kÁ\u0005¹Y·ÑÃ\u0015ÞiÇüºÇIHO{\u0013b×{\u0007_\u001e#\u0007ç.«4oÁ3ê÷Ó¶fÁ\u0005¹Y¼©ÑÉ\u0015ÚiË­õáÃ%\u001a¶u¶jÓ¨èUwLh\u0000gÄ@@\\\\\u00101Ô4¨/l\u001a¶,Á\u0005¹\u001eÍ%=i-­\u001fñ\u00115Oyl½fÁcÑäê\f¦\u0010b >/úr¶\u001br\u000f\u000eMÊhmBÞ\u001eÚ»R­n­*ÍæÐ¢ø~²:ë÷\u001b³\rOC\u000b9Ç4Y_\u0013\u001b^×%.¯=k×'ã¿¿³{¥7óÍÙKô\u0007ðÀ\u0019,X\t\u0014&Ð4ìa¨HdJ w¶DÁ\u0005»Y£ÑÙ\u0015ýiÇ­åáù%\u0017y\u001d½\bñ\t5:\t#MB_Åm\u00192Èãó0¿.{\u001c'!ã\u0004¯~k@\u0017AÓbN[¸\u0007»ÃKw3äÿþ»¶\"ÁÊ»¡¶uÁ\u0005ªY¯Ñ×\u0015Ëiî­ÿáç%\u0017y\u0006¶uÁ\u0005ªY¯Ñ×\u0015Ëiö­ùáþ%\u001fy\u001e¶CÁ\u0005·Y¤¯ÑÎ\u0015×i­Åáþ%\u001fy\u0006½\u0003ñz5\u0007\t,MPE)\u0012]^AxÆi\u0002`N\u001a\u000fö\f25~eºøæÓ\"ÏnúÍ#öðºù~Ï\"Ëæªn®\u0012±Ö0\u000bVG\\hß~\u001blW\u0011Kï.+=g)£Ô¶rÁ\u0005²Y½§ÑÞ\u0015øiÇ­äáù%\u0017y\u001d½\bIEr >´ú¦¾b.àêóãR\u001eÑÚyxBf\u000e\u001fOtS8Mür sdf(^ì\f\u000fT>\u0018+ÜÅDÇ\býÌøðã´xÎ<¼à¹¤°i\u001e(L\u0013º_ªÇ\u0003OÇæ÷ý3ÖÎ» ç,#\"o\u0018«\r=½ÎñÕ5üií­ñá%¾Y£Ñ¹\u0015{IGQÁb\u0005_9q}\u0014±.õ-)%m4 Õ¶dÁ\u0005»Y¥ÑÛ\u0015Àiø­ùáå%\u0013y\u0017½\u0002\u000ex5y½§á%¹iÇ­ÜÑë\u0015äYì\rÁ\u0001\u0005\u0017I#6P°³ü¾8d µìó(êTçôÜÓ\u0018\rD;\"Ì\u001fÈ±+ý&9\u0014e\u0013¡9íg)bUHKÝS\u0019¢E³¶pÁ\u0005«Y¾²Ñï\u0015ÞiÎ­ùáë%\u001aê°ÑIbYf\u0005hÁs2I\u00015\u0018ñ?½%L×w+;2ÿ6£\u001dg\u001c+sïa¶pÁ\u0005«Y¾²Ñõ\u0015íið$£\u001fAS[yËr\u000f}C\u0006\u001bû3?%s5·ÉëÒ/Õ¶pÁ\u0005«Y¾²Ñó\u0015Êiä­óáï%\u001ay\u0010½\u0007ñ95%¶pÁ\u0005«Y¾²Ñû\u0015ÊiÆ­ÿáþ%\u0017y\u001d½\bñ;5\"\t\u0010MS\\Åw\u0019w]q\u0004Å?\"s'·\u0013ë /\u0002ch§|Ûj\u001fXSEË§\u000f¦C3ü\b\nD\u0007\u0015Ü.\u0018>TGNìr(bdA ü8tº°³ÈÀ\u0004Ä@éÊØñ\u0015\u0007Q%­\u001eé.%7a^\u0018À#6o;«)÷\u00123\u0002{»rÇN\u0003^O}¾×¶\u0013§_»§ãö/ükÈ·ÒóÇ¶dÁ\u0005»Y¥ÑÛ\u0015Àiá­÷áæ%\u0012y\u0010½\u0007ñ95%\t\u0001MWFÅr\u0019w]b¶eÁ\u0005Y·§ÑÞ\u0015×ië­ûáØ%\u001by\u0013½\u0002ñ#5\u001d\t*MY]Åp\u0019S]hÔ¼(l· ®äÇ8à|Ã°îôüÈû[Y`¯,¢è°´p<âøë×@Ç\fäÈ'/P>\u001c\u001fØ\"ä\f ole(QôK°^}9·ÅªM¶fÁ\u0005»Y¾©ÑÊ\u0015ËiÐ­Ãáù%\u001by\u0016½ ñ;5-\t'MeIÅ\u0019|]EÔ(l´ «äÝ8ÙÍ?öÀºÐ~ò\"ææúªn\u0012¯Ö¶£^B\u0002{ÆMfNdrh6\nú\u0017[Ô`-,\u0006è\u0002´\fp\u0017<Føpq@E\fWÈ ®P²\u001c¦Øä ålð(Å¶fÁ\u0005»Y¾©ÑÊ\u0015ËiÐ­Ãáù%\u001by\u0016½/ñ\u001e5\u001d\t!MWDÅ]\u0019s]jÔ(lµ ¡¶aÁ\u0005»Y §Ñ\u0015ëiÐ­äáå%\fn\u001fUê\u0019÷ÝëÀEÁ\t¨Í±±u9ýb¡só®ÈLC@d\u001cØ| P\u0003,\u000fè&¤'¶tÁ\u0005¿Y¾ÑÏ\u0015ÇiÆ­÷áä%\u001dy\u0017½5ñ.5/\t0MBOÅz\u0013µ(CdS oüt8st\"°\u001fÌ\u0011\b#D=ÓÜã\u0018ÀTüõ¬ä¶aÁ\u0005»Y §Ñÿ\u0015ÜiÐ­ùáø¶lÁ\u0005Y ´ÑÕ\u0015ÜõÎ~gFe\u001aOÞM&V\r*#î\u000e¢\u0001fô:Øþí²ÂvÉJÏ\u000e½X®­â²&z¾òð6õJðÑÂö\u00065Z+\u0011Ò\u0002\u0016#*\u0019nm¢z\u001aD!·m¾©õ1£}ý¹þÅá\u0001ÊMÚ<Õ\u0002\u0011+]\f\u001e¥\u0007áw-viDµI¶wÁ\u0005¦Y¢£ÑÙ\u0015ÚiÇ­òáÄ%\u000by\u001e½\n¶gÁ\u0005ªY¥ÑÈ\u0015ËiÇ­øáÞ%\u0007y\u0002½\u0003¶gÁ\u0005ªY¥ÑÈ\u0015ËiÇ­øáÏ%\u0012y\u0013½\u0016ñ)5+\t&MbCÅs\u0019wn<UÞ\u0019ÔÝàöEä\tÍ±±u¨9²ý_¡Ke~)yífÑw\u000bY\u0002\u001d0Á+.HÓ\fíðÚ´÷xë\u0006»ê÷ñ3ÏoÈ«Ûç¶#_·×\u0013fOc`Ç{\u0003T?S{:·.ó\u000f/\u0005k\u0006¦ëâþ\u001eØZ×ÒÒ¦ªÔ)Ý/\u0019\ráâÚ\u0002\u000bÄ¬ÿY³Uwz+zM³¸ÿ¬¶nÁ1Ì\n:F$¶dÄÁ\u0005Y ´ÑÕ\u0015Ü¡mí{)luE±Dý-9\rE:\u0005Í\u0004\tøUáóÝØ\u0019Ý%Ða­©é5¶fÁ¶fÁ¶tÁ0¢ÿîè*ÁvÅ²Äþ¾:½F Î¨\nxVgmÞD\u001al&]b8®9ê?6\u0014r\u0002¿øûÚ\u0007æCÐÃË\u0017»S¥Ûç#uú;ÁôãIÊ\u0015ÎÑÏµY¶%«á­£is5lñf½OygEV\u00013Í2;U:\u00119Üõãdà ûìÈ¨¶t¬0¥ü¸¶aÁ\u0005»Y §Ñù\u0015ÏiÒ­âáÿ%\fy\u0017½ ñ;5'\t.MSNÅZ\u0019w]`Ô(l¢¤hèx,Dp_´Xø\u0006<>@3\u000fÈ\u001c\fæPøëØÀ\u001c÷ Üd ¨¹ì0t½¹`ýw\u0001|E\\YÍ5¶aÁ\u0005»Y §Ñù\u0015ÏiÒ­âáÿ%\fy\u0017½ ñ;5'\t.MSNÅ_\u0019f]rÔ(l¢ äß8Þ|Ê°øôïÈá\f\u001d¶kÁ\u0005ªY²ÑÛ\u0015ÜiÖ­×áä%\u001ay\u0000½\tñ35*1ø\n\u000bF\u00109Þ\u0012\u001a>V@MîA*`f}¢¬þ:v²¼½ÊÌ\u0006ÝBìõÚð\u0017\rS<¯\u001fë!'+cB¿HûQ¶kÁ\u0005ªY§ÑÓ\u0015Âiò­ãáè%\u0012y\u001b½\u0005ñ\u00115+\t;MwDÅz\u0019`]iÔ¶kÁ\u0005ªY§ÑÓ\u0015Âiæ­óáü%\u0017y\u0011½\u0003ñ\u00145!\t6Me_Ån\u0019b]iÔ(l² äÐ8Ö|Ô°õôçÈægÃ\\0\u0010+Ô\u0002<L\u000f\u0000{Äj¸\\|[0Pô¥¨³l¡ ä¢ØîPð\u0014ÓÈÙÏA&\u0005#ù.½?q\f5réh­aa[%B¶kÁ\u0005ªY§ÑÓ\u0015Âiæ­óáü%\u0017y\u0011½\u0003ñ\u00115+\t;MdOÅt\u0019w]eÔ(l ¤äÚ8À|É°óôê¶kÁ\u0005ªY§ÑÓ\u0015Âiì­óáþ%\ty\u001d½\u0014ñ15\u000b\t0MDEÅl\u0019S]hÔ(l¿ ®¶kÁ\u0005ªY¯ÑÔ\u0015ÇiÑ­þáË%\u0010y\u0016½\u0014ñ55'\t&¶kÁ¬\u0005»Y·¢ÑØ\u0015ÏiÁ­ýáÙ%\u0016y\u001d½\u0011ñ4¶cÁ\u0005·Y¦¯ÑÕ\u0015ÀiÃ­úáØ%\u001by\u0004½\u000fñ?59\t\u0000MC^Åj\u0019}]hªÔ(l¥ ¹¶DÁ\u0005»Y£ÑÙ\u0015ýiÇ­åáù%\u0017y\u001d½\bñ\u001b5-\t6M_\\Åw\u0019f]µÔ(°l³ ¹äË8ß|ÃæµÝfxUJ\twÍR(E\f96ý\u0014±\buæ)ìíù¡êeÜYÇ\u001d®Ñ­I\rÀDqxC<FðN´<h&¶DÁ\u0005»Y£ÑÙ\u0015ýiÇ­åáù%\u0017y\u001d½\bñ\u001b5-\t6M_\\Åw\u0019f]­Ô(l² ¥äÉ8ô|É°ùôûÈñ\f5@\u0002?Ø<\u001c!P_¶DÁ\u0005»Y£ÑÙ\u0015ýiæ­ÝáË%\u001dy\u0006½\u000fñ,5'\t6MOiÅq\u0019|]rÔ(l ½ä×8Æ|Å°òôÚÈð\f\u001f@\r9Ø7\u001c4P{HèV,s`x§ºû?s»··¶mÁ\u0005°Y´ÑÕ\u0015ÀiÖ­Õáë%\u0013y\u0017½\u0014ñ;5|¶mÁ\u0005°Y´ÑÕ\u0015ÀiÖ­Õáë%\u0013y\u0017½\u0014ñ;5¶aÁ\u0005½Y§ªÑÛ\u0015ÚiÇ­Ðáø%\u0011y\u001c½\u0012ñ\u00195/\t/MSXÅ\u0019A]oÔ(±l¢ «äÌ8Æ¶aÁ\u0005½Y§ªÑÛ\u0015ÚiÇ­Ðáø%\u0011y\u001c½\u0012ñ\u00195/\t/MSXÅ\u0019A]oÔ(§l® ©äÛ8Â|Ò°óôáÈìf]]¿\u0011ªÕM\u0001óÅæ¹È}È1Éõ<©*m\t!\u0017å\u000fÙ\u000bhQg\u0015aÉWP@³¶aÁ\u0005»Y §Ñê\u0015ËiÐ­ûáã%\ry\u0001½\u000fñ55 \t\u0011M^EÅi\u0019|µTÂ_\u0006]ZgeÒ\u0019\u0016\u0017j\u001d®(â\n&ÆzÃ¾Åòï6¬\nÁNÆ¼\u001a¶¶RÁ\u0005Y·µÑÉ\u0015ÇiÍ­øáÙ%\ny\u0013½\u0014ñ.5\u000b\t0MDEÅl\u0019S]hÔ(l¿ ®Nuu¶9¼ý¡e)ÌíèõUÖ\u0019ÊÝ5\u0004E+\t\u0010Í\u001cñ\tµRya=_áE¥Lh¶,¯¶AÁ\u0005»Y §Ñÿ\u0015ØiË­õáþ%\u001by\u0016½%ñ55 \t6MSRÅj\u0019A]qÔ(l¾\u0010`+³g­£ÿ¥;wÿ³äÏÅ\u000bÓGÃ?ß$\u001b#W=\u0018¯\u0003ës'zc_¿R¶QÁ\u0005­Y»©ÑÔ\u0015íiÃ­ûáï%\fy\u0013½%ñ65+\t#MX_Ån\u0019Q]gÔ(l²¶LÁ\u0005·Y¤£Ñû\u0015ÛiÆ­ÿáþ%*y\u0000½\u0007ñ35\"\t\u000fMS^Åv\u0019}]b¨Ô(l£ ¸äÐ8Á|è°ïôâÈî¶QÁ\u0005°Y£ÑÉ\u0015ÛiÎ­âáÈ%\u0012y\u001d½\u0004ñ\u001e5+\t!MYNÅ{\u0019W]tÔ(¶WÁ\u0005¦Y¢£ÑÙ\u0015ÚiÇ­òáË%\u001dy\u0006½\u000fñ,5'\t6MO}Åw\u0019|]bÔ(±l¿ °äÛ¶CÁ\u0005°Y±ÑÛ\u0015ÍiÇ­Åáé%\u001fy\u001c½5ñ/5-\t!MSYÅm\u0019F]gÔ(§l¤ ¸äÑ8À¶NÁ\u0005Y§¥ÑÙ\u0015ËiÑ­åáì%\u000by\u001e½#ñ45<\t-MZFÅs\u0019w]hÔ«(l¤ ¥äÌ®B§Ù¬\u001d¤A¥©Éÿ\r×qÁµîùø=-a\u0016¥\u0002é#-*\u001d·øû÷?òcã§ûë§/S¸¯Û¦\u001fRCXGËV\u000fu3yw\u0010»\u0011¶RÁ\u0005»Y ÑÏ\u0015ÚiÖ­ùáä%.y\u0000½\u0003ñ)5=\t'MR¶CÁ\u0005¬Y½¯ÑÞ\u0015ûiÌ­óáò%\u000ey\u0017½\u0005ñ.5+\t&M~EÅq\u0019y]EÔ(l½ äÌ8À|É°è¶K²Á¹\u0005½Y³¨Ñø\u0015ÏiÁ­ýáÉ%\u001fy\u001f½\u0003ñ(5/\t\u0016MWAÅ{\u0019B]nÔ(l ä÷8à|Ã°éôáÈî\f\u0003@\u001e7Ø=\u001c(\u001f2$ËhÀ¬ÄðÊ4Ñx¼¶À¸\u0004H°fÐf\u0014zXQV oä.(8l\u0002°;ô\u00179ì}ãôÅî\tãMÕ³\u0019]a¥jéw-sqBµRù&¶yÖÁÊ\u0005Y·µÑÉ\u0015ÇiÍ­øáª%7y\u001c½\u0000ñ55n\toM\u001b\nÅV\u0019s]u¹Ô(l¢ ¯äÆ8Æ|õ°íôçÈö\f\u0015@\u0002;Ø6\u001c|P\u001ap&K\u0007ÎÃ·[¡\u0017ÛÓù¯Åkó'àã9¿\u0019{\u001770ó>Ï|\u0012b­á×¶lÁ\u0005²¶yÖÁÊ\u0005Y±²ÑÓ\u0015ØiË­âáó%^y!½\u0012ñ;5:\t'M\u0016cÅp\u0019t]iÚÔÃ(Ïlö £äÍ8ô|Ï°ôôçÈñ\f\u001e@\u00030Ø5\u001c|P\u001a\u001b klp¨TÃ¿0ó!7\nk\u0010¶\"ÖÁ\u0005þYò®ÑÛ\u0015Ýiõ­ÿáä%\u001ay\u001d½\u0011ñ\u001c5!\t!MCYÅ$\u00192¶\"ÁÊ\u0005¸Y §ÑÝ\u0015ÃiÇ­øáþ%DyR¶tÄK¥ªé¡-«qµùç=ÞAß¶gÁ\u0005°Y¦Ñþ1»\nZFQQÞz\u001alV\u00163î\u000e*<f\u0010¢ÒþÈ:Üvú²èåÊ¶\u0006§¶g¥|Òd\u0016XJBQÂ8\u0006 z1P|k'ã«¿½{7ÀóÁÜ¶fÁ\u0005¿Hès\u0000?\u001cû,§#c~/\u0017ë\u0003ASd\u001faÛÒC\u000f·Ë¡÷¡³ÁÜ;ôç¾£çn\u0017*\u0001ÖO5^8\u001aUÆ\u001fRN)\n\"61òÛ¾z³&¿â©®jß\u0016ÅÒçûY\u0015\u0005\u001fÁ\n".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2676);
        f12664n = cArr;
        f12663m = 8501016292918529526L;
    }

    private static String d(df dfVar) {
        Object[] objArr = {dfVar};
        return (String) b(ft.a(), gd.AnonymousClass30.a(), FaceTecVocalGuidanceCustomization.a(), -1692413467, objArr, dy.a.d(), 1692413472);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r15 != null) goto L_0x0017;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0015, code lost:
        if (r15 != null) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String e(android.app.Activity r15) {
        /*
            int r0 = f12668r
            int r0 = r0 + 83
            int r1 = r0 % 128
            f12666p = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r0 = 20
            int r0 = r0 / r2
            if (r15 == 0) goto L_0x01a4
            goto L_0x0017
        L_0x0015:
            if (r15 == 0) goto L_0x01a4
        L_0x0017:
            android.app.Fragment r0 = com.facetec.sdk.ba.e((android.app.Activity) r15)
            r3 = 1
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = r0.getTag()
            goto L_0x004d
        L_0x0023:
            int r0 = android.view.View.getDefaultSize(r2, r2)
            int r0 = r0 + 2484
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r4 = r4 >> 16
            int r4 = 4 - r4
            int r5 = android.os.Process.myPid()
            int r5 = r5 >> 22
            char r5 = (char) r5
            java.lang.Object[] r6 = new java.lang.Object[r3]
            u(r0, r4, r5, r6)
            r0 = r6[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            int r4 = f12666p
            int r4 = r4 + 121
            int r4 = r4 % 128
            f12668r = r4
        L_0x004d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = android.os.Process.myTid()
            int r5 = r5 >> 22
            int r5 = 2488 - r5
            int r6 = android.graphics.Color.alpha(r2)
            int r6 = 39 - r6
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r7 = (byte) r7
            int r7 = -1 - r7
            char r7 = (char) r7
            java.lang.Object[] r8 = new java.lang.Object[r3]
            u(r5, r6, r7, r8)
            r5 = r8[r2]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r4.append(r5)
            boolean r5 = r15.isFinishing()
            r6 = 48
            if (r5 == 0) goto L_0x00a6
            int r5 = android.graphics.Color.blue(r2)
            int r5 = r5 + 2527
            float r7 = android.util.TypedValue.complexToFloat(r2)
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = 4 - r7
            r8 = 44528(0xadf0, float:6.2397E-41)
            int r9 = android.text.TextUtils.indexOf(r1, r6)
            int r9 = r9 + r8
            char r8 = (char) r9
            java.lang.Object[] r9 = new java.lang.Object[r3]
            u(r5, r7, r8, r9)
            r5 = r9[r2]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            goto L_0x00d0
        L_0x00a6:
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r5 = r5 >> 8
            int r5 = 2531 - r5
            int r7 = android.text.TextUtils.getOffsetAfter(r1, r2)
            int r7 = 5 - r7
            int r8 = android.graphics.Color.blue(r2)
            int r8 = r8 + 12967
            char r8 = (char) r8
            java.lang.Object[] r9 = new java.lang.Object[r3]
            u(r5, r7, r8, r9)
            r5 = r9[r2]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            int r7 = f12666p
            int r7 = r7 + 57
            int r7 = r7 % 128
            f12668r = r7
        L_0x00d0:
            r4.append(r5)
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r5 = r5 >> 16
            int r5 = 2536 - r5
            int r7 = android.graphics.Color.green(r2)
            int r7 = 21 - r7
            long r8 = android.os.SystemClock.elapsedRealtime()
            r10 = 0
            r12 = 0
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            int r8 = 1 - r14
            char r8 = (char) r8
            java.lang.Object[] r9 = new java.lang.Object[r3]
            u(r5, r7, r8, r9)
            r5 = r9[r2]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r4.append(r5)
            boolean r15 = r15.hasWindowFocus()
            if (r15 == 0) goto L_0x012b
            r15 = 16779743(0x10009df, float:2.351697E-38)
            int r5 = android.graphics.Color.rgb(r2, r2, r2)
            int r5 = r5 + r15
            int r15 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r15 = r15 >> 16
            int r15 = 4 - r15
            r7 = 44526(0xadee, float:6.2394E-41)
            int r8 = android.text.TextUtils.lastIndexOf(r1, r6)
            int r7 = r7 - r8
            char r7 = (char) r7
            java.lang.Object[] r8 = new java.lang.Object[r3]
            u(r5, r15, r7, r8)
            r15 = r8[r2]
        L_0x0124:
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r15 = r15.intern()
            goto L_0x014a
        L_0x012b:
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r15 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r15 = r15 + 2530
            int r5 = android.text.TextUtils.getOffsetBefore(r1, r2)
            int r5 = r5 + 5
            double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)
            int r9 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            int r7 = 12967 - r9
            char r7 = (char) r7
            java.lang.Object[] r8 = new java.lang.Object[r3]
            u(r15, r5, r7, r8)
            r15 = r8[r2]
            goto L_0x0124
        L_0x014a:
            r4.append(r15)
            int r15 = android.text.TextUtils.indexOf(r1, r1)
            int r15 = r15 + 2557
            int r1 = android.text.TextUtils.lastIndexOf(r1, r6, r2)
            int r1 = r1 + 14
            long r5 = android.os.SystemClock.currentThreadTimeMillis()
            r7 = -1
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r9 = r9 + -1
            char r5 = (char) r9
            java.lang.Object[] r6 = new java.lang.Object[r3]
            u(r15, r1, r5, r6)
            r15 = r6[r2]
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r15 = r15.intern()
            r4.append(r15)
            r4.append(r0)
            double r0 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)
            int r15 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            int r15 = r15 + 2481
            int r0 = android.view.View.getDefaultSize(r2, r2)
            int r0 = r0 + 3
            int r1 = android.os.Process.getThreadPriority(r2)
            int r1 = r1 + 20
            int r1 = r1 >> 6
            int r1 = 8256 - r1
            char r1 = (char) r1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            u(r15, r0, r1, r3)
            r15 = r3[r2]
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r15 = r15.intern()
            r4.append(r15)
            java.lang.String r1 = r4.toString()
        L_0x01a4:
            int r15 = f12668r
            int r15 = r15 + 41
            int r15 = r15 % 128
            f12666p = r15
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0497q.e(android.app.Activity):java.lang.String");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(Context context, Context context2, C0489m mVar, boolean z9) {
        int c9 = gd.AnonymousClass5.c();
        int c10 = FaceTecFeedbackCustomization.c();
        b(c9, c10, ao.AnonymousClass4.b(), 151013023, new Object[]{context, context2, mVar, Boolean.valueOf(z9)}, dy.a.d(), -151013019);
    }
}
