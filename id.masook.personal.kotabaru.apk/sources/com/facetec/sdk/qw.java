package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

public class qw extends rn {
    private static final byte[] $$d = null;
    private static final int $$e = 0;

    /* renamed from: c  reason: collision with root package name */
    static qw f12914c;

    /* renamed from: d  reason: collision with root package name */
    private static final long f12915d;

    /* renamed from: e  reason: collision with root package name */
    private static final long f12916e;

    /* renamed from: g  reason: collision with root package name */
    private static char f12917g;

    /* renamed from: i  reason: collision with root package name */
    private static char f12918i;
    private static char j;

    /* renamed from: l  reason: collision with root package name */
    private static char f12919l;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12920b;

    /* renamed from: f  reason: collision with root package name */
    private long f12921f;

    /* renamed from: h  reason: collision with root package name */
    private qw f12922h;

    public static final class e extends Thread {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static long f12931a = 3012824107070002585L;

        /* renamed from: b  reason: collision with root package name */
        private static int f12932b = 0;

        /* renamed from: c  reason: collision with root package name */
        private static char[] f12933c;

        /* renamed from: d  reason: collision with root package name */
        private static int f12934d = 1;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(byte r7, int r8, int r9) {
            /*
                int r9 = r9 * 4
                int r9 = 3 - r9
                int r8 = 116 - r8
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r0 = $$c
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L_0x0016
                r4 = 0
                r8 = r7
                r3 = r0
                r0 = r9
                goto L_0x002c
            L_0x0016:
                r3 = 0
            L_0x0017:
                int r9 = r9 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L_0x0026
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L_0x0026:
                byte r3 = r0[r9]
                r6 = r0
                r0 = r9
                r9 = r3
                r3 = r6
            L_0x002c:
                int r9 = -r9
                int r8 = r8 + r9
                r9 = r0
                r0 = r3
                r3 = r4
                goto L_0x0017
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qw.e.$$e(byte, int, int):java.lang.String");
        }

        static {
            init$1();
            init$0();
            char[] cArr = new char[1897];
            ByteBuffer.wrap("m±Îa*Í9ãÝ_þ¸S\u0014Ïq\"­\tùjDÆ²#\u001eûïTJ°§í\u001dIl¥ñ\u0006vb¿ß\u0003;wÞðEK`è°\f\u001c¡èÅ\fy/2\u001eWóZ/(Làc\u0005Ï¹EÝ3raËöoª# D~ùÖ\u001d£¶-\u0015ýñQ\\¥8AbcÏÏSª¾v\u0017Òe±Ø\u001d.øD\u000b nÜk*\u000bÐ¨\u0017L°á]¼9Þ2r¦\u0017RËào\fy ÜEOùé2)ÖÝj/\u0016Ã¼`*\u0004Ì¹f]\u0003ñ¹3Jß¶-\u0015üñ@\\°8AacÇÏ\u0011ªªv\u0003Òc±Û¶-\u0015üñ@\\°8AvcÉÏRªôv\u0001Ò~±Ä\u001d6¶-\u0015êñP\\°8\u000fwcÄÏ\u0010ªv7ÒA±Ä\u001d0ø¸D< vÆk(¶-\u0015êñM\\ 8\u001a`cÍÏ\u0010ª¶v\u0018Òn±\u001d*ø´D\u001a yÐkg6ì5ãsrÐß>»\u0007þÐ2sõR:¿^\u0005â\u0005Ò©\u000fÌ§\u0010\u0007´}×{7§\"\nF}éû\r\u001bPÖôò\u0018d»Çß:bÝö*QMÍ04Xýü[¶-\u0015êñM\\ 8\u001a`cÍÏ\u0010ª¸v\u0018Òb±\u001d(ø¸D\u0015 bäk\u00046Éó~lÝÚ¹ ¾0yÔÞy3\u001d¡óF^ê%S÷ý\u00178¹Ý'a\u0005êªDN·\u0013\u0002·F[ÀøV±!\u0013Åii\u000e\\Ò§àÓC\u0003§¯\n[n¿Ò5;¬üQ èç0KË®WÐÏsI¥:\u000e^¤âÓ\u0005s©äÌK\u0010¦´Ü×g{¶l\u0015üñU\\ 8\u000b+cÎÏZª®éâJ&®\u0003sgÂÛå<\tõy)Û°î\u001dBú§f\u001bÒµÐ\u000e\u001c\u0018¿[-öÒi.\u0017®î\rh¶p\u0015öñ\u001a\\£8\u001cjcÄÏJª¹v\u0005Ò\"±Æ\u001d'ø³D\r qÓk*6ö~lÝÐ¹\"¶e\u0015üñZ\\ª¶r\u0015üñF\\ 8\u0007vcÔÏ\u0011ª©v\bÒ±\u001d$ø¹DV s×k+6ä~0ÝÒ¹ \u0004à¤LG+Ý÷0R>ÒOy·Å\u0017 ¦\fæèV· \u0013\u0001ÿeZí&_£¶r\u0015üñF\\ 8\u0007vcÔÏ\u0011ª©v\bÒ±\u001d$ø¹DV s×k+6ä~0ÝÒ¹ \u0004à¤LG+Ý÷0R>ÒOy·Å\u0017 ¦\fâèV· \u0013\u0001ÿoZí¶r\u0015üñF\\ 8\u0007vcÔÏ\u0011ª©v\bÒ±\u001d$ø¹DV s×k+6ä~0ÝÇ¹?\u0004ÁàéLP+Õ¶r\u0015üñF\\ 8\u0007vcÔÏ\u0011ª©v\bÒ±\u001d$ø¹DV s×k+6ä~0ÝÇ¹?\u0004ÁàæL@+ßþÈ]F¹ü\u0014\u001ap½ÌÌ+n«â\u0013>²Åù?U°\u0003\fìhÉÇm#~+Ú^6}ñL{¨]\u0004øce¶r\u0015üñF\\ 8\u0007vcÔÏ\u0011ª©v\bÒ±\u001d$ø¹DV s×k+6ä~0ÝÇ¹?\u0004ÁàçLO+ß\u001dÕ¾ZZú÷\n¼/Â>\u001aÞyqÔ°:\f\u001dëúGg\"þ3ZW9ù\u0002µÔ\u0016[òû_\u000b;©Ð`eÌì©\u000e¶E\u0015üñZ\\ª8\u0003jcÔÏVªµv\u001fÅ3f³\u001b/ùKE÷6\u0010Ø{\u0001¶2LVóê\r%¡¢¶p\u0015öñ\u001a\\£8\u001cjcÄÏJª¹v\u0005Ò\"±Ï\u001d#ø«D\u0011 t×ã @¯¤\u000f\tÿm\u0002Ñg6¶e\u0015üñZ\\¶8\u001clcÃ¶e\u0015üñZ\\¶8\u001clcÃÏ`ª¢vIÒ:G¾ä'\u0000­mÉÇu·\u0018>»[y#á@/ì«\t2¶p\u0015öñ\u001a\\£8\u001cjcÄÏJª¹v\u0005Ò\"±Æ\u001d)ø¹D\u001d {¶q\u0015ýñ_¶g\u0015ôñA\\¿8\u000fqcÏÏM¶C\u0015éñD\\ó8<pcÎÏKª³v\u001cÒi±\u001d ø²D\n 7ñk!6ì~sÝÐ@<ôØSu¢\u0011\u0002­oJÇæ\u001c_6ûD4'Ñ«m\u0012\tx¦ÅBj\u001f»ïWoô+-ÔÉ¿þï][¹ü\u0014\rp­ÌÀ+h³â%>ëù'U°\u0004\f½h×Çj#Å~.Ú@6À9ñL{¨\u0010\u0004Òc&¿Ã]þ\u0004\u001aè·IÓýo6$ºAIñ9Õ¿v,?m[Òç¶\u0000\t¬®>\r±é\u0011Dá \u001cy¶p\u0015øñZ\\°8\u0006p¡f\u0002àæ\fKµ/\n|tÒØ\\½¯a\u0013Å4¦ß\n\"ïªS\u00007e\u001bü¸z\\ñ4)ûÎBbÖ\u0007:ÛÓñ\u001cB°§U$¶3¶p\u0015öñ\u001a\\ 8\u000bfcÕÏMª¿¶2¶p\u0015öñ\u001a\\±8\u001blcÌÏ[ªôv\u0001Ò~±Ä\u001d\"ø¨D\u001b cÿ3\\»¸\u000f\u0015èqfÍ**Ï^T#ÒÇ>j\u000e?²HUèùÐ@3äAá+\u0005Îr.\u0016C¹ä]\u0004\u0000®¤Ó¶e\u0015üñZ\\¶8\u001clcÃÏ\u0010ª©v\u0015Òg±\u001d!ø¸D\u0016 rÀk 6*ÃZmüÀ\u0010¤º\u0018ÊÿeSÆ6\u0004êïN-\"d\u001fØµ¼î\u0013l÷×ªt\u000e\nâßAv%,|^Ðî·yk¢Î(¢\u0013\u0006¸\"qèeNÈ¢¬\b\u0010x÷×[\u0004>©â\nFw%Ø>l¬Ð3´p\u001bÂÿ6¢ß\u0006ðêoIÏ-!t÷ØVfÂÅ[!ý\u0011è»TË³d\u001f·z\u000b¦´\u0002ÄatÍÙ(L¯ð_c»æ,B\\®\r$in}Íî)C¬à\u001a\\x»\u0017Tr¦®\u0002\nKiÔÅ. ­\u000føaWÏ³\u000eîJ£¦0\u0005a/Ü8ü\\óÖ/*æÊBH¡ç\u001dL¶p\u0015öñ\u001a\\±8\u0001jcÔÏSªµv\u0010Òh±Î\u001d4\rc®åJ\tç¢\u0012?yØÇtE\u0011¤Í\u0003ix\nÝ¦{C¬ÿ\u001em4ÍÐ>Ù)öÅdfÈ\u0002$¿[ë÷BÝL!éê¶C\u0015÷ñP\\¡8\u0001lcÄÏ\u0012ª¢vIÒ:>0¸ÔTyÿ\u001dU¡\"Fê\u0015ºS[÷+8xÝÿaW\u0005 ªÒNn\u0013Î\u0019BºÈ^sów¶k\u0015÷ñ]\\§8@vcÖÏ\\ªôv\u0000Òi±Æ\u001d3øðD\b eÝk96¶s\u0015üñY\\¦8@mc×Ï\u0011ª·v\u0010Òe±Å\u001d-ø¸D\u0001 d¶s\u0015üñY\\¦8@vcÆÏ\u0011ª¼v\u0010Òg±Î\u001d\u0019ø¾D\u0019 z×k;6#ìcdÆÉ9­ß\u0011éöYZ?)ãG÷$k½m'Ñµû\u001aDþ¢£\u0002p?Ó¹7U÷þDB8¥\t\u0015lù°\u0010\u0014\"wÛm>àXæ1I­(ðÚT©¸<\u001b{Ôäwb>%Zæþ\u0001@­È?\u0014°õÓJü(&Bçíy\t³T\u0011ðz\u001cï¶p\u0015öñ\u001a\\¼8\nhcÏ]ª¯v\u0018Ò`±Ï\u001dhø»D\u0011 yÕk,6ó~lÝÜ¹>\u0004öÁUG±«\u001c\u0012x­ÄÛ#uûê\b6´ñx]¸\u0005\u0004¥`ÂÏ-+v<Ò\\>ÈaùD. I\fùkc·¹O\u001aÉþ%S7(IlëÀe¥y`ÝQ¾á\u0012\u0010÷K#/\u0006ëd\u001f9µÛqDÒø¶\u001f\u000b¢ïÜCp$÷Ý\u0019~s7ÉS~ï\u001f\b½¤3ÁÞ\u001dG¹\u0000Úºv[/sK\u000bä²\u0000L]éùÄ\u0015\u0011¶µÒWoá':@¥@9öUñ5¥ë\u0006mâO>+ðp_ÜË¹3eÄÁõ¢E\u000e´ë*W3¢Ox»%\u0011màÎ\\ª»\u0017\u0006óx_Ô8S`\u001eÃ'tËîeR\u0005µª\u0019>|Æ @\u0004\u0006g©ËC.Þ8ö\u001bY©½NàæD¨^\u000b½oWÒï6*ý !EêèL(¯Ýí]¶-\u0015ýñQ\\¥8AtcÅÏRª¯v.Ò|±Â\u001d6ø¸¶-\u0015ýñQ\\¥8AvcÏÏ\\ª±v\u0014Òx±\u001d$ø¼D\u000b rÐk(6ç~AÝÒ¹5\u0004àóLE¶-\u0015ýñQ\\¥8AvcÏÏ\\ª±v\u0014Òx±\u001d!ø¸D\u0016 nÖfäÅ4!lèT¿³\u0006\u001fzx¦Ý\u0002±aMÍþ(qÜð«_\u001f¶-\u0015êñM\\ 8AtcÅÏRª¯v.Òx±Ù\u001d'ø¾D\u001dÈ­kjÍ\" Fúà\u001dM±Ô6\b¬îÏ\u0004cª4:^ôñm\u0015¤H\u0005ìo\u0000ò£ZÇ³z0n2ÄU^®,\u0011@RäÙ\u0007\"»Þ\fr:ÀÉ!Ó×p\u0007«9_]»á\u0006)ª±Ï\u0013ì·Ô\"ÿÈ\\\u0018¸´\u0015@q¤Í*6®ã`?àø#TÆo&¿Â\u0013oç\u000b\u0003·4Pü\u001eóEVá:Æ.fËìwN\u00133¼Xg\u0005Â¡¤M.îi\u0005ÊÂ.eç2[H¼å\u00108u©0\rFn¬Â\u0002'2ÿ]Pé´\u0015éªMÄ¡Z\u0002ùf\u001dÛµ?ýcôú(\u001aðáÖEo£-\u0000ýäQI¥-AgvÓÚK¿»c\u0012Ço¤ÎwqÔ¡0\rùù\u001dE;¢\u000e\u0017ká·T\u0013\"p¶-\u0015ýñQ\\¥8AgcÓÏKª·v\u0014Òk±Å¶-\u0015ýñQ\\¥8AgcÓÏKªµv\u0003Òe±Î¶-\u0015ýñQ\\¥8AgcÓÏKª¬v\u001cÒ±ÌtG×3;Ïú+F\r¡¹\r!hÀ´|\u0010\u0007s¨ß\\:Ôà-Cý§Q\n¥nAÒg5ÓKü \u0018açÎ¶-\u0015ýñU\\§8\u000f*cÄÏPª­v\u001fÒ`±Ä\u001d'ø¹D\u000b 8k16¬~|ÝÆ¹$\u0004\u000eß­\u0006I¨äU³<Û;w£\u0012LÎìj\t*¥@müù7\u0013ÓÓw*\u0003Æe#\u0001ä¼rX\u0014ô·+OÛâ#&Çjs\u000eÂ²åU\u0006ùe@Ñä±\u0010+ú\u0012\u0015±ØUuøÔs°<\u0013ø÷WZ­>\u001c;eÂÉK¬§p\u0006Ô2·×\u001b6þ¼B\u001a¶e\u0015ëñU\\¿8\u0002jcÃÏ\u0011ª½v\u001eÒ`±Ï\u001d ø´D\u000b k:6¶n\u0015ðñV\\8\"@cóÏ`ª¸v\u0002Òx±\u001d5ø²¶-\u0015üñ@\\°8AhcÅÏ[ª³v\u0010ÒS±È\u001d)ø¹D\u001d tÁkg6î~r¶`\u0015õñA\\¶8\u001dqcÁÏ\\ª±v\u0002¶-\u0015üñ@\\°8AhcÏÏJª´v\u0005Ò¶-\u0015ýñU\\§8\u000f*cÄÏPª­v\u001fÒ`±Ä\u001d'ø¹D\u000b 8k-6¬~ÝÅ¹ \u0004à¤LY+Ñ÷7q\u0018ÒÜ6sÿ8C\u001f¤ö\bzm±-\u0015WvøÚ\u001c¶E\u0015öñX\\·8\blcÓÏW\u0018»N_æò\u0014¼*Í~aå\u0004\u001aØ¡|\u001fh³V\u0001ê­Í!mÅ$<\u001fÐÎss\u0017ªsN\tâ½lYü(\u00104ö×\u001dk²\u000e8¢HFö\u0019\u0014½¤QÇô\u0002ä+\u0007Ï²cÍ\u0006|Úã}\u000e".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1897);
            f12933c = cArr;
        }

        public e() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v15, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v26, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v27, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v54, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v68, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v46, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v69, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v86, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v94, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v111, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v143, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v144, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v168, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v157, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v49, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v50, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v160, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v111, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v196, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v9, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v14, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v221, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v68, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v34, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v69, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v70, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v71, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v35, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v36, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v37, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v72, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v73, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v74, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v75, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v76, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v77, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v78, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v79, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v80, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v81, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v31, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v39, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v40, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v85, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v86, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v87, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v88, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v230, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v231, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v232, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v118, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v54, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v127, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v56, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v61, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v147, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v302, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v91, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v303, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v145, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v146, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v180, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v330, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v334, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v335, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v113, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v114, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v336, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v337, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v338, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v339, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v115, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v65, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v206, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v363, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v214, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v167, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v268, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v269, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v270, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v271, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v320, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v169, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v321, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v322, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v323, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v170, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v324, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v325, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v326, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v327, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v328, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v329, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v496, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v497, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v498, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v499, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v500, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v501, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v502, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v511, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v513, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v514, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v257, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v515, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v516, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v226, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v260, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v10, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v11, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v12, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v13, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v14, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v15, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v268, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v269, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v270, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v381, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v11, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v6, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v13, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v382, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v383, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v385, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v15, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v16, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v10, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v64, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v148, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v149, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v333, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v150, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v334, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v335, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v336, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v337, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v338, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v339, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v340, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v152, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v341, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v342, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v343, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v344, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v12, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v172, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v173, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v174, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v18, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v90, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v227, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v228, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v229, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v195, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v196, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v197, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v233, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v234, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v235, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r58v6, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v379, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v380, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v236, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v98, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v237, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v238, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v239, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v99, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v381, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v382, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v383, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v384, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v385, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v386, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v198, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v199, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v355, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v356, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v379, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v100, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v619, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v620, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v372, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v392, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v398, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v645, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v361, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v414, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v387, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v101, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v374, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v102, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v389, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v375, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v390, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v271, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v437, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v272, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v273, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v274, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v275, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v276, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v277, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v278, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v279, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v280, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v281, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v441, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v282, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v388, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v391, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v398, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v104, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v28, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v29, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v30, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v17, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v408, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v11, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v91, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v93, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v489, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v741, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v742, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v743, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v505, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v744, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v95, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v462, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v102, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v530, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v332, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v333, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v535, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v536, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v786, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v795, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v796, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v386, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v392, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v797, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v798, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v799, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v800, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v393, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v197, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v479, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v830, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v831, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v483, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v832, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v214, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v485, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v852, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v856, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v857, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v602, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v603, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v858, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v859, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v860, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v861, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v604, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v447, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v496, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v516, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v517, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v888, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v889, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v890, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v507, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v891, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v461, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v513, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v518, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v519, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v911, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v916, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v112, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v529, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v534, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v441, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v535, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v942, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v943, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v442, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v944, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v258, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v666, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v667, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v669, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v670, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v259, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v558, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v114, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v479, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v687, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v480, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v481, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v482, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v688, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v545, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v689, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v690, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v546, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v483, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1007, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v287, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v551, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1041, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1044, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v566, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v48, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v598, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v599, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v600, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v601, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v602, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v603, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v52, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v646, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v747, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v518, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v519, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1074, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v599, resolved type: int} */
        /* JADX WARNING: Code restructure failed: missing block: B:268:0x272e, code lost:
            if (((r1 & r2) | (r1 ^ r2)) != 0) goto L_0x2736;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:338:0x316f, code lost:
            if (r0 != r7) goto L_0x3171;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:343:0x3182, code lost:
            if (r0 != r7) goto L_0x3171;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:114:0x0d91  */
        /* JADX WARNING: Removed duplicated region for block: B:116:0x0df8  */
        /* JADX WARNING: Removed duplicated region for block: B:134:0x0ebd  */
        /* JADX WARNING: Removed duplicated region for block: B:135:0x0ec4  */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x0ec7  */
        /* JADX WARNING: Removed duplicated region for block: B:139:0x0f35  */
        /* JADX WARNING: Removed duplicated region for block: B:205:0x14c6  */
        /* JADX WARNING: Removed duplicated region for block: B:207:0x154a  */
        /* JADX WARNING: Removed duplicated region for block: B:289:0x2979 A[Catch:{ all -> 0x0155 }] */
        /* JADX WARNING: Removed duplicated region for block: B:292:0x29c1 A[Catch:{ all -> 0x0155 }] */
        /* JADX WARNING: Removed duplicated region for block: B:293:0x29c4 A[Catch:{ all -> 0x0155 }] */
        /* JADX WARNING: Removed duplicated region for block: B:302:0x2ac1  */
        /* JADX WARNING: Removed duplicated region for block: B:303:0x2ac4  */
        /* JADX WARNING: Removed duplicated region for block: B:348:0x34a7  */
        /* JADX WARNING: Removed duplicated region for block: B:375:0x359b  */
        /* JADX WARNING: Removed duplicated region for block: B:377:0x3604  */
        /* JADX WARNING: Removed duplicated region for block: B:447:0x3598 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] b(android.content.Context r68, int r69, int r70, int r71) {
            /*
                r1 = r69
                r2 = r71
                r3 = 70
                r7 = 20
                r11 = 4
                r16 = 17
                r17 = 13
                r12 = 0
                r4 = 1
                long r19 = android.os.SystemClock.elapsedRealtime()
                r13 = 6
                r5 = 24
                r6 = 0
                r0 = 48
                r25 = 0
                java.lang.String r9 = ""
                r27 = 56221(0xdb9d, float:7.8782E-41)
                r28 = 64846(0xfd4e, float:9.0869E-41)
                r29 = 48637(0xbdfd, float:6.8155E-41)
                int r30 = (r19 > r25 ? 1 : (r19 == r25 ? 0 : -1))
                int r14 = 9 - r30
                int r20 = android.os.Process.myTid()
                int r8 = r20 >> 22
                char r8 = (char) r8
                int r15 = android.widget.ExpandableListView.getPackedPositionType(r25)
                r10 = r15 ^ 655(0x28f, float:9.18E-43)
                r15 = r15 & 655(0x28f, float:9.18E-43)
                int r15 = r15 << r4
                int r10 = r10 + r15
                java.lang.Object[] r15 = new java.lang.Object[r4]
                e(r14, r8, r10, r15)
                r8 = r15[r12]
                java.lang.String r8 = (java.lang.String) r8
                int r10 = android.view.ViewConfiguration.getTouchSlop()
                int r10 = r10 >> 8
                r14 = r10 | 27
                int r14 = r14 << r4
                r10 = r10 ^ 27
                int r14 = r14 - r10
                int r10 = android.view.MotionEvent.axisFromString(r9)
                int r10 = -r10
                int r10 = -r10
                r15 = r10 ^ r27
                r10 = r10 & r27
                int r10 = r10 << r4
                int r15 = r15 + r10
                char r10 = (char) r15
                float r15 = android.view.ViewConfiguration.getScrollFriction()
                int r15 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
                int r15 = -r15
                r27 = r15 ^ 1
                r15 = r15 & r4
                int r15 = r15 << r4
                int r15 = r27 + r15
                java.lang.Object[] r6 = new java.lang.Object[r4]
                e(r14, r10, r15, r6)
                r6 = r6[r12]
                java.lang.String r6 = (java.lang.String) r6
                int r10 = android.text.TextUtils.lastIndexOf(r9, r0, r12, r12)
                int r10 = -r10
                r14 = r10 & 24
                r10 = r10 | r5
                int r14 = r14 + r10
                int r10 = android.graphics.ImageFormat.getBitsPerPixel(r12)
                int r10 = -r10
                int r10 = -r10
                r15 = r10 | r28
                int r15 = r15 << r4
                r10 = r10 ^ r28
                int r15 = r15 - r10
                char r10 = (char) r15
                int r15 = android.text.TextUtils.lastIndexOf(r9, r0)
                int r15 = -r15
                r28 = r15 | 26
                int r28 = r28 << 1
                r15 = r15 ^ 26
                int r15 = r28 - r15
                java.lang.Object[] r5 = new java.lang.Object[r4]
                e(r14, r10, r15, r5)
                r5 = r5[r12]
                java.lang.String r5 = (java.lang.String) r5
                int r10 = android.os.Process.getThreadPriority(r12)
                r14 = r10 ^ 20
                r10 = r10 & r7
                int r10 = r10 << r4
                int r14 = r14 + r10
                int r10 = r14 >> 6
                int r10 = ~r10
                int r10 = 17 - r10
                int r14 = android.text.TextUtils.getCapsMode(r9, r12, r12)
                char r14 = (char) r14
                int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r25)
                int r15 = -r15
                int r15 = -r15
                r32 = r15 | 52
                int r32 = r32 << 1
                r15 = r15 ^ 52
                int r15 = r32 - r15
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r10, r14, r15, r13)
                r10 = r13[r12]
                java.lang.String r10 = (java.lang.String) r10
                long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r15 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r13 = -r15
                int r13 = -r13
                r14 = r13 ^ 27
                r13 = r13 & 27
                int r13 = r13 << r4
                int r14 = r14 + r13
                int r13 = android.graphics.drawable.Drawable.resolveOpacity(r12, r12)
                int r13 = -r13
                int r13 = -r13
                r15 = r13 | r29
                int r15 = r15 << r4
                r13 = r13 ^ r29
                int r15 = r15 - r13
                char r13 = (char) r15
                int r15 = android.graphics.Color.green(r12)
                int r15 = -r15
                r29 = r15 ^ 70
                r15 = r15 & r3
                int r15 = r15 << r4
                int r15 = r29 + r15
                java.lang.Object[] r3 = new java.lang.Object[r4]
                e(r14, r13, r15, r3)
                r3 = r3[r12]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String[] r3 = new java.lang.String[]{r6, r5, r10, r3}
                r5 = 0
            L_0x00fd:
                java.lang.Class<java.lang.String> r10 = java.lang.String.class
                r13 = -1
                if (r5 >= r11) goto L_0x0218
                r15 = r3[r5]
                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                r7[r12] = r15     // Catch:{ all -> 0x0155 }
                r15 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x0155 }
                if (r15 != 0) goto L_0x0158
                int r15 = android.os.Process.myTid()     // Catch:{ all -> 0x0155 }
                int r15 = r15 >> 22
                r31 = 23
                int r32 = r15 + 23
                int r15 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0155 }
                r20 = 16
                int r15 = r15 >> 16
                int r15 = r15 + 24219
                char r15 = (char) r15     // Catch:{ all -> 0x0155 }
                int r33 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0155 }
                int r0 = r33 >> 8
                int r0 = r0 + 2019
                byte r6 = (byte) r13     // Catch:{ all -> 0x0155 }
                byte[] r13 = $$a     // Catch:{ all -> 0x0155 }
                int r13 = r13.length     // Catch:{ all -> 0x0155 }
                byte r13 = (byte) r13     // Catch:{ all -> 0x0155 }
                int r14 = r13 + -4
                byte r14 = (byte) r14     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                f(r6, r13, r14, r11)     // Catch:{ all -> 0x0155 }
                r6 = r11[r12]     // Catch:{ all -> 0x0155 }
                r37 = r6
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x0155 }
                r6[r12] = r10     // Catch:{ all -> 0x0155 }
                r35 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r36 = 0
                r33 = r15
                r34 = r0
                r38 = r6
                java.lang.Object r15 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
                goto L_0x0158
            L_0x0155:
                r0 = move-exception
                goto L_0x3a38
            L_0x0158:
                java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x0155 }
                r6 = 0
                java.lang.Object r0 = r15.invoke(r6, r7)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r6 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = -677734949(0xffffffffd79a95db, float:-3.3993683E14)
                long r13 = (long) r0
                r0 = -665(0xfffffffffffffd67, float:NaN)
                r15 = r5
                long r4 = (long) r0
                long r4 = r4 * r13
                r0 = 334(0x14e, float:4.68E-43)
                long r11 = (long) r0
                long r11 = r11 * r6
                long r11 = r11 + r4
                r0 = -333(0xfffffffffffffeb3, float:NaN)
                long r4 = (long) r0
                r0 = r3
                r41 = r8
                r40 = r9
                r3 = -1
                long r8 = (long) r3
                long r13 = r13 ^ r8
                long r4 = r4 * r13
                long r4 = r4 + r11
                r3 = 333(0x14d, float:4.67E-43)
                long r11 = (long) r3
                long r2 = (long) r1
                long r33 = r2 ^ r8
                long r35 = r13 | r33
                long r35 = r35 ^ r8
                long r37 = r6 | r2
                long r37 = r37 ^ r8
                long r35 = r35 | r37
                long r35 = r35 * r11
                long r35 = r35 + r4
                long r2 = r2 | r13
                long r2 = r2 ^ r8
                long r4 = r33 | r6
                long r4 = r4 ^ r8
                long r2 = r2 | r4
                long r11 = r11 * r2
                long r11 = r11 + r35
                r2 = -66317691(0xfffffffffc0c1285, float:-2.9091887E36)
                long r2 = (long) r2
                long r11 = r11 + r2
                r2 = 32
                long r3 = r11 >> r2
                int r2 = (int) r3
                int r3 = ~r1
                r4 = -806804900(0xffffffffcfe9225c, float:-7.8226862E9)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 538073091(0x20125803, float:1.2395802E-19)
                r4 = r4 | r5
                int r4 = r4 * 446
                r5 = 384374654(0x16e9177e, float:3.7658006E-25)
                int r4 = r4 + r5
                r5 = -268731809(0xffffffffeffb7a5f, float:-1.5565735E29)
                r5 = r5 | r1
                int r5 = ~r5
                r6 = 92348420(0x5812004, float:1.2142862E-35)
                r5 = r5 | r6
                r6 = 446(0x1be, float:6.25E-43)
                r7 = -537569990(0xffffffffdff5553a, float:-3.53562E19)
                int r4 = android.support.v4.media.session.h.k(r5, r6, r4, r7)
                r2 = r2 & r4
                int r4 = (int) r11
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.totalMemory()
                int r6 = (int) r5
                r5 = -1834167920(0xffffffff92acd190, float:-1.0906387E-27)
                r5 = r5 | r6
                int r5 = ~r5
                r7 = 1079051273(0x40510409, float:3.2658713)
                r5 = r5 | r7
                int r5 = r5 * -566
                r7 = -579561925(0xffffffffdd74963b, float:-1.10152119E18)
                int r5 = r5 + r7
                r7 = -755116647(0xffffffffd2fdd599, float:-5.4510515E11)
                r6 = r6 | r7
                int r6 = ~r6
                int r6 = r6 * 566
                int r6 = r6 + r5
                r4 = r4 & r6
                r5 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r5
                if (r2 == 0) goto L_0x01ff
                r12 = r15
                int r5 = r12 + 190
                int r0 = ~r5
                r0 = r0 & r1
                r2 = r5 & r3
                r0 = r0 | r2
                goto L_0x021d
            L_0x01ff:
                r12 = r15
                r2 = 1
                r3 = r12 | 1
                int r3 = r3 << r2
                r4 = r12 ^ 1
                int r5 = r3 - r4
                r2 = r71
                r3 = r0
                r9 = r40
                r8 = r41
                r0 = 48
                r4 = 1
                r7 = 20
                r11 = 4
                r12 = 0
                goto L_0x00fd
            L_0x0218:
                r41 = r8
                r40 = r9
                r0 = r1
            L_0x021d:
                if (r0 == r1) goto L_0x028e
                int r2 = f12932b
                int r2 = r2 + 67
                int r2 = r2 % 128
                f12934d = r2
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r7 = new int[r2]
                r2 = 4
                r3[r2] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r1
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r2 = 0
                r4 = 2
                r3[r4] = r2
                r4 = 3
                r3[r4] = r2
                r0 = -563273788(0xffffffffde6d1fc4, float:-4.27164775E18)
                int r2 = ~r1
                r0 = r0 | r2
                int r0 = ~r0
                r2 = -1068756284(0xffffffffc04c12c4, float:-3.1886454)
                r2 = r2 | r0
                r4 = 563273787(0x2192e03b, float:9.952698E-19)
                r4 = r4 | r1
                int r4 = ~r4
                r2 = r2 | r4
                int r2 = r2 * -338
                r4 = -413132327(0xffffffffe76019d9, float:-1.0582869E24)
                int r2 = r2 + r4
                r4 = -505482497(0xffffffffe1def2ff, float:-5.1408586E20)
                r1 = r1 | r4
                int r1 = ~r1
                r0 = r0 | r1
                r1 = 338(0x152, float:4.74E-43)
                r4 = -16
                int r0 = android.support.v4.media.session.h.z(r0, r1, r2, r4)
                int r0 = -r0
                int r0 = -r0
                r2 = r71
                r1 = r2 ^ r0
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r1 = r1 + r0
                int r0 = r1 << 13
                r2 = r1 & r0
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                int[] r7 = (int[]) r7
                r4 = 0
                r7[r4] = r0
                return r3
            L_0x028e:
                r2 = r71
                r4 = 0
                int r0 = android.os.Process.getGidForName(r40)
                int r0 = -r0
                int r0 = -r0
                r3 = r0 ^ 13
                r0 = r0 & 13
                r5 = 1
                int r0 = r0 << r5
                int r3 = r3 + r0
                int r0 = android.view.View.combineMeasuredStates(r4, r4)
                char r0 = (char) r0
                int r4 = android.view.ViewConfiguration.getTouchSlop()
                int r4 = r4 >> 8
                int r4 = -r4
                int r4 = -r4
                r6 = r4 | 98
                int r6 = r6 << r5
                r4 = r4 ^ 98
                int r6 = r6 - r4
                java.lang.Object[] r4 = new java.lang.Object[r5]
                e(r3, r0, r6, r4)
                r3 = 0
                r0 = r4[r3]
                java.lang.String r0 = (java.lang.String) r0
                int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r4 = 16
                int r3 = r3 >> r4
                r4 = r3 ^ 13
                r3 = r3 & 13
                int r3 = r3 << r5
                int r4 = r4 + r3
                float r3 = android.view.ViewConfiguration.getScrollFriction()
                r5 = 0
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r5 = -1
                int r3 = r3 + r5
                char r3 = (char) r3
                long r5 = android.os.SystemClock.elapsedRealtime()
                int r7 = (r5 > r25 ? 1 : (r5 == r25 ? 0 : -1))
                int r5 = -r7
                int r5 = ~r5
                int r5 = 110 - r5
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]
                e(r4, r3, r5, r7)
                r3 = 0
                r4 = r7[r3]
                java.lang.String r4 = (java.lang.String) r4
                int r5 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r5 = (byte) r5
                r6 = 19
                int r5 = r5 + r6
                int r6 = android.text.TextUtils.getTrimmedLength(r40)
                char r6 = (char) r6
                long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)
                int r9 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
                int r7 = 122 - r9
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]
                e(r5, r6, r7, r9)
                r5 = r9[r3]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String[] r0 = new java.lang.String[]{r0, r4, r5}
                r3 = 0
                r4 = 3
            L_0x030c:
                if (r3 >= r4) goto L_0x0543
                int r4 = f12932b
                r5 = r4 | 75
                int r5 = r5 << r8
                r4 = r4 ^ 75
                int r5 = r5 - r4
                int r4 = r5 % 128
                f12934d = r4
                r4 = 2
                int r5 = r5 % r4
                if (r5 != 0) goto L_0x0421
                r4 = r0[r3]
                java.lang.Object[] r5 = new java.lang.Object[r8]     // Catch:{ all -> 0x0155 }
                r6 = 0
                r5[r6] = r4     // Catch:{ all -> 0x0155 }
                r4 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0155 }
                if (r4 != 0) goto L_0x0372
                r7 = 0
                float r4 = android.graphics.PointF.length(r7, r7)     // Catch:{ all -> 0x0155 }
                int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                r7 = 23
                int r32 = 23 - r4
                int r4 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x0155 }
                int r4 = 24219 - r4
                char r4 = (char) r4     // Catch:{ all -> 0x0155 }
                r6 = 48
                char r7 = android.text.AndroidCharacter.getMirror(r6)     // Catch:{ all -> 0x0155 }
                int r6 = 2067 - r7
                r7 = -1
                byte r8 = (byte) r7     // Catch:{ all -> 0x0155 }
                byte[] r7 = $$a     // Catch:{ all -> 0x0155 }
                int r7 = r7.length     // Catch:{ all -> 0x0155 }
                byte r7 = (byte) r7     // Catch:{ all -> 0x0155 }
                r9 = 4
                int r12 = r7 + -4
                byte r9 = (byte) r12     // Catch:{ all -> 0x0155 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0155 }
                f(r8, r7, r9, r12)     // Catch:{ all -> 0x0155 }
                r7 = 0
                r8 = r12[r7]     // Catch:{ all -> 0x0155 }
                r37 = r8
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r8 = new java.lang.Class[r11]     // Catch:{ all -> 0x0155 }
                r8[r7] = r10     // Catch:{ all -> 0x0155 }
                r35 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r36 = 0
                r33 = r4
                r34 = r6
                r38 = r8
                java.lang.Object r4 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x0372:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0155 }
                r6 = 0
                java.lang.Object r4 = r4.invoke(r6, r5)     // Catch:{ all -> 0x0155 }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0155 }
                long r4 = r4.longValue()     // Catch:{ all -> 0x0155 }
                r6 = 219478183(0xd14f8a7, float:4.5905325E-31)
                long r6 = (long) r6
                int r8 = android.os.Process.myUid()
                r9 = -575(0xfffffffffffffdc1, float:NaN)
                long r12 = (long) r9
                long r14 = r12 * r6
                long r12 = r12 * r4
                long r12 = r12 + r14
                r9 = 576(0x240, float:8.07E-43)
                long r14 = (long) r9
                r33 = r12
                r9 = -1
                long r11 = (long) r9
                long r35 = r6 ^ r11
                long r37 = r4 ^ r11
                long r42 = r35 | r37
                long r42 = r42 ^ r11
                long r8 = (long) r8
                long r44 = r37 | r8
                long r44 = r44 ^ r11
                long r44 = r42 | r44
                long r44 = r44 * r14
                long r44 = r44 + r33
                long r4 = r35 | r4
                long r4 = r4 ^ r11
                long r8 = r8 ^ r11
                long r8 = r37 | r8
                long r6 = r6 | r8
                long r6 = r6 ^ r11
                long r4 = r4 | r6
                long r4 = r4 * r14
                long r4 = r4 + r44
                long r14 = r14 * r42
                long r14 = r14 + r4
                r4 = -963530823(0xffffffffc691afb9, float:-18647.861)
                long r4 = (long) r4
                long r14 = r14 + r4
                r4 = 56
                long r4 = r14 >> r4
                int r5 = (int) r4
                java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                long r6 = r4.totalMemory()
                int r4 = (int) r6
                int r6 = ~r4
                r7 = 1835655346(0x6d69e0b2, float:4.523853E27)
                r7 = r7 | r6
                int r7 = ~r7
                r8 = 276957440(0x10820900, float:5.1289826E-29)
                r7 = r7 | r8
                r9 = -1022085539(0xffffffffc314365d, float:-148.21236)
                r6 = r6 | r9
                int r6 = ~r6
                r6 = r6 | r7
                int r6 = r6 * 464
                r7 = 976495274(0x3a3422aa, float:6.8716204E-4)
                int r6 = r6 + r7
                r7 = 2112612786(0x7debe9b2, float:3.919775E37)
                r7 = r7 | r4
                int r7 = r7 * -464
                int r7 = r7 + r6
                r4 = r4 | r9
                int r4 = ~r4
                r4 = r4 | r8
                int r4 = r4 * 464
                int r4 = r4 + r7
                r4 = r4 & r5
                int r5 = (int) r14
                long r6 = android.os.SystemClock.uptimeMillis()
                int r7 = (int) r6
                r6 = -607458894(0xffffffffdbcae9b2, float:-1.14229792E17)
                r8 = r6 | r7
                int r8 = ~r8
                int r8 = r8 * 216
                r9 = -663204099(0xffffffffd8784efd, float:-1.09207254E15)
                int r8 = r8 + r9
                int r7 = ~r7
                r9 = -67108866(0xfffffffffbfffffe, float:-2.6584557E36)
                r9 = r9 | r7
                int r9 = r9 * -216
                int r9 = r9 + r8
                r6 = r6 | r7
                int r6 = ~r6
                r7 = -829767517(0xffffffffce8ac0a3, float:-1.16394022E9)
                r6 = r6 | r7
                int r6 = r6 * 216
                int r6 = r6 + r9
                r5 = r5 & r6
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                if (r4 == 0) goto L_0x041e
                r33 = r3
                goto L_0x0526
            L_0x041e:
                r2 = r3
                goto L_0x0533
            L_0x0421:
                r4 = r0[r3]
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0155 }
                r5 = 0
                r6[r5] = r4     // Catch:{ all -> 0x0155 }
                r4 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0155 }
                if (r4 != 0) goto L_0x0478
                int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0155 }
                r5 = 24
                int r4 = r4 >> r5
                r5 = 23
                int r32 = 23 - r4
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0155 }
                r5 = 16
                int r4 = r4 >> r5
                int r4 = r4 + 24219
                char r4 = (char) r4     // Catch:{ all -> 0x0155 }
                int r7 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0155 }
                int r7 = r7 >> r5
                int r5 = 2019 - r7
                r7 = -1
                byte r8 = (byte) r7     // Catch:{ all -> 0x0155 }
                byte[] r7 = $$a     // Catch:{ all -> 0x0155 }
                int r7 = r7.length     // Catch:{ all -> 0x0155 }
                byte r7 = (byte) r7     // Catch:{ all -> 0x0155 }
                r9 = 4
                int r12 = r7 + -4
                byte r9 = (byte) r12     // Catch:{ all -> 0x0155 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0155 }
                f(r8, r7, r9, r12)     // Catch:{ all -> 0x0155 }
                r7 = 0
                r8 = r12[r7]     // Catch:{ all -> 0x0155 }
                r37 = r8
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r8 = new java.lang.Class[r11]     // Catch:{ all -> 0x0155 }
                r8[r7] = r10     // Catch:{ all -> 0x0155 }
                r35 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r36 = 0
                r33 = r4
                r34 = r5
                r38 = r8
                java.lang.Object r4 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x0478:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0155 }
                r5 = 0
                java.lang.Object r4 = r4.invoke(r5, r6)     // Catch:{ all -> 0x0155 }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0155 }
                long r4 = r4.longValue()     // Catch:{ all -> 0x0155 }
                r6 = 808350376(0x302e72a8, float:6.346377E-10)
                long r6 = (long) r6
                r8 = 193(0xc1, float:2.7E-43)
                long r8 = (long) r8
                long r12 = r8 * r6
                long r8 = r8 * r4
                long r8 = r8 + r12
                r12 = -192(0xffffffffffffff40, float:NaN)
                long r12 = (long) r12
                long r14 = (long) r1
                r33 = r3
                r11 = -1
                long r2 = (long) r11
                long r34 = r14 ^ r2
                long r36 = r6 ^ r2
                long r42 = r36 | r4
                long r42 = r42 ^ r2
                long r42 = r34 | r42
                long r12 = r12 * r42
                long r12 = r12 + r8
                r8 = -384(0xfffffffffffffe80, float:NaN)
                long r8 = (long) r8
                long r42 = r4 ^ r2
                long r36 = r36 | r42
                long r44 = r36 ^ r2
                long r34 = r42 | r34
                long r42 = r34 ^ r2
                long r42 = r44 | r42
                long r8 = r8 * r42
                long r8 = r8 + r12
                r11 = 192(0xc0, float:2.69E-43)
                long r11 = (long) r11
                long r36 = r36 | r14
                long r36 = r36 ^ r2
                long r34 = r34 | r6
                long r34 = r34 ^ r2
                long r34 = r36 | r34
                long r4 = r4 | r6
                long r4 = r4 | r14
                long r2 = r2 ^ r4
                long r2 = r34 | r2
                long r11 = r11 * r2
                long r11 = r11 + r8
                r2 = -1552403016(0xffffffffa37835b8, float:-1.3455482E-17)
                long r2 = (long) r2
                long r11 = r11 + r2
                r2 = 32
                long r3 = r11 >> r2
                int r2 = (int) r3
                long r3 = android.os.Process.getElapsedCpuTime()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = -278539274(0xffffffffef65d3f6, float:-7.112831E28)
                r3 = r3 | r5
                int r3 = ~r3
                int r3 = r3 * -116
                r5 = -2072279902(0xffffffff847b84a2, float:-2.956581E-36)
                int r3 = r3 + r5
                r5 = 1868927414(0x6f6591b6, float:7.104822E28)
                r5 = r5 | r4
                int r5 = r5 * 116
                int r5 = r5 + r3
                r3 = 431701003(0x19bb3c0b, float:1.9359598E-23)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 1715765684(0x664481b4, float:2.319941E23)
                r3 = r3 | r4
                int r3 = r3 * 116
                int r3 = r3 + r5
                r2 = r2 & r3
                int r3 = (int) r11
                r4 = -608174082(0xffffffffdbbffffe, float:-1.08086374E17)
                r4 = r4 | r1
                int r4 = r4 * -627
                r5 = -635053948(0xffffffffda25d884, float:-1.16703582E16)
                int r4 = r4 + r5
                r5 = 2095864493(0x7cec5aad, float:9.8177695E36)
                r5 = r5 | r1
                int r5 = ~r5
                r6 = 658638083(0x27420503, float:2.6925625E-15)
                r5 = r5 | r6
                int r5 = r5 * -627
                int r5 = r5 + r4
                int r4 = ~r1
                r7 = -2095864494(0xffffffff8313a552, float:-4.3389196E-37)
                r4 = r4 | r7
                int r4 = ~r4
                r6 = r6 | r1
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * 627
                int r4 = r4 + r5
                r3 = r3 & r4
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                if (r2 == 0) goto L_0x0531
            L_0x0526:
                r2 = r33
                r0 = r2 ^ 270(0x10e, float:3.78E-43)
                r2 = r2 & 270(0x10e, float:3.78E-43)
                r3 = 1
                int r2 = r2 << r3
                int r0 = r0 + r2
                r0 = r0 ^ r1
                goto L_0x0544
            L_0x0531:
                r2 = r33
            L_0x0533:
                r3 = r2 & -39
                r2 = r2 | -39
                int r3 = r3 + r2
                r2 = r3 & 40
                r3 = r3 | 40
                int r3 = r3 + r2
                r2 = r71
                r4 = 3
                r8 = 1
                goto L_0x030c
            L_0x0543:
                r0 = r1
            L_0x0544:
                if (r0 == r1) goto L_0x05c9
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r2 = new int[r2]
                r7 = 4
                r3[r7] = r2
                int[] r6 = (int[]) r6
                r6[r5] = r1
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r1 = 0
                r2 = 2
                r3[r2] = r1
                r2 = 3
                r3[r2] = r1
                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                long r0 = r0.totalMemory()
                int r1 = (int) r0
                int r0 = ~r1
                r2 = -206125078(0xfffffffff3b6c7ea, float:-2.8962792E31)
                r4 = r2 | r0
                int r4 = ~r4
                r5 = 156886275(0x959e503, float:2.6228106E-33)
                r6 = r5 | r0
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * -867
                r6 = -210393692(0xfffffffff375a5a4, float:-1.9462163E31)
                int r4 = r4 + r6
                r2 = r2 | r1
                int r2 = ~r2
                r6 = 67115028(0x4001814, float:1.5057384E-36)
                r2 = r2 | r6
                r5 = r5 | r1
                int r5 = ~r5
                r2 = r2 | r5
                int r2 = r2 * -1734
                int r2 = r2 + r4
                r4 = -67115029(0xfffffffffbffe7eb, float:-2.6574791E36)
                r0 = r0 | r4
                int r0 = ~r0
                r4 = -139010050(0xfffffffff7b6dffe, float:-7.41829E33)
                r4 = r4 | r1
                int r4 = ~r4
                r0 = r0 | r4
                r4 = 224001303(0xd59fd17, float:6.7172933E-31)
                r1 = r1 | r4
                int r1 = ~r1
                r0 = r0 | r1
                int r0 = r0 * 867
                int r0 = r0 + r2
                r1 = 16
                int r0 = r0 + r1
                r2 = r71
                int r0 = r0 + r2
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x05c9:
                r2 = r71
                r0 = -765271583(0xffffffffd262e1e1, float:-2.43613057E11)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x0618
                r4 = r40
                r3 = 48
                int r0 = android.text.TextUtils.indexOf(r4, r3)     // Catch:{ all -> 0x0155 }
                r3 = 24
                int r32 = r0 + 24
                int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0155 }
                r3 = 16
                int r0 = r0 >> r3
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                int r5 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x0155 }
                int r3 = r5 + 1900
                r5 = -1
                byte r6 = (byte) r5     // Catch:{ all -> 0x0155 }
                r5 = 4
                int r7 = r6 + 4
                byte r5 = (byte) r7     // Catch:{ all -> 0x0155 }
                r7 = 3
                int r8 = r5 + -3
                byte r7 = (byte) r8     // Catch:{ all -> 0x0155 }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0155 }
                f(r6, r5, r7, r9)     // Catch:{ all -> 0x0155 }
                r5 = 0
                r6 = r9[r5]     // Catch:{ all -> 0x0155 }
                r37 = r6
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x0155 }
                r35 = 49915343(0x2f9a5cf, float:3.6682431E-37)
                r36 = 0
                r33 = r0
                r34 = r3
                r38 = r6
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
                goto L_0x061a
            L_0x0618:
                r4 = r40
            L_0x061a:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r5 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = -1243879409(0xffffffffb5dbe80f, float:-1.638431E-6)
                long r7 = (long) r0
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                long r12 = r0.getId()
                int r0 = (int) r12
                r3 = 236(0xec, float:3.31E-43)
                long r12 = (long) r3
                long r12 = r12 * r7
                r3 = 471(0x1d7, float:6.6E-43)
                long r14 = (long) r3
                long r14 = r14 * r5
                long r14 = r14 + r12
                r3 = -235(0xffffffffffffff15, float:NaN)
                long r12 = (long) r3
                r33 = r12
                r3 = -1
                long r11 = (long) r3
                long r35 = r7 ^ r11
                r3 = r10
                long r9 = (long) r0
                long r37 = r9 ^ r11
                long r37 = r35 | r37
                long r37 = r37 ^ r11
                long r37 = r5 | r37
                long r33 = r33 * r37
                long r33 = r33 + r14
                r0 = -470(0xfffffffffffffe2a, float:NaN)
                long r13 = (long) r0
                long r37 = r35 | r9
                long r37 = r37 ^ r11
                long r37 = r5 | r37
                long r13 = r13 * r37
                long r13 = r13 + r33
                r0 = 235(0xeb, float:3.3E-43)
                r15 = r3
                r40 = r4
                long r3 = (long) r0
                long r33 = r5 ^ r11
                long r7 = r33 | r7
                long r7 = r7 ^ r11
                long r5 = r35 | r5
                long r5 = r5 | r9
                long r5 = r5 ^ r11
                long r5 = r5 | r7
                long r3 = r3 * r5
                long r3 = r3 + r13
                r0 = 1615888997(0x60508265, float:6.009873E19)
                long r5 = (long) r0
                long r3 = r3 + r5
                r5 = 32
                long r6 = r3 >> r5
                int r0 = (int) r6
                int r5 = ~r1
                r6 = -699855477(0xffffffffd6490d8b, float:-5.5265001E13)
                r6 = r6 | r5
                int r6 = ~r6
                r7 = 699556404(0x29b26234, float:7.9218235E-14)
                r6 = r6 | r7
                r7 = -737370935(0xffffffffd40c9cc9, float:-2.41570336E12)
                r8 = r7 | r5
                int r8 = ~r8
                r6 = r6 | r8
                r8 = 737670006(0x2bf7f376, float:1.761798E-12)
                r8 = r8 | r1
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * -84
                r8 = 1905160562(0x718e7172, float:1.4106886E30)
                int r6 = r6 + r8
                r7 = r7 | r1
                int r7 = ~r7
                r8 = 699855476(0x29b6f274, float:8.1244825E-14)
                r7 = r7 | r8
                r8 = 737370934(0x2bf36336, float:1.7293725E-12)
                r8 = r8 | r5
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * -84
                int r7 = r7 + r6
                r6 = -737670007(0xffffffffd4080c89, float:-2.33730343E12)
                r6 = r6 | r8
                int r6 = r6 * 84
                int r6 = r6 + r7
                r0 = r0 & r6
                int r4 = (int) r3
                long r6 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r6
                int r6 = ~r3
                r7 = 118310841(0x70d47b9, float:1.0628738E-34)
                r7 = r7 | r6
                int r7 = ~r7
                r8 = -1335709690(0xffffffffb062b006, float:-8.2468465E-10)
                r7 = r7 | r8
                int r7 = r7 * 168
                r8 = -501357939(0xffffffffe21de28d, float:-7.281159E20)
                int r7 = r7 + r8
                r8 = 1335709689(0x4f9d4ff9, float:5.278528E9)
                r8 = r8 | r3
                int r8 = ~r8
                int r8 = r8 * 168
                int r8 = r8 + r7
                r7 = 1318915568(0x4e9d0df0, float:1.31746816E9)
                r6 = r6 | r7
                int r6 = ~r6
                r7 = 16794121(0x1004209, float:2.3557265E-38)
                r6 = r6 | r7
                r7 = -1217398849(0xffffffffb76ff7bf, float:-1.4303193E-5)
                r3 = r3 | r7
                int r3 = ~r3
                r3 = r3 | r6
                int r3 = r3 * 168
                int r3 = r3 + r8
                r3 = r3 & r4
                r4 = r0 ^ r3
                r0 = r0 & r3
                r0 = r0 | r4
                if (r0 == 0) goto L_0x06f6
                r3 = 1
                int r0 = r0 - r3
                r4 = r0 | 200(0xc8, float:2.8E-43)
                int r4 = r4 << r3
                r0 = r0 ^ 200(0xc8, float:2.8E-43)
                int r4 = r4 - r0
                r0 = r1 ^ r4
                goto L_0x06ff
            L_0x06f6:
                int r0 = f12934d
                int r0 = r0 + 55
                int r0 = r0 % 128
                f12932b = r0
                r0 = r1
            L_0x06ff:
                if (r0 == r1) goto L_0x0772
                r4 = 5
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r3 = 1
                int[] r4 = new int[r3]
                r7 = 0
                r6[r7] = r4
                int[] r8 = new int[r3]
                r6[r3] = r8
                int[] r3 = new int[r3]
                r9 = 4
                r6[r9] = r3
                int[] r8 = (int[]) r8
                r8[r7] = r1
                int[] r4 = (int[]) r4
                r4[r7] = r0
                r4 = 0
                r7 = 2
                r6[r7] = r4
                r7 = 3
                r6[r7] = r4
                r0 = -54164378(0xfffffffffcc58466, float:-8.204543E36)
                r0 = r0 | r5
                int r0 = ~r0
                r4 = 36194953(0x2284a89, float:1.2364081E-37)
                r0 = r0 | r4
                int r0 = r0 * -1188
                r7 = 1263956607(0x4b56727f, float:1.4054015E7)
                int r0 = r0 + r7
                r7 = 54164377(0x33a7b99, float:5.480237E-37)
                r1 = r1 | r7
                int r1 = ~r1
                r1 = r1 | r4
                r4 = 103403179(0x629ceab, float:3.1937203E-35)
                r4 = r4 | r5
                int r4 = ~r4
                r1 = r1 | r4
                int r1 = r1 * 594
                int r1 = r1 + r0
                r0 = r7 | r5
                int r0 = ~r0
                r5 = -121372604(0xfffffffff8c40044, float:-3.1802987E34)
                r0 = r0 | r5
                r0 = r0 | r4
                int r0 = r0 * 594
                int r0 = r0 + r1
                r1 = 16
                r4 = r0 & 16
                r0 = r0 | r1
                int r4 = r4 + r0
                r0 = r2 & r4
                r1 = r2 | r4
                int r0 = r0 + r1
                int r1 = r0 << 13
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r0
                return r6
            L_0x0772:
                r4 = 0
                int r0 = android.os.Process.myPid()
                int r0 = r0 >> 22
                int r0 = -r0
                int r0 = -r0
                r6 = 20
                r7 = r0 | 20
                r3 = 1
                int r7 = r7 << r3
                r0 = r0 ^ r6
                int r7 = r7 - r0
                int r0 = android.view.Gravity.getAbsoluteGravity(r4, r4)
                char r0 = (char) r0
                int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r8 = 16
                int r6 = r6 >> r8
                r8 = r6 & 141(0x8d, float:1.98E-43)
                r6 = r6 | 141(0x8d, float:1.98E-43)
                int r8 = r8 + r6
                r3 = 1
                java.lang.Object[] r6 = new java.lang.Object[r3]
                e(r7, r0, r8, r6)
                r0 = r6[r4]
                java.lang.String r0 = (java.lang.String) r0
                r6 = r40
                int r7 = android.text.TextUtils.indexOf(r6, r6, r4)
                r8 = 6
                int r7 = r7 + r8
                r8 = 33666(0x8382, float:4.7176E-41)
                r9 = 48
                int r10 = android.text.TextUtils.lastIndexOf(r6, r9, r4)
                int r8 = r8 - r10
                char r8 = (char) r8
                int r9 = android.graphics.Color.argb(r4, r4, r4, r4)
                r10 = r9 ^ 161(0xa1, float:2.26E-43)
                r9 = r9 & 161(0xa1, float:2.26E-43)
                r3 = 1
                int r9 = r9 << r3
                int r10 = r10 + r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                e(r7, r8, r10, r9)
                r7 = r9[r4]
                java.lang.String r7 = (java.lang.String) r7
                r8 = 2
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0155 }
                r9[r3] = r7     // Catch:{ all -> 0x0155 }
                r9[r4] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x081b
                int r0 = android.os.Process.myPid()     // Catch:{ all -> 0x0155 }
                int r0 = r0 >> 22
                r7 = 24
                int r32 = 24 - r0
                r0 = 0
                float r7 = android.util.TypedValue.complexToFraction(r4, r0, r0)     // Catch:{ all -> 0x0155 }
                int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                char r0 = (char) r7     // Catch:{ all -> 0x0155 }
                double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)     // Catch:{ all -> 0x0155 }
                r13 = 0
                int r4 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                int r4 = r4 + 1274
                r7 = -1
                byte r8 = (byte) r7     // Catch:{ all -> 0x0155 }
                r3 = 1
                int r7 = r8 + 1
                byte r7 = (byte) r7     // Catch:{ all -> 0x0155 }
                byte r10 = (byte) r7     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                f(r8, r7, r10, r13)     // Catch:{ all -> 0x0155 }
                r7 = 0
                r8 = r13[r7]     // Catch:{ all -> 0x0155 }
                r37 = r8
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                r8 = 2
                java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0155 }
                r10[r7] = r15     // Catch:{ all -> 0x0155 }
                r3 = 1
                r10[r3] = r15     // Catch:{ all -> 0x0155 }
                r35 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r36 = 0
                r33 = r0
                r34 = r4
                r38 = r10
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x081b:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r4 = 0
                java.lang.Object r0 = r0.invoke(r4, r9)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r7 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 861990926(0x3360f00e, float:5.2372393E-8)
                long r9 = (long) r0
                int r0 = android.os.Process.myTid()
                r4 = 55
                long r13 = (long) r4
                long r32 = r13 * r9
                r4 = -107(0xffffffffffffff95, float:NaN)
                long r3 = (long) r4
                long r35 = r3 * r7
                long r35 = r35 + r32
                r32 = r3
                r3 = -108(0xffffffffffffff94, float:NaN)
                long r3 = (long) r3
                long r37 = r9 ^ r11
                long r42 = r37 | r7
                long r42 = r42 ^ r11
                r44 = r13
                long r13 = (long) r0
                long r46 = r13 ^ r11
                long r48 = r46 | r7
                long r48 = r48 ^ r11
                long r42 = r42 | r48
                long r42 = r42 * r3
                long r42 = r42 + r35
                r0 = 54
                r35 = r3
                long r3 = (long) r0
                long r37 = r37 | r13
                long r37 = r37 ^ r11
                long r7 = r7 ^ r11
                long r7 = r7 | r9
                long r7 = r7 ^ r11
                long r37 = r37 | r7
                long r9 = r46 | r9
                long r9 = r9 ^ r11
                long r9 = r37 | r9
                long r9 = r9 * r3
                long r9 = r9 + r42
                long r7 = r7 | r13
                long r7 = r7 * r3
                long r7 = r7 + r9
                r0 = -2030729685(0xffffffff86f5862b, float:-9.23559E-35)
                long r9 = (long) r0
                long r7 = r7 + r9
                r9 = 32
                long r13 = r7 >> r9
                int r0 = (int) r13
                r9 = -335545633(0xffffffffebfffadf, float:-6.1892158E26)
                r9 = r9 | r1
                int r9 = ~r9
                int r9 = r9 * 623
                r10 = -1382923864(0xffffffffad9241a8, float:-1.6627436E-11)
                int r9 = r9 + r10
                r10 = 106498(0x1a002, float:1.49235E-40)
                r10 = r10 | r5
                int r10 = r10 * -623
                int r10 = r10 + r9
                r9 = -886332773(0xffffffffcb2ba29b, float:-1.1248283E7)
                r9 = r9 | r1
                int r9 = ~r9
                r13 = 335545632(0x14000520, float:6.463359E-27)
                r9 = r9 | r13
                r13 = 550893638(0x20d5f846, float:3.6247897E-19)
                r13 = r13 | r1
                int r13 = ~r13
                r9 = r9 | r13
                int r9 = r9 * 623
                int r9 = r9 + r10
                r0 = r0 & r9
                int r8 = (int) r7
                r7 = 2013112885(0x77fdaa35, float:1.02898696E34)
                r7 = r7 | r5
                int r7 = ~r7
                r9 = 844628000(0x32580020, float:1.2572883E-8)
                r7 = r7 | r9
                int r7 = r7 * -828
                r9 = -1754753727(0xffffffff97689541, float:-7.515163E-25)
                int r7 = r7 + r9
                r9 = 2013112885(0x77fdaa35, float:1.02898696E34)
                r9 = r9 | r5
                r10 = -828(0xfffffffffffffcc4, float:NaN)
                r13 = -410158760(0xffffffffe78d7958, float:-1.3361841E24)
                int r7 = android.support.v4.media.session.h.k(r9, r10, r7, r13)
                r7 = r7 & r8
                r0 = r0 | r7
                if (r0 == 0) goto L_0x08c7
                r0 = r1 & -263(0xfffffffffffffef9, float:NaN)
                r7 = r5 & 262(0x106, float:3.67E-43)
                r0 = r0 | r7
                goto L_0x08c8
            L_0x08c7:
                r0 = r1
            L_0x08c8:
                if (r0 == r1) goto L_0x097d
                r7 = 5
                java.lang.Object[] r3 = new java.lang.Object[r7]
                r4 = 1
                int[] r6 = new int[r4]
                r7 = 0
                r3[r7] = r6
                int[] r8 = new int[r4]
                r3[r4] = r8
                int[] r9 = new int[r4]
                r4 = 4
                r3[r4] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r1
                int[] r6 = (int[]) r6
                r6[r7] = r0
                r4 = 0
                r6 = 2
                r3[r6] = r4
                r6 = 3
                r3[r6] = r4
                r0 = 685785990(0x28e04386, float:2.489828E-14)
                r4 = r0 | r5
                int r4 = ~r4
                r5 = -737138591(0xffffffffd4102861, float:-2.47661095E12)
                r4 = r4 | r5
                int r4 = r4 * -245
                r5 = -157052058(0xfffffffff6a39366, float:-1.6588554E33)
                int r4 = r4 + r5
                r0 = r0 | r1
                int r0 = ~r0
                int r1 = r0 * -245
                int r1 = r1 + r4
                r4 = 735024792(0x2bcf9698, float:1.4750033E-12)
                r0 = r0 | r4
                int r0 = r0 * 245
                int r0 = r0 + r1
                r1 = 16
                r4 = r0 | 16
                r5 = 1
                int r4 = r4 << r5
                r0 = r0 ^ r1
                int r4 = r4 - r0
                int r0 = com.facetec.sdk.oj.d()
                int r1 = r4 * -519
                int r5 = r2 * 521
                int r5 = r5 + r1
                int r1 = ~r4
                int r6 = ~r2
                r7 = r1 ^ r6
                r1 = r1 & r6
                r1 = r1 | r7
                int r7 = ~r0
                r8 = r1 ^ r7
                r1 = r1 & r7
                r1 = r1 | r8
                int r1 = ~r1
                r7 = r2 ^ r0
                r2 = r2 & r0
                r2 = r2 | r7
                int r2 = ~r2
                r1 = r1 | r2
                int r1 = r1 * 520
                int r1 = -r1
                int r1 = -r1
                r2 = r5 ^ r1
                r1 = r1 & r5
                r5 = 1
                int r1 = r1 << r5
                int r2 = r2 + r1
                int r1 = ~r0
                r5 = r6 ^ r1
                r7 = r6 & r1
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r4 ^ r0
                r0 = r0 & r4
                r0 = r0 | r7
                int r7 = ~r0
                r8 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r8
                int r5 = r5 * -1040
                int r5 = r5 + r2
                int r2 = ~r4
                r7 = r2 ^ r1
                r1 = r1 & r2
                r1 = r1 | r7
                int r1 = ~r1
                r2 = r6 ^ r4
                r4 = r4 & r6
                r2 = r2 | r4
                int r2 = ~r2
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                int r0 = ~r0
                r0 = r0 | r1
                int r0 = r0 * 520
                int r0 = ~r0
                int r5 = r5 - r0
                r1 = 1
                int r5 = r5 - r1
                int r0 = r5 << 13
                r1 = r5 & r0
                int r1 = ~r1
                r0 = r0 | r5
                r0 = r0 & r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r7 = 0
                r1[r7] = r0
                return r3
            L_0x097d:
                r7 = 0
                int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r0 = r0 >> 8
                r9 = r0 ^ 31
                r0 = r0 & 31
                r8 = 1
                int r0 = r0 << r8
                int r9 = r9 + r0
                int r0 = android.view.KeyEvent.getDeadChar(r7, r7)
                int r0 = -r0
                int r0 = ~r0
                int r0 = 26142 - r0
                char r0 = (char) r0
                int r7 = android.view.ViewConfiguration.getJumpTapTimeout()
                r10 = 16
                int r7 = r7 >> r10
                int r7 = -r7
                r10 = r7 ^ 167(0xa7, float:2.34E-43)
                r7 = r7 & 167(0xa7, float:2.34E-43)
                r8 = 1
                int r7 = r7 << r8
                int r10 = r10 + r7
                java.lang.Object[] r7 = new java.lang.Object[r8]
                e(r9, r0, r10, r7)
                r9 = 0
                r0 = r7[r9]
                java.lang.String r0 = (java.lang.String) r0
                long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                int r7 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
                int r7 = -r7
                int r7 = ~r7
                r9 = 23
                int r10 = 23 - r7
                long r13 = android.os.SystemClock.uptimeMillis()
                int r7 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r7 = -r7
                int r7 = -r7
                r9 = -1
                int r7 = r7 + r9
                char r7 = (char) r7
                int r9 = android.view.ViewConfiguration.getLongPressTimeout()
                r13 = 16
                int r9 = r9 >> r13
                int r9 = -r9
                int r9 = ~r9
                int r9 = 197 - r9
                r8 = 1
                java.lang.Object[] r13 = new java.lang.Object[r8]
                e(r10, r7, r9, r13)
                r7 = 0
                r9 = r13[r7]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.text.TextUtils.indexOf(r6, r6, r7)
                int r7 = -r10
                int r7 = -r7
                r10 = r7 ^ 28
                r7 = r7 & 28
                int r7 = r7 << r8
                int r10 = r10 + r7
                int r7 = android.view.ViewConfiguration.getEdgeSlop()
                r13 = 16
                int r7 = r7 >> r13
                int r7 = -r7
                int r7 = -r7
                int r7 = ~r7
                int r7 = 9618 - r7
                char r7 = (char) r7
                int r13 = android.widget.ExpandableListView.getPackedPositionType(r25)
                int r13 = -r13
                int r13 = -r13
                r14 = r13 ^ 221(0xdd, float:3.1E-43)
                r13 = r13 & 221(0xdd, float:3.1E-43)
                r8 = 1
                int r13 = r13 << r8
                int r14 = r14 + r13
                java.lang.Object[] r13 = new java.lang.Object[r8]
                e(r10, r7, r14, r13)
                r7 = 0
                r10 = r13[r7]
                java.lang.String r10 = (java.lang.String) r10
                long r13 = android.os.SystemClock.elapsedRealtimeNanos()
                int r7 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r7 = -r7
                r13 = 15
                r14 = r7 & 15
                r7 = r7 | r13
                int r14 = r14 + r7
                int r7 = android.os.Process.myPid()
                int r7 = r7 >> 22
                int r7 = r7 + 22270
                char r7 = (char) r7
                long r37 = android.os.SystemClock.elapsedRealtimeNanos()
                int r13 = (r37 > r25 ? 1 : (r37 == r25 ? 0 : -1))
                int r13 = -r13
                r8 = r13 ^ 250(0xfa, float:3.5E-43)
                r13 = r13 & 250(0xfa, float:3.5E-43)
                r37 = r3
                r3 = 1
                int r4 = r13 << 1
                int r8 = r8 + r4
                java.lang.Object[] r4 = new java.lang.Object[r3]
                e(r14, r7, r8, r4)
                r7 = 0
                r4 = r4[r7]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r0 = new java.lang.String[]{r0, r9, r10, r4}
                r4 = 0
            L_0x0a40:
                r7 = 4
                if (r4 >= r7) goto L_0x0c5e
                int r7 = f12932b
                int r7 = r7 + 75
                int r8 = r7 % 128
                f12934d = r8
                r8 = 2
                int r7 = r7 % r8
                if (r7 != 0) goto L_0x0b4d
                r7 = r0[r4]
                r3 = 1
                java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                r9 = 0
                r8[r9] = r7     // Catch:{ all -> 0x0155 }
                r7 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0155 }
                if (r7 != 0) goto L_0x0aa1
                long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0155 }
                int r7 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                r10 = 23
                int r46 = 23 - r7
                int r7 = android.graphics.Color.blue(r9)     // Catch:{ all -> 0x0155 }
                int r7 = r7 + 24219
                char r7 = (char) r7     // Catch:{ all -> 0x0155 }
                int r10 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x0155 }
                int r9 = 2019 - r10
                r10 = -1
                byte r13 = (byte) r10     // Catch:{ all -> 0x0155 }
                r10 = 3
                int r14 = r13 + 3
                byte r10 = (byte) r14     // Catch:{ all -> 0x0155 }
                r14 = 2
                int r3 = r10 + -2
                byte r3 = (byte) r3     // Catch:{ all -> 0x0155 }
                r14 = 1
                java.lang.Object[] r2 = new java.lang.Object[r14]     // Catch:{ all -> 0x0155 }
                f(r13, r10, r3, r2)     // Catch:{ all -> 0x0155 }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x0155 }
                r51 = r2
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r2 = new java.lang.Class[r14]     // Catch:{ all -> 0x0155 }
                r2[r3] = r15     // Catch:{ all -> 0x0155 }
                r49 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r50 = 0
                r47 = r7
                r48 = r9
                r52 = r2
                java.lang.Object r7 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x0aa1:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0155 }
                r2 = 0
                java.lang.Object r3 = r7.invoke(r2, r8)     // Catch:{ all -> 0x0155 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0155 }
                long r2 = r3.longValue()     // Catch:{ all -> 0x0155 }
                r7 = 886586178(0x34d83b42, float:4.027625E-7)
                long r7 = (long) r7
                java.lang.Thread r9 = java.lang.Thread.currentThread()
                long r13 = r9.getId()
                int r9 = (int) r13
                r13 = 46
                long r13 = (long) r13
                long r42 = r13 * r7
                long r13 = r13 * r2
                long r13 = r13 + r42
                r10 = -90
                r40 = r0
                long r0 = (long) r10
                long r42 = r2 ^ r11
                long r9 = (long) r9
                long r46 = r9 ^ r11
                long r48 = r42 | r46
                long r48 = r48 ^ r11
                long r48 = r7 | r48
                long r0 = r0 * r48
                long r0 = r0 + r13
                r13 = -45
                long r13 = (long) r13
                long r48 = r42 | r9
                long r48 = r48 ^ r11
                long r2 = r2 | r7
                long r2 = r2 ^ r11
                long r2 = r48 | r2
                long r13 = r13 * r2
                long r13 = r13 + r0
                r0 = 45
                long r0 = (long) r0
                long r2 = r7 ^ r11
                long r2 = r2 | r9
                long r2 = r2 ^ r11
                long r2 = r42 | r2
                long r7 = r46 | r7
                long r7 = r7 ^ r11
                long r2 = r2 | r7
                long r0 = r0 * r2
                long r0 = r0 + r13
                r2 = -1753087158(0xffffffff9782034a, float:-8.401883E-25)
                long r2 = (long) r2
                long r0 = r0 + r2
                r2 = 70
                long r7 = r0 >> r2
                int r2 = (int) r7
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r7 = r3.totalMemory()
                int r3 = (int) r7
                r7 = -159391763(0xfffffffff67fdfed, float:-1.2974389E33)
                r7 = r7 | r3
                int r7 = ~r7
                r8 = 657728(0xa0940, float:9.21673E-40)
                r8 = r8 | r7
                int r8 = r8 * -476
                r9 = -1105729742(0xffffffffbe17e732, float:-0.14834288)
                int r8 = r8 + r9
                int r7 = r7 * 952
                int r7 = r7 + r8
                int r3 = ~r3
                r8 = -159391763(0xfffffffff67fdfed, float:-1.2974389E33)
                r3 = r3 | r8
                int r3 = ~r3
                int r3 = r3 * 476
                int r3 = r3 + r7
                r2 = r2 & r3
                int r1 = (int) r0
                r0 = -891296845(0xffffffffcadfe3b3, float:-7336409.5)
                r0 = r0 | r5
                int r0 = ~r0
                r3 = -545929566(0xffffffffdf75c6a2, float:-1.7710021E19)
                r7 = r3 | r0
                int r7 = r7 * 764
                r8 = 1468505497(0x57879d99, float:2.98221893E14)
                int r7 = r7 + r8
                r3 = r3 | r5
                int r3 = ~r3
                r8 = 9052433(0x8a2111, float:1.268516E-38)
                r3 = r3 | r8
                int r3 = r3 * -1528
                int r3 = r3 + r7
                r7 = 363472145(0x15aa2511, float:6.8720934E-26)
                r0 = r0 | r7
                int r0 = r0 * 764
                int r0 = r0 + r3
                r0 = r0 & r1
                r0 = r0 | r2
                r3 = r69
                if (r0 == 0) goto L_0x0c55
                goto L_0x0c4c
            L_0x0b4d:
                r40 = r0
                r0 = r40[r4]
                r1 = 1
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                r3 = 0
                r2[r3] = r0     // Catch:{ all -> 0x0155 }
                r0 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x0ba2
                r7 = 48
                int r0 = android.text.TextUtils.indexOf(r6, r7, r3)     // Catch:{ all -> 0x0155 }
                int r46 = 22 - r0
                int r0 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x0155 }
                int r0 = 24218 - r0
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0155 }
                r7 = 16
                int r3 = r3 >> r7
                int r3 = 2019 - r3
                r7 = -1
                byte r8 = (byte) r7     // Catch:{ all -> 0x0155 }
                r7 = 3
                int r9 = r8 + 3
                byte r7 = (byte) r9     // Catch:{ all -> 0x0155 }
                r9 = 2
                int r10 = r7 + -2
                byte r9 = (byte) r10     // Catch:{ all -> 0x0155 }
                r1 = 1
                java.lang.Object[] r10 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                f(r8, r7, r9, r10)     // Catch:{ all -> 0x0155 }
                r7 = 0
                r8 = r10[r7]     // Catch:{ all -> 0x0155 }
                r51 = r8
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r8 = new java.lang.Class[r1]     // Catch:{ all -> 0x0155 }
                r8[r7] = r15     // Catch:{ all -> 0x0155 }
                r49 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r50 = 0
                r47 = r0
                r48 = r3
                r52 = r8
                java.lang.Object r0 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x0ba2:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r2)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r2 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = -367384875(0xffffffffea1a26d5, float:-4.658949E25)
                long r7 = (long) r0
                long r9 = android.os.Process.getElapsedCpuTime()
                int r0 = (int) r9
                r9 = 1058(0x422, float:1.483E-42)
                long r9 = (long) r9
                r13 = 530(0x212, float:7.43E-43)
                long r13 = (long) r13
                long r42 = r13 * r7
                long r42 = r42 + r9
                long r13 = r13 * r2
                long r13 = r13 + r42
                r9 = 529(0x211, float:7.41E-43)
                long r9 = (long) r9
                r42 = r2
                long r1 = (long) r0
                long r46 = r1 ^ r11
                long r46 = r46 | r7
                long r46 = r46 ^ r11
                long r48 = r7 | r42
                long r48 = r48 ^ r11
                long r46 = r46 | r48
                long r46 = r46 * r9
                long r46 = r46 + r13
                long r13 = r42 ^ r11
                long r0 = r7 | r1
                long r0 = r0 ^ r11
                long r0 = r0 | r13
                long r9 = r9 * r0
                long r9 = r9 + r46
                r0 = -499116105(0xffffffffe24017b7, float:-8.858709E20)
                long r0 = (long) r0
                long r9 = r9 + r0
                r1 = 32
                long r2 = r9 >> r1
                int r0 = (int) r2
                r1 = -435519014(0xffffffffe60a81da, float:-1.6352048E23)
                r1 = r1 | r5
                int r1 = ~r1
                r2 = 431248901(0x19b45605, float:1.8646307E-23)
                r1 = r1 | r2
                int r1 = r1 * 168
                r2 = 501358106(0x1de21e1a, float:5.9852826E-21)
                int r1 = r1 + r2
                r2 = -431248902(0xffffffffe64ba9fa, float:-2.4044398E23)
                r3 = r69
                r2 = r2 | r3
                int r2 = ~r2
                int r2 = r2 * 168
                int r2 = r2 + r1
                r1 = -1001707398(0xffffffffc44b287a, float:-812.63245)
                r1 = r1 | r5
                int r1 = ~r1
                r7 = 570458496(0x22008180, float:1.7415791E-18)
                r1 = r1 | r7
                r7 = -4270113(0xffffffffffbed7df, float:NaN)
                r7 = r7 | r3
                int r7 = ~r7
                r1 = r1 | r7
                int r1 = r1 * 168
                int r1 = r1 + r2
                r0 = r0 & r1
                int r1 = (int) r9
                r2 = -573216787(0xffffffffddd567ed, float:-1.92219E18)
                r2 = r2 | r5
                int r2 = r2 * -369
                r7 = 802172634(0x2fd02eda, float:3.786827E-10)
                int r2 = r2 + r7
                r7 = 578796822(0x227fbd16, float:3.4659046E-18)
                r7 = r7 | r5
                int r7 = ~r7
                r8 = -858429588(0xffffffffccd5676c, float:-1.11885152E8)
                r7 = r7 | r8
                int r7 = r7 * -369
                int r7 = r7 + r2
                r2 = -578796823(0xffffffffdd8042e9, float:-1.1552757E18)
                r2 = r2 | r3
                int r2 = ~r2
                r8 = 5580036(0x552504, float:7.819296E-39)
                r2 = r2 | r8
                r8 = -285212802(0xffffffffeeffff7e, float:-3.9613774E28)
                r8 = r8 | r5
                int r8 = ~r8
                r2 = r2 | r8
                int r2 = r2 * 369
                int r2 = r2 + r7
                r1 = r1 & r2
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                if (r0 == 0) goto L_0x0c55
            L_0x0c4c:
                int r4 = r4 + 252
                r0 = r3 & r4
                int r0 = ~r0
                r1 = r3 | r4
                r0 = r0 & r1
                goto L_0x0c60
            L_0x0c55:
                int r4 = r4 + 1
                r2 = r71
                r1 = r3
                r0 = r40
                goto L_0x0a40
            L_0x0c5e:
                r3 = r1
                r0 = r3
            L_0x0c60:
                if (r0 == r3) goto L_0x0cd4
                int r1 = f12932b
                int r1 = r1 + 67
                int r1 = r1 % 128
                f12934d = r1
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r4 = new int[r1]
                r5 = 0
                r2[r5] = r4
                int[] r6 = new int[r1]
                r2[r1] = r6
                int[] r7 = new int[r1]
                r1 = 4
                r2[r1] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r3
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r1 = 0
                r3 = 2
                r2[r3] = r1
                r3 = 3
                r2[r3] = r1
                long r0 = android.os.SystemClock.uptimeMillis()
                int r1 = (int) r0
                r0 = -560738660(0xffffffffde93ce9c, float:-5.3253108E18)
                r0 = r0 | r1
                int r0 = ~r0
                r3 = 7082049(0x6c1041, float:9.924064E-39)
                r0 = r0 | r3
                int r0 = r0 * -566
                r3 = -237288761(0xfffffffff1db42c7, float:-2.1714543E30)
                int r0 = r0 + r3
                r3 = -553656611(0xffffffffdeffdedd, float:-9.2187085E18)
                r1 = r1 | r3
                int r1 = ~r1
                int r1 = r1 * 566
                int r1 = r1 + r0
                r3 = 16
                r0 = r1 | 16
                r4 = 1
                int r0 = r0 << r4
                r1 = r1 ^ r3
                int r0 = r0 - r1
                r1 = r71
                r3 = r1 & r0
                r0 = r0 | r1
                int r3 = r3 + r0
                int r0 = r3 << 13
                r1 = r3 & r0
                int r1 = ~r1
                r0 = r0 | r3
                r0 = r0 & r1
                int r1 = r0 >>> 17
                int r3 = ~r1
                r3 = r3 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r3
                r1 = 5
                int r1 = r0 << 5
                r3 = r0 & r1
                int r3 = ~r3
                r0 = r0 | r1
                r0 = r0 & r3
                r1 = 4
                r1 = r2[r1]
                int[] r1 = (int[]) r1
                r3 = 0
                r1[r3] = r0
                return r2
            L_0x0cd4:
                r1 = r71
                int r0 = android.view.KeyEvent.keyCodeFromString(r6)
                int r0 = -r0
                int r0 = -r0
                r4 = r0 ^ 13
                r0 = r0 & 13
                r2 = 1
                int r0 = r0 << r2
                int r4 = r4 + r0
                int r0 = android.view.KeyEvent.keyCodeFromString(r6)
                int r0 = 26303 - r0
                char r0 = (char) r0
                int r7 = android.view.ViewConfiguration.getEdgeSlop()
                r8 = 16
                int r7 = r7 >> r8
                int r7 = 263 - r7
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r4, r0, r7, r8)
                r4 = 0
                r0 = r8[r4]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r7[r4] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x0d4d
                int r0 = android.widget.ExpandableListView.getPackedPositionType(r25)     // Catch:{ all -> 0x0155 }
                r8 = 24
                int r46 = 24 - r0
                float r0 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x0155 }
                r4 = 52382(0xcc9e, float:7.3403E-41)
                r8 = 0
                int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                int r4 = r4 - r0
                char r0 = (char) r4     // Catch:{ all -> 0x0155 }
                int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0155 }
                r8 = 16
                int r4 = r4 >> r8
                int r4 = 1923 - r4
                r8 = -1
                byte r9 = (byte) r8     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r8 = r9 + 1
                byte r8 = (byte) r8     // Catch:{ all -> 0x0155 }
                byte r10 = (byte) r8     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r13 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r9, r8, r10, r13)     // Catch:{ all -> 0x0155 }
                r8 = 0
                r9 = r13[r8]     // Catch:{ all -> 0x0155 }
                r51 = r9
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x0155 }
                r9[r8] = r15     // Catch:{ all -> 0x0155 }
                r49 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r50 = 0
                r47 = r0
                r48 = r4
                r52 = r9
                java.lang.Object r0 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x0d4d:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r4 = 0
                java.lang.Object r0 = r0.invoke(r4, r7)     // Catch:{ all -> 0x0155 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0155 }
                if (r0 == 0) goto L_0x0d8e
                r4 = 0
                int r7 = android.view.View.combineMeasuredStates(r4, r4)
                int r4 = -r7
                int r4 = ~r4
                int r4 = 8 - r4
                int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r8 = 16
                int r7 = r7 >> r8
                char r7 = (char) r7
                r8 = 0
                float r9 = android.graphics.PointF.length(r8, r8)
                int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
                int r9 = r9 + 276
                r2 = 1
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r4, r7, r9, r8)
                r4 = 0
                r7 = r8[r4]
                java.lang.String r7 = (java.lang.String) r7
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto L_0x0d8e
                int r0 = f12934d
                int r0 = r0 + 101
                int r0 = r0 % 128
                f12932b = r0
                r0 = r3 ^ 250(0xfa, float:3.5E-43)
                goto L_0x0d8f
            L_0x0d8e:
                r0 = r3
            L_0x0d8f:
                if (r0 == r3) goto L_0x0df8
                int r4 = f12934d
                r6 = r4 ^ 57
                r4 = r4 & 57
                r2 = 1
                int r4 = r4 << r2
                int r6 = r6 + r4
                int r6 = r6 % 128
                f12932b = r6
                r4 = 5
                java.lang.Object[] r6 = new java.lang.Object[r4]
                int[] r4 = new int[r2]
                r7 = 0
                r6[r7] = r4
                int[] r8 = new int[r2]
                r6[r2] = r8
                int[] r9 = new int[r2]
                r2 = 4
                r6[r2] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r3
                int[] r4 = (int[]) r4
                r4[r7] = r0
                r2 = 0
                r4 = 2
                r6[r4] = r2
                r4 = 3
                r6[r4] = r2
                r0 = 68260738(0x4119382, float:1.71124E-36)
                r0 = r0 | r5
                int r0 = r0 * 1324
                r2 = 1812890907(0x6c0e851b, float:6.8918416E26)
                int r0 = r0 + r2
                r2 = 639475590(0x261d9f86, float:5.468651E-16)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = -590236789(0xffffffffdcd1b38b, float:-4.72205438E17)
                r3 = r3 | r4
                int r3 = ~r3
                r2 = r2 | r3
                r3 = -1324(0xfffffffffffffad4, float:NaN)
                r4 = -1946555986(0xffffffff8bf9e9ae, float:-9.6262913E-32)
                int r0 = android.support.v4.media.session.h.k(r2, r3, r0, r4)
                int r0 = -r0
                int r0 = -r0
                r2 = r1 ^ r0
                r0 = r0 & r1
                r1 = 1
                int r0 = r0 << r1
                int r2 = r2 + r0
                int r0 = r2 << 13
                r0 = r0 ^ r2
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r9 = (int[]) r9
                r1 = 0
                r9[r1] = r0
                return r6
            L_0x0df8:
                int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r4 = 24
                int r0 = r0 >> r4
                int r0 = r0 + 17
                r4 = 48
                int r7 = android.text.TextUtils.lastIndexOf(r6, r4)
                r4 = r7 & 24528(0x5fd0, float:3.4371E-41)
                r7 = r7 | 24528(0x5fd0, float:3.4371E-41)
                int r4 = r4 + r7
                char r4 = (char) r4
                int r7 = android.view.ViewConfiguration.getEdgeSlop()
                r8 = 16
                int r7 = r7 >> r8
                int r7 = -r7
                r8 = r7 & 285(0x11d, float:4.0E-43)
                r7 = r7 | 285(0x11d, float:4.0E-43)
                int r8 = r8 + r7
                r2 = 1
                java.lang.Object[] r7 = new java.lang.Object[r2]
                e(r0, r4, r8, r7)
                r4 = 0
                r0 = r7[r4]
                java.lang.String r0 = (java.lang.String) r0
                int r7 = android.view.View.getDefaultSize(r4, r4)
                r4 = r7 & 6
                r8 = 6
                r7 = r7 | r8
                int r4 = r4 + r7
                long r7 = android.os.SystemClock.currentThreadTimeMillis()
                r9 = -1
                r13 = 43635(0xaa73, float:6.1146E-41)
                int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                int r14 = r14 + r13
                char r7 = (char) r14
                r8 = 0
                long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)
                int r13 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
                int r9 = -r13
                r10 = r9 ^ 301(0x12d, float:4.22E-43)
                r9 = r9 & 301(0x12d, float:4.22E-43)
                r2 = 1
                int r9 = r9 << r2
                int r10 = r10 + r9
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r4, r7, r10, r9)
                r4 = r9[r8]
                java.lang.String r4 = (java.lang.String) r4
                java.io.File r7 = new java.io.File
                r7.<init>(r0)
                boolean r0 = r7.exists()
                if (r0 == 0) goto L_0x0eb7
                boolean r0 = r7.isFile()
                if (r0 == 0) goto L_0x0eb7
                java.util.Scanner r0 = new java.util.Scanner     // Catch:{ IOException -> 0x0ea8 }
                java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0ea8 }
                r8.<init>(r7)     // Catch:{ IOException -> 0x0ea8 }
                r0.<init>(r8)     // Catch:{ IOException -> 0x0ea8 }
                r7 = 0
                int r8 = android.view.View.combineMeasuredStates(r7, r7)     // Catch:{ IOException -> 0x0ea8 }
                int r8 = -r8
                r9 = 2
                r10 = r8 ^ 2
                r8 = r8 & r9
                r2 = 1
                int r8 = r8 << r2
                int r10 = r10 + r8
                int r8 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ IOException -> 0x0ea8 }
                int r8 = -r8
                int r8 = ~r8     // Catch:{ IOException -> 0x0ea8 }
                int r8 = 6319 - r8
                char r8 = (char) r8     // Catch:{ IOException -> 0x0ea8 }
                r9 = 48
                int r13 = android.text.TextUtils.lastIndexOf(r6, r9, r7, r7)     // Catch:{ IOException -> 0x0ea8 }
                r9 = r13 & 309(0x135, float:4.33E-43)
                r13 = r13 | 309(0x135, float:4.33E-43)
                int r9 = r9 + r13
                r2 = 1
                java.lang.Object[] r13 = new java.lang.Object[r2]     // Catch:{ IOException -> 0x0ea8 }
                e(r10, r8, r9, r13)     // Catch:{ IOException -> 0x0ea8 }
                r8 = r13[r7]     // Catch:{ IOException -> 0x0ea8 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x0ea8 }
                java.util.Scanner r0 = r0.useDelimiter(r8)     // Catch:{ IOException -> 0x0ea8 }
                boolean r7 = r0.hasNext()     // Catch:{ IOException -> 0x0ea8 }
                if (r7 == 0) goto L_0x0eaa
                java.lang.String r7 = r0.next()     // Catch:{ IOException -> 0x0ea8 }
                goto L_0x0eab
            L_0x0ea8:
                goto L_0x0eb7
            L_0x0eaa:
                r7 = r6
            L_0x0eab:
                r0.close()     // Catch:{ IOException -> 0x0ea8 }
                boolean r0 = r7.contains(r4)     // Catch:{ IOException -> 0x0ea8 }
                if (r0 == 0) goto L_0x0eb7
                r2 = 1
            L_0x0eb5:
                r4 = 1
                goto L_0x0eb9
            L_0x0eb7:
                r2 = 0
                goto L_0x0eb5
            L_0x0eb9:
                r0 = r2 ^ 1
                if (r0 == r4) goto L_0x0ec4
                r0 = r3 & 251(0xfb, float:3.52E-43)
                int r0 = ~r0
                r4 = r3 | 251(0xfb, float:3.52E-43)
                r0 = r0 & r4
                goto L_0x0ec5
            L_0x0ec4:
                r0 = r3
            L_0x0ec5:
                if (r0 == r3) goto L_0x0f35
                r4 = 5
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r2 = 1
                int[] r4 = new int[r2]
                r7 = 0
                r6[r7] = r4
                int[] r8 = new int[r2]
                r6[r2] = r8
                int[] r9 = new int[r2]
                r2 = 4
                r6[r2] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r3
                int[] r4 = (int[]) r4
                r4[r7] = r0
                r2 = 0
                r4 = 2
                r6[r4] = r2
                r4 = 3
                r6[r4] = r2
                r0 = 195888031(0xbad039f, float:6.6642624E-32)
                r0 = r0 | r3
                int r0 = ~r0
                r2 = 68178976(0x4105420, float:1.6965747E-36)
                r0 = r0 | r2
                r2 = 245126833(0xe9c56b1, float:3.854045E-30)
                r3 = r5 | r2
                r4 = -18940175(0xfffffffffedefef1, float:-1.4820617E38)
                r4 = r4 | r5
                int r4 = ~r4
                r0 = r0 | r4
                int r0 = r0 * 886
                r4 = -1914572803(0xffffffff8de1effd, float:-1.3924471E-30)
                int r0 = r0 + r4
                r4 = -195888032(0xfffffffff452fc60, float:-6.686408E31)
                r4 = r4 | r5
                int r4 = ~r4
                r2 = r2 | r4
                int r2 = r2 * -1772
                int r2 = r2 + r0
                r0 = 886(0x376, float:1.242E-42)
                int r3 = ~r3
                r4 = 16
                int r0 = android.support.v4.media.session.h.k(r3, r0, r2, r4)
                int r0 = ~r0
                int r0 = r1 - r0
                r1 = 1
                int r0 = r0 - r1
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r9 = (int[]) r9
                r2 = 0
                r9[r2] = r0
                return r6
            L_0x0f35:
                r2 = 0
                int r0 = android.os.Process.getGidForName(r6)
                r7 = r0 & 24
                r8 = 24
                r0 = r0 | r8
                int r7 = r7 + r0
                int r0 = android.os.Process.getThreadPriority(r2)
                r8 = 20
                int r0 = r0 + r8
                r8 = 6
                int r0 = r0 >> r8
                char r0 = (char) r0
                int r8 = android.text.TextUtils.getOffsetBefore(r6, r2)
                int r8 = -r8
                r9 = r8 ^ 310(0x136, float:4.34E-43)
                r8 = r8 & 310(0x136, float:4.34E-43)
                r4 = 1
                int r8 = r8 << r4
                int r9 = r9 + r8
                java.lang.Object[] r8 = new java.lang.Object[r4]
                e(r7, r0, r9, r8)
                r0 = r8[r2]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                r7[r2] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x0fb2
                r8 = 0
                float r0 = android.util.TypedValue.complexToFraction(r2, r8, r8)     // Catch:{ all -> 0x0155 }
                int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                r8 = 24
                int r46 = r0 + 24
                double r8 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)     // Catch:{ all -> 0x0155 }
                r13 = 0
                r0 = 52382(0xcc9e, float:7.3403E-41)
                int r2 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                int r0 = r0 - r2
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                r2 = 48
                int r8 = android.text.TextUtils.lastIndexOf(r6, r2)     // Catch:{ all -> 0x0155 }
                int r2 = 1922 - r8
                r8 = -1
                byte r9 = (byte) r8     // Catch:{ all -> 0x0155 }
                r4 = 1
                int r8 = r9 + 1
                byte r8 = (byte) r8     // Catch:{ all -> 0x0155 }
                byte r10 = (byte) r8     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                f(r9, r8, r10, r13)     // Catch:{ all -> 0x0155 }
                r8 = 0
                r9 = r13[r8]     // Catch:{ all -> 0x0155 }
                r51 = r9
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r9 = new java.lang.Class[r4]     // Catch:{ all -> 0x0155 }
                r9[r8] = r15     // Catch:{ all -> 0x0155 }
                r49 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r50 = 0
                r47 = r0
                r48 = r2
                r52 = r9
                java.lang.Object r0 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x0fb2:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r7)     // Catch:{ all -> 0x0155 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0155 }
                java.lang.String r0 = r0.toLowerCase()
                int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r7 = 16
                int r2 = r2 >> r7
                r7 = 4
                int r2 = r2 + r7
                r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r8 = 0
                int r9 = android.graphics.Color.rgb(r8, r8, r8)
                int r7 = r7 - r9
                char r7 = (char) r7
                int r8 = android.os.Process.getGidForName(r6)
                int r8 = -r8
                r9 = r8 | 332(0x14c, float:4.65E-43)
                r4 = 1
                int r9 = r9 << r4
                r8 = r8 ^ 332(0x14c, float:4.65E-43)
                int r9 = r9 - r8
                java.lang.Object[] r8 = new java.lang.Object[r4]
                e(r2, r7, r9, r8)
                r2 = 0
                r7 = r8[r2]
                java.lang.String r7 = (java.lang.String) r7
                boolean r0 = r0.contains(r7)
                if (r0 == 0) goto L_0x1009
                int r0 = f12932b
                r2 = r0 & 83
                r0 = r0 | 83
                int r2 = r2 + r0
                int r0 = r2 % 128
                f12934d = r0
                r7 = 2
                int r2 = r2 % r7
                if (r2 != 0) goto L_0x1003
                r0 = r3 & 20384(0x4fa0, float:2.8564E-41)
                int r0 = ~r0
                r2 = r3 | 20384(0x4fa0, float:2.8564E-41)
            L_0x1001:
                r0 = r0 & r2
                goto L_0x100a
            L_0x1003:
                r0 = r3 & 264(0x108, float:3.7E-43)
                int r0 = ~r0
                r2 = r3 | 264(0x108, float:3.7E-43)
                goto L_0x1001
            L_0x1009:
                r0 = r3
            L_0x100a:
                if (r0 == r3) goto L_0x1087
                r2 = 5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r6 = 0
                r5[r6] = r4
                int[] r7 = new int[r2]
                r5[r2] = r7
                int[] r8 = new int[r2]
                r2 = 4
                r5[r2] = r8
                int[] r7 = (int[]) r7
                r7[r6] = r3
                int[] r4 = (int[]) r4
                r4[r6] = r0
                r2 = 0
                r3 = 2
                r5[r3] = r2
                r3 = 3
                r5[r3] = r2
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                long r2 = r0.getId()
                int r0 = (int) r2
                int r2 = ~r0
                r3 = -484466383(0xffffffffe31fa131, float:-2.9446474E21)
                r3 = r3 | r2
                int r3 = ~r3
                r4 = 482349248(0x1cc010c0, float:1.2709824E-21)
                r3 = r3 | r4
                int r3 = r3 * -108
                r4 = -412690523(0xffffffffe766d7a5, float:-1.0901222E24)
                int r3 = r3 + r4
                r4 = -533705185(0xffffffffe0304e1f, float:-5.0816503E19)
                r4 = r4 | r0
                int r4 = ~r4
                r6 = -535822319(0xffffffffe0100011, float:-4.150525E19)
                r4 = r4 | r6
                r7 = 533705184(0x1fcfb1e0, float:8.796218E-20)
                r2 = r2 | r7
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 54
                int r2 = r2 + r3
                r0 = r0 | r6
                int r0 = r0 * 54
                int r0 = r0 + r2
                r2 = 16
                r3 = r0 | 16
                r4 = 1
                int r3 = r3 << r4
                r0 = r0 ^ r2
                int r3 = r3 - r0
                int r0 = ~r3
                int r0 = r1 - r0
                int r0 = r0 - r4
                int r1 = r0 << 13
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 4
                r1 = r5[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r5
            L_0x1087:
                r0 = 48
                char r4 = android.text.AndroidCharacter.getMirror(r0)
                r0 = r4 ^ -6
                r4 = r4 & -6
                r2 = 1
                int r4 = r4 << r2
                int r0 = r0 + r4
                int r4 = android.text.TextUtils.getTrimmedLength(r6)
                char r4 = (char) r4
                r7 = 0
                int r8 = android.text.TextUtils.indexOf(r6, r6, r7, r7)
                int r8 = 337 - r8
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r0, r4, r8, r9)
                r0 = r9[r7]
                r46 = r0
                java.lang.String r46 = (java.lang.String) r46
                int r0 = android.view.KeyEvent.normalizeMetaState(r7)
                int r0 = r0 + 40
                int r4 = android.text.TextUtils.getOffsetBefore(r6, r7)
                char r4 = (char) r4
                long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = 379 - r10
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r0, r4, r8, r9)
                r0 = r9[r7]
                r47 = r0
                java.lang.String r47 = (java.lang.String) r47
                int r0 = android.view.ViewConfiguration.getTouchSlop()
                int r0 = r0 >> 8
                int r0 = 27 - r0
                r4 = 48
                int r8 = android.text.TextUtils.indexOf(r6, r4, r7)
                int r4 = -r8
                int r4 = -r4
                r8 = r4 & 1
                r4 = r4 | r2
                int r8 = r8 + r4
                char r4 = (char) r8
                long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = 419 - r10
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r0, r4, r8, r9)
                r0 = r9[r7]
                r48 = r0
                java.lang.String r48 = (java.lang.String) r48
                int r0 = android.view.ViewConfiguration.getTouchSlop()
                int r0 = r0 >> 8
                int r0 = -r0
                int r0 = ~r0
                int r0 = 26 - r0
                int r4 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                r7 = -1
                int r13 = -1 - r4
                char r4 = (char) r13
                int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r8 = 16
                int r7 = r7 >> r8
                r8 = r7 ^ 446(0x1be, float:6.25E-43)
                r7 = r7 & 446(0x1be, float:6.25E-43)
                r2 = 1
                int r7 = r7 << r2
                int r8 = r8 + r7
                java.lang.Object[] r7 = new java.lang.Object[r2]
                e(r0, r4, r8, r7)
                r4 = 0
                r0 = r7[r4]
                r49 = r0
                java.lang.String r49 = (java.lang.String) r49
                int r0 = android.text.TextUtils.indexOf(r6, r6, r4, r4)
                int r0 = -r0
                int r0 = ~r0
                int r0 = 26 - r0
                r7 = 48
                int r8 = android.text.TextUtils.indexOf(r6, r7, r4, r4)
                int r7 = 18617 - r8
                char r7 = (char) r7
                int r8 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r9 = 16
                int r8 = r8 >> r9
                int r8 = 473 - r8
                r2 = 1
                java.lang.Object[] r10 = new java.lang.Object[r2]
                e(r0, r7, r8, r10)
                r0 = r10[r4]
                r50 = r0
                java.lang.String r50 = (java.lang.String) r50
                int r0 = android.view.ViewConfiguration.getPressedStateDuration()
                int r0 = r0 >> r9
                int r0 = -r0
                r7 = r0 & 27
                r0 = r0 | 27
                int r7 = r7 + r0
                int r0 = android.graphics.Color.argb(r4, r4, r4, r4)
                char r0 = (char) r0
                long r8 = android.os.Process.getElapsedCpuTime()
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                r8 = r10 ^ 499(0x1f3, float:6.99E-43)
                r9 = r10 & 499(0x1f3, float:6.99E-43)
                r2 = 1
                int r9 = r9 << r2
                int r8 = r8 + r9
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r7, r0, r8, r9)
                r0 = r9[r4]
                r51 = r0
                java.lang.String r51 = (java.lang.String) r51
                java.lang.String[] r0 = new java.lang.String[]{r46, r47, r48, r49, r50, r51}
                r4 = 0
            L_0x1171:
                r7 = 6
                if (r4 >= r7) goto L_0x1204
                int r7 = f12934d
                r8 = r7 ^ 39
                r7 = r7 & 39
                r2 = 1
                int r7 = r7 << r2
                int r8 = r8 + r7
                int r8 = r8 % 128
                f12932b = r8
                r7 = r0[r4]
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r9 = 0
                r8[r9] = r7     // Catch:{ all -> 0x0155 }
                r7 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0155 }
                if (r7 != 0) goto L_0x11d7
                long r13 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0155 }
                int r7 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                r10 = 23
                int r46 = r7 + 23
                long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x0155 }
                r7 = 52383(0xcc9f, float:7.3404E-41)
                int r9 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r9 = r9 + r7
                char r7 = (char) r9     // Catch:{ all -> 0x0155 }
                int r9 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0155 }
                int r9 = r9 >> 8
                int r9 = r9 + 1923
                r10 = -1
                byte r13 = (byte) r10     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r10 = r13 + 1
                byte r10 = (byte) r10     // Catch:{ all -> 0x0155 }
                byte r14 = (byte) r10     // Catch:{ all -> 0x0155 }
                r34 = r0
                java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r13, r10, r14, r0)     // Catch:{ all -> 0x0155 }
                r10 = 0
                r0 = r0[r10]     // Catch:{ all -> 0x0155 }
                r51 = r0
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x0155 }
                r0[r10] = r15     // Catch:{ all -> 0x0155 }
                r49 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r50 = 0
                r47 = r7
                r48 = r9
                r52 = r0
                java.lang.Object r7 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
                goto L_0x11d9
            L_0x11d7:
                r34 = r0
            L_0x11d9:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0155 }
                r9 = 0
                java.lang.Object r0 = r7.invoke(r9, r8)     // Catch:{ all -> 0x0155 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0155 }
                if (r0 == 0) goto L_0x11fe
                int r7 = f12932b
                r8 = r7 ^ 43
                r7 = r7 & 43
                r2 = 1
                int r7 = r7 << r2
                int r8 = r8 + r7
                int r8 = r8 % 128
                f12934d = r8
                int r0 = r0.length()
                if (r0 == 0) goto L_0x11fe
                r0 = r3 & 265(0x109, float:3.71E-43)
                int r0 = ~r0
                r4 = r3 | 265(0x109, float:3.71E-43)
                r0 = r0 & r4
                goto L_0x1205
            L_0x11fe:
                r2 = 1
                int r4 = r4 + r2
                r0 = r34
                goto L_0x1171
            L_0x1204:
                r0 = r3
            L_0x1205:
                if (r0 == r3) goto L_0x1273
                r4 = 5
                java.lang.Object[] r5 = new java.lang.Object[r4]
                r2 = 1
                int[] r4 = new int[r2]
                r6 = 0
                r5[r6] = r4
                int[] r7 = new int[r2]
                r5[r2] = r7
                int[] r8 = new int[r2]
                r2 = 4
                r5[r2] = r8
                int[] r7 = (int[]) r7
                r7[r6] = r3
                int[] r4 = (int[]) r4
                r4[r6] = r0
                r2 = 0
                r3 = 2
                r5[r3] = r2
                r3 = 3
                r5[r3] = r2
                int r0 = android.support.v4.media.session.h.h()
                r2 = 903137613(0x35d4c94d, float:1.5853817E-6)
                r3 = r2 | r0
                int r3 = ~r3
                r4 = -219206931(0xfffffffff2ef2aed, float:-9.474408E30)
                r3 = r3 | r4
                int r3 = r3 * 398
                r4 = 858170921(0x3326a629, float:3.880101E-8)
                int r3 = r3 + r4
                int r0 = ~r0
                r0 = r0 | r2
                int r0 = ~r0
                r2 = -219206931(0xfffffffff2ef2aed, float:-9.474408E30)
                r0 = r0 | r2
                int r0 = r0 * 398
                int r0 = r0 + r3
                r2 = 16
                r3 = r0 ^ 16
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                int r0 = -r3
                int r0 = -r0
                r2 = r1 & r0
                r0 = r0 | r1
                int r2 = r2 + r0
                int r0 = r2 << 13
                int r1 = ~r0
                r1 = r1 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r5[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r5
            L_0x1273:
                r2 = 0
                long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
                r0 = 43937(0xaba1, float:6.1569E-41)
                int r2 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
                int r2 = -r2
                int r2 = ~r2
                r7 = 16
                int r2 = 16 - r2
                long r7 = android.os.SystemClock.currentThreadTimeMillis()
                r9 = -1
                int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                int r7 = -r13
                int r7 = -r7
                r8 = r7 & 24526(0x5fce, float:3.4368E-41)
                r7 = r7 | 24526(0x5fce, float:3.4368E-41)
                int r8 = r8 + r7
                char r7 = (char) r8
                int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r9 = 16
                int r8 = r8 >> r9
                int r8 = -r8
                r9 = r8 ^ 285(0x11d, float:4.0E-43)
                r8 = r8 & 285(0x11d, float:4.0E-43)
                r4 = 1
                int r8 = r8 << r4
                int r9 = r9 + r8
                java.lang.Object[] r8 = new java.lang.Object[r4]
                e(r2, r7, r9, r8)
                r2 = 0
                r7 = r8[r2]
                java.lang.String r7 = (java.lang.String) r7
                long r8 = android.os.SystemClock.uptimeMillis()
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = -r10
                r9 = 7
                r10 = r8 & 7
                r8 = r8 | r9
                int r10 = r10 + r8
                int r8 = android.text.TextUtils.getOffsetBefore(r6, r2)
                int r2 = -r8
                r8 = r2 | r0
                r4 = 1
                int r8 = r8 << r4
                r0 = r0 ^ r2
                int r8 = r8 - r0
                char r0 = (char) r8
                r2 = 48
                char r8 = android.text.AndroidCharacter.getMirror(r2)
                r2 = r8 ^ 479(0x1df, float:6.71E-43)
                r8 = r8 & 479(0x1df, float:6.71E-43)
                int r8 = r8 << r4
                int r2 = r2 + r8
                java.lang.Object[] r8 = new java.lang.Object[r4]
                e(r10, r0, r2, r8)
                r2 = 0
                r0 = r8[r2]
                java.lang.String r0 = (java.lang.String) r0
                r8 = 2
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0155 }
                r9[r4] = r0     // Catch:{ all -> 0x0155 }
                r9[r2] = r7     // Catch:{ all -> 0x0155 }
                r0 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x1329
                int r0 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ all -> 0x0155 }
                r7 = 24
                int r46 = 24 - r0
                int r0 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0155 }
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0155 }
                int r2 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
                int r2 = 1275 - r2
                r7 = -1
                byte r8 = (byte) r7     // Catch:{ all -> 0x0155 }
                r4 = 1
                int r7 = r8 + 1
                byte r7 = (byte) r7     // Catch:{ all -> 0x0155 }
                byte r10 = (byte) r7     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                f(r8, r7, r10, r13)     // Catch:{ all -> 0x0155 }
                r7 = 0
                r8 = r13[r7]     // Catch:{ all -> 0x0155 }
                r51 = r8
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                r8 = 2
                java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0155 }
                r10[r7] = r15     // Catch:{ all -> 0x0155 }
                r4 = 1
                r10[r4] = r15     // Catch:{ all -> 0x0155 }
                r49 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r50 = 0
                r47 = r0
                r48 = r2
                r52 = r10
                java.lang.Object r0 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x1329:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r9)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r7 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = -236829676(0xfffffffff1e24414, float:-2.2408292E30)
                long r9 = (long) r0
                long r13 = android.os.SystemClock.uptimeMillis()
                int r0 = (int) r13
                r2 = 193(0xc1, float:2.7E-43)
                long r13 = (long) r2
                long r42 = r13 * r9
                long r13 = r13 * r7
                long r13 = r13 + r42
                r2 = -192(0xffffffffffffff40, float:NaN)
                r40 = r5
                long r4 = (long) r2
                long r0 = (long) r0
                long r42 = r0 ^ r11
                long r46 = r9 ^ r11
                long r48 = r46 | r7
                long r48 = r48 ^ r11
                long r48 = r42 | r48
                long r4 = r4 * r48
                long r4 = r4 + r13
                r2 = -384(0xfffffffffffffe80, float:NaN)
                long r13 = (long) r2
                long r48 = r7 ^ r11
                long r46 = r46 | r48
                long r50 = r46 ^ r11
                long r42 = r48 | r42
                long r48 = r42 ^ r11
                long r48 = r50 | r48
                long r13 = r13 * r48
                long r13 = r13 + r4
                r2 = 192(0xc0, float:2.69E-43)
                long r4 = (long) r2
                long r46 = r46 | r0
                long r46 = r46 ^ r11
                long r42 = r42 | r9
                long r42 = r42 ^ r11
                long r42 = r46 | r42
                long r7 = r7 | r9
                long r0 = r0 | r7
                long r0 = r0 ^ r11
                long r0 = r42 | r0
                long r4 = r4 * r0
                long r4 = r4 + r13
                r0 = -931909083(0xffffffffc8743225, float:-250056.58)
                long r0 = (long) r0
                long r4 = r4 + r0
                r1 = 32
                long r7 = r4 >> r1
                int r0 = (int) r7
                r1 = 2141554172(0x7fa585fc, float:NaN)
                r2 = r1 | r3
                int r2 = ~r2
                r7 = -2142610941(0xffffffff804a5a03, float:-6.828117E-39)
                r2 = r2 | r7
                int r2 = r2 * 345
                r7 = -484646000(0xffffffffe31ce390, float:-2.8940897E21)
                int r2 = r2 + r7
                r1 = r1 | r40
                int r1 = ~r1
                r7 = 1426424228(0x550581a4, float:9.1744905E12)
                r1 = r1 | r7
                int r1 = r1 * 345
                int r1 = r1 + r2
                r2 = 2142610940(0x7fb5a5fc, float:NaN)
                r2 = r2 | r3
                int r2 = ~r2
                int r2 = r2 * 345
                int r2 = r2 + r1
                r0 = r0 & r2
                int r1 = (int) r4
                r2 = -2005743550(0xffffffff8872c842, float:-7.305963E-34)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = 1157956901(0x45050525, float:2128.3215)
                r2 = r2 | r4
                int r2 = r2 * -566
                r4 = 1131350563(0x436f0a23, float:239.0396)
                int r2 = r2 + r4
                r4 = -847786649(0xffffffffcd77cd67, float:-2.598396E8)
                r4 = r4 | r3
                int r4 = ~r4
                int r4 = r4 * 566
                int r4 = r4 + r2
                r1 = r1 & r4
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                if (r0 == 0) goto L_0x13d6
                r0 = r3 & 260(0x104, float:3.64E-43)
                int r0 = ~r0
                r1 = r3 | 260(0x104, float:3.64E-43)
            L_0x13d3:
                r0 = r0 & r1
                goto L_0x14c4
            L_0x13d6:
                int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r1 = 16
                int r0 = r0 >> r1
                int r0 = ~r0
                r2 = 12
                int r13 = 12 - r0
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
                int r0 = r0 >> r1
                int r0 = -r0
                int r0 = ~r0
                r1 = 34870(0x8836, float:4.8863E-41)
                int r1 = r1 - r0
                char r0 = (char) r1
                r1 = 0
                int r2 = android.graphics.Color.green(r1)
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2
                int r2 = 532 - r2
                r4 = 1
                java.lang.Object[] r5 = new java.lang.Object[r4]
                e(r13, r0, r2, r5)
                r0 = r5[r1]
                java.lang.String r0 = (java.lang.String) r0
                float r1 = android.media.AudioTrack.getMinVolume()
                r2 = 0
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                int r1 = -r1
                int r1 = -r1
                r2 = r1 & 9
                r1 = r1 | 9
                int r2 = r2 + r1
                int r1 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                int r1 = -r1
                r5 = r1 ^ 927(0x39f, float:1.299E-42)
                r1 = r1 & 927(0x39f, float:1.299E-42)
                r4 = 1
                int r1 = r1 << r4
                int r5 = r5 + r1
                char r1 = (char) r5
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()
                r7 = 16
                int r5 = r5 >> r7
                int r5 = 546 - r5
                java.lang.Object[] r7 = new java.lang.Object[r4]
                e(r2, r1, r5, r7)
                r1 = 0
                r2 = r7[r1]
                java.lang.String r2 = (java.lang.String) r2
                java.io.File r1 = new java.io.File
                r1.<init>(r0)
                boolean r0 = r1.exists()
                if (r0 == 0) goto L_0x14c3
                boolean r0 = r1.isFile()
                if (r0 == 0) goto L_0x14c3
                java.util.Scanner r0 = new java.util.Scanner     // Catch:{ IOException -> 0x1495 }
                java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ IOException -> 0x1495 }
                r5.<init>(r1)     // Catch:{ IOException -> 0x1495 }
                r0.<init>(r5)     // Catch:{ IOException -> 0x1495 }
                long r7 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ IOException -> 0x1495 }
                int r1 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
                int r1 = -r1
                r5 = 3
                r7 = r1 & 3
                r1 = r1 | r5
                int r7 = r7 + r1
                float r1 = android.media.AudioTrack.getMaxVolume()     // Catch:{ IOException -> 0x1495 }
                r5 = 0
                int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                int r1 = 6321 - r1
                char r1 = (char) r1     // Catch:{ IOException -> 0x1495 }
                r5 = 0
                int r8 = android.view.View.MeasureSpec.getSize(r5)     // Catch:{ IOException -> 0x1495 }
                int r5 = -r8
                int r5 = -r5
                r8 = r5 | 308(0x134, float:4.32E-43)
                r4 = 1
                int r8 = r8 << r4
                r5 = r5 ^ 308(0x134, float:4.32E-43)
                int r8 = r8 - r5
                java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ IOException -> 0x1495 }
                e(r7, r1, r8, r5)     // Catch:{ IOException -> 0x1495 }
                r1 = 0
                r5 = r5[r1]     // Catch:{ IOException -> 0x1495 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x1495 }
                java.util.Scanner r0 = r0.useDelimiter(r5)     // Catch:{ IOException -> 0x1495 }
                boolean r1 = r0.hasNext()     // Catch:{ IOException -> 0x1495 }
                if (r1 == 0) goto L_0x1497
                int r1 = f12934d
                r5 = r1 ^ 77
                r1 = r1 & 77
                r4 = 1
                int r1 = r1 << r4
                int r5 = r5 + r1
                int r5 = r5 % 128
                f12932b = r5
                java.lang.String r1 = r0.next()     // Catch:{ IOException -> 0x1495 }
                goto L_0x1498
            L_0x1495:
                goto L_0x14c3
            L_0x1497:
                r1 = r6
            L_0x1498:
                r0.close()     // Catch:{ IOException -> 0x1495 }
                boolean r0 = r1.contains(r2)     // Catch:{ IOException -> 0x1495 }
                if (r0 == 0) goto L_0x14c3
                int r0 = f12932b
                r1 = r0 | 45
                r2 = 1
                int r1 = r1 << r2
                r0 = r0 ^ 45
                int r1 = r1 - r0
                int r0 = r1 % 128
                f12934d = r0
                r4 = 2
                int r1 = r1 % r4
                if (r1 != 0) goto L_0x14b3
                goto L_0x14c3
            L_0x14b3:
                r1 = r0 & 99
                r0 = r0 | 99
                int r1 = r1 + r0
                int r1 = r1 % 128
                f12932b = r1
                r0 = r3 & 261(0x105, float:3.66E-43)
                int r0 = ~r0
                r1 = r3 | 261(0x105, float:3.66E-43)
                goto L_0x13d3
            L_0x14c3:
                r0 = r3
            L_0x14c4:
                if (r0 == r3) goto L_0x154a
                int r1 = f12934d
                int r1 = r1 + 109
                int r1 = r1 % 128
                f12932b = r1
                r1 = 5
                java.lang.Object[] r4 = new java.lang.Object[r1]
                r1 = 1
                int[] r2 = new int[r1]
                r5 = 0
                r4[r5] = r2
                int[] r6 = new int[r1]
                r4[r1] = r6
                int[] r7 = new int[r1]
                r1 = 4
                r4[r1] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r3
                int[] r2 = (int[]) r2
                r2[r5] = r0
                r1 = 0
                r2 = 2
                r4[r2] = r1
                r2 = 3
                r4[r2] = r1
                r0 = 785947092(0x2ed899d4, float:9.849868E-11)
                r0 = r0 | r40
                int r0 = ~r0
                r1 = -1071644151(0xffffffffc0200209, float:-2.5001242)
                r0 = r0 | r1
                r1 = 835185894(0x31c7ece6, float:5.8185945E-9)
                r1 = r40 | r1
                int r1 = ~r1
                r0 = r0 | r1
                r1 = -549488837(0xffffffffdf3f773b, float:-1.3796561E19)
                r1 = r1 | r3
                int r1 = ~r1
                r1 = r1 | r0
                int r1 = r1 * 590
                r2 = 1358483479(0x50f8d017, float:3.33950956E10)
                int r1 = r1 + r2
                int r0 = r0 * -1180
                int r0 = r0 + r1
                r1 = -835185895(0xffffffffce381319, float:-7.7206483E8)
                r1 = r1 | r40
                int r1 = ~r1
                r2 = -785947093(0xffffffffd127662b, float:-4.4935852E10)
                r2 = r40 | r2
                int r2 = ~r2
                r1 = r1 | r2
                int r1 = r1 * 590
                int r1 = r1 + r0
                r2 = 16
                r0 = r1 | 16
                r3 = 1
                int r0 = r0 << r3
                r1 = r1 ^ r2
                int r0 = r0 - r1
                r1 = r71
                r2 = r1 | r0
                int r2 = r2 << r3
                r0 = r0 ^ r1
                int r2 = r2 - r0
                int r0 = r2 << 13
                int r1 = ~r0
                r1 = r1 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int[] r7 = (int[]) r7
                r2 = 0
                r7[r2] = r0
                return r4
            L_0x154a:
                r1 = r71
                r2 = 0
                r0 = 914966534(0x36894806, float:4.091303E-6)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x159b
                int r0 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0155 }
                r5 = 16
                int r0 = r0 >> r5
                r5 = 24
                int r46 = 24 - r0
                int r0 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x0155 }
                r2 = 61914(0xf1da, float:8.676E-41)
                int r0 = r0 + r2
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                float r2 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0155 }
                r5 = 0
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                int r2 = 412 - r2
                r5 = -1
                byte r7 = (byte) r5     // Catch:{ all -> 0x0155 }
                r5 = 4
                int r8 = r7 + 4
                byte r5 = (byte) r8     // Catch:{ all -> 0x0155 }
                r8 = 3
                int r9 = r5 + -3
                byte r8 = (byte) r9     // Catch:{ all -> 0x0155 }
                r4 = 1
                java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                f(r7, r5, r8, r9)     // Catch:{ all -> 0x0155 }
                r5 = 0
                r7 = r9[r5]     // Catch:{ all -> 0x0155 }
                r51 = r7
                java.lang.String r51 = (java.lang.String) r51     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0155 }
                r49 = -435024856(0xffffffffe6120c28, float:-1.7242244E23)
                r50 = 0
                r47 = r0
                r48 = r2
                r52 = r7
                java.lang.Object r0 = com.facetec.sdk.jf.c(r46, r47, r48, r49, r50, r51, r52)     // Catch:{ all -> 0x0155 }
            L_0x159b:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r2)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r7 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 348293497(0x14c28979, float:1.9643217E-26)
                long r9 = (long) r0
                long r13 = r44 * r9
                long r32 = r32 * r7
                long r32 = r32 + r13
                long r13 = r9 ^ r11
                long r42 = r13 | r7
                long r42 = r42 ^ r11
                long r4 = (long) r3
                long r44 = r4 ^ r11
                long r46 = r44 | r7
                long r46 = r46 ^ r11
                long r42 = r42 | r46
                long r34 = r35 * r42
                long r34 = r34 + r32
                long r13 = r13 | r4
                long r13 = r13 ^ r11
                long r7 = r7 ^ r11
                long r7 = r7 | r9
                long r7 = r7 ^ r11
                long r13 = r13 | r7
                long r9 = r44 | r9
                long r9 = r9 ^ r11
                long r9 = r9 | r13
                long r9 = r9 * r37
                long r9 = r9 + r34
                long r7 = r7 | r4
                long r7 = r7 * r37
                long r7 = r7 + r9
                r0 = 1389639941(0x52d43905, float:4.55744848E11)
                long r9 = (long) r0
                long r7 = r7 + r9
                r9 = 32
                long r13 = r7 >> r9
                int r0 = (int) r13
                long r9 = android.os.SystemClock.uptimeMillis()
                int r10 = (int) r9
                int r9 = ~r10
                r13 = 165881211(0x9e3257b, float:5.468351E-33)
                r14 = r13 | r9
                int r14 = ~r14
                r32 = -1603107623(0xffffffffa07284d9, float:-2.0542153E-19)
                r2 = r32 | r10
                int r2 = ~r2
                r2 = r2 | r14
                int r2 = r2 * -370
                r14 = 635053406(0x25da255e, float:3.7842293E-16)
                int r2 = r2 + r14
                r9 = r32 | r9
                int r9 = ~r9
                r10 = r10 | r13
                int r10 = ~r10
                r9 = r9 | r10
                r10 = 6423641(0x620459, float:9.001438E-39)
                r9 = r9 | r10
                r10 = -370(0xfffffffffffffe8e, float:NaN)
                r13 = -1918220126(0xffffffff8daa48a2, float:-1.0494545E-30)
                int r2 = android.support.v4.media.session.h.k(r9, r10, r2, r13)
                r0 = r0 & r2
                int r2 = (int) r7
                r7 = 213216806(0xcb56e26, float:2.7953759E-31)
                r8 = r7 | r40
                int r8 = ~r8
                r9 = 1224009603(0x48f4e783, float:501564.1)
                r10 = r9 | r3
                int r10 = ~r10
                r8 = r8 | r10
                int r8 = r8 * 217
                r10 = 226666327(0xd82a757, float:8.052154E-31)
                int r8 = r8 + r10
                r7 = r7 | r3
                int r7 = ~r7
                r10 = -1291186088(0xffffffffb30a1058, float:-3.2145493E-8)
                r7 = r7 | r10
                int r7 = r7 * 217
                int r7 = r7 + r8
                r8 = r9 | r40
                int r8 = ~r8
                r9 = -213216807(0xfffffffff34a91d9, float:-1.6049226E31)
                r8 = r8 | r9
                int r8 = r8 * 217
                int r8 = r8 + r7
                r2 = r2 & r8
                r7 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r7
                r2 = 1
                if (r0 != r2) goto L_0x16a5
                r7 = 5
                java.lang.Object[] r0 = new java.lang.Object[r7]
                int[] r4 = new int[r2]
                r5 = 0
                r0[r5] = r4
                int[] r6 = new int[r2]
                r0[r2] = r6
                int[] r7 = new int[r2]
                r2 = 4
                r0[r2] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r3
                int[] r4 = (int[]) r4
                r4[r5] = r3
                r2 = 0
                r3 = 2
                r0[r3] = r2
                r3 = 3
                r0[r3] = r2
                long r2 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r2
                r2 = 261769341(0xf9a487d, float:1.5213494E-29)
                r4 = r2 | r3
                int r4 = ~r4
                r5 = 268538754(0x10019382, float:2.55544E-29)
                r4 = r4 | r5
                int r4 = r4 * 336
                r5 = 367054825(0x15e0cfe9, float:9.0800904E-26)
                int r4 = r4 + r5
                r5 = 311008143(0x12899b8f, float:8.684264E-28)
                r6 = r3 | r5
                int r6 = ~r6
                r7 = 219299952(0xd124070, float:4.5067287E-31)
                r6 = r6 | r7
                int r6 = r6 * -168
                int r6 = r6 + r4
                int r3 = ~r3
                r3 = r3 | r5
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 168
                int r2 = r2 + r6
                int r2 = -r2
                int r2 = -r2
                r3 = r1 ^ r2
                r1 = r1 & r2
                r2 = 1
                int r1 = r1 << r2
                int r3 = r3 + r1
                int r1 = r3 << 13
                int r2 = ~r1
                r2 = r2 & r3
                int r3 = ~r3
                r1 = r1 & r3
                r1 = r1 | r2
                int r2 = r1 >>> 17
                r1 = r1 ^ r2
                r2 = 5
                int r2 = r1 << 5
                r1 = r1 ^ r2
                r2 = 4
                r2 = r0[r2]
                int[] r2 = (int[]) r2
                r7 = 0
                r2[r7] = r1
                return r0
            L_0x16a5:
                r7 = 0
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r8[r7] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1061919337(0xffffffffc0b46597, float:-5.637401)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x16f9
                int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0155 }
                r9 = 24
                int r0 = r0 >> r9
                int r32 = r0 + 24
                int r0 = android.graphics.Color.rgb(r7, r7, r7)     // Catch:{ all -> 0x0155 }
                r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r7 = r7 - r0
                char r0 = (char) r7     // Catch:{ all -> 0x0155 }
                int r7 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0155 }
                int r7 = r7 >> 8
                int r7 = 1178 - r7
                r9 = -1
                byte r10 = (byte) r9     // Catch:{ all -> 0x0155 }
                int r9 = -r10
                byte r9 = (byte) r9     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r13 = r9 + -1
                byte r13 = (byte) r13     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r10, r9, r13, r14)     // Catch:{ all -> 0x0155 }
                r9 = 0
                r10 = r14[r9]     // Catch:{ all -> 0x0155 }
                r37 = r10
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r10 = new java.lang.Class[r2]     // Catch:{ all -> 0x0155 }
                java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0155 }
                r10[r9] = r13     // Catch:{ all -> 0x0155 }
                r35 = 271524281(0x102f21b9, float:3.4538644E-29)
                r36 = 0
                r33 = r0
                r34 = r7
                r38 = r10
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x16f9:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r7 = 0
                java.lang.Object r0 = r0.invoke(r7, r8)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r7 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 647853636(0x269d7644, float:1.0926119E-15)
                long r9 = (long) r0
                r0 = 1058(0x422, float:1.483E-42)
                long r13 = (long) r0
                r0 = 530(0x212, float:7.43E-43)
                long r2 = (long) r0
                long r33 = r2 * r9
                long r33 = r33 + r13
                long r2 = r2 * r7
                long r2 = r2 + r33
                r0 = 529(0x211, float:7.41E-43)
                long r13 = (long) r0
                long r33 = r44 | r9
                long r33 = r33 ^ r11
                long r35 = r9 | r7
                long r35 = r35 ^ r11
                long r33 = r33 | r35
                long r33 = r33 * r13
                long r33 = r33 + r2
                long r2 = r7 ^ r11
                long r7 = r9 | r4
                long r7 = r7 ^ r11
                long r2 = r2 | r7
                long r13 = r13 * r2
                long r13 = r13 + r33
                r0 = -1913896417(0xffffffff8dec421f, float:-1.4560541E-30)
                long r2 = (long) r0
                long r13 = r13 + r2
                r2 = 32
                long r7 = r13 >> r2
                int r0 = (int) r7
                r2 = -1256961916(0xffffffffb5144884, float:-5.523982E-7)
                r2 = r2 | r40
                int r2 = ~r2
                r3 = 1078010192(0x40412150, float:3.0176582)
                r2 = r2 | r3
                r3 = 180264495(0xabe9e2f, float:1.8355837E-32)
                r3 = r40 | r3
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * -397
                r3 = 916055926(0x3699e776, float:4.586701E-6)
                int r2 = r2 + r3
                r3 = 1079322964(0x40552954, float:3.3306475)
                r7 = r69
                r3 = r3 | r7
                int r3 = r3 * 397
                int r3 = r3 + r2
                r0 = r0 & r3
                int r2 = (int) r13
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                long r8 = r3.getId()
                int r3 = (int) r8
                int r8 = ~r3
                r9 = -1375341550(0xffffffffae05f412, float:-3.0457477E-11)
                r10 = r9 | r8
                int r10 = ~r10
                int r10 = r10 * 979
                r13 = 293131958(0x1178d6b6, float:1.9629913E-28)
                int r10 = r10 + r13
                r13 = 1482399336(0x585b9e68, float:9.6589358E14)
                r14 = r13 | r3
                int r14 = r14 * -979
                int r14 = r14 + r10
                r3 = r3 | r9
                int r3 = ~r3
                r8 = r8 | r13
                int r8 = ~r8
                r3 = r3 | r8
                int r3 = r3 * 979
                int r3 = r3 + r14
                r2 = r2 & r3
                r0 = r0 | r2
                if (r0 == 0) goto L_0x1790
                r0 = r7 & 220(0xdc, float:3.08E-43)
                int r0 = ~r0
                r2 = r7 | 220(0xdc, float:3.08E-43)
                r0 = r0 & r2
                goto L_0x1791
            L_0x1790:
                r0 = r7
            L_0x1791:
                if (r0 == r7) goto L_0x180b
                int r2 = f12934d
                r3 = r2 ^ 49
                r2 = r2 & 49
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                int r3 = r3 % 128
                f12932b = r3
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                int[] r2 = new int[r4]
                r5 = 0
                r3[r5] = r2
                int[] r6 = new int[r4]
                r3[r4] = r6
                int[] r8 = new int[r4]
                r4 = 4
                r3[r4] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r2 = (int[]) r2
                r2[r5] = r0
                r2 = 0
                r4 = 2
                r3[r4] = r2
                r4 = 3
                r3[r4] = r2
                r0 = -986483382(0xffffffffc533754a, float:-2871.3306)
                r0 = r0 | r7
                int r0 = ~r0
                r2 = 948471941(0x38888885, float:6.510414E-5)
                r0 = r0 | r2
                int r0 = r0 * -140
                r2 = -130292417(0xfffffffff83be53f, float:-1.5243893E34)
                int r0 = r0 + r2
                r2 = -38011441(0xfffffffffdbbfdcf, float:-3.1235436E37)
                r2 = r2 | r7
                int r2 = ~r2
                r4 = 70
                int r2 = r2 * 70
                int r2 = r2 + r0
                r0 = 1035722183(0x3dbbddc7, float:0.0917316)
                r0 = r0 | r7
                int r0 = ~r0
                r5 = -125261683(0xfffffffff888a88d, float:-2.2174093E34)
                r0 = r0 | r5
                r5 = -16
                int r0 = android.support.v4.media.session.h.z(r0, r4, r2, r5)
                int r0 = -r0
                int r0 = -r0
                int r0 = ~r0
                int r0 = r1 - r0
                r1 = 1
                int r0 = r0 - r1
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r8 = (int[]) r8
                r2 = 0
                r8[r2] = r0
                return r3
            L_0x180b:
                r2 = 0
                int r0 = android.text.TextUtils.getCapsMode(r6, r2, r2)
                int r0 = -r0
                r2 = 23
                r8 = r0 ^ 23
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r8 = r8 + r0
                int r0 = android.widget.ExpandableListView.getPackedPositionType(r25)
                char r0 = (char) r0
                int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r9 = 16
                int r3 = r3 >> r9
                r9 = r3 | 310(0x136, float:4.34E-43)
                int r9 = r9 << r2
                r3 = r3 ^ 310(0x136, float:4.34E-43)
                int r9 = r9 - r3
                java.lang.Object[] r3 = new java.lang.Object[r2]
                e(r8, r0, r9, r3)
                r8 = 0
                r0 = r3[r8]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r3[r8] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x1884
                int r0 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x0155 }
                r8 = 24
                int r32 = r0 + 24
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0155 }
                r8 = 16
                int r0 = r0 >> r8
                r8 = 52382(0xcc9e, float:7.3403E-41)
                int r8 = r8 - r0
                char r0 = (char) r8     // Catch:{ all -> 0x0155 }
                long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0155 }
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = 1924 - r10
                r9 = -1
                byte r10 = (byte) r9     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r9 = r10 + 1
                byte r9 = (byte) r9     // Catch:{ all -> 0x0155 }
                byte r13 = (byte) r9     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r10, r9, r13, r14)     // Catch:{ all -> 0x0155 }
                r9 = 0
                r10 = r14[r9]     // Catch:{ all -> 0x0155 }
                r37 = r10
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r10 = new java.lang.Class[r2]     // Catch:{ all -> 0x0155 }
                r10[r9] = r15     // Catch:{ all -> 0x0155 }
                r35 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r36 = 0
                r33 = r0
                r34 = r8
                r38 = r10
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x1884:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r8 = 0
                java.lang.Object r0 = r0.invoke(r8, r3)     // Catch:{ all -> 0x0155 }
                if (r0 == 0) goto L_0x19a6
                r3 = 2
                java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                r3 = 42
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0155 }
                r2 = 1
                r8[r2] = r3     // Catch:{ all -> 0x0155 }
                r3 = 0
                r8[r3] = r0     // Catch:{ all -> 0x0155 }
                r0 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x18e9
                int r0 = android.text.TextUtils.indexOf(r6, r6, r3, r3)     // Catch:{ all -> 0x0155 }
                r9 = 24
                int r32 = r0 + 24
                r0 = 48
                int r9 = android.text.TextUtils.lastIndexOf(r6, r0, r3)     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r9 = r9 + r2
                char r0 = (char) r9     // Catch:{ all -> 0x0155 }
                long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x0155 }
                int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
                int r3 = r3 + 689
                r9 = -1
                byte r10 = (byte) r9     // Catch:{ all -> 0x0155 }
                int r9 = r10 + 1
                byte r9 = (byte) r9     // Catch:{ all -> 0x0155 }
                byte r13 = (byte) r9     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r10, r9, r13, r14)     // Catch:{ all -> 0x0155 }
                r9 = 0
                r10 = r14[r9]     // Catch:{ all -> 0x0155 }
                r37 = r10
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                r10 = 2
                java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x0155 }
                r13[r9] = r15     // Catch:{ all -> 0x0155 }
                java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0155 }
                r2 = 1
                r13[r2] = r9     // Catch:{ all -> 0x0155 }
                r35 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r36 = 0
                r33 = r0
                r34 = r3
                r38 = r13
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x18e9:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r8)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r8 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 893662316(0x3544346c, float:7.3091974E-7)
                long r13 = (long) r0
                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                long r2 = r0.freeMemory()
                int r0 = (int) r2
                r2 = 595(0x253, float:8.34E-43)
                long r2 = (long) r2
                long r2 = r2 * r13
                r10 = -1187(0xfffffffffffffb5d, float:NaN)
                r42 = r4
                long r4 = (long) r10
                long r4 = r4 * r8
                long r4 = r4 + r2
                r2 = -1188(0xfffffffffffffb5c, float:NaN)
                long r2 = (long) r2
                long r33 = r13 ^ r11
                long r33 = r33 | r8
                long r33 = r33 ^ r11
                long r0 = (long) r0
                long r35 = r0 ^ r11
                long r37 = r35 | r8
                long r37 = r37 ^ r11
                long r37 = r33 | r37
                long r2 = r2 * r37
                long r2 = r2 + r4
                r4 = 594(0x252, float:8.32E-43)
                long r4 = (long) r4
                long r8 = r8 ^ r11
                long r0 = r0 | r8
                long r0 = r0 ^ r11
                long r0 = r33 | r0
                long r33 = r35 | r13
                long r33 = r33 ^ r11
                long r0 = r0 | r33
                long r0 = r0 * r4
                long r0 = r0 + r2
                long r2 = r8 | r35
                long r2 = r2 ^ r11
                long r8 = r8 | r13
                long r8 = r8 ^ r11
                long r2 = r2 | r8
                long r2 = r2 | r33
                long r4 = r4 * r2
                long r4 = r4 + r0
                r0 = 743985231(0x2c58504f, float:3.0740026E-12)
                long r0 = (long) r0
                long r4 = r4 + r0
                r1 = 32
                long r2 = r4 >> r1
                int r0 = (int) r2
                r1 = 1067522048(0x3fa11800, float:1.2585449)
                int r1 = android.support.v4.media.session.h.i(r1)
                r2 = 1769612151(0x697a2377, float:1.8899933E25)
                r1 = r1 | r2
                int r1 = ~r1
                r2 = 332385740(0x13cfcdcc, float:5.2457078E-27)
                r2 = r2 | r1
                int r2 = r2 * -220
                r3 = 728760546(0x2b7000e2, float:8.5266353E-13)
                int r2 = r2 + r3
                r3 = 310758536(0x1285cc88, float:8.443901E-28)
                r1 = r1 | r3
                r3 = 220(0xdc, float:3.08E-43)
                r8 = 1171483448(0x45d36b38, float:6765.4023)
                int r1 = android.support.v4.media.session.h.k(r1, r3, r2, r8)
                r0 = r0 & r1
                int r1 = (int) r4
                r2 = -664285126(0xffffffffd867d03a, float:-1.01952605E15)
                r3 = r2 | r40
                int r3 = ~r3
                r4 = 620758341(0x25000545, float:1.1104016E-16)
                r3 = r3 | r4
                int r3 = r3 * -245
                r4 = 1873090062(0x6fa5160e, float:1.0218338E29)
                int r3 = r3 + r4
                r2 = r2 | r7
                int r2 = ~r2
                int r4 = r2 * -245
                int r4 = r4 + r3
                r3 = -2101511536(0xffffffff82bd7a90, float:-2.7841401E-37)
                r2 = r2 | r3
                int r2 = r2 * 245
                int r2 = r2 + r4
                r1 = r1 & r2
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 1986687685(0x766a72c5, float:1.1887942E33)
                if (r0 != r1) goto L_0x19a4
                r1 = r71
                r13 = r6
                r46 = r11
                r48 = r15
                r6 = r40
                r0 = 48
                r2 = 0
                goto L_0x2944
            L_0x19a4:
                r1 = 0
                goto L_0x19a9
            L_0x19a6:
                r42 = r4
                goto L_0x19a4
            L_0x19a9:
                int r0 = android.view.KeyEvent.getDeadChar(r1, r1)
                int r0 = ~r0
                int r0 = 22 - r0
                int r2 = android.view.ViewConfiguration.getLongPressTimeout()
                r3 = 16
                int r2 = r2 >> r3
                char r2 = (char) r2
                int r3 = android.view.View.resolveSize(r1, r1)
                int r3 = -r3
                r4 = r3 | 310(0x136, float:4.34E-43)
                r5 = 1
                int r4 = r4 << r5
                r3 = r3 ^ 310(0x136, float:4.34E-43)
                int r4 = r4 - r3
                java.lang.Object[] r3 = new java.lang.Object[r5]
                e(r0, r2, r4, r3)
                r0 = r3[r1]
                java.lang.String r0 = (java.lang.String) r0
                int r2 = android.graphics.Color.red(r1)
                int r1 = -r2
                r2 = 10
                r3 = r1 ^ 10
                r1 = r1 & r2
                int r1 = r1 << r5
                int r3 = r3 + r1
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r1 = (byte) r1
                int r1 = -r1
                r4 = -1
                int r1 = r1 + r4
                char r1 = (char) r1
                int r4 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r4 = (byte) r4
                int r4 = -r4
                r5 = r4 ^ 554(0x22a, float:7.76E-43)
                r4 = r4 & 554(0x22a, float:7.76E-43)
                r2 = 1
                int r4 = r4 << r2
                int r5 = r5 + r4
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r3, r1, r5, r4)
                r1 = 0
                r3 = r4[r1]
                java.lang.String r3 = (java.lang.String) r3
                r1 = 48
                int r4 = android.text.TextUtils.indexOf(r6, r1)
                int r1 = -r4
                int r1 = ~r1
                r4 = 5
                int r8 = 5 - r1
                float r1 = android.media.AudioTrack.getMinVolume()
                r4 = 0
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                int r1 = r1 + 29508
                char r1 = (char) r1
                r4 = 0
                int r5 = android.text.TextUtils.getOffsetAfter(r6, r4)
                int r5 = r5 + 565
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r8, r1, r5, r9)
                r1 = r9[r4]
                java.lang.String r1 = (java.lang.String) r1
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()
                r8 = 16
                int r5 = r5 >> r8
                int r5 = 8 - r5
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
                int r8 = -r8
                int r8 = ~r8
                int r8 = 28399 - r8
                char r8 = (char) r8
                int r9 = android.view.View.resolveSize(r4, r4)
                int r9 = -r9
                int r9 = -r9
                r10 = r9 | 572(0x23c, float:8.02E-43)
                r2 = 1
                int r10 = r10 << r2
                r9 = r9 ^ 572(0x23c, float:8.02E-43)
                int r10 = r10 - r9
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r5, r8, r10, r9)
                r5 = r9[r4]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String[] r0 = new java.lang.String[]{r0, r3, r1, r5}
                float r1 = android.media.AudioTrack.getMaxVolume()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                int r1 = ~r1
                r5 = 15
                int r1 = 15 - r1
                float r5 = android.util.TypedValue.complexToFraction(r4, r3, r3)
                int r4 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                char r3 = (char) r4
                int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r5 = 16
                int r4 = r4 >> r5
                int r4 = -r4
                int r4 = -r4
                r5 = r4 | 580(0x244, float:8.13E-43)
                r2 = 1
                int r5 = r5 << r2
                r4 = r4 ^ 580(0x244, float:8.13E-43)
                int r5 = r5 - r4
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r1, r3, r5, r4)
                r1 = 0
                r3 = r4[r1]
                java.lang.String r3 = (java.lang.String) r3
                int r4 = android.os.Process.getGidForName(r6)
                int r4 = -r4
                int r4 = -r4
                r5 = r4 & 8
                r4 = r4 | 8
                int r5 = r5 + r4
                r4 = 48
                int r8 = android.text.TextUtils.lastIndexOf(r6, r4, r1, r1)
                r1 = r8 | 21845(0x5555, float:3.0611E-41)
                r2 = 1
                int r1 = r1 << r2
                r4 = r8 ^ 21845(0x5555, float:3.0611E-41)
                int r1 = r1 - r4
                char r1 = (char) r1
                long r8 = android.os.SystemClock.currentThreadTimeMillis()
                r13 = -1
                int r4 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                int r4 = -r4
                r8 = r4 | 598(0x256, float:8.38E-43)
                int r8 = r8 << r2
                r4 = r4 ^ 598(0x256, float:8.38E-43)
                int r8 = r8 - r4
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r5, r1, r8, r4)
                r1 = 0
                r4 = r4[r1]
                java.lang.String r4 = (java.lang.String) r4
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
                r8 = 7
                int r5 = 7 - r5
                int r8 = android.graphics.Color.red(r1)
                char r8 = (char) r8
                int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = ~r9
                int r9 = 603 - r9
                r2 = 1
                java.lang.Object[] r13 = new java.lang.Object[r2]
                e(r5, r8, r9, r13)
                r5 = r13[r1]
                java.lang.String r5 = (java.lang.String) r5
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                int r1 = r1 >> r10
                int r1 = -r1
                r8 = 11
                r9 = r1 & 11
                r1 = r1 | r8
                int r9 = r9 + r1
                long r13 = android.os.SystemClock.uptimeMillis()
                int r1 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r1 = -r1
                int r1 = -r1
                r8 = -1
                r1 = r1 ^ r8
                int r1 = -2 - r1
                char r1 = (char) r1
                r8 = 0
                int r10 = android.graphics.Color.blue(r8)
                int r10 = -r10
                r13 = r10 | 611(0x263, float:8.56E-43)
                r2 = 1
                int r13 = r13 << r2
                r10 = r10 ^ 611(0x263, float:8.56E-43)
                int r13 = r13 - r10
                java.lang.Object[] r10 = new java.lang.Object[r2]
                e(r9, r1, r13, r10)
                r1 = r10[r8]
                java.lang.String r1 = (java.lang.String) r1
                r9 = 0
                float r10 = android.util.TypedValue.complexToFraction(r8, r9, r9)
                int r8 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                int r9 = com.facetec.sdk.fh.b.d()
                int r10 = r8 * 866
                int r10 = r10 + -12096
                int r13 = ~r8
                int r14 = ~r9
                r32 = r13 ^ r14
                r13 = r13 & r14
                r13 = r32 | r13
                int r13 = ~r13
                r32 = -15
                r13 = r32 | r13
                int r13 = r13 * -865
                r32 = r10 & r13
                r10 = r10 | r13
                int r32 = r32 + r10
                r10 = r8 ^ r9
                r9 = r9 & r8
                r9 = r9 | r10
                int r9 = ~r9
                int r9 = r9 * 865
                int r9 = r9 + r32
                r10 = -15
                r10 = r10 ^ r14
                r13 = -15
                r13 = r13 & r14
                r10 = r10 | r13
                int r10 = ~r10
                r8 = r8 | r14
                int r8 = ~r8
                r13 = r10 ^ r8
                r8 = r8 & r10
                r8 = r8 | r13
                int r8 = r8 * 865
                r10 = r9 ^ r8
                r8 = r8 & r9
                r2 = 1
                int r8 = r8 << r2
                int r10 = r10 + r8
                r8 = 0
                int r9 = android.view.View.resolveSizeAndState(r8, r8, r8)
                int r9 = -r9
                r13 = 61915(0xf1db, float:8.6761E-41)
                r13 = r13 | r9
                int r13 = r13 << r2
                r14 = 61915(0xf1db, float:8.6761E-41)
                r9 = r9 ^ r14
                int r13 = r13 - r9
                char r9 = (char) r13
                int r13 = android.view.View.getDefaultSize(r8, r8)
                int r13 = 622 - r13
                java.lang.Object[] r14 = new java.lang.Object[r2]
                e(r10, r9, r13, r14)
                r9 = r14[r8]
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String[] r1 = new java.lang.String[]{r3, r4, r5, r1, r9}
                int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r4 = 16
                int r3 = r3 >> r4
                int r4 = com.facetec.sdk.ps.d.b()
                int r5 = r3 * -500
                r8 = r5 | -8000(0xffffffffffffe0c0, float:NaN)
                r2 = 1
                int r8 = r8 << r2
                r5 = r5 ^ -8000(0xffffffffffffe0c0, float:NaN)
                int r8 = r8 - r5
                r5 = -17
                r5 = r5 ^ r3
                r9 = -17
                r9 = r9 & r3
                r5 = r5 | r9
                int r5 = ~r5
                int r3 = ~r3
                r9 = 16
                r10 = r3 ^ 16
                r13 = r3 & 16
                r9 = r10 | r13
                r10 = r9 ^ r4
                r9 = r9 & r4
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r5 ^ r9
                r5 = r5 & r9
                r5 = r5 | r10
                int r5 = r5 * 501
                r9 = r8 | r5
                r2 = 1
                int r9 = r9 << r2
                r5 = r5 ^ r8
                int r9 = r9 - r5
                r5 = r3 | -17
                int r5 = ~r5
                int r5 = r5 * 1002
                r8 = r9 ^ r5
                r5 = r5 & r9
                int r5 = r5 << r2
                int r8 = r8 + r5
                int r4 = ~r4
                r5 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r5
                r4 = 16
                r5 = r3 ^ 16
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = ~r3
                int r3 = r3 * 501
                int r3 = -r3
                int r3 = -r3
                r4 = r8 | r3
                r2 = 1
                int r4 = r4 << r2
                r3 = r3 ^ r8
                int r4 = r4 - r3
                r3 = 48
                char r5 = android.text.AndroidCharacter.getMirror(r3)
                int r5 = 48 - r5
                char r3 = (char) r5
                int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r8 = 16
                int r5 = r5 >> r8
                r8 = r5 & 636(0x27c, float:8.91E-43)
                r5 = r5 | 636(0x27c, float:8.91E-43)
                int r8 = r8 + r5
                r2 = 1
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r4, r3, r8, r5)
                r3 = 0
                r4 = r5[r3]
                r32 = r4
                java.lang.String r32 = (java.lang.String) r32
                int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r25)
                r4 = 3
                r5 = r3 ^ 3
                r3 = r3 & r4
                int r3 = r3 << r2
                int r5 = r5 + r3
                int r3 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                int r3 = -r3
                r4 = -1
                int r3 = r3 + r4
                char r3 = (char) r3
                r4 = 48
                r8 = 0
                int r9 = android.text.TextUtils.indexOf(r6, r4, r8, r8)
                int r9 = 651 - r9
                java.lang.Object[] r10 = new java.lang.Object[r2]
                e(r5, r3, r9, r10)
                r3 = r10[r8]
                r33 = r3
                java.lang.String r33 = (java.lang.String) r33
                int r3 = android.text.TextUtils.getOffsetAfter(r6, r8)
                int r3 = r3 + 22
                int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r5 = r5 >> 8
                char r5 = (char) r5
                int r9 = android.text.TextUtils.lastIndexOf(r6, r4, r8)
                int r4 = -r9
                int r4 = ~r4
                int r4 = 661 - r4
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r3, r5, r4, r9)
                r3 = r9[r8]
                r35 = r3
                java.lang.String r35 = (java.lang.String) r35
                int r3 = android.view.KeyEvent.getDeadChar(r8, r8)
                int r3 = 25 - r3
                int r4 = android.view.ViewConfiguration.getFadingEdgeLength()
                r5 = 16
                int r4 = r4 >> r5
                int r4 = -r4
                r8 = r4 ^ 10499(0x2903, float:1.4712E-41)
                r4 = r4 & 10499(0x2903, float:1.4712E-41)
                r2 = 1
                int r4 = r4 << r2
                int r8 = r8 + r4
                char r4 = (char) r8
                int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                int r8 = r8 >> r5
                r5 = r8 | 685(0x2ad, float:9.6E-43)
                int r5 = r5 << r2
                r8 = r8 ^ 685(0x2ad, float:9.6E-43)
                int r5 = r5 - r8
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r3, r4, r5, r8)
                r3 = 0
                r4 = r8[r3]
                r36 = r4
                java.lang.String r36 = (java.lang.String) r36
                long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                int r5 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
                int r3 = -r5
                int r3 = -r3
                r4 = r3 | 27
                int r4 = r4 << r2
                r3 = r3 ^ 27
                int r4 = r4 - r3
                int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r3 = r3 >> 8
                int r3 = ~r3
                int r3 = 18603 - r3
                char r3 = (char) r3
                r5 = 0
                int r8 = android.view.View.resolveSize(r5, r5)
                int r8 = -r8
                int r8 = -r8
                r9 = r8 & 710(0x2c6, float:9.95E-43)
                r8 = r8 | 710(0x2c6, float:9.95E-43)
                int r9 = r9 + r8
                r2 = 1
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r4, r3, r9, r8)
                r3 = r8[r5]
                r37 = r3
                java.lang.String r37 = (java.lang.String) r37
                r34 = r41
                java.lang.String[] r3 = new java.lang.String[]{r32, r33, r34, r35, r36, r37}
                r4 = 48
                int r5 = android.text.TextUtils.indexOf(r6, r4)
                int r4 = -r5
                r5 = 10
                r8 = r4 & 10
                r4 = r4 | r5
                int r8 = r8 + r4
                r4 = 0
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
                r4 = 60402(0xebf2, float:8.4641E-41)
                r4 = r4 | r5
                r2 = 1
                int r4 = r4 << r2
                r9 = 60402(0xebf2, float:8.4641E-41)
                r5 = r5 ^ r9
                int r4 = r4 - r5
                char r4 = (char) r4
                int r5 = android.view.ViewConfiguration.getTapTimeout()
                r9 = 16
                int r5 = r5 >> r9
                int r5 = -r5
                int r5 = -r5
                int r5 = ~r5
                int r5 = 737 - r5
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r8, r4, r5, r9)
                r4 = 0
                r5 = r9[r4]
                java.lang.String r5 = (java.lang.String) r5
                float r4 = android.media.AudioTrack.getMinVolume()
                r8 = 0
                int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                int r4 = -r4
                int r4 = ~r4
                r8 = 7
                int r4 = 7 - r4
                long r8 = android.os.SystemClock.uptimeMillis()
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = ~r10
                int r8 = 25560 - r8
                char r8 = (char) r8
                int r9 = android.view.ViewConfiguration.getJumpTapTimeout()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = -r9
                int r9 = ~r9
                int r9 = 748 - r9
                r2 = 1
                java.lang.Object[] r10 = new java.lang.Object[r2]
                e(r4, r8, r9, r10)
                r4 = 0
                r8 = r10[r4]
                java.lang.String r8 = (java.lang.String) r8
                int r9 = android.view.View.MeasureSpec.getSize(r4)
                int r9 = -r9
                r10 = r9 & 6
                r13 = 6
                r9 = r9 | r13
                int r10 = r10 + r9
                r9 = 48
                int r13 = android.text.TextUtils.indexOf(r6, r9, r4)
                int r4 = -r13
                r9 = r4 ^ 6217(0x1849, float:8.712E-42)
                r4 = r4 & 6217(0x1849, float:8.712E-42)
                r2 = 1
                int r4 = r4 << r2
                int r9 = r9 + r4
                char r4 = (char) r9
                int r9 = android.view.ViewConfiguration.getJumpTapTimeout()
                r13 = 16
                int r9 = r9 >> r13
                int r9 = 757 - r9
                java.lang.Object[] r14 = new java.lang.Object[r2]
                e(r10, r4, r9, r14)
                r4 = 0
                r9 = r14[r4]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.view.ViewConfiguration.getTapTimeout()
                int r10 = r10 >> r13
                int r10 = -r10
                int r10 = ~r10
                r13 = 5
                int r10 = 5 - r10
                int r13 = android.graphics.Color.argb(r4, r4, r4, r4)
                char r13 = (char) r13
                int r14 = android.view.KeyEvent.normalizeMetaState(r4)
                r2 = r14 | 763(0x2fb, float:1.069E-42)
                r4 = 1
                int r2 = r2 << r4
                r14 = r14 ^ 763(0x2fb, float:1.069E-42)
                int r2 = r2 - r14
                java.lang.Object[] r14 = new java.lang.Object[r4]
                e(r10, r13, r2, r14)
                r2 = 0
                r10 = r14[r2]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r2 = new java.lang.String[]{r5, r8, r9, r10}
                int r5 = android.view.ViewConfiguration.getScrollBarSize()
                int r5 = r5 >> 8
                r8 = 16
                r9 = r5 ^ 16
                r5 = r5 & r8
                int r5 = r5 << r4
                int r9 = r9 + r5
                r5 = 48
                char r8 = android.text.AndroidCharacter.getMirror(r5)
                int r8 = -r8
                int r8 = ~r8
                int r8 = 5957 - r8
                char r8 = (char) r8
                char r10 = android.text.AndroidCharacter.getMirror(r5)
                int r5 = 817 - r10
                java.lang.Object[] r10 = new java.lang.Object[r4]
                e(r9, r8, r5, r10)
                r5 = 0
                r8 = r10[r5]
                java.lang.String r8 = (java.lang.String) r8
                int r5 = android.view.MotionEvent.axisFromString(r6)
                r9 = r5 | 8
                int r9 = r9 << r4
                r5 = r5 ^ 8
                int r9 = r9 - r5
                float r5 = android.view.ViewConfiguration.getScrollFriction()
                r10 = 0
                int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                int r5 = -r5
                r10 = r5 | 1
                int r10 = r10 << r4
                r5 = r5 ^ r4
                int r10 = r10 - r5
                char r5 = (char) r10
                r10 = 0
                int r13 = android.view.View.resolveSize(r10, r10)
                int r13 = 604 - r13
                java.lang.Object[] r14 = new java.lang.Object[r4]
                e(r9, r5, r13, r14)
                r5 = r14[r10]
                java.lang.String r5 = (java.lang.String) r5
                r9 = -16777208(0xffffffffff000008, float:-1.7014135E38)
                int r13 = android.graphics.Color.rgb(r10, r10, r10)
                int r9 = r9 - r13
                r10 = 48
                int r13 = android.text.TextUtils.lastIndexOf(r6, r10)
                int r10 = com.facetec.sdk.pk.AnonymousClass2.c()
                int r14 = r13 * 465
                r32 = -13149663(0xffffffffff375a21, float:-2.437167E38)
                r32 = r14 ^ r32
                r33 = -13149663(0xffffffffff375a21, float:-2.437167E38)
                r14 = r14 & r33
                r4 = 1
                int r14 = r14 << r4
                int r32 = r32 + r14
                int r14 = ~r10
                r33 = -28402(0xffffffffffff910e, float:NaN)
                r4 = r33 | r14
                int r4 = ~r4
                r33 = r33 ^ r13
                r35 = -28402(0xffffffffffff910e, float:NaN)
                r35 = r35 & r13
                r46 = r11
                r11 = r33 | r35
                int r12 = ~r11
                r33 = r4 ^ r12
                r4 = r4 & r12
                r4 = r33 | r4
                r12 = r14 ^ r13
                r14 = r14 & r13
                r12 = r12 | r14
                int r12 = ~r12
                r14 = r4 ^ r12
                r4 = r4 & r12
                r4 = r4 | r14
                int r4 = r4 * 464
                r12 = r32 | r4
                r14 = 1
                int r12 = r12 << r14
                r4 = r32 ^ r4
                int r12 = r12 - r4
                int r4 = ~r13
                r32 = r10 ^ r4
                r4 = r4 & r10
                r4 = r32 | r4
                r4 = r4 | -28402(0xffffffffffff910e, float:NaN)
                int r4 = r4 * -464
                int r4 = ~r4
                int r12 = r12 - r4
                r4 = 1
                int r12 = r12 - r4
                int r11 = ~r11
                r14 = r13 ^ r10
                r10 = r10 & r13
                r10 = r10 | r14
                int r10 = ~r10
                r13 = r11 ^ r10
                r10 = r10 & r11
                r10 = r10 | r13
                int r10 = r10 * 464
                int r10 = r10 + r12
                char r10 = (char) r10
                int r11 = android.os.Process.myTid()
                int r11 = r11 >> 22
                int r11 = ~r11
                int r11 = 571 - r11
                r4 = 1
                java.lang.Object[] r12 = new java.lang.Object[r4]
                e(r9, r10, r11, r12)
                r9 = 0
                r10 = r12[r9]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r5 = new java.lang.String[]{r8, r5, r10}
                int r8 = android.os.Process.getThreadPriority(r9)
                r9 = 20
                r10 = r8 | 20
                int r10 = r10 << r4
                r8 = r8 ^ r9
                int r10 = r10 - r8
                r8 = 6
                int r9 = r10 >> 6
                int r8 = -r9
                int r8 = -r8
                r9 = 14
                r10 = r8 & 14
                r8 = r8 | r9
                int r10 = r10 + r8
                long r8 = android.os.SystemClock.uptimeMillis()
                int r11 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r8 = -r11
                int r8 = ~r8
                r9 = 44428(0xad8c, float:6.2257E-41)
                int r9 = r9 - r8
                char r8 = (char) r9
                long r11 = android.os.SystemClock.elapsedRealtimeNanos()
                int r9 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
                r11 = r9 | 784(0x310, float:1.099E-42)
                r4 = 1
                int r11 = r11 << r4
                r9 = r9 ^ 784(0x310, float:1.099E-42)
                int r11 = r11 - r9
                java.lang.Object[] r9 = new java.lang.Object[r4]
                e(r10, r8, r11, r9)
                r8 = 0
                r9 = r9[r8]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.os.Process.myTid()
                int r10 = r10 >> 22
                int r10 = 1 - r10
                int r11 = android.graphics.Color.rgb(r8, r8, r8)
                int r8 = -r11
                int r8 = -r8
                r11 = 16777216(0x1000000, float:2.3509887E-38)
                r11 = r11 ^ r8
                r12 = 16777216(0x1000000, float:2.3509887E-38)
                r8 = r8 & r12
                int r8 = r8 << r4
                int r11 = r11 + r8
                char r8 = (char) r11
                int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r25)
                int r11 = -r11
                r12 = r11 | 799(0x31f, float:1.12E-42)
                int r12 = r12 << r4
                r11 = r11 ^ 799(0x31f, float:1.12E-42)
                int r12 = r12 - r11
                java.lang.Object[] r11 = new java.lang.Object[r4]
                e(r10, r8, r12, r11)
                r8 = 0
                r10 = r11[r8]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r9 = new java.lang.String[]{r9, r10}
                int r10 = android.os.Process.getGidForName(r6)
                int r10 = 8 - r10
                long r11 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)
                int r13 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
                char r11 = (char) r13
                int r12 = android.view.View.resolveSizeAndState(r8, r8, r8)
                r13 = r12 ^ 800(0x320, float:1.121E-42)
                r12 = r12 & 800(0x320, float:1.121E-42)
                r4 = 1
                int r12 = r12 << r4
                int r13 = r13 + r12
                java.lang.Object[] r12 = new java.lang.Object[r4]
                e(r10, r11, r13, r12)
                r10 = r12[r8]
                java.lang.String r10 = (java.lang.String) r10
                int r11 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r12 = 24
                int r11 = r11 >> r12
                int r11 = -r11
                r12 = r11 & 1
                r11 = r11 | r4
                int r12 = r12 + r11
                float r11 = android.media.AudioTrack.getMinVolume()
                r13 = 0
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                char r11 = (char) r11
                int r13 = android.graphics.Color.green(r8)
                int r13 = -r13
                int r13 = -r13
                r14 = r13 ^ 809(0x329, float:1.134E-42)
                r13 = r13 & 809(0x329, float:1.134E-42)
                r4 = 1
                int r13 = r13 << r4
                int r14 = r14 + r13
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r12, r11, r14, r13)
                r11 = r13[r8]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r8 = new java.lang.String[]{r10, r11}
                int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r11 = 16
                int r10 = r10 >> r11
                int r10 = -r10
                int r10 = -r10
                r12 = r10 & 16
                r10 = r10 | r11
                int r12 = r12 + r10
                int r10 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r10 = (byte) r10
                r11 = -1
                int r13 = -1 - r10
                char r10 = (char) r13
                r11 = 48
                char r13 = android.text.AndroidCharacter.getMirror(r11)
                int r11 = -r13
                r13 = r11 & 858(0x35a, float:1.202E-42)
                r11 = r11 | 858(0x35a, float:1.202E-42)
                int r13 = r13 + r11
                r4 = 1
                java.lang.Object[] r11 = new java.lang.Object[r4]
                e(r12, r10, r13, r11)
                r10 = 0
                r11 = r11[r10]
                r32 = r11
                java.lang.String r32 = (java.lang.String) r32
                float r11 = android.util.TypedValue.complexToFloat(r10)
                r10 = 0
                int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
                r10 = 3
                r12 = r11 | 3
                int r12 = r12 << r4
                r11 = r11 ^ r10
                int r12 = r12 - r11
                int r10 = android.text.TextUtils.getTrimmedLength(r6)
                char r10 = (char) r10
                int r11 = android.os.Process.myPid()
                int r11 = r11 >> 22
                int r11 = ~r11
                int r11 = 651 - r11
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r12, r10, r11, r13)
                r10 = 0
                r11 = r13[r10]
                r33 = r11
                java.lang.String r33 = (java.lang.String) r33
                int r11 = android.view.View.MeasureSpec.getMode(r10)
                r10 = 7
                int r11 = r11 + r10
                int r10 = android.view.ViewConfiguration.getEdgeSlop()
                r12 = 16
                int r10 = r10 >> r12
                int r10 = 21844 - r10
                char r10 = (char) r10
                int r13 = android.view.ViewConfiguration.getTapTimeout()
                int r13 = r13 >> r12
                r12 = r13 | 597(0x255, float:8.37E-43)
                r4 = 1
                int r12 = r12 << r4
                r13 = r13 ^ 597(0x255, float:8.37E-43)
                int r12 = r12 - r13
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r11, r10, r12, r13)
                r10 = 0
                r11 = r13[r10]
                r34 = r11
                java.lang.String r34 = (java.lang.String) r34
                int r11 = android.text.TextUtils.indexOf(r6, r6)
                int r11 = -r11
                int r11 = -r11
                r12 = r11 & 8
                r11 = r11 | 8
                int r12 = r12 + r11
                int r11 = android.view.View.resolveSizeAndState(r10, r10, r10)
                int r11 = -r11
                r13 = r11 & 18775(0x4957, float:2.631E-41)
                r11 = r11 | 18775(0x4957, float:2.631E-41)
                int r13 = r13 + r11
                char r11 = (char) r13
                int r13 = android.view.View.MeasureSpec.getSize(r10)
                int r13 = -r13
                r14 = r13 ^ 826(0x33a, float:1.157E-42)
                r13 = r13 & 826(0x33a, float:1.157E-42)
                r4 = 1
                int r13 = r13 << r4
                int r14 = r14 + r13
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r12, r11, r14, r13)
                r11 = r13[r10]
                r35 = r11
                java.lang.String r35 = (java.lang.String) r35
                int r11 = android.view.View.resolveSize(r10, r10)
                int r11 = -r11
                int r11 = -r11
                r12 = 11
                r13 = r11 | 11
                int r13 = r13 << r4
                r11 = r11 ^ r12
                int r13 = r13 - r11
                int r11 = android.graphics.Color.rgb(r10, r10, r10)
                int r10 = -r11
                int r10 = -r10
                r11 = 16777216(0x1000000, float:2.3509887E-38)
                r11 = r11 & r10
                r12 = 16777216(0x1000000, float:2.3509887E-38)
                r10 = r10 | r12
                int r11 = r11 + r10
                char r10 = (char) r11
                r11 = 0
                float r12 = android.graphics.PointF.length(r11, r11)
                int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                int r11 = 611 - r12
                r4 = 1
                java.lang.Object[] r12 = new java.lang.Object[r4]
                e(r13, r10, r11, r12)
                r10 = 0
                r11 = r12[r10]
                r36 = r11
                java.lang.String r36 = (java.lang.String) r36
                int r11 = android.view.Gravity.getAbsoluteGravity(r10, r10)
                r12 = 14
                r13 = r11 ^ 14
                r11 = r11 & r12
                int r11 = r11 << r4
                int r13 = r13 + r11
                r11 = 0
                float r12 = android.util.TypedValue.complexToFraction(r10, r11, r11)
                int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                int r11 = -r12
                r12 = 61915(0xf1db, float:8.6761E-41)
                r12 = r12 | r11
                int r12 = r12 << r4
                r14 = 61915(0xf1db, float:8.6761E-41)
                r11 = r11 ^ r14
                int r12 = r12 - r11
                char r11 = (char) r12
                int r12 = android.text.TextUtils.indexOf(r6, r6, r10)
                int r12 = -r12
                r14 = r12 ^ 622(0x26e, float:8.72E-43)
                r12 = r12 & 622(0x26e, float:8.72E-43)
                int r12 = r12 << r4
                int r14 = r14 + r12
                java.lang.Object[] r12 = new java.lang.Object[r4]
                e(r13, r11, r14, r12)
                r11 = r12[r10]
                r37 = r11
                java.lang.String r37 = (java.lang.String) r37
                java.lang.String[] r10 = new java.lang.String[]{r32, r33, r34, r35, r36, r37}
                r11 = 48
                char r12 = android.text.AndroidCharacter.getMirror(r11)
                int r11 = 68 - r12
                r12 = 0
                r13 = 0
                float r14 = android.util.TypedValue.complexToFraction(r13, r12, r12)
                int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                r12 = r14 | 13860(0x3624, float:1.9422E-41)
                r4 = 1
                int r12 = r12 << r4
                r14 = r14 ^ 13860(0x3624, float:1.9422E-41)
                int r12 = r12 - r14
                char r12 = (char) r12
                int r14 = android.text.TextUtils.getOffsetBefore(r6, r13)
                int r14 = -r14
                r13 = r14 | 834(0x342, float:1.169E-42)
                int r13 = r13 << r4
                r14 = r14 ^ 834(0x342, float:1.169E-42)
                int r13 = r13 - r14
                java.lang.Object[] r14 = new java.lang.Object[r4]
                e(r11, r12, r13, r14)
                r11 = 0
                r12 = r14[r11]
                r32 = r12
                java.lang.String r32 = (java.lang.String) r32
                int r12 = android.graphics.Color.alpha(r11)
                int r12 = -r12
                int r12 = ~r12
                int r12 = 18 - r12
                int r13 = android.text.TextUtils.indexOf(r6, r6, r11)
                char r13 = (char) r13
                int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r20 = 16
                int r14 = r14 >> 16
                int r14 = 854 - r14
                r48 = r15
                r4 = 1
                java.lang.Object[] r15 = new java.lang.Object[r4]
                e(r12, r13, r14, r15)
                r12 = r15[r11]
                r33 = r12
                java.lang.String r33 = (java.lang.String) r33
                int r12 = android.view.View.combineMeasuredStates(r11, r11)
                int r11 = -r12
                int r11 = -r11
                r12 = r11 & 31
                r11 = r11 | 31
                int r12 = r12 + r11
                int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r13 = 16
                int r11 = r11 >> r13
                r14 = 40102(0x9ca6, float:5.6195E-41)
                int r14 = r14 - r11
                char r11 = (char) r14
                int r14 = android.view.ViewConfiguration.getPressedStateDuration()
                int r14 = r14 >> r13
                int r13 = -r14
                r14 = r13 & 873(0x369, float:1.223E-42)
                r13 = r13 | 873(0x369, float:1.223E-42)
                int r14 = r14 + r13
                r4 = 1
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r12, r11, r14, r13)
                r11 = 0
                r12 = r13[r11]
                r34 = r12
                java.lang.String r34 = (java.lang.String) r34
                int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                int r11 = ~r11
                int r11 = 25 - r11
                int r12 = android.os.Process.myPid()
                int r12 = r12 >> 22
                r13 = 37908(0x9414, float:5.312E-41)
                r13 = r13 ^ r12
                r14 = 37908(0x9414, float:5.312E-41)
                r12 = r12 & r14
                r4 = 1
                int r12 = r12 << r4
                int r13 = r13 + r12
                char r12 = (char) r13
                int r13 = android.view.ViewConfiguration.getPressedStateDuration()
                r14 = 16
                int r13 = r13 >> r14
                int r13 = -r13
                int r14 = r13 * -495
                r15 = -447480(0xfffffffffff92c08, float:NaN)
                int r14 = r14 + r15
                int r15 = ~r13
                r4 = r15 ^ -905(0xfffffffffffffc77, float:NaN)
                r49 = r10
                r10 = r15 & -905(0xfffffffffffffc77, float:NaN)
                r4 = r4 | r10
                int r4 = ~r4
                r10 = r15 ^ r7
                r36 = r15 & r7
                r10 = r10 | r36
                int r10 = ~r10
                r4 = r4 | r10
                int r4 = r4 * 992
                int r4 = ~r4
                int r14 = r14 - r4
                r4 = 1
                int r14 = r14 - r4
                r10 = r15 ^ -905(0xfffffffffffffc77, float:NaN)
                r15 = r15 & -905(0xfffffffffffffc77, float:NaN)
                r10 = r10 | r15
                int r10 = ~r10
                int r15 = ~r13
                r35 = r15 ^ r7
                r15 = r15 & r7
                r15 = r35 | r15
                int r15 = ~r15
                r35 = r10 ^ r15
                r10 = r10 & r15
                r10 = r35 | r10
                int r15 = ~r7
                r35 = r15 ^ r13
                r13 = r13 & r15
                r13 = r35 | r13
                r4 = r13 ^ 904(0x388, float:1.267E-42)
                r13 = r13 & 904(0x388, float:1.267E-42)
                r4 = r4 | r13
                int r4 = ~r4
                r13 = r10 ^ r4
                r4 = r4 & r10
                r4 = r4 | r13
                int r4 = r4 * -496
                r10 = r14 & r4
                r4 = r4 | r14
                int r10 = r10 + r4
                r4 = r7 ^ 904(0x388, float:1.267E-42)
                r13 = r7 & 904(0x388, float:1.267E-42)
                r4 = r4 | r13
                int r4 = r4 * 496
                r13 = r10 ^ r4
                r4 = r4 & r10
                r10 = 1
                int r4 = r4 << r10
                int r13 = r13 + r4
                java.lang.Object[] r4 = new java.lang.Object[r10]
                e(r11, r12, r13, r4)
                r11 = 0
                r4 = r4[r11]
                r35 = r4
                java.lang.String r35 = (java.lang.String) r35
                r4 = 48
                int r12 = android.text.TextUtils.indexOf(r6, r4, r11)
                int r4 = -r12
                int r4 = -r4
                int r4 = ~r4
                r11 = 23
                int r4 = 23 - r4
                int r11 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r11 = (byte) r11
                int r11 = -r11
                r12 = 53414(0xd0a6, float:7.4849E-41)
                r12 = r12 & r11
                r13 = 53414(0xd0a6, float:7.4849E-41)
                r11 = r11 | r13
                int r12 = r12 + r11
                char r11 = (char) r12
                int r12 = android.text.TextUtils.indexOf(r6, r6)
                int r12 = r12 + 930
                r10 = 1
                java.lang.Object[] r13 = new java.lang.Object[r10]
                e(r4, r11, r12, r13)
                r4 = 0
                r11 = r13[r4]
                r36 = r11
                java.lang.String r36 = (java.lang.String) r36
                int r11 = android.view.KeyEvent.normalizeMetaState(r4)
                int r11 = -r11
                int r11 = ~r11
                r12 = 32
                int r11 = 32 - r11
                double r12 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)
                r37 = 0
                int r4 = (r12 > r37 ? 1 : (r12 == r37 ? 0 : -1))
                int r4 = ~r4
                r12 = 55319(0xd817, float:7.7518E-41)
                int r12 = r12 - r4
                char r4 = (char) r12
                int r12 = android.view.ViewConfiguration.getTouchSlop()
                int r12 = r12 >> 8
                int r12 = r12 + 953
                r10 = 1
                java.lang.Object[] r13 = new java.lang.Object[r10]
                e(r11, r4, r12, r13)
                r4 = 0
                r11 = r13[r4]
                r37 = r11
                java.lang.String r37 = (java.lang.String) r37
                r38 = r41
                java.lang.String[] r4 = new java.lang.String[]{r32, r33, r34, r35, r36, r37, r38}
                float r11 = android.view.ViewConfiguration.getScrollFriction()
                r12 = 0
                int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                int r11 = -r11
                r13 = 14
                r14 = r11 ^ 14
                r11 = r11 & r13
                r10 = 1
                int r11 = r11 << r10
                int r14 = r14 + r11
                int r11 = android.view.ViewConfiguration.getEdgeSlop()
                r13 = 16
                int r11 = r11 >> r13
                char r11 = (char) r11
                r13 = 0
                float r27 = android.util.TypedValue.complexToFloat(r13)
                int r13 = (r27 > r12 ? 1 : (r27 == r12 ? 0 : -1))
                int r12 = ~r13
                int r12 = 985 - r12
                java.lang.Object[] r13 = new java.lang.Object[r10]
                e(r14, r11, r12, r13)
                r11 = 0
                r12 = r13[r11]
                java.lang.String r12 = (java.lang.String) r12
                int r13 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r14 = 16
                int r13 = r13 >> r14
                r14 = 7
                r22 = r13 | 7
                int r32 = r22 << 1
                r13 = r13 ^ r14
                int r13 = r32 - r13
                long r32 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)
                int r11 = (r32 > r25 ? 1 : (r32 == r25 ? 0 : -1))
                int r11 = 29507 - r11
                char r11 = (char) r11
                int r14 = android.view.KeyEvent.keyCodeFromString(r6)
                int r14 = -r14
                r10 = r14 & 565(0x235, float:7.92E-43)
                r14 = r14 | 565(0x235, float:7.92E-43)
                int r10 = r10 + r14
                r32 = r4
                r14 = 1
                java.lang.Object[] r4 = new java.lang.Object[r14]
                e(r13, r11, r10, r4)
                r10 = 0
                r4 = r4[r10]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r4 = new java.lang.String[]{r12, r4}
                r11 = 48
                int r12 = android.text.TextUtils.indexOf(r6, r11, r10, r10)
                int r10 = -r12
                int r10 = ~r10
                int r10 = 28 - r10
                int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                int r11 = -r11
                r12 = 47891(0xbb13, float:6.711E-41)
                r12 = r12 | r11
                r13 = 1
                int r12 = r12 << r13
                r14 = 47891(0xbb13, float:6.711E-41)
                r11 = r11 ^ r14
                int r12 = r12 - r11
                char r11 = (char) r12
                r12 = 0
                int r14 = android.graphics.Color.red(r12)
                int r14 = r14 + 999
                r33 = r4
                java.lang.Object[] r4 = new java.lang.Object[r13]
                e(r10, r11, r14, r4)
                r4 = r4[r12]
                java.lang.String r4 = (java.lang.String) r4
                int r10 = android.graphics.Color.blue(r12)
                int r10 = -r10
                r11 = 11
                r12 = r10 | 11
                int r12 = r12 << r13
                r10 = r10 ^ r11
                int r12 = r12 - r10
                int r10 = android.view.MotionEvent.axisFromString(r6)
                int r10 = -r10
                int r10 = -r10
                r11 = r10 ^ 1
                r10 = r10 & r13
                int r10 = r10 << r13
                int r11 = r11 + r10
                char r10 = (char) r11
                int r11 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                int r11 = -r11
                int r11 = ~r11
                int r11 = 1027 - r11
                java.lang.Object[] r14 = new java.lang.Object[r13]
                e(r12, r10, r11, r14)
                r10 = 0
                r11 = r14[r10]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r4 = new java.lang.String[]{r4, r11}
                int r11 = android.view.Gravity.getAbsoluteGravity(r10, r10)
                r12 = 19
                int r11 = r11 + r12
                int r12 = android.view.View.resolveSizeAndState(r10, r10, r10)
                int r12 = 9550 - r12
                char r12 = (char) r12
                int r14 = android.text.TextUtils.getCapsMode(r6, r10, r10)
                r13 = r14 | 1040(0x410, float:1.457E-42)
                r10 = 1
                int r13 = r13 << r10
                r14 = r14 ^ 1040(0x410, float:1.457E-42)
                int r13 = r13 - r14
                java.lang.Object[] r14 = new java.lang.Object[r10]
                e(r11, r12, r13, r14)
                r11 = 0
                r12 = r14[r11]
                java.lang.String r12 = (java.lang.String) r12
                int r13 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r14 = 16
                int r13 = r13 >> r14
                int r13 = -r13
                r14 = 5
                r34 = r13 & 5
                r13 = r13 | r14
                int r13 = r34 + r13
                int r14 = android.view.View.MeasureSpec.getMode(r11)
                r34 = 44852(0xaf34, float:6.2851E-41)
                r34 = r14 | r34
                r10 = 1
                int r34 = r34 << 1
                r35 = 44852(0xaf34, float:6.2851E-41)
                r14 = r14 ^ r35
                int r14 = r34 - r14
                char r14 = (char) r14
                r35 = r4
                r10 = 48
                int r4 = android.text.TextUtils.lastIndexOf(r6, r10, r11, r11)
                int r4 = -r4
                r10 = r4 | 1058(0x422, float:1.483E-42)
                r11 = 1
                int r10 = r10 << r11
                r4 = r4 ^ 1058(0x422, float:1.483E-42)
                int r10 = r10 - r4
                java.lang.Object[] r4 = new java.lang.Object[r11]
                e(r13, r14, r10, r4)
                r10 = 0
                r4 = r4[r10]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r4 = new java.lang.String[]{r12, r4}
                float r12 = android.media.AudioTrack.getMinVolume()
                r13 = 0
                int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
                int r12 = -r12
                int r12 = ~r12
                int r12 = 18 - r12
                int r13 = android.view.View.resolveSizeAndState(r10, r10, r10)
                char r13 = (char) r13
                int r14 = android.text.TextUtils.getOffsetAfter(r6, r10)
                int r14 = ~r14
                int r14 = 1063 - r14
                r34 = r4
                r11 = 1
                java.lang.Object[] r4 = new java.lang.Object[r11]
                e(r12, r13, r14, r4)
                r4 = r4[r10]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r4 = new java.lang.String[]{r4}
                int r12 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r13 = 24
                int r12 = r12 >> r13
                int r12 = ~r12
                r13 = 15
                int r12 = 15 - r12
                int r13 = android.graphics.ImageFormat.getBitsPerPixel(r10)
                int r13 = -r13
                int r13 = -r13
                int r13 = ~r13
                int r13 = 0 - r13
                char r10 = (char) r13
                int r13 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r13 = r13 >> 8
                r14 = r13 | 1083(0x43b, float:1.518E-42)
                r11 = 1
                int r14 = r14 << r11
                r13 = r13 ^ 1083(0x43b, float:1.518E-42)
                int r14 = r14 - r13
                java.lang.Object[] r13 = new java.lang.Object[r11]
                e(r12, r10, r14, r13)
                r10 = 0
                r12 = r13[r10]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r12 = new java.lang.String[]{r12}
                int r13 = android.view.MotionEvent.axisFromString(r6)
                r14 = 20
                int r13 = r13 + r14
                r14 = 48
                int r11 = android.text.TextUtils.indexOf(r6, r14, r10, r10)
                int r10 = -r11
                r11 = -1
                r10 = r10 ^ r11
                int r10 = -2 - r10
                char r10 = (char) r10
                int r11 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                int r11 = -r11
                int r11 = -r11
                r14 = r11 ^ 1100(0x44c, float:1.541E-42)
                r11 = r11 & 1100(0x44c, float:1.541E-42)
                r37 = r12
                r12 = 1
                int r11 = r11 << r12
                int r14 = r14 + r11
                java.lang.Object[] r11 = new java.lang.Object[r12]
                e(r13, r10, r14, r11)
                r10 = 0
                r11 = r11[r10]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r11 = new java.lang.String[]{r11}
                int r13 = android.view.View.MeasureSpec.getMode(r10)
                r10 = 19
                int r13 = 19 - r13
                int r10 = android.os.Process.myPid()
                int r10 = r10 >> 22
                int r10 = -r10
                int r10 = -r10
                r14 = 38303(0x959f, float:5.3674E-41)
                r14 = r14 | r10
                r12 = 1
                int r14 = r14 << r12
                r36 = 38303(0x959f, float:5.3674E-41)
                r10 = r10 ^ r36
                int r14 = r14 - r10
                char r10 = (char) r14
                r14 = 0
                int r12 = android.text.TextUtils.getCapsMode(r6, r14, r14)
                r14 = r12 | 1118(0x45e, float:1.567E-42)
                r38 = r11
                r11 = 1
                int r14 = r14 << r11
                r12 = r12 ^ 1118(0x45e, float:1.567E-42)
                int r14 = r14 - r12
                java.lang.Object[] r12 = new java.lang.Object[r11]
                e(r13, r10, r14, r12)
                r10 = 0
                r12 = r12[r10]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r10 = new java.lang.String[]{r12}
                long r12 = android.os.SystemClock.currentThreadTimeMillis()
                r50 = -1
                int r14 = (r12 > r50 ? 1 : (r12 == r50 ? 0 : -1))
                int r14 = r14 + 22
                long r12 = android.os.SystemClock.elapsedRealtime()
                int r11 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
                int r11 = -r11
                int r11 = -r11
                int r11 = ~r11
                r12 = 50765(0xc64d, float:7.1137E-41)
                int r12 = r12 - r11
                char r11 = (char) r12
                int r12 = android.view.KeyEvent.getMaxKeyCode()
                r13 = 16
                int r12 = r12 >> r13
                int r12 = -r12
                int r13 = r12 * 980
                r50 = -1111986(0xffffffffffef084e, float:NaN)
                int r13 = r13 + r50
                r50 = -1138(0xfffffffffffffb8e, float:NaN)
                r50 = r50 ^ r40
                r51 = -1138(0xfffffffffffffb8e, float:NaN)
                r51 = r51 & r40
                r52 = r10
                r10 = r50 | r51
                int r10 = ~r10
                int r10 = r10 * 979
                int r10 = r10 + r13
                r13 = r12 ^ r7
                r50 = r12 & r7
                r13 = r13 | r50
                int r13 = r13 * -979
                int r13 = r13 + r10
                r10 = -1138(0xfffffffffffffb8e, float:NaN)
                r10 = r10 ^ r7
                r50 = -1138(0xfffffffffffffb8e, float:NaN)
                r50 = r50 & r7
                r10 = r10 | r50
                int r10 = ~r10
                r50 = r15 ^ r12
                r12 = r12 & r15
                r12 = r50 | r12
                int r12 = ~r12
                r50 = r10 ^ r12
                r10 = r10 & r12
                r10 = r50 | r10
                int r10 = r10 * 979
                r12 = r13 ^ r10
                r10 = r10 & r13
                r13 = 1
                int r10 = r10 << r13
                int r12 = r12 + r10
                java.lang.Object[] r10 = new java.lang.Object[r13]
                e(r14, r11, r12, r10)
                r11 = 0
                r10 = r10[r11]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r10 = new java.lang.String[]{r10}
                int r11 = android.view.ViewConfiguration.getScrollBarSize()
                int r11 = r11 >> 8
                int r11 = -r11
                r12 = r11 | 21
                int r12 = r12 << r13
                r11 = r11 ^ 21
                int r12 = r12 - r11
                r11 = 0
                int r14 = android.text.TextUtils.indexOf(r6, r6, r11, r11)
                int r14 = r14 + 25236
                char r11 = (char) r14
                int r14 = android.view.ViewConfiguration.getScrollBarSize()
                int r14 = r14 >> 8
                int r14 = -r14
                r13 = r14 & 1160(0x488, float:1.626E-42)
                r14 = r14 | 1160(0x488, float:1.626E-42)
                int r13 = r13 + r14
                r36 = r15
                r14 = 1
                java.lang.Object[] r15 = new java.lang.Object[r14]
                e(r12, r11, r13, r15)
                r11 = 0
                r12 = r15[r11]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r12 = new java.lang.String[]{r12}
                r13 = 48
                int r15 = android.text.TextUtils.indexOf(r6, r13, r11)
                int r15 = r15 + 25
                int r11 = android.text.TextUtils.indexOf(r6, r6)
                char r11 = (char) r11
                char r14 = android.text.AndroidCharacter.getMirror(r13)
                int r13 = -r14
                r14 = r13 & 1229(0x4cd, float:1.722E-42)
                r13 = r13 | 1229(0x4cd, float:1.722E-42)
                int r14 = r14 + r13
                r50 = r12
                r13 = 1
                java.lang.Object[] r12 = new java.lang.Object[r13]
                e(r15, r11, r14, r12)
                r11 = 0
                r12 = r12[r11]
                java.lang.String r12 = (java.lang.String) r12
                r11 = r41
                java.lang.String[] r12 = new java.lang.String[]{r12, r11}
                int r14 = android.view.ViewConfiguration.getLongPressTimeout()
                r15 = 16
                int r14 = r14 >> r15
                int r14 = -r14
                int r14 = -r14
                r15 = r14 ^ 28
                r14 = r14 & 28
                int r14 = r14 << r13
                int r15 = r15 + r14
                r14 = 0
                int r13 = android.view.View.MeasureSpec.getSize(r14)
                int r13 = 16561 - r13
                char r13 = (char) r13
                r41 = r12
                int r12 = android.graphics.ImageFormat.getBitsPerPixel(r14)
                int r12 = -r12
                r14 = r12 ^ 1204(0x4b4, float:1.687E-42)
                r12 = r12 & 1204(0x4b4, float:1.687E-42)
                r53 = r10
                r10 = 1
                int r12 = r12 << r10
                int r14 = r14 + r12
                java.lang.Object[] r12 = new java.lang.Object[r10]
                e(r15, r13, r14, r12)
                r13 = 0
                r12 = r12[r13]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r12 = new java.lang.String[]{r12, r11}
                long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r15 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
                int r13 = 28 - r15
                r14 = 48
                int r15 = android.text.TextUtils.lastIndexOf(r6, r14)
                int r14 = -r15
                int r14 = -r14
                r15 = r14 ^ 3904(0xf40, float:5.47E-42)
                r14 = r14 & 3904(0xf40, float:5.47E-42)
                r10 = 1
                int r14 = r14 << r10
                int r15 = r15 + r14
                char r14 = (char) r15
                r15 = 0
                int r39 = android.graphics.Color.rgb(r15, r15, r15)
                r51 = 16778449(0x10004d1, float:2.3513343E-38)
                r51 = r39 ^ r51
                r54 = 16778449(0x10004d1, float:2.3513343E-38)
                r39 = r39 & r54
                int r39 = r39 << 1
                int r15 = r51 + r39
                r51 = r6
                java.lang.Object[] r6 = new java.lang.Object[r10]
                e(r13, r14, r15, r6)
                r13 = 0
                r6 = r6[r13]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String[] r6 = new java.lang.String[]{r6, r11}
                int r13 = android.view.ViewConfiguration.getJumpTapTimeout()
                r14 = 16
                int r13 = r13 >> r14
                int r13 = -r13
                int r13 = ~r13
                int r13 = 30 - r13
                int r14 = android.widget.ExpandableListView.getPackedPositionGroup(r25)
                int r14 = -r14
                int r14 = -r14
                r15 = r14 & 27497(0x6b69, float:3.8532E-41)
                r14 = r14 | 27497(0x6b69, float:3.8532E-41)
                int r15 = r15 + r14
                char r14 = (char) r15
                int r15 = android.view.ViewConfiguration.getJumpTapTimeout()
                r20 = 16
                int r15 = r15 >> 16
                r10 = r15 ^ 1260(0x4ec, float:1.766E-42)
                r15 = r15 & 1260(0x4ec, float:1.766E-42)
                r55 = r6
                r6 = 1
                int r15 = r15 << r6
                int r10 = r10 + r15
                java.lang.Object[] r15 = new java.lang.Object[r6]
                e(r13, r14, r10, r15)
                r10 = 0
                r13 = r15[r10]
                java.lang.String r13 = (java.lang.String) r13
                java.lang.String[] r13 = new java.lang.String[]{r13, r11}
                int r14 = android.view.View.combineMeasuredStates(r10, r10)
                int r10 = r14 * -1335
                r15 = r10 | -18009(0xffffffffffffb9a7, float:NaN)
                int r15 = r15 << r6
                r10 = r10 ^ -18009(0xffffffffffffb9a7, float:NaN)
                int r15 = r15 - r10
                r10 = r14 ^ r7
                r54 = r14 & r7
                r10 = r10 | r54
                int r10 = ~r10
                r54 = -28
                r10 = r54 | r10
                int r10 = r10 * -668
                int r10 = ~r10
                int r15 = r15 - r10
                r6 = 1
                int r15 = r15 - r6
                r10 = -28
                r10 = r10 | r7
                int r10 = ~r10
                r10 = r10 | r14
                int r10 = r10 * 1336
                r54 = r15 & r10
                r10 = r10 | r15
                int r54 = r54 + r10
                r10 = r14 | r7
                r14 = r10 ^ -28
                r10 = r10 & -28
                r10 = r10 | r14
                int r10 = r10 * 668
                r14 = r54 | r10
                r6 = 1
                int r14 = r14 << r6
                r10 = r54 ^ r10
                int r14 = r14 - r10
                long r56 = android.os.SystemClock.currentThreadTimeMillis()
                r58 = -1
                int r10 = (r56 > r58 ? 1 : (r56 == r58 ? 0 : -1))
                int r10 = -r10
                int r10 = ~r10
                int r10 = 5019 - r10
                char r10 = (char) r10
                long r56 = android.os.SystemClock.elapsedRealtime()
                int r15 = (r56 > r25 ? 1 : (r56 == r25 ? 0 : -1))
                int r15 = 1292 - r15
                r54 = r13
                r6 = 1
                java.lang.Object[] r13 = new java.lang.Object[r6]
                e(r14, r10, r15, r13)
                r10 = 0
                r13 = r13[r10]
                java.lang.String r13 = (java.lang.String) r13
                java.lang.String[] r13 = new java.lang.String[]{r13, r11}
                int r14 = android.view.View.combineMeasuredStates(r10, r10)
                int r10 = -r14
                r14 = r10 ^ 32
                r15 = 32
                r10 = r10 & r15
                int r10 = r10 << r6
                int r14 = r14 + r10
                long r56 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                int r10 = (r56 > r25 ? 1 : (r56 == r25 ? 0 : -1))
                r15 = 54893(0xd66d, float:7.6921E-41)
                r15 = r15 | r10
                int r15 = r15 << r6
                r56 = 54893(0xd66d, float:7.6921E-41)
                r10 = r10 ^ r56
                int r15 = r15 - r10
                char r10 = (char) r15
                int r15 = android.view.ViewConfiguration.getTouchSlop()
                int r15 = r15 >> 8
                int r6 = r15 * 165
                r57 = -214834(0xfffffffffffcb8ce, float:NaN)
                r57 = r6 & r57
                r58 = -214834(0xfffffffffffcb8ce, float:NaN)
                r6 = r6 | r58
                int r57 = r57 + r6
                r6 = r40
                r40 = r13
                r13 = r6 | 1318(0x526, float:1.847E-42)
                int r13 = ~r13
                r58 = r15 ^ r13
                r13 = r13 & r15
                r13 = r58 | r13
                int r13 = r13 * -328
                int r13 = r13 + r57
                r57 = r12
                r12 = r15 | r7
                int r12 = r12 * 164
                int r12 = r12 + r13
                int r13 = ~r15
                r13 = r13 | -1319(0xfffffffffffffad9, float:NaN)
                int r13 = ~r13
                r58 = -1319(0xfffffffffffffad9, float:NaN)
                r59 = r4
                r4 = r58 | r7
                int r4 = ~r4
                r58 = r13 ^ r4
                r4 = r4 & r13
                r4 = r58 | r4
                r13 = r6 ^ r15
                r15 = r15 & r6
                r13 = r13 | r15
                r13 = r13 | 1318(0x526, float:1.847E-42)
                int r13 = ~r13
                r15 = r4 ^ r13
                r4 = r4 & r13
                r4 = r4 | r15
                int r4 = r4 * 164
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4
                int r12 = r12 - r4
                r4 = 1
                int r12 = r12 - r4
                java.lang.Object[] r13 = new java.lang.Object[r4]
                e(r14, r10, r12, r13)
                r10 = 0
                r12 = r13[r10]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r11 = new java.lang.String[]{r12, r11}
                r12 = 24
                java.lang.String[][] r12 = new java.lang.String[r12][]
                r12[r10] = r0
                r12[r4] = r1
                r4 = 2
                r12[r4] = r3
                r3 = 3
                r12[r3] = r2
                r2 = 4
                r12[r2] = r5
                r2 = 5
                r12[r2] = r9
                r0 = 6
                r12[r0] = r8
                r0 = 7
                r12[r0] = r49
                r0 = 8
                r12[r0] = r32
                r0 = 9
                r12[r0] = r33
                r0 = 10
                r12[r0] = r35
                r0 = 11
                r12[r0] = r34
                r0 = 12
                r12[r0] = r59
                r12[r17] = r37
                r0 = 14
                r12[r0] = r38
                r0 = 15
                r12[r0] = r52
                r2 = 16
                r12[r2] = r53
                r12[r16] = r50
                r0 = 18
                r12[r0] = r41
                r0 = 19
                r12[r0] = r57
                r0 = 20
                r12[r0] = r55
                r0 = 21
                r12[r0] = r54
                r0 = 22
                r12[r0] = r40
                r0 = 23
                r12[r0] = r11
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r5 = r7
                r2 = 0
                r3 = 0
            L_0x25bf:
                r4 = 24
                if (r2 >= r4) goto L_0x27ce
                r4 = r12[r2]
                r8 = 0
                r9 = r4[r8]
                r1 = 1
                java.lang.Object[] r10 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                r10[r8] = r9     // Catch:{ all -> 0x0155 }
                r9 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0155 }
                if (r9 != 0) goto L_0x2616
                int r9 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x0155 }
                r11 = 24
                int r52 = 24 - r9
                int r9 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x0155 }
                r8 = 52382(0xcc9e, float:7.3403E-41)
                int r9 = r9 + r8
                char r8 = (char) r9     // Catch:{ all -> 0x0155 }
                int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0155 }
                r11 = 16
                int r9 = r9 >> r11
                int r9 = r9 + 1923
                r11 = -1
                byte r13 = (byte) r11     // Catch:{ all -> 0x0155 }
                r1 = 1
                int r11 = r13 + 1
                byte r11 = (byte) r11     // Catch:{ all -> 0x0155 }
                byte r14 = (byte) r11     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r15 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                f(r13, r11, r14, r15)     // Catch:{ all -> 0x0155 }
                r11 = 0
                r13 = r15[r11]     // Catch:{ all -> 0x0155 }
                r57 = r13
                java.lang.String r57 = (java.lang.String) r57     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r13 = new java.lang.Class[r1]     // Catch:{ all -> 0x0155 }
                r13[r11] = r48     // Catch:{ all -> 0x0155 }
                r55 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r56 = 0
                r53 = r8
                r54 = r9
                r58 = r13
                java.lang.Object r9 = com.facetec.sdk.jf.c(r52, r53, r54, r55, r56, r57, r58)     // Catch:{ all -> 0x0155 }
            L_0x2616:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0155 }
                r8 = 0
                java.lang.Object r9 = r9.invoke(r8, r10)     // Catch:{ all -> 0x0155 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0155 }
                int r8 = r4.length
                r1 = 1
                java.lang.Object[] r8 = java.util.Arrays.copyOfRange(r4, r1, r8)
                java.lang.String[] r8 = (java.lang.String[]) r8
                if (r9 == 0) goto L_0x27c2
                int r10 = r9.length()
                if (r10 == 0) goto L_0x27c2
                int r4 = r4.length
                if (r4 == r1) goto L_0x2735
                r4 = 2
                java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch:{ all -> 0x0155 }
                r10[r1] = r8     // Catch:{ all -> 0x0155 }
                r4 = 0
                r10[r4] = r9     // Catch:{ all -> 0x0155 }
                r8 = 1111658202(0x42428eda, float:48.639503)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0155 }
                if (r8 != 0) goto L_0x2684
                int r8 = android.view.MotionEvent.axisFromString(r51)     // Catch:{ all -> 0x0155 }
                int r52 = r8 + 25
                int r8 = android.view.View.combineMeasuredStates(r4, r4)     // Catch:{ all -> 0x0155 }
                char r8 = (char) r8     // Catch:{ all -> 0x0155 }
                int r11 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x0155 }
                int r4 = 831 - r11
                r11 = -1
                byte r13 = (byte) r11     // Catch:{ all -> 0x0155 }
                byte[] r11 = $$a     // Catch:{ all -> 0x0155 }
                int r11 = r11.length     // Catch:{ all -> 0x0155 }
                byte r11 = (byte) r11     // Catch:{ all -> 0x0155 }
                r14 = 4
                int r15 = r11 + -4
                byte r14 = (byte) r15     // Catch:{ all -> 0x0155 }
                r1 = 1
                java.lang.Object[] r15 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                f(r13, r11, r14, r15)     // Catch:{ all -> 0x0155 }
                r11 = 0
                r13 = r15[r11]     // Catch:{ all -> 0x0155 }
                r57 = r13
                java.lang.String r57 = (java.lang.String) r57     // Catch:{ all -> 0x0155 }
                r13 = 2
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0155 }
                r14[r11] = r48     // Catch:{ all -> 0x0155 }
                java.lang.Class<java.lang.String[]> r11 = java.lang.String[].class
                r1 = 1
                r14[r1] = r11     // Catch:{ all -> 0x0155 }
                r55 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
                r56 = 0
                r53 = r8
                r54 = r4
                r58 = r14
                java.lang.Object r8 = com.facetec.sdk.jf.c(r52, r53, r54, r55, r56, r57, r58)     // Catch:{ all -> 0x0155 }
            L_0x2684:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0155 }
                r4 = 0
                java.lang.Object r8 = r8.invoke(r4, r10)     // Catch:{ all -> 0x0155 }
                java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0155 }
                long r10 = r8.longValue()     // Catch:{ all -> 0x0155 }
                r4 = 856586973(0x330e7add, float:3.3173695E-8)
                long r13 = (long) r4
                r4 = -159(0xffffffffffffff61, float:NaN)
                r8 = r2
                long r1 = (long) r4
                long r33 = r1 * r13
                long r1 = r1 * r10
                long r1 = r1 + r33
                r4 = 160(0xa0, float:2.24E-43)
                r15 = r5
                long r4 = (long) r4
                long r33 = r13 ^ r46
                long r33 = r10 | r33
                long r33 = r33 * r4
                long r33 = r33 + r1
                r1 = -160(0xffffffffffffff60, float:NaN)
                long r1 = (long) r1
                long r37 = r44 | r13
                long r37 = r37 ^ r46
                long r40 = r13 | r10
                long r40 = r40 ^ r46
                long r37 = r37 | r40
                long r1 = r1 * r37
                long r1 = r1 + r33
                long r10 = r10 ^ r46
                long r10 = r10 | r44
                long r10 = r10 ^ r46
                long r10 = r10 | r13
                long r4 = r4 * r10
                long r4 = r4 + r1
                r1 = -1409673330(0xffffffffabfa178e, float:-1.7770106E-12)
                long r1 = (long) r1
                long r4 = r4 + r1
                r1 = 32
                long r10 = r4 >> r1
                int r1 = (int) r10
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r10 = r2.freeMemory()
                int r2 = (int) r10
                r10 = -1031699436(0xffffffffc2818414, float:-64.757965)
                r10 = r10 | r2
                int r10 = ~r10
                r11 = 626270784(0x25542240, float:1.8399673E-16)
                r11 = r11 | r10
                int r11 = r11 * -280
                r13 = -1092942406(0xffffffffbedb05ba, float:-0.42777807)
                int r11 = r11 + r13
                r13 = -405526976(0xffffffffe7d42640, float:-2.0036946E24)
                r13 = r13 | r2
                int r13 = ~r13
                r10 = r10 | r13
                int r10 = r10 * 140
                int r10 = r10 + r11
                r11 = -405428652(0xffffffffe7d5a654, float:-2.0178645E24)
                r11 = r11 | r2
                int r11 = ~r11
                int r2 = ~r2
                r13 = -626270785(0xffffffffdaabddbf, float:-2.41880167E16)
                r13 = r13 | r2
                int r13 = ~r13
                r11 = r11 | r13
                r13 = -98325(0xfffffffffffe7feb, float:NaN)
                r2 = r2 | r13
                int r2 = ~r2
                r2 = r2 | r11
                int r2 = r2 * 140
                int r2 = r2 + r10
                r1 = r1 & r2
                int r2 = (int) r4
                long r4 = android.os.SystemClock.uptimeMillis()
                int r5 = (int) r4
                int r4 = ~r5
                r10 = 1288496465(0x4ccce551, float:1.07424392E8)
                r11 = r10 | r4
                int r11 = ~r11
                r13 = -148729945(0xfffffffff7228fa7, float:-3.2971317E33)
                r14 = r13 | r5
                int r14 = ~r14
                r11 = r11 | r14
                int r11 = r11 * 333
                r14 = 147903367(0x8d0d387, float:1.25682745E-33)
                int r11 = r11 + r14
                r5 = r5 | r10
                int r5 = ~r5
                r4 = r4 | r13
                int r4 = ~r4
                r4 = r4 | r5
                int r4 = r4 * 333
                int r4 = r4 + r11
                r2 = r2 & r4
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                if (r1 == 0) goto L_0x2731
                goto L_0x2736
            L_0x2731:
                r13 = r51
                goto L_0x27c6
            L_0x2735:
                r8 = r2
            L_0x2736:
                int r3 = r3 + 1
                int r2 = r8 * -67
                int r1 = ~r2
                int r1 = 689 - r1
                int r2 = ~r8
                r4 = -11
                r5 = r4 ^ r2
                r10 = r4 & r2
                r5 = r5 | r10
                r10 = r5 ^ r36
                r5 = r5 & r36
                r5 = r5 | r10
                int r5 = ~r5
                r10 = 10
                r11 = r8 | 10
                int r10 = ~r11
                r5 = r5 | r10
                r10 = r8 ^ r7
                r11 = r8 & r7
                r10 = r10 | r11
                int r10 = ~r10
                r11 = r5 ^ r10
                r5 = r5 & r10
                r5 = r5 | r11
                int r5 = r5 * -68
                int r5 = r5 + r1
                r1 = -11
                r10 = r1 ^ r36
                r1 = r1 & r36
                r1 = r1 | r10
                r10 = r1 ^ r8
                r1 = r1 & r8
                r1 = r1 | r10
                int r1 = ~r1
                int r1 = r1 * -68
                r10 = r5 ^ r1
                r1 = r1 & r5
                r5 = 1
                int r1 = r1 << r5
                int r10 = r10 + r1
                r1 = r2 ^ r36
                r2 = r2 & r36
                r1 = r1 | r2
                int r1 = ~r1
                r2 = r4 ^ r1
                r1 = r1 & r4
                r1 = r1 | r2
                int r1 = r1 * 68
                int r1 = -r1
                int r1 = -r1
                r2 = r10 & r1
                r1 = r1 | r10
                int r2 = r2 + r1
                r1 = r7 & r2
                int r1 = ~r1
                r2 = r2 | r7
                r1 = r1 & r2
                java.lang.StringBuilder r2 = z.e.b(r9)
                r4 = 0
                int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r4)
                int r10 = -r10
                r5 = 1
                r11 = r10 & 1
                r10 = r10 | r5
                int r11 = r11 + r10
                r13 = r51
                r10 = 48
                int r14 = android.text.TextUtils.lastIndexOf(r13, r10)
                int r14 = r14 + 23398
                char r10 = (char) r14
                int r14 = android.text.TextUtils.indexOf(r13, r13, r4, r4)
                int r14 = r14 + 1350
                java.lang.Object[] r15 = new java.lang.Object[r5]
                e(r11, r10, r14, r15)
                r10 = r15[r4]
                java.lang.String r10 = (java.lang.String) r10
                r2.append(r10)
                r2.append(r9)
                java.lang.String r2 = r2.toString()
                r0.add(r2)
                r5 = r1
            L_0x27c0:
                r1 = 1
                goto L_0x27c8
            L_0x27c2:
                r8 = r2
                r15 = r5
                goto L_0x2731
            L_0x27c6:
                r5 = r15
                goto L_0x27c0
            L_0x27c8:
                int r2 = r8 + 1
                r51 = r13
                goto L_0x25bf
            L_0x27ce:
                r15 = r5
                r13 = r51
                r2 = 2
                if (r3 <= r2) goto L_0x286b
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r1 = 1
                int[] r2 = new int[r1]
                r4 = 0
                r3[r4] = r2
                int[] r5 = new int[r1]
                r3[r1] = r5
                int[] r8 = new int[r1]
                r9 = 4
                r3[r9] = r8
                int[] r5 = (int[]) r5
                r5[r4] = r7
                int[] r2 = (int[]) r2
                r2[r4] = r15
                r2 = 2
                r3[r2] = r0
                r2 = 0
                r4 = 3
                r3[r4] = r2
                r0 = 394323310(0x1780e56e, float:8.329722E-25)
                r0 = r0 | r6
                int r0 = r0 * -757
                r2 = 1435209304(0x558b8e58, float:1.91804348E13)
                int r0 = r0 + r2
                r2 = 395442046(0x1791f77e, float:9.432881E-25)
                r2 = r2 | r7
                int r2 = ~r2
                int r2 = r2 * 1514
                int r2 = r2 + r0
                r0 = 345084508(0x1491925c, float:1.4698987E-26)
                r0 = r0 | r6
                int r0 = ~r0
                r4 = 50357538(0x3006522, float:3.7731914E-37)
                r0 = r0 | r4
                r4 = -1118737(0xffffffffffeeedef, float:NaN)
                r4 = r4 | r7
                int r4 = ~r4
                r0 = r0 | r4
                int r0 = r0 * 757
                int r0 = r0 + r2
                int r2 = com.facetec.sdk.fh.d.AnonymousClass2.a()
                int r4 = r0 * -751
                int r0 = ~r0
                r5 = r0 ^ -1
                r5 = r5 | r0
                int r5 = ~r5
                r8 = r0 ^ r2
                r9 = r0 & r2
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r5 ^ r8
                r5 = r5 & r8
                r5 = r5 | r9
                int r5 = r5 * 1504
                int r5 = -r5
                int r5 = -r5
                r8 = r4 ^ r5
                r4 = r4 & r5
                r1 = 1
                int r4 = r4 << r1
                int r8 = r8 + r4
                r2 = r2 | r0
                int r2 = ~r2
                int r2 = r2 * -1504
                r4 = r8 | r2
                int r4 = r4 << r1
                r2 = r2 ^ r8
                int r4 = r4 - r2
                int r0 = ~r0
                int r0 = r0 * 752
                int r0 = -r0
                int r0 = -r0
                r2 = r4 | r0
                int r2 = r2 << r1
                r0 = r0 ^ r4
                int r2 = r2 - r0
                int r0 = r2 << 13
                r4 = r2 & r0
                int r4 = ~r4
                r0 = r0 | r2
                r0 = r0 & r4
                int r2 = r0 >>> 17
                r4 = r0 & r2
                int r4 = ~r4
                r0 = r0 | r2
                r0 = r0 & r4
                r2 = 5
                int r4 = r0 << 5
                int r5 = ~r4
                r5 = r5 & r0
                int r0 = ~r0
                r0 = r0 & r4
                r0 = r0 | r5
                r4 = 4
                r5 = r3[r4]
                int[] r5 = (int[]) r5
                r8 = 0
                r5[r8] = r0
                r2 = 0
                goto L_0x28c9
            L_0x286b:
                r2 = 5
                r4 = 4
                r8 = 0
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r1 = 1
                int[] r0 = new int[r1]
                r3[r8] = r0
                int[] r2 = new int[r1]
                r3[r1] = r2
                int[] r5 = new int[r1]
                r3[r4] = r5
                int[] r2 = (int[]) r2
                r2[r8] = r7
                int[] r0 = (int[]) r0
                r0[r8] = r7
                r2 = 0
                r4 = 2
                r3[r4] = r2
                r4 = 3
                r3[r4] = r2
                r0 = -134239553(0xfffffffff7ffaabf, float:-1.0371085E34)
                r0 = r0 | r6
                int r0 = r0 * -490
                r2 = -1574710949(0xffffffffa223d15b, float:-2.2201451E-18)
                int r0 = r0 + r2
                r2 = 368159279(0x15f1aa2f, float:9.760763E-26)
                r2 = r2 | r7
                int r2 = ~r2
                r4 = -502398832(0xffffffffe20e0090, float:-6.5486955E20)
                r2 = r2 | r4
                r4 = 490(0x1ea, float:6.87E-43)
                r8 = 1633370028(0x615b3fac, float:2.5277656E20)
                int r0 = android.support.v4.media.session.h.k(r2, r4, r0, r8)
                int r0 = -r0
                int r0 = -r0
                r1 = 1
                int r2 = r0 << 1
                int r2 = r2 - r0
                int r0 = r2 << 13
                r4 = r2 & r0
                int r4 = ~r4
                r0 = r0 | r2
                r0 = r0 & r4
                int r2 = r0 >>> 17
                r4 = r0 & r2
                int r4 = ~r4
                r0 = r0 | r2
                r0 = r0 & r4
                r2 = 5
                int r4 = r0 << 5
                r2 = r0 & r4
                int r2 = ~r2
                r0 = r0 | r4
                r0 = r0 & r2
                int[] r5 = (int[]) r5
                r2 = 0
                r5[r2] = r0
            L_0x28c9:
                r0 = r3[r2]
                int[] r0 = (int[]) r0
                r0 = r0[r2]
                if (r0 == r7) goto L_0x2940
                r4 = 5
                java.lang.Object[] r5 = new java.lang.Object[r4]
                r1 = 1
                int[] r4 = new int[r1]
                r5[r2] = r4
                int[] r8 = new int[r1]
                r5[r1] = r8
                int[] r9 = new int[r1]
                r1 = 4
                r5[r1] = r9
                r1 = 2
                r3 = r3[r1]
                java.util.List r3 = (java.util.List) r3
                int[] r8 = (int[]) r8
                r8[r2] = r7
                int[] r4 = (int[]) r4
                r4[r2] = r0
                r5[r1] = r3
                r1 = 0
                r2 = 3
                r5[r2] = r1
                r0 = 840494957(0x3218ef6d, float:8.902004E-9)
                r0 = r0 | r7
                int r0 = ~r0
                r1 = 83886098(0x5000012, float:6.018544E-36)
                r0 = r0 | r1
                r1 = -34647297(0xfffffffffdef52ff, float:-3.9764554E37)
                r1 = r1 | r6
                int r1 = ~r1
                r0 = r0 | r1
                int r0 = r0 * -470
                r2 = 820999197(0x30ef741d, float:1.742254E-9)
                int r0 = r0 + r2
                r2 = 924381055(0x3718ef7f, float:9.115668E-6)
                r2 = r2 | r7
                int r2 = ~r2
                r1 = r1 | r2
                int r1 = r1 * 470
                int r1 = r1 + r0
                r2 = 16
                r0 = r1 | 16
                r3 = 1
                int r0 = r0 << r3
                r1 = r1 ^ r2
                int r0 = r0 - r1
                int r0 = -r0
                int r0 = -r0
                r1 = r71
                r2 = r1 | r0
                int r2 = r2 << r3
                r0 = r0 ^ r1
                int r2 = r2 - r0
                int r0 = r2 << 13
                r1 = r2 & r0
                int r1 = ~r1
                r0 = r0 | r2
                r0 = r0 & r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r9 = (int[]) r9
                r2 = 0
                r9[r2] = r0
                return r5
            L_0x2940:
                r1 = r71
                r0 = 48
            L_0x2944:
                int r4 = android.text.TextUtils.indexOf(r13, r0, r2)
                int r2 = -r4
                int r2 = -r2
                r4 = r2 ^ 17
                r2 = r2 & 17
                r3 = 1
                int r2 = r2 << r3
                int r4 = r4 + r2
                long r8 = android.os.SystemClock.elapsedRealtime()
                int r2 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r2 = 1 - r2
                char r2 = (char) r2
                char r5 = android.text.AndroidCharacter.getMirror(r0)
                int r0 = -r5
                int r0 = ~r0
                int r0 = 683 - r0
                java.lang.Object[] r5 = new java.lang.Object[r3]
                e(r4, r2, r0, r5)
                r2 = 0
                r0 = r5[r2]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                r4[r2] = r0     // Catch:{ all -> 0x0155 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x29b8
                r5 = 48
                int r0 = android.text.TextUtils.lastIndexOf(r13, r5, r2, r2)     // Catch:{ all -> 0x0155 }
                int r32 = r0 + 25
                long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0155 }
                r0 = 52381(0xcc9d, float:7.3401E-41)
                int r10 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r10 = r10 + r0
                char r0 = (char) r10     // Catch:{ all -> 0x0155 }
                int r8 = android.text.TextUtils.indexOf(r13, r5, r2)     // Catch:{ all -> 0x0155 }
                int r2 = r8 + 1924
                r5 = -1
                byte r8 = (byte) r5     // Catch:{ all -> 0x0155 }
                r3 = 1
                int r5 = r8 + 1
                byte r5 = (byte) r5     // Catch:{ all -> 0x0155 }
                byte r9 = (byte) r5     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                f(r8, r5, r9, r10)     // Catch:{ all -> 0x0155 }
                r5 = 0
                r8 = r10[r5]     // Catch:{ all -> 0x0155 }
                r37 = r8
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ all -> 0x0155 }
                r8[r5] = r48     // Catch:{ all -> 0x0155 }
                r35 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r36 = 0
                r33 = r0
                r34 = r2
                r38 = r8
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x29b8:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r4)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x29c4
                r0 = 0
                goto L_0x2ab7
            L_0x29c4:
                r2 = 2
                java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r2 = 42
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0155 }
                r3 = 1
                r4[r3] = r2     // Catch:{ all -> 0x0155 }
                r3 = 0
                r4[r3] = r0     // Catch:{ all -> 0x0155 }
                r0 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x2a1f
                float r0 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0155 }
                r3 = 0
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                int r32 = 25 - r0
                int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0155 }
                r3 = 16
                int r0 = r0 >> r3
                char r0 = (char) r0     // Catch:{ all -> 0x0155 }
                int r3 = android.view.KeyEvent.keyCodeFromString(r13)     // Catch:{ all -> 0x0155 }
                int r3 = 689 - r3
                r5 = -1
                byte r8 = (byte) r5     // Catch:{ all -> 0x0155 }
                r2 = 1
                int r5 = r8 + 1
                byte r5 = (byte) r5     // Catch:{ all -> 0x0155 }
                byte r9 = (byte) r5     // Catch:{ all -> 0x0155 }
                java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r8, r5, r9, r10)     // Catch:{ all -> 0x0155 }
                r5 = 0
                r8 = r10[r5]     // Catch:{ all -> 0x0155 }
                r37 = r8
                java.lang.String r37 = (java.lang.String) r37     // Catch:{ all -> 0x0155 }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0155 }
                r9[r5] = r48     // Catch:{ all -> 0x0155 }
                java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0155 }
                r2 = 1
                r9[r2] = r5     // Catch:{ all -> 0x0155 }
                r35 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r36 = 0
                r33 = r0
                r34 = r3
                r38 = r9
                java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x0155 }
            L_0x2a1f:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r4)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r3 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 889213795(0x35005363, float:4.780506E-7)
                long r8 = (long) r0
                r0 = 398(0x18e, float:5.58E-43)
                long r10 = (long) r0
                long r10 = r10 * r8
                r0 = -396(0xfffffffffffffe74, float:NaN)
                long r14 = (long) r0
                long r14 = r14 * r3
                long r14 = r14 + r10
                r0 = -397(0xfffffffffffffe73, float:NaN)
                long r10 = (long) r0
                long r32 = r8 ^ r46
                long r34 = r32 | r44
                long r34 = r34 ^ r46
                long r32 = r32 | r3
                long r32 = r32 ^ r46
                long r34 = r34 | r32
                long r36 = r44 | r3
                long r36 = r36 ^ r46
                long r34 = r34 | r36
                long r34 = r34 * r10
                long r34 = r34 + r14
                long r10 = r10 * r32
                long r10 = r10 + r34
                r0 = 397(0x18d, float:5.56E-43)
                long r14 = (long) r0
                long r32 = r42 | r32
                long r3 = r3 ^ r46
                long r3 = r3 | r8
                long r3 = r3 ^ r46
                long r3 = r32 | r3
                long r14 = r14 * r3
                long r14 = r14 + r10
                r0 = 748433752(0x2c9c3158, float:4.439265E-12)
                long r3 = (long) r0
                long r14 = r14 + r3
                r3 = 32
                long r4 = r14 >> r3
                int r0 = (int) r4
                r3 = 1060191597(0x3f313d6d, float:0.69234353)
                r3 = r3 | r6
                int r3 = ~r3
                r4 = 1074020482(0x40044082, float:2.0664372)
                r3 = r3 | r4
                r4 = -1797549288(0xffffffff94db9318, float:-2.2171367E-26)
                r4 = r4 | r6
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = r3 * -397
                r4 = 926084162(0x3732ec42, float:1.0664635E-5)
                int r3 = r3 + r4
                r4 = 1410683274(0x5415518a, float:2.5652725E12)
                r4 = r4 | r7
                int r4 = r4 * 397
                int r4 = r4 + r3
                r0 = r0 & r4
                int r3 = (int) r14
                r4 = -1998710881(0xffffffff88de179f, float:-1.3366692E-33)
                r4 = r4 | r7
                int r4 = ~r4
                r5 = 1442867264(0x56006840, float:3.529631E13)
                r4 = r4 | r5
                r5 = 561484470(0x217792b6, float:8.3881025E-19)
                r5 = r5 | r7
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -744
                r5 = -1587633331(0xffffffffa15ea34d, float:-7.543265E-19)
                int r4 = r4 + r5
                r5 = 5640854(0x561296, float:7.90452E-39)
                r5 = r5 | r6
                int r5 = r5 * 744
                int r5 = r5 + r4
                r4 = -1442867265(0xffffffffa9ff97bf, float:-1.13505986E-13)
                r4 = r4 | r7
                int r4 = r4 * 744
                int r4 = r4 + r5
                r3 = r3 & r4
                r4 = r0 ^ r3
                r0 = r0 & r3
                r0 = r0 | r4
            L_0x2ab7:
                r3 = 1986687685(0x766a72c5, float:1.1887942E33)
                if (r0 == r3) goto L_0x2ac1
                r3 = -1514516938(0xffffffffa5ba4e36, float:-3.2318854E-16)
                if (r0 != r3) goto L_0x2ac4
            L_0x2ac1:
                r4 = r1
                goto L_0x3175
            L_0x2ac4:
                int r0 = f12934d
                r3 = r0 & 101(0x65, float:1.42E-43)
                r0 = r0 | 101(0x65, float:1.42E-43)
                int r3 = r3 + r0
                int r3 = r3 % 128
                f12932b = r3
                int r0 = android.os.Process.myPid()
                int r0 = r0 >> 22
                int r0 = -r0
                r3 = 14
                r4 = r0 & 14
                r0 = r0 | r3
                int r4 = r4 + r0
                r3 = 0
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
                char r0 = (char) r0
                long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
                int r5 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                r8 = r5 ^ 1351(0x547, float:1.893E-42)
                r5 = r5 & 1351(0x547, float:1.893E-42)
                r2 = 1
                int r5 = r5 << r2
                int r8 = r8 + r5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r4, r0, r8, r5)
                r0 = r5[r3]
                r49 = r0
                java.lang.String r49 = (java.lang.String) r49
                int r0 = android.text.TextUtils.indexOf(r13, r13, r3)
                int r0 = -r0
                r3 = r0 | 26
                int r3 = r3 << r2
                r0 = r0 ^ 26
                int r3 = r3 - r0
                int r0 = android.widget.ExpandableListView.getPackedPositionChild(r25)
                int r0 = -r0
                int r0 = -r0
                int r0 = ~r0
                r4 = 0
                int r12 = 0 - r0
                char r0 = (char) r12
                int r4 = android.widget.ExpandableListView.getPackedPositionType(r25)
                int r4 = -r4
                r5 = r4 ^ 1365(0x555, float:1.913E-42)
                r4 = r4 & 1365(0x555, float:1.913E-42)
                r2 = 1
                int r4 = r4 << r2
                int r5 = r5 + r4
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r3, r0, r5, r4)
                r3 = 0
                r0 = r4[r3]
                r50 = r0
                java.lang.String r50 = (java.lang.String) r50
                int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r0 = r0 >> 8
                r3 = r0 & 17
                r0 = r0 | 17
                int r3 = r3 + r0
                long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
                int r0 = -r0
                int r0 = -r0
                r4 = r0 ^ -1
                r2 = 1
                int r0 = r0 << r2
                int r4 = r4 + r0
                char r0 = (char) r4
                r4 = 48
                r5 = 0
                int r8 = android.text.TextUtils.lastIndexOf(r13, r4, r5, r5)
                int r8 = r8 + 1392
                java.lang.Object[] r9 = new java.lang.Object[r2]
                e(r3, r0, r8, r9)
                r0 = r9[r5]
                r51 = r0
                java.lang.String r51 = (java.lang.String) r51
                int r0 = android.text.TextUtils.indexOf(r13, r4)
                r3 = 16
                int r15 = 16 - r0
                long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r0 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
                int r0 = -r0
                r3 = 53450(0xd0ca, float:7.49E-41)
                r3 = r3 ^ r0
                r4 = 53450(0xd0ca, float:7.49E-41)
                r0 = r0 & r4
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                char r0 = (char) r3
                r3 = 0
                double r4 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)
                r8 = 0
                int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                r4 = r10 ^ 1408(0x580, float:1.973E-42)
                r5 = r10 & 1408(0x580, float:1.973E-42)
                int r5 = r5 << r2
                int r4 = r4 + r5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r15, r0, r4, r5)
                r0 = r5[r3]
                r52 = r0
                java.lang.String r52 = (java.lang.String) r52
                int r0 = android.view.MotionEvent.axisFromString(r13)
                int r0 = ~r0
                r4 = 15
                int r0 = 15 - r0
                int r4 = android.view.ViewConfiguration.getFadingEdgeLength()
                r5 = 16
                int r4 = r4 >> r5
                char r4 = (char) r4
                int r5 = android.view.View.combineMeasuredStates(r3, r3)
                int r5 = -r5
                int r5 = -r5
                r8 = r5 | 1425(0x591, float:1.997E-42)
                r2 = 1
                int r8 = r8 << r2
                r5 = r5 ^ 1425(0x591, float:1.997E-42)
                int r8 = r8 - r5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r0, r4, r8, r5)
                r0 = r5[r3]
                r53 = r0
                java.lang.String r53 = (java.lang.String) r53
                int r0 = android.view.View.MeasureSpec.getSize(r3)
                r3 = r0 ^ 37
                r0 = r0 & 37
                int r0 = r0 << r2
                int r3 = r3 + r0
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
                r4 = 16
                int r0 = r0 >> r4
                r4 = r0 | 32384(0x7e80, float:4.538E-41)
                int r4 = r4 << r2
                r0 = r0 ^ 32384(0x7e80, float:4.538E-41)
                int r4 = r4 - r0
                char r0 = (char) r4
                r4 = 48
                r5 = 0
                int r8 = android.text.TextUtils.indexOf(r13, r4, r5, r5)
                int r4 = -r8
                int r4 = -r4
                r8 = r4 & 1441(0x5a1, float:2.019E-42)
                r4 = r4 | 1441(0x5a1, float:2.019E-42)
                int r8 = r8 + r4
                r2 = 1
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r3, r0, r8, r4)
                r0 = r4[r5]
                r54 = r0
                java.lang.String r54 = (java.lang.String) r54
                int r0 = android.view.View.combineMeasuredStates(r5, r5)
                int r0 = -r0
                int r0 = -r0
                r3 = 12
                r4 = r0 & 12
                r0 = r0 | r3
                int r4 = r4 + r0
                int r0 = android.text.TextUtils.getTrimmedLength(r13)
                int r0 = 26106 - r0
                char r0 = (char) r0
                long r8 = android.os.SystemClock.elapsedRealtime()
                int r3 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r3 = 1478 - r3
                r2 = 1
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r4, r0, r3, r5)
                r3 = 0
                r0 = r5[r3]
                r55 = r0
                java.lang.String r55 = (java.lang.String) r55
                long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r0 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
                int r0 = -r0
                int r0 = ~r0
                int r0 = 13 - r0
                int r4 = android.graphics.Color.blue(r3)
                r5 = r4 & 18917(0x49e5, float:2.6508E-41)
                r4 = r4 | 18917(0x49e5, float:2.6508E-41)
                int r5 = r5 + r4
                char r4 = (char) r5
                r5 = 48
                int r8 = android.text.TextUtils.lastIndexOf(r13, r5, r3, r3)
                int r5 = 1488 - r8
                r2 = 1
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r0, r4, r5, r8)
                r0 = r8[r3]
                r56 = r0
                java.lang.String r56 = (java.lang.String) r56
                int r0 = android.view.KeyEvent.keyCodeFromString(r13)
                int r0 = ~r0
                int r0 = 21 - r0
                int r3 = android.view.MotionEvent.axisFromString(r13)
                int r3 = -r3
                int r3 = ~r3
                int r3 = 13120 - r3
                char r3 = (char) r3
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r5 = 16
                int r4 = r4 >> r5
                int r4 = -r4
                int r4 = ~r4
                int r4 = 1501 - r4
                r2 = 1
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r0, r3, r4, r8)
                r3 = 0
                r0 = r8[r3]
                r57 = r0
                java.lang.String r57 = (java.lang.String) r57
                int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r0 = r0 >> r5
                int r0 = -r0
                int r0 = -r0
                r3 = r0 ^ 31
                r0 = r0 & 31
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                int r0 = android.view.ViewConfiguration.getScrollBarSize()
                int r0 = r0 >> 8
                r4 = 57128(0xdf28, float:8.0053E-41)
                int r0 = r0 + r4
                char r0 = (char) r0
                r4 = 0
                int r5 = android.view.View.combineMeasuredStates(r4, r4)
                r8 = r5 | 1524(0x5f4, float:2.136E-42)
                int r8 = r8 << r2
                r5 = r5 ^ 1524(0x5f4, float:2.136E-42)
                int r8 = r8 - r5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                e(r3, r0, r8, r5)
                r0 = r5[r4]
                r58 = r0
                java.lang.String r58 = (java.lang.String) r58
                int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r25)
                int r0 = -r0
                r3 = 12
                r5 = r0 ^ 12
                r0 = r0 & r3
                int r0 = r0 << r2
                int r5 = r5 + r0
                r0 = 48
                int r3 = android.text.TextUtils.indexOf(r13, r0, r4)
                r0 = r3 | 5377(0x1501, float:7.535E-42)
                int r0 = r0 << r2
                r3 = r3 ^ 5377(0x1501, float:7.535E-42)
                int r0 = r0 - r3
                char r0 = (char) r0
                int r3 = android.view.ViewConfiguration.getPressedStateDuration()
                r4 = 16
                int r3 = r3 >> r4
                int r3 = -r3
                r4 = r3 & 1555(0x613, float:2.179E-42)
                r3 = r3 | 1555(0x613, float:2.179E-42)
                int r4 = r4 + r3
                r2 = 1
                java.lang.Object[] r3 = new java.lang.Object[r2]
                e(r5, r0, r4, r3)
                r4 = 0
                r0 = r3[r4]
                r59 = r0
                java.lang.String r59 = (java.lang.String) r59
                float r0 = android.view.ViewConfiguration.getScrollFriction()
                r3 = 0
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                int r0 = -r0
                int r0 = -r0
                r3 = 11
                r4 = r0 ^ 11
                r0 = r0 & r3
                int r0 = r0 << r2
                int r4 = r4 + r0
                r0 = 48
                char r3 = android.text.AndroidCharacter.getMirror(r0)
                int r0 = -r3
                int r3 = r0 * -520
                r5 = 25864056(0x18aa778, float:5.09335E-38)
                r5 = r5 | r3
                int r5 = r5 << r2
                r8 = 25864056(0x18aa778, float:5.09335E-38)
                r3 = r3 ^ r8
                int r5 = r5 - r3
                int r3 = ~r0
                r8 = 49548(0xc18c, float:6.9432E-41)
                r8 = r8 | r3
                r9 = r8 ^ r7
                r8 = r8 & r7
                r8 = r8 | r9
                int r8 = ~r8
                int r8 = r8 * 521
                int r8 = r8 + r5
                r5 = -49549(0xffffffffffff3e73, float:NaN)
                r5 = r5 ^ r0
                r9 = -49549(0xffffffffffff3e73, float:NaN)
                r9 = r9 & r0
                r5 = r5 | r9
                int r5 = ~r5
                int r5 = r5 * -1042
                int r5 = ~r5
                int r8 = r8 - r5
                r2 = 1
                int r8 = r8 - r2
                r5 = -49549(0xffffffffffff3e73, float:NaN)
                r0 = r0 | r5
                int r0 = ~r0
                int r5 = ~r7
                r9 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r9
                r9 = 49548(0xc18c, float:6.9432E-41)
                r3 = r3 | r9
                int r3 = ~r3
                r0 = r0 | r3
                int r0 = r0 * 521
                int r0 = r0 + r8
                char r0 = (char) r0
                int r3 = android.view.ViewConfiguration.getTapTimeout()
                r8 = 16
                int r3 = r3 >> r8
                int r3 = 1567 - r3
                r2 = 1
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r4, r0, r3, r8)
                r3 = 0
                r0 = r8[r3]
                r60 = r0
                java.lang.String r60 = (java.lang.String) r60
                int r0 = android.graphics.Color.alpha(r3)
                r4 = 12
                int r0 = 12 - r0
                int r4 = android.view.KeyEvent.getDeadChar(r3, r3)
                char r3 = (char) r4
                int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r4 = r4 >> 8
                int r4 = -r4
                r8 = r4 | 1579(0x62b, float:2.213E-42)
                r2 = 1
                int r8 = r8 << r2
                r4 = r4 ^ 1579(0x62b, float:2.213E-42)
                int r8 = r8 - r4
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r0, r3, r8, r4)
                r3 = 0
                r0 = r4[r3]
                r61 = r0
                java.lang.String r61 = (java.lang.String) r61
                long r8 = android.os.SystemClock.elapsedRealtimeNanos()
                int r0 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                r4 = 11
                r8 = r0 ^ 11
                r0 = r0 & r4
                int r0 = r0 << r2
                int r8 = r8 + r0
                int r0 = android.view.View.MeasureSpec.getSize(r3)
                char r0 = (char) r0
                int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r4 = 16
                int r3 = r3 >> r4
                int r3 = -r3
                r4 = r3 & 1591(0x637, float:2.23E-42)
                r3 = r3 | 1591(0x637, float:2.23E-42)
                int r4 = r4 + r3
                r2 = 1
                java.lang.Object[] r3 = new java.lang.Object[r2]
                e(r8, r0, r4, r3)
                r4 = 0
                r0 = r3[r4]
                r62 = r0
                java.lang.String r62 = (java.lang.String) r62
                int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r3 = 16
                int r0 = r0 >> r3
                r3 = 12
                int r0 = r0 + r3
                r3 = 48
                char r4 = android.text.AndroidCharacter.getMirror(r3)
                r3 = r4 ^ -48
                r4 = r4 & -48
                r2 = 1
                int r4 = r4 << r2
                int r3 = r3 + r4
                char r3 = (char) r3
                r4 = 0
                float r8 = android.graphics.PointF.length(r4, r4)
                int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                r4 = r8 | 1603(0x643, float:2.246E-42)
                int r4 = r4 << r2
                r8 = r8 ^ 1603(0x643, float:2.246E-42)
                int r4 = r4 - r8
                java.lang.Object[] r8 = new java.lang.Object[r2]
                e(r0, r3, r4, r8)
                r3 = 0
                r0 = r8[r3]
                r63 = r0
                java.lang.String r63 = (java.lang.String) r63
                int r0 = android.widget.ExpandableListView.getPackedPositionType(r25)
                r3 = 14
                int r8 = 14 - r0
                int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r3 = 16
                int r0 = r0 >> r3
                int r0 = ~r0
                r4 = 49769(0xc269, float:6.9741E-41)
                int r4 = r4 - r0
                char r0 = (char) r4
                int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                int r4 = r4 >> r3
                int r3 = com.facetec.sdk.gd.AnonymousClass28.c()
                int r9 = r4 * 829
                r10 = 1338835(0x146dd3, float:1.876107E-39)
                r10 = r10 ^ r9
                r11 = 1338835(0x146dd3, float:1.876107E-39)
                r9 = r9 & r11
                r2 = 1
                int r9 = r9 << r2
                int r10 = r10 + r9
                int r9 = ~r4
                r11 = r9 ^ -1616(0xfffffffffffff9b0, float:NaN)
                r9 = r9 & -1616(0xfffffffffffff9b0, float:NaN)
                r9 = r9 | r11
                int r9 = ~r9
                int r11 = ~r3
                r12 = r11 ^ r4
                r11 = r11 & r4
                r11 = r11 | r12
                r11 = r11 | 1615(0x64f, float:2.263E-42)
                int r11 = ~r11
                r12 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r12
                int r9 = r9 * -828
                int r9 = -r9
                int r9 = -r9
                r11 = r10 | r9
                r2 = 1
                int r11 = r11 << r2
                r9 = r9 ^ r10
                int r11 = r11 - r9
                r9 = r4 ^ 1615(0x64f, float:2.263E-42)
                r10 = r4 & 1615(0x64f, float:2.263E-42)
                r9 = r9 | r10
                int r3 = ~r3
                r10 = r9 ^ r3
                r3 = r3 & r9
                r3 = r3 | r10
                int r3 = r3 * -828
                int r3 = r3 + r11
                r4 = r4 | 1615(0x64f, float:2.263E-42)
                int r4 = ~r4
                int r4 = r4 * 828
                int r4 = r4 + r3
                r2 = 1
                java.lang.Object[] r3 = new java.lang.Object[r2]
                e(r8, r0, r4, r3)
                r4 = 0
                r0 = r3[r4]
                r64 = r0
                java.lang.String r64 = (java.lang.String) r64
                int r0 = android.view.View.getDefaultSize(r4, r4)
                int r0 = -r0
                r3 = 12
                r8 = r0 | 12
                int r8 = r8 << r2
                r0 = r0 ^ r3
                int r8 = r8 - r0
                int r0 = android.graphics.Color.blue(r4)
                r3 = r0 | 22016(0x5600, float:3.0851E-41)
                int r3 = r3 << r2
                r0 = r0 ^ 22016(0x5600, float:3.0851E-41)
                int r3 = r3 - r0
                char r0 = (char) r3
                float r3 = android.media.AudioTrack.getMaxVolume()
                r4 = 0
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                int r3 = 1630 - r3
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r8, r0, r3, r4)
                r3 = 0
                r0 = r4[r3]
                r65 = r0
                java.lang.String r65 = (java.lang.String) r65
                r0 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r13, r0)
                int r3 = r3 + 25
                int r4 = android.text.TextUtils.indexOf(r13, r0)
                r8 = -1
                int r4 = -1 - r4
                char r4 = (char) r4
                int r8 = android.text.TextUtils.indexOf(r13, r0)
                int r0 = -r8
                r8 = r0 | 1640(0x668, float:2.298E-42)
                r2 = 1
                int r8 = r8 << r2
                r0 = r0 ^ 1640(0x668, float:2.298E-42)
                int r8 = r8 - r0
                java.lang.Object[] r0 = new java.lang.Object[r2]
                e(r3, r4, r8, r0)
                r3 = 0
                r0 = r0[r3]
                r66 = r0
                java.lang.String r66 = (java.lang.String) r66
                int r0 = android.os.Process.myPid()
                int r0 = r0 >> 22
                int r3 = r0 * 624
                r4 = r3 & -17416(0xffffffffffffbbf8, float:NaN)
                r3 = r3 | -17416(0xffffffffffffbbf8, float:NaN)
                int r4 = r4 + r3
                r3 = -29
                r3 = r3 | r0
                r8 = r3 ^ r7
                r3 = r3 & r7
                r3 = r3 | r8
                int r3 = ~r3
                int r3 = r3 * 623
                r8 = r4 ^ r3
                r3 = r3 & r4
                r2 = 1
                int r3 = r3 << r2
                int r8 = r8 + r3
                int r3 = ~r0
                r4 = r3 ^ 28
                r3 = r3 & 28
                r3 = r3 | r4
                int r3 = ~r3
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                int r3 = r3 * -623
                int r3 = -r3
                int r3 = -r3
                r4 = r8 | r3
                r2 = 1
                int r4 = r4 << r2
                r3 = r3 ^ r8
                int r4 = r4 - r3
                r3 = -29
                r3 = r3 | r0
                int r3 = ~r3
                r5 = -29
                r5 = r5 ^ r7
                r8 = -29
                r8 = r8 & r7
                r5 = r5 | r8
                int r5 = ~r5
                r8 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r8
                r0 = r0 | r7
                int r0 = ~r0
                r5 = r3 ^ r0
                r0 = r0 & r3
                r0 = r0 | r5
                int r0 = r0 * 623
                r3 = r4 ^ r0
                r0 = r0 & r4
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                r4 = 0
                long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
                int r0 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                int r0 = -r0
                r4 = 47345(0xb8f1, float:6.6344E-41)
                r4 = r4 | r0
                int r4 = r4 << r2
                r5 = 47345(0xb8f1, float:6.6344E-41)
                r0 = r0 ^ r5
                int r4 = r4 - r0
                char r0 = (char) r4
                float r4 = android.view.ViewConfiguration.getScrollFriction()
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                int r4 = -r4
                r5 = r4 & 1666(0x682, float:2.335E-42)
                r4 = r4 | 1666(0x682, float:2.335E-42)
                int r5 = r5 + r4
                r2 = 1
                java.lang.Object[] r4 = new java.lang.Object[r2]
                e(r3, r0, r5, r4)
                r3 = 0
                r0 = r4[r3]
                r67 = r0
                java.lang.String r67 = (java.lang.String) r67
                java.lang.String[] r0 = new java.lang.String[]{r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67}
                r4 = 0
            L_0x2eeb:
                r5 = 19
                if (r4 >= r5) goto L_0x3159
                r5 = r0[r4]
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                r8[r3] = r5     // Catch:{ all -> 0x0155 }
                r9 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0155 }
                if (r9 != 0) goto L_0x2f41
                int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0155 }
                r10 = 16
                int r9 = r9 >> r10
                r10 = 23
                int r31 = r9 + 23
                int r9 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ all -> 0x0155 }
                int r9 = 24219 - r9
                char r9 = (char) r9     // Catch:{ all -> 0x0155 }
                int r11 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x0155 }
                int r3 = 2018 - r11
                r11 = -1
                byte r12 = (byte) r11     // Catch:{ all -> 0x0155 }
                byte[] r11 = $$a     // Catch:{ all -> 0x0155 }
                int r11 = r11.length     // Catch:{ all -> 0x0155 }
                byte r11 = (byte) r11     // Catch:{ all -> 0x0155 }
                r14 = 4
                int r15 = r11 + -4
                byte r14 = (byte) r15     // Catch:{ all -> 0x0155 }
                r2 = 1
                java.lang.Object[] r15 = new java.lang.Object[r2]     // Catch:{ all -> 0x0155 }
                f(r12, r11, r14, r15)     // Catch:{ all -> 0x0155 }
                r11 = 0
                r12 = r15[r11]     // Catch:{ all -> 0x0155 }
                r36 = r12
                java.lang.String r36 = (java.lang.String) r36     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0155 }
                r12[r11] = r48     // Catch:{ all -> 0x0155 }
                r34 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r35 = 0
                r32 = r9
                r33 = r3
                r37 = r12
                java.lang.Object r9 = com.facetec.sdk.jf.c(r31, r32, r33, r34, r35, r36, r37)     // Catch:{ all -> 0x0155 }
                goto L_0x2f43
            L_0x2f41:
                r10 = 23
            L_0x2f43:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r8 = r9.invoke(r3, r8)     // Catch:{ all -> 0x0155 }
                java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0155 }
                long r8 = r8.longValue()     // Catch:{ all -> 0x0155 }
                r3 = -686426926(0xffffffffd715f4d2, float:-1.64878728E14)
                long r11 = (long) r3
                r3 = 302(0x12e, float:4.23E-43)
                long r14 = (long) r3
                long r14 = r14 * r11
                r3 = 603(0x25b, float:8.45E-43)
                long r2 = (long) r3
                long r2 = r2 * r8
                long r2 = r2 + r14
                r14 = -602(0xfffffffffffffda6, float:NaN)
                long r14 = (long) r14
                long r33 = r11 ^ r46
                long r35 = r33 | r44
                long r35 = r35 ^ r46
                long r35 = r8 | r35
                long r14 = r14 * r35
                long r14 = r14 + r2
                r2 = -301(0xfffffffffffffed3, float:NaN)
                long r2 = (long) r2
                long r35 = r8 ^ r46
                long r35 = r33 | r35
                long r35 = r35 ^ r46
                long r33 = r33 | r42
                long r33 = r33 ^ r46
                long r33 = r35 | r33
                long r11 = r44 | r11
                long r11 = r11 | r8
                long r11 = r11 ^ r46
                long r11 = r33 | r11
                long r2 = r2 * r11
                long r2 = r2 + r14
                r11 = 301(0x12d, float:4.22E-43)
                long r11 = (long) r11
                long r8 = r44 | r8
                long r8 = r8 ^ r46
                long r11 = r11 * r8
                long r11 = r11 + r2
                r2 = -57625714(0xfffffffffc90b38e, float:-6.0106604E36)
                long r2 = (long) r2
                long r11 = r11 + r2
                r2 = 32
                long r8 = r11 >> r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                long r8 = r3.getId()
                int r3 = (int) r8
                r8 = 1029907647(0x3d6324bf, float:0.055454966)
                r9 = r8 | r3
                int r9 = ~r9
                r14 = 1368498474(0x5191a12a, float:7.8184268E10)
                r9 = r9 | r14
                int r9 = r9 * 398
                r14 = -2052790382(0xffffffff85a4e792, float:-1.5507551E-35)
                int r9 = r9 + r14
                int r3 = ~r3
                r3 = r3 | r8
                int r3 = ~r3
                r8 = 1368498474(0x5191a12a, float:7.8184268E10)
                r3 = r3 | r8
                int r3 = r3 * 398
                int r3 = r3 + r9
                r2 = r2 & r3
                int r3 = (int) r11
                r8 = -50554697(0xfffffffffcfc98b7, float:-1.049245E37)
                r8 = r8 | r6
                int r8 = ~r8
                r9 = 16843016(0x1010108, float:2.3694298E-38)
                r8 = r8 | r9
                int r8 = r8 * -108
                r9 = -2138114955(0xffffffff808ef475, float:-1.3128335E-38)
                int r8 = r8 + r9
                r9 = 1386671713(0x52a6ee61, float:3.58481953E11)
                r9 = r9 | r7
                int r9 = ~r9
                r11 = 1352960033(0x50a48821, float:2.20830781E10)
                r9 = r9 | r11
                r12 = -1386671714(0xffffffffad59119e, float:-1.2338934E-11)
                r12 = r12 | r6
                int r12 = ~r12
                r9 = r9 | r12
                int r9 = r9 * 54
                int r9 = r9 + r8
                r8 = r7 | r11
                int r8 = r8 * 54
                int r8 = r8 + r9
                r3 = r3 & r8
                r8 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r8
                if (r2 == 0) goto L_0x3001
                int r0 = f12932b
                r2 = r0 & 21
                r0 = r0 | 21
                int r2 = r2 + r0
                int r0 = r2 % 128
                f12934d = r0
                r3 = 2
                int r2 = r2 % r3
                if (r2 == 0) goto L_0x2fff
                r22 = r4
                goto L_0x313b
            L_0x2fff:
                r2 = 0
                throw r2
            L_0x3001:
                long r2 = android.os.SystemClock.elapsedRealtime()
                int r8 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
                int r2 = -r8
                int r2 = -r2
                r3 = r2 | 13
                r8 = 1
                int r3 = r3 << r8
                r2 = r2 ^ 13
                int r3 = r3 - r2
                float r2 = android.media.AudioTrack.getMaxVolume()
                r9 = 0
                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                int r2 = ~r2
                r9 = 49768(0xc268, float:6.974E-41)
                int r9 = r9 - r2
                char r2 = (char) r9
                r9 = 0
                int r11 = android.os.Process.getThreadPriority(r9)
                int r11 = r11 + 20
                r12 = 6
                int r11 = r11 >> r12
                int r11 = -r11
                r12 = r11 & 1615(0x64f, float:2.263E-42)
                r11 = r11 | 1615(0x64f, float:2.263E-42)
                int r12 = r12 + r11
                r8 = 1
                java.lang.Object[] r11 = new java.lang.Object[r8]
                e(r3, r2, r12, r11)
                r2 = r11[r9]
                java.lang.String r2 = (java.lang.String) r2
                boolean r2 = r5.equals(r2)
                if (r2 == 0) goto L_0x313e
                java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ all -> 0x0155 }
                r2[r9] = r5     // Catch:{ all -> 0x0155 }
                r5 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0155 }
                if (r5 != 0) goto L_0x3088
                long r11 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0155 }
                int r5 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
                int r31 = r5 + 22
                int r5 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x0155 }
                int r5 = r5 + 24219
                char r5 = (char) r5     // Catch:{ all -> 0x0155 }
                int r8 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x0155 }
                int r8 = r8 + 2019
                r9 = -1
                byte r11 = (byte) r9     // Catch:{ all -> 0x0155 }
                r9 = 3
                int r12 = r11 + 3
                byte r9 = (byte) r12     // Catch:{ all -> 0x0155 }
                r12 = 2
                int r14 = r9 + -2
                byte r12 = (byte) r14     // Catch:{ all -> 0x0155 }
                r3 = 1
                java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0155 }
                f(r11, r9, r12, r14)     // Catch:{ all -> 0x0155 }
                r9 = 0
                r11 = r14[r9]     // Catch:{ all -> 0x0155 }
                r36 = r11
                java.lang.String r36 = (java.lang.String) r36     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r11 = new java.lang.Class[r3]     // Catch:{ all -> 0x0155 }
                r11[r9] = r48     // Catch:{ all -> 0x0155 }
                r34 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r35 = 0
                r32 = r5
                r33 = r8
                r37 = r11
                java.lang.Object r5 = com.facetec.sdk.jf.c(r31, r32, r33, r34, r35, r36, r37)     // Catch:{ all -> 0x0155 }
            L_0x3088:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0155 }
                r8 = 0
                java.lang.Object r2 = r5.invoke(r8, r2)     // Catch:{ all -> 0x0155 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0155 }
                long r8 = r2.longValue()     // Catch:{ all -> 0x0155 }
                r2 = -130581542(0xfffffffff8377bda, float:-1.4885974E34)
                long r11 = (long) r2
                int r2 = android.os.Process.myTid()
                r5 = 765(0x2fd, float:1.072E-42)
                long r14 = (long) r5
                long r14 = r14 * r11
                r5 = -1527(0xfffffffffffffa09, float:NaN)
                r22 = r4
                long r3 = (long) r5
                long r3 = r3 * r8
                long r3 = r3 + r14
                r5 = 764(0x2fc, float:1.07E-42)
                long r14 = (long) r5
                r68 = r0
                long r0 = (long) r2
                long r0 = r0 ^ r46
                long r33 = r0 | r11
                long r33 = r33 ^ r46
                long r35 = r8 | r33
                long r35 = r35 * r14
                long r35 = r35 + r3
                r2 = -1528(0xfffffffffffffa08, float:NaN)
                long r2 = (long) r2
                long r4 = r11 ^ r46
                long r4 = r4 | r8
                long r4 = r4 ^ r46
                long r0 = r0 | r8
                long r0 = r0 ^ r46
                long r0 = r0 | r4
                long r2 = r2 * r0
                long r2 = r2 + r35
                long r0 = r8 ^ r46
                long r0 = r0 | r11
                long r0 = r0 ^ r46
                long r0 = r0 | r4
                long r0 = r0 | r33
                long r14 = r14 * r0
                long r14 = r14 + r2
                r0 = -735919438(0xffffffffd422c2b2, float:-2.79620459E12)
                long r0 = (long) r0
                long r14 = r14 + r0
                r1 = 32
                long r2 = r14 >> r1
                int r0 = (int) r2
                r1 = -356876814(0xffffffffeaba7df2, float:-1.1272748E26)
                r1 = r1 | r7
                int r1 = ~r1
                r2 = 1794103224(0x6aefd7b8, float:1.4497599E26)
                r1 = r1 | r2
                int r1 = r1 * 672
                r3 = 336095978(0x14086aea, float:6.8873304E-27)
                int r1 = r1 + r3
                r3 = 356876813(0x1545820d, float:3.9886425E-26)
                r3 = r3 | r6
                int r3 = ~r3
                r2 = r2 | r7
                int r2 = ~r2
                r2 = r2 | r3
                int r2 = r2 * -672
                int r2 = r2 + r1
                r1 = -1794103225(0xffffffff95102847, float:-2.9112342E-26)
                r1 = r1 | r6
                int r1 = ~r1
                r3 = 4555272(0x458208, float:6.383296E-39)
                r1 = r1 | r3
                int r1 = r1 * 672
                int r1 = r1 + r2
                r0 = r0 & r1
                int r1 = (int) r14
                r2 = 1616223187(0x60559bd3, float:6.1568513E19)
                r2 = r2 | r6
                int r2 = ~r2
                r3 = 167773184(0xa000400, float:6.163728E-33)
                r2 = r2 | r3
                int r2 = r2 * 184
                r3 = -1210893171(0xffffffffb7d33c8d, float:-2.5181356E-5)
                int r2 = r2 + r3
                r3 = 542478673(0x20559151, float:1.8089883E-19)
                r3 = r3 | r7
                int r3 = r3 * -184
                int r3 = r3 + r2
                r2 = -1241517699(0xffffffffb5fff17d, float:-1.9069263E-6)
                r2 = r2 | r6
                int r2 = ~r2
                int r2 = r2 * 184
                int r2 = r2 + r3
                r1 = r1 & r2
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                if (r0 == 0) goto L_0x3142
                int r0 = f12932b
                r1 = r0 ^ 97
                r0 = r0 & 97
                r2 = 1
                int r0 = r0 << r2
                int r1 = r1 + r0
                int r1 = r1 % 128
                f12934d = r1
            L_0x313b:
                r0 = r22
                goto L_0x315a
            L_0x313e:
                r68 = r0
                r22 = r4
            L_0x3142:
                r0 = r22 ^ -11
                r1 = r22 & -11
                r2 = 1
                int r1 = r1 << r2
                int r0 = r0 + r1
                r1 = 12
                r3 = r0 ^ 12
                r0 = r0 & r1
                int r0 = r0 << r2
                int r4 = r3 + r0
                r0 = r68
                r1 = r71
                r2 = 1
                r3 = 0
                goto L_0x2eeb
            L_0x3159:
                r0 = -1
            L_0x315a:
                if (r0 < 0) goto L_0x3173
                int r2 = f12932b
                int r2 = r2 + 51
                int r3 = r2 % 128
                f12934d = r3
                r3 = 2
                int r2 = r2 % r3
                if (r2 != 0) goto L_0x3178
                r2 = 25561(0x63d9, float:3.5819E-41)
                int r0 = r0 >> r2
                int r2 = ~r0
                r2 = r2 & r7
                r0 = r0 & r6
                r0 = r0 | r2
                if (r0 == r7) goto L_0x3173
            L_0x3171:
                r2 = 5
                goto L_0x3185
            L_0x3173:
                r4 = r71
            L_0x3175:
                r2 = 0
                goto L_0x3228
            L_0x3178:
                r2 = r0 & 130(0x82, float:1.82E-43)
                r0 = r0 | 130(0x82, float:1.82E-43)
                int r2 = r2 + r0
                r0 = r7 & r2
                int r0 = ~r0
                r2 = r2 | r7
                r0 = r0 & r2
                if (r0 == r7) goto L_0x3173
                goto L_0x3171
            L_0x3185:
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r1 = 1
                int[] r2 = new int[r1]
                r4 = 0
                r3[r4] = r2
                int[] r5 = new int[r1]
                r3[r1] = r5
                int[] r6 = new int[r1]
                r1 = 4
                r3[r1] = r6
                int[] r5 = (int[]) r5
                r5[r4] = r7
                int[] r2 = (int[]) r2
                r2[r4] = r0
                r1 = 0
                r2 = 2
                r3[r2] = r1
                r2 = 3
                r3[r2] = r1
                long r0 = android.os.Process.getElapsedCpuTime()
                int r1 = (int) r0
                r0 = -48695489(0xfffffffffd18f73f, float:-1.2707902E37)
                r0 = r0 | r1
                int r0 = ~r0
                r2 = -1073208791(0xffffffffc0082229, float:-2.127085)
                r0 = r0 | r2
                int r0 = r0 * 501
                r2 = -2065671916(0xffffffff84e05914, float:-5.2743952E-36)
                int r0 = r0 + r2
                int r1 = ~r1
                r2 = -48695489(0xfffffffffd18f73f, float:-1.2707902E37)
                r1 = r1 | r2
                int r1 = ~r1
                r2 = 501(0x1f5, float:7.02E-43)
                r4 = 16
                int r0 = android.support.v4.media.session.h.k(r1, r2, r0, r4)
                int r1 = com.facetec.sdk.qc.AnonymousClass3.a()
                int r2 = r0 * 375
                r4 = r71
                int r5 = r4 * -747
                int r5 = r5 + r2
                int r2 = ~r0
                r6 = r2 ^ r4
                r7 = r2 & r4
                r6 = r6 | r7
                int r6 = ~r6
                int r1 = ~r1
                r7 = r1 ^ r0
                r8 = r1 & r0
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r8
                int r6 = r6 * -374
                int r6 = -r6
                int r6 = -r6
                r7 = r5 | r6
                r8 = 1
                int r7 = r7 << r8
                r5 = r5 ^ r6
                int r7 = r7 - r5
                int r5 = ~r4
                r6 = r5 ^ r0
                r5 = r5 & r0
                r5 = r5 | r6
                int r5 = ~r5
                int r5 = r5 * 748
                int r5 = -r5
                int r5 = -r5
                r6 = r7 | r5
                r8 = 1
                int r6 = r6 << r8
                r5 = r5 ^ r7
                int r6 = r6 - r5
                int r4 = ~r4
                r2 = r2 | r4
                int r2 = ~r2
                r4 = r1 ^ r0
                r0 = r0 & r1
                r0 = r0 | r4
                int r0 = ~r0
                r1 = r2 ^ r0
                r0 = r0 & r2
                r0 = r0 | r1
                int r0 = r0 * 374
                int r0 = r0 + r6
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x3228:
                int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r3 = 16
                int r0 = r0 >> r3
                int r0 = 13 - r0
                int r3 = android.view.View.resolveSizeAndState(r2, r2, r2)
                int r3 = -r3
                r5 = r3 & 14031(0x36cf, float:1.9662E-41)
                r3 = r3 | 14031(0x36cf, float:1.9662E-41)
                int r5 = r5 + r3
                char r3 = (char) r5
                int r5 = android.graphics.Color.red(r2)
                int r5 = -r5
                r8 = r5 | 1693(0x69d, float:2.372E-42)
                r1 = 1
                int r8 = r8 << r1
                r5 = r5 ^ 1693(0x69d, float:2.372E-42)
                int r8 = r8 - r5
                java.lang.Object[] r5 = new java.lang.Object[r1]
                e(r0, r3, r8, r5)
                r0 = r5[r2]
                java.lang.String r0 = (java.lang.String) r0
                int r3 = android.view.KeyEvent.getDeadChar(r2, r2)
                r2 = 5
                r5 = r3 | 5
                int r5 = r5 << r1
                r3 = r3 ^ r2
                int r5 = r5 - r3
                r2 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r13, r2)
                int r2 = -r3
                r3 = 42022(0xa426, float:5.8885E-41)
                r8 = r2 | r3
                int r8 = r8 << r1
                r2 = r2 ^ r3
                int r8 = r8 - r2
                char r2 = (char) r8
                r3 = 0
                int r8 = android.view.View.combineMeasuredStates(r3, r3)
                r9 = r8 ^ 1706(0x6aa, float:2.39E-42)
                r8 = r8 & 1706(0x6aa, float:2.39E-42)
                int r8 = r8 << r1
                int r9 = r9 + r8
                java.lang.Object[] r8 = new java.lang.Object[r1]
                e(r5, r2, r9, r8)
                r2 = r8[r3]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String[] r0 = new java.lang.String[]{r0, r2}
                int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r3 = 16
                int r2 = r2 >> r3
                r5 = 15
                r8 = r2 & 15
                r2 = r2 | r5
                int r8 = r8 + r2
                int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
                int r2 = r2 >> r3
                int r2 = -r2
                int r2 = -r2
                r3 = r2 & 1553(0x611, float:2.176E-42)
                r2 = r2 | 1553(0x611, float:2.176E-42)
                int r3 = r3 + r2
                char r2 = (char) r3
                r3 = 48
                r5 = 0
                int r9 = android.text.TextUtils.indexOf(r13, r3, r5, r5)
                int r9 = r9 + 1712
                r1 = 1
                java.lang.Object[] r3 = new java.lang.Object[r1]
                e(r8, r2, r9, r3)
                r2 = r3[r5]
                java.lang.String r2 = (java.lang.String) r2
                int r3 = android.text.TextUtils.getTrimmedLength(r13)
                int r3 = -r3
                int r3 = -r3
                r5 = 19
                r8 = r3 | 19
                int r8 = r8 << r1
                r3 = r3 ^ r5
                int r8 = r8 - r3
                long r9 = android.os.Process.getElapsedCpuTime()
                r3 = -1728(0xfffffffffffff940, float:NaN)
                r5 = -202285(0xfffffffffffce9d3, float:NaN)
                r11 = -1760(0xfffffffffffff920, float:NaN)
                r12 = 43937(0xaba1, float:6.1569E-41)
                int r14 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
                int r9 = r14 * 530
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9
                int r9 = 527 - r9
                int r10 = ~r7
                r15 = r10 ^ r14
                r10 = r10 & r14
                r10 = r10 | r15
                int r10 = ~r10
                int r15 = ~r14
                r15 = r15 | r14
                int r15 = ~r15
                r22 = r10 ^ r15
                r10 = r10 & r15
                r10 = r22 | r10
                int r10 = r10 * 529
                int r10 = ~r10
                int r9 = r9 - r10
                r1 = 1
                int r9 = r9 - r1
                r10 = r14 ^ r7
                r14 = r14 & r7
                r10 = r10 | r14
                int r10 = ~r10
                int r10 = r10 * 529
                int r10 = -r10
                int r10 = -r10
                r14 = r9 & r10
                r9 = r9 | r10
                int r14 = r14 + r9
                char r9 = (char) r14
                r10 = 48
                int r14 = android.text.TextUtils.indexOf(r13, r10)
                int r10 = r14 * -115
                r15 = -198605(0xfffffffffffcf833, float:NaN)
                int r10 = r10 + r15
                r15 = r6 | r14
                r1 = r15 ^ 1727(0x6bf, float:2.42E-42)
                r15 = r15 & 1727(0x6bf, float:2.42E-42)
                r1 = r1 | r15
                int r1 = ~r1
                int r1 = r1 * -116
                r15 = r10 & r1
                r1 = r1 | r10
                int r15 = r15 + r1
                r1 = r14 ^ r7
                r10 = r14 & r7
                r1 = r1 | r10
                int r1 = r1 * 116
                int r1 = r1 + r15
                int r10 = ~r14
                r10 = r10 | r3
                int r10 = ~r10
                r14 = r3 ^ r7
                r3 = r3 & r7
                r3 = r3 | r14
                int r3 = ~r3
                r3 = r3 | r10
                int r3 = r3 * 116
                int r3 = r3 + r1
                r1 = 1
                java.lang.Object[] r10 = new java.lang.Object[r1]
                e(r8, r9, r3, r10)
                r3 = 0
                r8 = r10[r3]
                java.lang.String r8 = (java.lang.String) r8
                r9 = 48
                int r10 = android.text.TextUtils.indexOf(r13, r9, r3)
                int r9 = -r10
                r10 = r9 | 13
                int r10 = r10 << r1
                r9 = r9 ^ 13
                int r10 = r10 - r9
                r9 = 0
                float r14 = android.util.TypedValue.complexToFraction(r3, r9, r9)
                int r3 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
                char r3 = (char) r3
                long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r9 = (r14 > r25 ? 1 : (r14 == r25 ? 0 : -1))
                int r9 = -r9
                r14 = r9 ^ 1746(0x6d2, float:2.447E-42)
                r9 = r9 & 1746(0x6d2, float:2.447E-42)
                r1 = 1
                int r9 = r9 << r1
                int r14 = r14 + r9
                java.lang.Object[] r9 = new java.lang.Object[r1]
                e(r10, r3, r14, r9)
                r3 = 0
                r9 = r9[r3]
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String[] r2 = new java.lang.String[]{r2, r8, r9}
                int r3 = android.text.TextUtils.getTrimmedLength(r13)
                int r3 = r3 + 21
                int r8 = android.view.ViewConfiguration.getTapTimeout()
                r9 = 16
                int r8 = r8 >> r9
                char r8 = (char) r8
                float r9 = android.media.AudioTrack.getMinVolume()
                r10 = 0
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                int r9 = -r9
                int r10 = com.facetec.sdk.pk.AnonymousClass2.c()
                int r14 = r9 * -115
                r15 = r14 & r5
                r5 = r5 | r14
                int r15 = r15 + r5
                int r5 = ~r10
                r5 = r5 | r9
                r14 = r5 ^ 1759(0x6df, float:2.465E-42)
                r5 = r5 & 1759(0x6df, float:2.465E-42)
                r5 = r5 | r14
                int r5 = ~r5
                int r5 = r5 * -116
                int r5 = -r5
                int r5 = -r5
                r14 = r15 & r5
                r5 = r5 | r15
                int r14 = r14 + r5
                r5 = r9 ^ r10
                r15 = r9 & r10
                r5 = r5 | r15
                int r5 = r5 * 116
                int r5 = r5 + r14
                int r9 = ~r9
                r14 = r9 ^ -1760(0xfffffffffffff920, float:NaN)
                r9 = r9 & -1760(0xfffffffffffff920, float:NaN)
                r9 = r9 | r14
                int r9 = ~r9
                r14 = r11 ^ r10
                r10 = r10 & r11
                r10 = r10 | r14
                int r10 = ~r10
                r11 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r11
                int r9 = r9 * 116
                int r9 = r9 + r5
                r1 = 1
                java.lang.Object[] r5 = new java.lang.Object[r1]
                e(r3, r8, r9, r5)
                r3 = 0
                r5 = r5[r3]
                java.lang.String r5 = (java.lang.String) r5
                long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r3 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                r8 = r3 | 9
                int r8 = r8 << r1
                r3 = r3 ^ 9
                int r8 = r8 - r3
                long r9 = android.os.Process.getElapsedCpuTime()
                int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
                int r3 = -r3
                r9 = r3 ^ 1
                r3 = r3 & r1
                int r3 = r3 << r1
                int r9 = r9 + r3
                char r3 = (char) r9
                r9 = 0
                int r10 = android.view.KeyEvent.normalizeMetaState(r9)
                int r10 = -r10
                r11 = r10 & 1780(0x6f4, float:2.494E-42)
                r10 = r10 | 1780(0x6f4, float:2.494E-42)
                int r11 = r11 + r10
                java.lang.Object[] r10 = new java.lang.Object[r1]
                e(r8, r3, r11, r10)
                r3 = r10[r9]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String[] r3 = new java.lang.String[]{r5, r3}
                long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
                int r5 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
                int r5 = -r5
                r8 = 11
                r9 = r5 ^ 11
                r5 = r5 & r8
                int r5 = r5 << r1
                int r9 = r9 + r5
                int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r8 = 16
                int r5 = r5 >> r8
                char r5 = (char) r5
                int r10 = android.os.Process.getGidForName(r13)
                int r10 = r10 + 1791
                java.lang.Object[] r11 = new java.lang.Object[r1]
                e(r9, r5, r10, r11)
                r5 = 0
                r9 = r11[r5]
                java.lang.String r9 = (java.lang.String) r9
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()
                int r5 = r5 >> r8
                int r5 = -r5
                int r5 = -r5
                r8 = r5 & 6
                r10 = 6
                r5 = r5 | r10
                int r8 = r8 + r5
                int r5 = android.widget.ExpandableListView.getPackedPositionType(r25)
                int r5 = -r5
                int r5 = -r5
                r10 = r5 | r12
                r1 = 1
                int r10 = r10 << r1
                r5 = r5 ^ r12
                int r10 = r10 - r5
                char r5 = (char) r10
                int r10 = android.os.Process.myPid()
                int r10 = r10 >> 22
                int r10 = -r10
                int r10 = ~r10
                int r10 = 526 - r10
                java.lang.Object[] r11 = new java.lang.Object[r1]
                e(r8, r5, r10, r11)
                r5 = 0
                r8 = r11[r5]
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String[] r8 = new java.lang.String[]{r9, r8}
                int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = ~r9
                int r9 = 27 - r9
                int r10 = android.view.View.getDefaultSize(r5, r5)
                char r10 = (char) r10
                int r11 = android.graphics.Color.alpha(r5)
                int r11 = -r11
                r12 = r11 | 1801(0x709, float:2.524E-42)
                r1 = 1
                int r12 = r12 << r1
                r11 = r11 ^ 1801(0x709, float:2.524E-42)
                int r12 = r12 - r11
                java.lang.Object[] r11 = new java.lang.Object[r1]
                e(r9, r10, r12, r11)
                r9 = r11[r5]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.graphics.Color.red(r5)
                int r5 = -r10
                r10 = 10
                r11 = r5 | 10
                int r11 = r11 << r1
                r5 = r5 ^ r10
                int r11 = r11 - r5
                int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r10 = 16
                int r5 = r5 >> r10
                char r5 = (char) r5
                r10 = 48
                int r12 = android.text.TextUtils.lastIndexOf(r13, r10)
                int r10 = -r12
                int r10 = -r10
                r12 = r10 & 1781(0x6f5, float:2.496E-42)
                r10 = r10 | 1781(0x6f5, float:2.496E-42)
                int r12 = r12 + r10
                r1 = 1
                java.lang.Object[] r10 = new java.lang.Object[r1]
                e(r11, r5, r12, r10)
                r39 = 0
                r5 = r10[r39]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String[] r5 = new java.lang.String[]{r9, r5}
                r9 = 5
                java.lang.String[][] r10 = new java.lang.String[r9][]
                r10[r39] = r0
                r10[r1] = r2
                r2 = 2
                r10[r2] = r3
                r2 = 3
                r10[r2] = r8
                r2 = 4
                r10[r2] = r5
                r0 = -1
                r2 = 0
            L_0x34a5:
                if (r2 >= r9) goto L_0x3598
                r3 = r10[r2]
                r5 = r3[r39]
                int r8 = r3.length
                java.lang.Object[] r3 = java.util.Arrays.copyOfRange(r3, r1, r8)
                java.lang.String[] r3 = (java.lang.String[]) r3
                int r8 = r3.length
                r9 = 0
            L_0x34b4:
                if (r9 >= r8) goto L_0x358a
                r11 = r3[r9]
                r12 = r0 & 111(0x6f, float:1.56E-43)
                r0 = r0 | 111(0x6f, float:1.56E-43)
                int r12 = r12 + r0
                r0 = r12 & -110(0xffffffffffffff92, float:NaN)
                r12 = r12 | -110(0xffffffffffffff92, float:NaN)
                int r0 = r0 + r12
                java.io.File r12 = new java.io.File
                r12.<init>(r5)
                boolean r14 = r12.exists()
                r1 = 1
                if (r14 == r1) goto L_0x34d6
            L_0x34ce:
                r68 = r3
                r70 = r5
            L_0x34d2:
                r3 = 15
                goto L_0x357a
            L_0x34d6:
                boolean r14 = r12.isFile()
                if (r14 == 0) goto L_0x34ce
                java.util.Scanner r14 = new java.util.Scanner     // Catch:{ IOException -> 0x34ce }
                java.io.FileInputStream r15 = new java.io.FileInputStream     // Catch:{ IOException -> 0x34ce }
                r15.<init>(r12)     // Catch:{ IOException -> 0x34ce }
                r14.<init>(r15)     // Catch:{ IOException -> 0x34ce }
                r12 = 0
                int r15 = android.text.TextUtils.indexOf(r13, r13, r12)     // Catch:{ IOException -> 0x34ce }
                int r12 = -r15
                int r12 = ~r12     // Catch:{ IOException -> 0x34ce }
                r1 = 1
                int r12 = 1 - r12
                int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r25)     // Catch:{ IOException -> 0x34ce }
                int r15 = -r15
                int r1 = r15 * 236
                r18 = 2976720(0x2d6bd0, float:4.171273E-39)
                int r1 = r1 + r18
                r68 = r3
                int r3 = ~r15
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | 6320(0x18b0, float:8.856E-42)
                int r3 = r3 * -235
                int r3 = -r3
                int r3 = -r3
                r18 = r1 & r3
                r1 = r1 | r3
                int r18 = r18 + r1
                int r1 = ~r15
                r3 = r1 | r7
                int r3 = ~r3
                r70 = r5
                r5 = r3 ^ 6320(0x18b0, float:8.856E-42)
                r3 = r3 & 6320(0x18b0, float:8.856E-42)
                r3 = r3 | r5
                int r3 = r3 * -470
                int r3 = -r3
                int r3 = -r3
                int r3 = ~r3
                int r18 = r18 - r3
                r3 = 1
                int r18 = r18 + -1
                r5 = -6321(0xffffffffffffe74f, float:NaN)
                r22 = r5 ^ r15
                r5 = r5 & r15
                r5 = r22 | r5
                int r5 = ~r5
                r15 = r1 ^ 6320(0x18b0, float:8.856E-42)
                r1 = r1 & 6320(0x18b0, float:8.856E-42)
                r1 = r1 | r15
                r1 = r1 | r7
                int r1 = ~r1
                r15 = r5 ^ r1
                r1 = r1 & r5
                r1 = r1 | r15
                int r1 = r1 * 235
                int r1 = ~r1
                int r18 = r18 - r1
                r1 = 1
                int r3 = r18 + -1
                char r3 = (char) r3
                int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ IOException -> 0x34d2 }
                byte r5 = (byte) r5     // Catch:{ IOException -> 0x34d2 }
                int r5 = 307 - r5
                java.lang.Object[] r15 = new java.lang.Object[r1]     // Catch:{ IOException -> 0x34d2 }
                e(r12, r3, r5, r15)     // Catch:{ IOException -> 0x34d2 }
                r3 = 0
                r5 = r15[r3]     // Catch:{ IOException -> 0x34d2 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x34d2 }
                java.util.Scanner r3 = r14.useDelimiter(r5)     // Catch:{ IOException -> 0x34d2 }
                boolean r5 = r3.hasNext()     // Catch:{ IOException -> 0x34d2 }
                if (r5 == 0) goto L_0x3565
                int r5 = f12932b
                int r5 = r5 + 55
                int r5 = r5 % 128
                f12934d = r5
                java.lang.String r5 = r3.next()     // Catch:{ IOException -> 0x34d2 }
                goto L_0x3566
            L_0x3565:
                r5 = r13
            L_0x3566:
                r3.close()     // Catch:{ IOException -> 0x34d2 }
                boolean r3 = r5.contains(r11)     // Catch:{ IOException -> 0x34d2 }
                if (r3 == 0) goto L_0x34d2
                r2 = r0 | 170(0xaa, float:2.38E-43)
                r1 = 1
                int r2 = r2 << r1
                r0 = r0 ^ 170(0xaa, float:2.38E-43)
                int r2 = r2 - r0
                r0 = r7 ^ r2
                r1 = 1
                goto L_0x3599
            L_0x357a:
                int r9 = r9 - r3
                r5 = 16
                r11 = r9 | 16
                r1 = 1
                int r11 = r11 << r1
                r9 = r9 ^ r5
                int r9 = r11 - r9
                r3 = r68
                r5 = r70
                goto L_0x34b4
            L_0x358a:
                r1 = 1
                r3 = 15
                r5 = r2 | 1
                int r5 = r5 << r1
                r2 = r2 ^ r1
                int r2 = r5 - r2
                r9 = 5
                r39 = 0
                goto L_0x34a5
            L_0x3598:
                r0 = r7
            L_0x3599:
                if (r0 == r7) goto L_0x3604
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                int[] r2 = new int[r1]
                r5 = 0
                r3[r5] = r2
                int[] r6 = new int[r1]
                r3[r1] = r6
                int[] r8 = new int[r1]
                r1 = 4
                r3[r1] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r2 = (int[]) r2
                r2[r5] = r0
                r1 = 0
                r2 = 2
                r3[r2] = r1
                r2 = 3
                r3[r2] = r1
                int r0 = android.os.Process.myUid()
                r1 = -1007495558(0xffffffffc3f2d67a, float:-485.6756)
                r2 = r0 | r1
                int r2 = ~r2
                r5 = -1056734360(0xffffffffc1038368, float:-8.219582)
                r2 = r2 | r5
                int r2 = r2 * -465
                r6 = -1037967978(0xffffffffc221dd96, float:-40.466393)
                int r2 = r2 + r6
                r5 = r5 | r0
                int r5 = ~r5
                r1 = r1 | r5
                int r1 = r1 * 930
                int r1 = r1 + r2
                r2 = -1007429766(0xffffffffc3f3d77a, float:-487.6834)
                r0 = r0 | r2
                r2 = 465(0x1d1, float:6.52E-43)
                r5 = 16
                int r0 = android.support.v4.media.session.h.k(r0, r2, r1, r5)
                int r0 = -r0
                int r0 = -r0
                r1 = r4 | r0
                r2 = 1
                int r1 = r1 << r2
                r0 = r0 ^ r4
                int r1 = r1 - r0
                int r0 = r1 << 13
                int r2 = ~r0
                r2 = r2 & r1
                int r1 = ~r1
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x3604:
                r2 = 0
                int r0 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x37bc }
                r3 = 16
                int r0 = r0 >> r3
                int r0 = ~r0     // Catch:{ Exception -> 0x37bc }
                r3 = 12
                int r0 = 12 - r0
                int r3 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ Exception -> 0x37bc }
                r2 = 50997(0xc735, float:7.1462E-41)
                int r3 = r3 + r2
                char r2 = (char) r3     // Catch:{ Exception -> 0x37bc }
                int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ Exception -> 0x37bc }
                r5 = 24
                int r3 = r3 >> r5
                int r3 = -r3
                int r5 = r3 * 659
                r8 = 1201653(0x1255f5, float:1.683875E-39)
                int r5 = r5 - r8
                int r8 = ~r3     // Catch:{ Exception -> 0x37bc }
                r9 = r8 ^ 1829(0x725, float:2.563E-42)
                r8 = r8 & 1829(0x725, float:2.563E-42)
                r8 = r8 | r9
                int r8 = ~r8     // Catch:{ Exception -> 0x37bc }
                r9 = -1830(0xfffffffffffff8da, float:NaN)
                r10 = r9 | r3
                int r10 = ~r10     // Catch:{ Exception -> 0x37bc }
                r11 = r8 ^ r10
                r8 = r8 & r10
                r8 = r8 | r11
                r10 = r3 ^ r7
                r11 = r3 & r7
                r10 = r10 | r11
                int r11 = ~r10     // Catch:{ Exception -> 0x37bc }
                r12 = r8 ^ r11
                r8 = r8 & r11
                r8 = r8 | r12
                int r8 = r8 * -658
                int r8 = -r8
                int r8 = -r8
                r11 = r5 ^ r8
                r5 = r5 & r8
                r1 = 1
                int r5 = r5 << r1
                int r11 = r11 + r5
                r5 = -1830(0xfffffffffffff8da, float:NaN)
                r5 = r5 | r3
                int r5 = ~r5     // Catch:{ Exception -> 0x37bc }
                int r5 = r5 * 658
                int r5 = r5 + r11
                r8 = r9 ^ r3
                r3 = r3 & r9
                r3 = r3 | r8
                int r3 = ~r3     // Catch:{ Exception -> 0x37bc }
                int r8 = ~r10     // Catch:{ Exception -> 0x37bc }
                r9 = r3 ^ r8
                r3 = r3 & r8
                r3 = r3 | r9
                int r3 = r3 * 658
                int r3 = -r3
                int r3 = -r3
                r8 = r5 & r3
                r3 = r3 | r5
                int r8 = r8 + r3
                r1 = 1
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x37bc }
                e(r0, r2, r8, r3)     // Catch:{ Exception -> 0x37bc }
                r2 = 0
                r0 = r3[r2]     // Catch:{ Exception -> 0x37bc }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x37bc }
                int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x37bc }
                r5 = 16
                int r3 = r3 >> r5
                r5 = r3 & 8
                r3 = r3 | 8
                int r5 = r5 + r3
                int r3 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ Exception -> 0x37bc }
                char r3 = (char) r3     // Catch:{ Exception -> 0x37bc }
                int r8 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ Exception -> 0x37bc }
                int r8 = ~r8     // Catch:{ Exception -> 0x37bc }
                int r8 = 1841 - r8
                r1 = 1
                java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x37bc }
                e(r5, r3, r8, r9)     // Catch:{ Exception -> 0x37bc }
                r3 = r9[r2]     // Catch:{ Exception -> 0x37bc }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x37bc }
                r5 = 2
                java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x36e5 }
                r8[r1] = r3     // Catch:{ all -> 0x36e5 }
                r8[r2] = r0     // Catch:{ all -> 0x36e5 }
                r0 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x36e5 }
                if (r0 != 0) goto L_0x36e8
                int r0 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x36e5 }
                r2 = 24
                int r31 = 24 - r0
                int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x36e5 }
                r2 = 16
                int r0 = r0 >> r2
                char r0 = (char) r0     // Catch:{ all -> 0x36e5 }
                r2 = 48
                char r2 = android.text.AndroidCharacter.getMirror(r2)     // Catch:{ all -> 0x36e5 }
                int r2 = r2 + 1226
                r3 = -1
                byte r5 = (byte) r3     // Catch:{ all -> 0x36e5 }
                r1 = 1
                int r3 = r5 + 1
                byte r3 = (byte) r3     // Catch:{ all -> 0x36e5 }
                byte r9 = (byte) r3     // Catch:{ all -> 0x36e5 }
                java.lang.Object[] r10 = new java.lang.Object[r1]     // Catch:{ all -> 0x36e5 }
                f(r5, r3, r9, r10)     // Catch:{ all -> 0x36e5 }
                r3 = 0
                r5 = r10[r3]     // Catch:{ all -> 0x36e5 }
                r36 = r5
                java.lang.String r36 = (java.lang.String) r36     // Catch:{ all -> 0x36e5 }
                r5 = 2
                java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x36e5 }
                r9[r3] = r48     // Catch:{ all -> 0x36e5 }
                r1 = 1
                r9[r1] = r48     // Catch:{ all -> 0x36e5 }
                r34 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r35 = 0
                r32 = r0
                r33 = r2
                r37 = r9
                java.lang.Object r0 = com.facetec.sdk.jf.c(r31, r32, r33, r34, r35, r36, r37)     // Catch:{ all -> 0x36e5 }
                goto L_0x36e8
            L_0x36e5:
                r0 = move-exception
                goto L_0x37b4
            L_0x36e8:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x36e5 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r8)     // Catch:{ all -> 0x36e5 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x36e5 }
                long r2 = r0.longValue()     // Catch:{ all -> 0x36e5 }
                r0 = 920818376(0x36e292c8, float:6.7524124E-6)
                long r8 = (long) r0
                long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x37bc }
                int r0 = (int) r10     // Catch:{ Exception -> 0x37bc }
                r5 = 165(0xa5, float:2.31E-43)
                long r10 = (long) r5     // Catch:{ Exception -> 0x37bc }
                long r10 = r10 * r8
                r5 = -163(0xffffffffffffff5d, float:NaN)
                long r14 = (long) r5     // Catch:{ Exception -> 0x37bc }
                long r14 = r14 * r2
                long r14 = r14 + r10
                r5 = -328(0xfffffffffffffeb8, float:NaN)
                long r10 = (long) r5     // Catch:{ Exception -> 0x37bc }
                long r0 = (long) r0     // Catch:{ Exception -> 0x37bc }
                long r21 = r0 ^ r46
                long r23 = r21 | r2
                long r23 = r23 ^ r46
                long r23 = r8 | r23
                long r10 = r10 * r23
                long r10 = r10 + r14
                r5 = 164(0xa4, float:2.3E-43)
                long r14 = (long) r5     // Catch:{ Exception -> 0x37bc }
                long r23 = r8 | r0
                long r23 = r23 * r14
                long r23 = r23 + r10
                long r10 = r8 ^ r46
                long r27 = r2 ^ r46
                long r10 = r10 | r27
                long r10 = r10 ^ r46
                long r0 = r27 | r0
                long r0 = r0 ^ r46
                long r0 = r0 | r10
                long r8 = r21 | r8
                long r2 = r2 | r8
                long r2 = r2 ^ r46
                long r0 = r0 | r2
                long r14 = r14 * r0
                long r14 = r14 + r23
                r0 = -2089557135(0xffffffff8373e371, float:-7.167237E-37)
                long r0 = (long) r0     // Catch:{ Exception -> 0x37bc }
                long r14 = r14 + r0
                r1 = 32
                long r2 = r14 >> r1
                int r0 = (int) r2     // Catch:{ Exception -> 0x37bc }
                r1 = 2003702170(0x776e119a, float:4.828608E33)
                r1 = r1 | r7
                int r1 = ~r1     // Catch:{ Exception -> 0x37bc }
                r2 = -2012199936(0xffffffff88104400, float:-4.3413357E-34)
                r1 = r1 | r2
                int r1 = r1 * -140
                r2 = 1913397742(0x720c21ee, float:2.775611E30)
                int r1 = r1 + r2
                r2 = -8497766(0xffffffffff7e559a, float:-3.3806838E38)
                r2 = r2 | r7
                int r2 = ~r2     // Catch:{ Exception -> 0x37bc }
                r3 = 70
                int r2 = r2 * 70
                int r2 = r2 + r1
                r1 = -566475760(0xffffffffde3c4410, float:-3.39149639E18)
                r1 = r1 | r7
                int r1 = ~r1     // Catch:{ Exception -> 0x37bc }
                r5 = -1454221942(0xffffffffa952558a, float:-4.670356E-14)
                r1 = r1 | r5
                int r1 = r1 * 70
                int r1 = r1 + r2
                r0 = r0 & r1
                int r1 = (int) r14     // Catch:{ Exception -> 0x37bc }
                java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch:{ Exception -> 0x37bc }
                long r2 = r2.getId()     // Catch:{ Exception -> 0x37bc }
                int r3 = (int) r2
                int r2 = ~r3
                r5 = -2042004864(0xffffffff86497a80, float:-3.7893897E-35)
                r5 = r5 | r2
                int r5 = ~r5
                int r5 = r5 * -560
                r6 = -1002286011(0xffffffffc4425445, float:-777.3167)
                int r5 = r5 + r6
                r6 = -537134422(0xffffffffdffbfaaa, float:-3.6314024E19)
                r3 = r3 | r6
                int r3 = ~r3
                int r3 = r3 * -560
                int r3 = r3 + r5
                r5 = 604778453(0x240c2fd5, float:3.0398176E-17)
                r2 = r2 | r5
                int r2 = ~r2
                r5 = -2109648896(0xffffffff82415000, float:-1.420236E-37)
                r2 = r2 | r5
                int r2 = r2 * 560
                int r2 = r2 + r3
                r1 = r1 & r2
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                if (r0 == 0) goto L_0x37b2
                int r0 = f12934d
                int r0 = r0 + 95
                int r1 = r0 % 128
                f12932b = r1
                r1 = 2
                int r0 = r0 % r1
                if (r0 == 0) goto L_0x37ac
                r0 = r7 & 22531(0x5803, float:3.1573E-41)
                int r0 = ~r0
                r1 = r7 | 22531(0x5803, float:3.1573E-41)
            L_0x37aa:
                r0 = r0 & r1
                goto L_0x37c1
            L_0x37ac:
                r0 = r7 & 150(0x96, float:2.1E-43)
                int r0 = ~r0
                r1 = r7 | 150(0x96, float:2.1E-43)
                goto L_0x37aa
            L_0x37b2:
                r0 = r7
                goto L_0x37c1
            L_0x37b4:
                java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x37bc }
                if (r1 == 0) goto L_0x37bb
                throw r1     // Catch:{ Exception -> 0x37bc }
            L_0x37bb:
                throw r0     // Catch:{ Exception -> 0x37bc }
            L_0x37bc:
                r0 = r7 & -152(0xffffffffffffff68, float:NaN)
                r1 = r6 & 151(0x97, float:2.12E-43)
                r0 = r0 | r1
            L_0x37c1:
                if (r0 == r7) goto L_0x3827
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r5 = 0
                r2[r5] = r3
                int[] r6 = new int[r1]
                r2[r1] = r6
                int[] r8 = new int[r1]
                r1 = 4
                r2[r1] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r3 = (int[]) r3
                r3[r5] = r0
                r1 = 0
                r3 = 2
                r2[r3] = r1
                r3 = 3
                r2[r3] = r1
                int r0 = android.os.Process.myTid()
                r1 = -904993079(0xffffffffca0ee6c9, float:-2341298.2)
                r0 = r0 | r1
                int r0 = ~r0
                r1 = -954231881(0xffffffffc71f93b7, float:-40851.715)
                r1 = r1 | r0
                int r1 = r1 * -220
                r3 = 1692923519(0x64e7f67f, float:3.4231678E22)
                int r1 = r1 + r3
                r3 = 85004598(0x5111136, float:6.8210284E-36)
                r0 = r0 | r3
                r3 = 220(0xdc, float:3.08E-43)
                r5 = 1652523902(0x627f837e, float:1.1783487E21)
                int r0 = android.support.v4.media.session.h.k(r0, r3, r1, r5)
                int r0 = -r0
                int r0 = -r0
                r1 = r4 | r0
                r3 = 1
                int r1 = r1 << r3
                r0 = r0 ^ r4
                int r1 = r1 - r0
                int r0 = r1 << 13
                int r3 = ~r0
                r3 = r3 & r1
                int r1 = ~r1
                r0 = r0 & r1
                r0 = r0 | r3
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                r3 = r0 & r1
                int r3 = ~r3
                r0 = r0 | r1
                r0 = r0 & r3
                r1 = 4
                r1 = r2[r1]
                int[] r1 = (int[]) r1
                r3 = 0
                r1[r3] = r0
                return r2
            L_0x3827:
                r3 = 0
                int r0 = android.graphics.Color.green(r3)
                int r0 = -r0
                r2 = r0 ^ 47
                r0 = r0 & 47
                r1 = 1
                int r0 = r0 << r1
                int r2 = r2 + r0
                int r0 = android.widget.ExpandableListView.getPackedPositionType(r25)
                int r0 = -r0
                int r0 = -r0
                r3 = 44723(0xaeb3, float:6.267E-41)
                r5 = r0 & r3
                r0 = r0 | r3
                int r5 = r5 + r0
                char r0 = (char) r5
                r3 = 0
                int r5 = android.view.View.resolveSizeAndState(r3, r3, r3)
                r6 = r5 | 1850(0x73a, float:2.592E-42)
                r1 = 1
                int r6 = r6 << r1
                r5 = r5 ^ 1850(0x73a, float:2.592E-42)
                int r6 = r6 - r5
                java.lang.Object[] r5 = new java.lang.Object[r1]
                e(r2, r0, r6, r5)
                r0 = r5[r3]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                r2[r3] = r0     // Catch:{ all -> 0x0155 }
                r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0155 }
                if (r0 != 0) goto L_0x389b
                int r0 = android.os.Process.getGidForName(r13)     // Catch:{ all -> 0x0155 }
                int r8 = 22 - r0
                int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0155 }
                byte r0 = (byte) r0     // Catch:{ all -> 0x0155 }
                int r0 = 24218 - r0
                char r9 = (char) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                int r0 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x0155 }
                int r10 = 2019 - r0
                r3 = -1
                byte r0 = (byte) r3     // Catch:{ all -> 0x0155 }
                byte[] r3 = $$a     // Catch:{ all -> 0x0155 }
                int r3 = r3.length     // Catch:{ all -> 0x0155 }
                byte r3 = (byte) r3     // Catch:{ all -> 0x0155 }
                r5 = 4
                int r6 = r3 + -4
                byte r5 = (byte) r6     // Catch:{ all -> 0x0155 }
                r1 = 1
                java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ all -> 0x0155 }
                f(r0, r3, r5, r6)     // Catch:{ all -> 0x0155 }
                r3 = 0
                r0 = r6[r3]     // Catch:{ all -> 0x0155 }
                r13 = r0
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0155 }
                java.lang.Class[] r14 = new java.lang.Class[r1]     // Catch:{ all -> 0x0155 }
                r14[r3] = r48     // Catch:{ all -> 0x0155 }
                r11 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r12 = 0
                java.lang.Object r0 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0155 }
            L_0x389b:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0155 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r2)     // Catch:{ all -> 0x0155 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0155 }
                long r2 = r0.longValue()     // Catch:{ all -> 0x0155 }
                r0 = 506425152(0x1e2f6f40, float:9.287429E-21)
                long r5 = (long) r0
                long r8 = android.os.SystemClock.uptimeMillis()
                int r0 = (int) r8
                r8 = 50
                long r8 = (long) r8
                long r8 = r8 * r5
                r10 = -97
                long r10 = (long) r10
                long r10 = r10 * r2
                long r10 = r10 + r8
                r8 = 98
                long r8 = (long) r8
                long r12 = r2 ^ r46
                long r14 = (long) r0
                long r21 = r14 ^ r46
                long r23 = r12 | r21
                long r23 = r23 ^ r46
                long r25 = r12 | r5
                long r25 = r25 ^ r46
                long r23 = r23 | r25
                long r8 = r8 * r23
                long r8 = r8 + r10
                r0 = -49
                long r10 = (long) r0
                long r23 = r5 ^ r46
                long r21 = r23 | r21
                long r21 = r21 ^ r46
                long r21 = r12 | r21
                long r23 = r5 | r14
                long r23 = r23 ^ r46
                long r21 = r21 | r23
                long r10 = r10 * r21
                long r10 = r10 + r8
                r0 = 49
                long r8 = (long) r0
                long r12 = r12 | r14
                long r12 = r12 ^ r46
                long r2 = r2 | r5
                long r2 = r2 ^ r46
                long r2 = r2 | r12
                long r8 = r8 * r2
                long r8 = r8 + r10
                r0 = -1250477792(0xffffffffb5773920, float:-9.20978E-7)
                long r2 = (long) r0
                long r8 = r8 + r2
                r2 = 32
                long r2 = r8 >> r2
                int r0 = (int) r2
                int r2 = java.lang.Thread.activeCount()
                int r3 = ~r2
                r5 = 2026672397(0x78cc910d, float:3.319283E34)
                r5 = r5 | r3
                int r5 = ~r5
                r6 = 16844866(0x1010842, float:2.3699483E-38)
                r5 = r5 | r6
                r6 = -831068488(0xffffffffce76e6b8, float:-1.03557888E9)
                r6 = r6 | r3
                int r6 = ~r6
                r5 = r5 | r6
                r6 = -1212448777(0xffffffffb7bb7ff7, float:-2.2351725E-5)
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r5
                int r2 = r2 * 590
                r6 = 405556054(0x182c4b56, float:2.2268514E-24)
                int r2 = r2 + r6
                int r5 = r5 * -1180
                int r5 = r5 + r2
                r2 = 831068487(0x31891947, float:3.9900985E-9)
                r2 = r2 | r3
                int r2 = ~r2
                r6 = -2026672398(0xffffffff87336ef2, float:-1.3499067E-34)
                r3 = r3 | r6
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 590
                int r2 = r2 + r5
                r0 = r0 & r2
                int r2 = (int) r8
                int r3 = java.lang.Thread.activeCount()
                r5 = -37767205(0xfffffffffdbfb7db, float:-3.1854647E37)
                r5 = r5 | r3
                int r5 = r5 * -627
                r6 = -635053948(0xffffffffda25d884, float:-1.16703582E16)
                int r5 = r5 + r6
                r6 = 737169126(0x2bf04ee6, float:1.7074924E-12)
                r6 = r6 | r3
                int r6 = ~r6
                r8 = -700057284(0xffffffffd645f93c, float:-5.4418561E13)
                r6 = r6 | r8
                int r6 = r6 * -627
                int r6 = r6 + r5
                int r5 = ~r3
                r9 = -737169127(0xffffffffd40fb119, float:-2.46860612E12)
                r5 = r5 | r9
                int r5 = ~r5
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r5
                int r3 = r3 * 627
                int r3 = r3 + r6
                r2 = r2 & r3
                r0 = r0 | r2
                int r0 = r0 * 263
                r0 = r0 ^ r7
                if (r0 == r7) goto L_0x39d5
                com.facetec.sdk.bu.e.d()
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r1 = 1
                int[] r2 = new int[r1]
                r5 = 0
                r3[r5] = r2
                int[] r6 = new int[r1]
                r3[r1] = r6
                int[] r8 = new int[r1]
                r1 = 4
                r3[r1] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r2 = (int[]) r2
                r2[r5] = r0
                r1 = 0
                r2 = 2
                r3[r2] = r1
                r2 = 3
                r3[r2] = r1
                int r0 = android.os.Process.myUid()
                int r1 = ~r0
                r2 = -374991991(0xffffffffe9a61389, float:-2.5096742E25)
                r5 = r2 | r1
                int r5 = ~r5
                r6 = 325753188(0x136a9964, float:2.961058E-27)
                r7 = r6 | r0
                int r7 = ~r7
                r5 = r5 | r7
                int r5 = r5 * 217
                r7 = -1814529630(0xffffffff93d879a2, float:-5.4646005E-27)
                int r5 = r5 + r7
                r0 = r0 | r2
                int r0 = ~r0
                r2 = 68248594(0x4116412, float:1.7090618E-36)
                r0 = r0 | r2
                int r0 = r0 * 217
                int r0 = r0 + r5
                r1 = r1 | r6
                int r1 = ~r1
                r2 = 374991990(0x1659ec76, float:1.7603734E-25)
                r1 = r1 | r2
                int r1 = r1 * 217
                int r1 = r1 + r0
                r2 = 16
                r0 = r1 | 16
                r5 = 1
                int r0 = r0 << r5
                r1 = r1 ^ r2
                int r0 = r0 - r1
                int r0 = ~r0
                int r0 = r4 - r0
                int r0 = r0 - r5
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r2 = 4
                r1 = r3[r2]
                int[] r1 = (int[]) r1
                r5 = 0
                r1[r5] = r0
                return r3
            L_0x39d5:
                r1 = 5
                r2 = 4
                r5 = 0
                java.lang.Object[] r0 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r0[r5] = r3
                int[] r6 = new int[r1]
                r0[r1] = r6
                int[] r8 = new int[r1]
                r0[r2] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r3 = (int[]) r3
                r3[r5] = r7
                r1 = 0
                r2 = 2
                r0[r2] = r1
                r2 = 3
                r0[r2] = r1
                int r1 = android.os.Process.myTid()
                int r1 = ~r1
                r2 = -42224198(0xfffffffffd7bb5ba, float:-2.0911238E37)
                r2 = r2 | r1
                int r2 = r2 * 494
                r3 = -1430000573(0xffffffffaac3ec43, float:-3.4802898E-13)
                int r2 = r2 + r3
                r3 = 6980794(0x6a84ba, float:9.782176E-39)
                r1 = r1 | r3
                int r1 = ~r1
                r3 = -49171182(0xfffffffffd11b512, float:-1.210489E37)
                r1 = r1 | r3
                int r1 = r1 * 494
                int r1 = r1 + r2
                r2 = 1
                int r3 = r1 << 1
                int r3 = r3 - r1
                int r1 = -r3
                int r1 = -r1
                r3 = r4 | r1
                int r2 = r3 << 1
                r1 = r1 ^ r4
                int r2 = r2 - r1
                int r1 = r2 << 13
                r1 = r1 ^ r2
                int r2 = r1 >>> 17
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                r2 = 5
                int r2 = r1 << 5
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                r2 = 4
                r2 = r0[r2]
                int[] r2 = (int[]) r2
                r3 = 0
                r2[r3] = r1
                return r0
            L_0x3a38:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x3a3f
                throw r1
            L_0x3a3f:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qw.e.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void e(int i6, char c9, int i9, Object[] objArr) {
            Class<Object> cls;
            int i10 = i6;
            int i11 = 2;
            gx gxVar = new gx();
            long[] jArr = new long[i10];
            gxVar.f11764b = 0;
            $10 = ($11 + 1) % 128;
            while (true) {
                int i12 = gxVar.f11764b;
                cls = Object.class;
                if (i12 >= i10) {
                    break;
                }
                int i13 = $11 + 15;
                $10 = i13 % 128;
                if (i13 % i11 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(f12933c[i9 + i12])};
                        Object c10 = jf.c(-1537301439);
                        if (c10 == null) {
                            byte b9 = (byte) 0;
                            c10 = jf.c(25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), 855 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1959125103, false, $$e(b9, (byte) (b9 | 9), b9), new Class[]{Integer.TYPE});
                        }
                        Long l5 = (Long) ((Method) c10).invoke((Object) null, objArr2);
                        l5.longValue();
                        long j = (long) i12;
                        long j5 = f12931a;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c9);
                        objArr3[2] = Long.valueOf(j5);
                        objArr3[1] = Long.valueOf(j);
                        objArr3[0] = l5;
                        Object c11 = jf.c(-1648189374);
                        if (c11 == null) {
                            byte length = (byte) $$c.length;
                            String $$e = $$e((byte) 0, length, (byte) (length - 4));
                            Class cls2 = Long.TYPE;
                            c11 = jf.c(23 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 1900 - (Process.myTid() >> 22), 1297736812, false, $$e, new Class[]{cls2, cls2, cls2, Integer.TYPE});
                        }
                        jArr[i12] = ((Long) ((Method) c11).invoke((Object) null, objArr3)).longValue();
                        Object[] objArr4 = new Object[2];
                        objArr4[1] = gxVar;
                        objArr4[0] = gxVar;
                        Object c12 = jf.c(-16574455);
                        if (c12 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) b10;
                            c12 = jf.c(24 - TextUtils.indexOf("", "", 0, 0), (char) (View.MeasureSpec.getSize(0) + 44502), 1662 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 798514215, false, $$e(b10, b11, (byte) b11), new Class[]{cls, cls});
                        }
                        ((Method) c12).invoke((Object) null, objArr4);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(f12933c[i9 + i12])};
                    Object c13 = jf.c(-1537301439);
                    if (c13 == null) {
                        byte b12 = (byte) 0;
                        c13 = jf.c(24 - TextUtils.indexOf("", "", 0), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 856 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), 1959125103, false, $$e(b12, (byte) (b12 | 9), b12), new Class[]{Integer.TYPE});
                    }
                    Long l7 = (Long) ((Method) c13).invoke((Object) null, objArr5);
                    l7.longValue();
                    long j9 = (long) i12;
                    long j10 = f12931a;
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = Integer.valueOf(c9);
                    objArr6[2] = Long.valueOf(j10);
                    objArr6[1] = Long.valueOf(j9);
                    objArr6[0] = l7;
                    Object c14 = jf.c(-1648189374);
                    if (c14 == null) {
                        byte length2 = (byte) $$c.length;
                        String $$e2 = $$e((byte) 0, length2, (byte) (length2 - 4));
                        Class cls3 = Long.TYPE;
                        c14 = jf.c(23 - Color.red(0), (char) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.getOffsetAfter("", 0) + 1900, 1297736812, false, $$e2, new Class[]{cls3, cls3, cls3, Integer.TYPE});
                    }
                    jArr[i12] = ((Long) ((Method) c14).invoke((Object) null, objArr6)).longValue();
                    Object[] objArr7 = new Object[2];
                    objArr7[1] = gxVar;
                    objArr7[0] = gxVar;
                    Object c15 = jf.c(-16574455);
                    if (c15 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = (byte) b13;
                        c15 = jf.c(24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (44502 - View.MeasureSpec.getSize(0)), Color.red(0) + 1662, 798514215, false, $$e(b13, b14, (byte) b14), new Class[]{cls, cls});
                    }
                    ((Method) c15).invoke((Object) null, objArr7);
                }
                $10 = ($11 + 81) % 128;
                i11 = 2;
            }
            char[] cArr = new char[i10];
            gxVar.f11764b = 0;
            $11 = ($10 + 49) % 128;
            while (true) {
                int i14 = gxVar.f11764b;
                if (i14 < i10) {
                    $10 = ($11 + 121) % 128;
                    cArr[i14] = (char) ((int) jArr[i14]);
                    Object[] objArr8 = new Object[2];
                    objArr8[1] = gxVar;
                    objArr8[0] = gxVar;
                    Object c16 = jf.c(-16574455);
                    if (c16 == null) {
                        byte b15 = (byte) 0;
                        byte b16 = (byte) b15;
                        c16 = jf.c(Color.green(0) + 24, (char) (44502 - (ViewConfiguration.getLongPressTimeout() >> 16)), 1662 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 798514215, false, $$e(b15, b16, (byte) b16), new Class[]{cls, cls});
                    }
                    ((Method) c16).invoke((Object) null, objArr8);
                } else {
                    objArr[0] = new String(cArr);
                    return;
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(int r7, short r8, int r9, java.lang.Object[] r10) {
            /*
                byte[] r0 = $$a
                int r7 = r7 + 4
                int r8 = r8 + 97
                int r9 = r9 * 4
                int r9 = r9 + 1
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L_0x0014
                r8 = r7
                r3 = r0
                r4 = 0
                r0 = r9
                goto L_0x002d
            L_0x0014:
                r3 = 0
            L_0x0015:
                int r7 = r7 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r9) goto L_0x0026
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L_0x0026:
                byte r3 = r0[r7]
                r6 = r8
                r8 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L_0x002d:
                int r7 = -r7
                int r7 = r7 + r0
                r0 = r3
                r3 = r4
                r6 = r8
                r8 = r7
                r7 = r6
                goto L_0x0015
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qw.e.f(int, short, int, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{Framer.ENTER_FRAME_PREFIX, -86, -86, -113};
            $$b = 71;
        }

        public static void init$1() {
            $$c = new byte[]{83, -48, 86, -63};
            $$d = 241;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0017, code lost:
            r1.d();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r3 = this;
            L_0x0000:
                java.lang.Class<com.facetec.sdk.qw> r0 = com.facetec.sdk.qw.class
                monitor-enter(r0)     // Catch:{ InterruptedException -> 0x0000 }
                com.facetec.sdk.qw r1 = com.facetec.sdk.qw.c()     // Catch:{ all -> 0x000b }
                if (r1 != 0) goto L_0x000d
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                goto L_0x0000
            L_0x000b:
                r1 = move-exception
                goto L_0x001b
            L_0x000d:
                com.facetec.sdk.qw r2 = com.facetec.sdk.qw.f12914c     // Catch:{ all -> 0x000b }
                if (r1 != r2) goto L_0x0016
                r1 = 0
                com.facetec.sdk.qw.f12914c = r1     // Catch:{ all -> 0x000b }
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                return
            L_0x0016:
                monitor-exit(r0)     // Catch:{ InterruptedException -> 0x0000 }
                r1.d()     // Catch:{ InterruptedException -> 0x0000 }
                goto L_0x0000
            L_0x001b:
                monitor-exit(r0)     // Catch:{ InterruptedException -> 0x0000 }
                throw r1     // Catch:{ InterruptedException -> 0x0000 }
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qw.e.run():void");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$f(short r5, byte r6, byte r7) {
        /*
            int r5 = r5 * 4
            int r5 = 4 - r5
            byte[] r0 = $$d
            int r6 = r6 * 2
            int r1 = 1 - r6
            int r7 = r7 * 4
            int r7 = 117 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L_0x0019
            r3 = r7
            r4 = 0
            r7 = r6
            goto L_0x0029
        L_0x0019:
            r3 = 0
        L_0x001a:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L_0x0027
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L_0x0027:
            byte r3 = r0[r5]
        L_0x0029:
            int r7 = r7 + r3
            int r5 = r5 + 1
            r3 = r4
            goto L_0x001a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qw.$$f(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        i();
        long millis = TimeUnit.SECONDS.toMillis(60);
        f12916e = millis;
        f12915d = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static void i() {
        f12918i = 18082;
        j = 51702;
        f12917g = 6517;
        f12919l = 16012;
    }

    public static void init$0() {
        $$d = new byte[]{71, -84, 114, -64};
        $$e = 142;
    }

    private static void m(String str, int i6, Object[] objArr) {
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
                    CharSequence charSequence = "";
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) f12917g) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12919l);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int deadChar = 24 - KeyEvent.getDeadChar(0, 0);
                            CharSequence charSequence2 = charSequence;
                            int i15 = 96 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(deadChar, (char) (TextUtils.indexOf(charSequence2, charSequence2, 0, 0) + 636), i15, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i16 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f12918i) ^ -3091661611424409753L))));
                        int i17 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(j);
                        objArr3[2] = Integer.valueOf(i17);
                        objArr3[1] = Integer.valueOf(i16);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int alpha = 96 - Color.alpha(0);
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(24 - (KeyEvent.getMaxKeyCode() >> 16), (char) (635 - ImageFormat.getBitsPerPixel(0)), alpha, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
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
                CharSequence charSequence3 = "";
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$f = $$f(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(24 - TextUtils.indexOf(charSequence3, charSequence3), (char) (11927 - TextUtils.getTrimmedLength(charSequence3)), 1971 - Color.argb(0, 0, 0, 0), 1924013808, false, $$f, new Class[]{cls3, cls3});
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

    public final boolean a() {
        if (!this.f12920b) {
            return false;
        }
        this.f12920b = false;
        return b(this);
    }

    public final void b() {
        if (!this.f12920b) {
            long a_ = a_();
            boolean b_ = b_();
            if (a_ != 0 || b_) {
                this.f12920b = true;
                b(this, a_, b_);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final void c(boolean z9) {
        if (a() && z9) {
            throw b((IOException) null);
        }
    }

    public void d() {
    }

    private long d(long j5) {
        return this.f12921f - j5;
    }

    public final IOException c(IOException iOException) {
        if (!a()) {
            return iOException;
        }
        return b(iOException);
    }

    public static qw c() {
        qw qwVar = f12914c.f12922h;
        Class<qw> cls = qw.class;
        if (qwVar == null) {
            try {
                Object[] objArr = new Object[1];
                m("❥蹆糫텺﹝ዊ㣂쳏ⶢృ䚳䑀繂", 16 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr);
                Class<?> cls2 = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                m("䤷鸤䓩겢옧쎡恑ᝆ", (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 7, objArr2);
                long longValue = ((Long) cls2.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
                cls.wait(f12916e);
                if (f12914c.f12922h == null) {
                    Object[] objArr3 = new Object[1];
                    m("❥蹆糫텺﹝ዊ㣂쳏ⶢృ䚳䑀繂", 16 - View.resolveSizeAndState(0, 0, 0), objArr3);
                    Class<?> cls3 = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    m("䤷鸤䓩겢옧쎡恑ᝆ", 9 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), objArr4);
                    if (((Long) cls3.getMethod((String) objArr4[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() - longValue >= f12915d) {
                        return f12914c;
                    }
                }
                return null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } else {
            Object[] objArr5 = new Object[1];
            m("❥蹆糫텺﹝ዊ㣂쳏ⶢృ䚳䑀繂", (ViewConfiguration.getJumpTapTimeout() >> 16) + 16, objArr5);
            Class<?> cls4 = Class.forName((String) objArr5[0]);
            Object[] objArr6 = new Object[1];
            m("䤷鸤䓩겢옧쎡恑ᝆ", 8 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr6);
            long d9 = qwVar.d(((Long) cls4.getMethod((String) objArr6[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue());
            if (d9 > 0) {
                long j5 = d9 / 1000000;
                cls.wait(j5, (int) (d9 - (1000000 * j5)));
                return null;
            }
            f12914c.f12922h = qwVar.f12922h;
            qwVar.f12922h = null;
            return qwVar;
        }
    }

    private static synchronized void b(qw qwVar, long j5, boolean z9) {
        synchronized (qw.class) {
            if (f12914c == null) {
                f12914c = new qw();
                new e().start();
            }
            try {
                Object[] objArr = new Object[1];
                m("❥蹆糫텺﹝ዊ㣂쳏ⶢృ䚳䑀繂", 17 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                m("䤷鸤䓩겢옧쎡恑ᝆ", 8 - Color.red(0), objArr2);
                long longValue = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
                int i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
                if (i6 != 0 && z9) {
                    qwVar.f12921f = Math.min(j5, qwVar.c_() - longValue) + longValue;
                } else if (i6 != 0) {
                    qwVar.f12921f = j5 + longValue;
                } else if (z9) {
                    qwVar.f12921f = qwVar.c_();
                } else {
                    throw new AssertionError();
                }
                long d9 = qwVar.d(longValue);
                qw qwVar2 = f12914c;
                while (true) {
                    qw qwVar3 = qwVar2.f12922h;
                    if (qwVar3 == null) {
                        break;
                    } else if (d9 < qwVar3.d(longValue)) {
                        break;
                    } else {
                        qwVar2 = qwVar2.f12922h;
                    }
                }
                qwVar.f12922h = qwVar2.f12922h;
                qwVar2.f12922h = qwVar;
                if (qwVar2 == f12914c) {
                    qw.class.notify();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
    }

    private static synchronized boolean b(qw qwVar) {
        synchronized (qw.class) {
            qw qwVar2 = f12914c;
            while (qwVar2 != null) {
                qw qwVar3 = qwVar2.f12922h;
                if (qwVar3 == qwVar) {
                    qwVar2.f12922h = qwVar.f12922h;
                    qwVar.f12922h = null;
                    return false;
                }
                qwVar2 = qwVar3;
            }
            return true;
        }
    }

    public IOException b(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
