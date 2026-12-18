package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Tap;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.VideoContentListenerAdapter;
import com.fyber.inneractive.sdk.mraid.IAMraidKit;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IArichMediaVideoView;
import com.fyber.inneractive.sdk.video.IAVideoKit;
import com.ironsource.h3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bu extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f100 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f101 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f102 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f103 = 1;

    static {
        char[] cArr = new char[1352];
        ByteBuffer.wrap("\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6RR\"n\t\u008aË¦\u00adÃ~ß û\u001e\u0017á3¦PjlA\u0088\u0014¤ýÀ»Ü»ùH\u0015(1äMÈi\u0086\u0086T¢(\u0000c\u001c^8\u000fT½p¢\u008c\u008c©DÅ2áúý\u0097\u0019\u00836uR\"n\u0018\u008aÜ¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0088\u0003¤óÀçÜ\u009bùH\u0015(1äMÈi\u0086\u0086T¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ\u0083« k¼XØ\u0018ôô\u0010¸,\u009aIye\u000f\u0081æ\u009d¦¹\u0086ÖKò7\u000eë*úF\u009bcu\u007f<\u009b\u000f·ÈÓ¬ðN\f#(\u0005DË`¥}m\u0099Aµ\u001f\u0098M\u0084[ \bÌòè²\u0014\u00901A]'yåeË\u0081\u008b®YÊ=ö\u0015\u0012Æ>¨[wG7c\u0013\u008fÂ«¾È@ôV\u0010\"<ÿX¹D\u0097aY\u008d1©ýÕÃ\u0000c\u001c^8\u000fT½p¢\u008c\u008c©DÅ2áúý\u0097\u0019\u00836uR\"n\u0018\u008aÜ¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0088\u0003¤óÀçÜ\u009bùH\u0015(1äMÈi\u0086\u0086T¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ\u0083« k¼XØ\u0018ôô\u0010¸,\u009aIve\u0014\u0081þ\u009d¯¹\u0087ÖFò$\u000eâ*ÝF\u0087c[\u007f/\u009b=·ÎÓªðf\f6(\u0018DÖ`ª\u0099¬\u0085º¡éÍ\u0013éS\u0015q0 \\Æx\u0004d*\u0080j¯¬ËÀ÷û\u0013#?wZ\u0090FÀbþ\u008e'ªgÉ\u0089õ·\u0011ç=\u0012Y|Es`¯\u008cÀ¨\rÔ)ðK\u001f¦;À'\u000eC oh\u008a\u0084¶ÚÒÑþ\"\u001aN9\u008a\u0000c\u001c^8\u000fT½p¢\u008c\u008c©DÅ2áúý\u0097\u0019\u00836uR\"n\u0018\u008aÜ¦¾Ãsß5û\u001b\u0017Õ3±P+lE\u0088\u0003¤óÀçÜ\u009bùH\u0015(1äMÈi\u0086\u0086T¢8¾çÚÀöÊ\u0013\\/(K\u0019gÍ\u0083« k¼XØ\u0018ôô\u0010¸,\u009aIbe\b\u0081ñ\u009d«¹¹Ö@ò2\u000eî*ÙF¿cs\u007f/\u009b\u0019·ÂÓ\u008eðc\f!(\bDÇ`¡}E\u0099Vµ\u0012Ñþí¾\t\u0090&^B\"^ÏzÒ\u0096\u009c³z\u008aì\u0096ú²©ÞSú\u0013\u00061#àO\u0086kDwj\u0093*¼ÿØ\u008dä\u008b\u0000{,\u0015IÁ\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6ZR(n/\u008aË¦®Ãeß$û\u0001\u0017×\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6ZR(n/\u008aË¦±Ãtß$û\u0000\u0017Æ3¦\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6VR)n\u0019\u008aÇ¦¾Ãdß(û\u001d\u0017Í3\u009aPdl[\u0088\u0002ÅüÙÅý\u0094\u0091Iµ\u001fI&lú\u0000\u0085$p8mÜ1óÏ\u0097\u009e«\u00adOiííñûÕ¨¹R\u009d\u0012a0Dá(\u0087\fE\u0010kô+Ûü¿\u0087\u0083·g~K\u001e.Ú2\u0091\u0016\u0095úhÞ\u001e½Õ\u0081àe¬IP-\u00011;\u0014ýVPJFn\u0015\u0002ï&¯Ú\u008dÿ\\\u0093:·ø«ÖO\u0096`W\u0004;8\rÜÃð\u0085\u0095f\u00896\u00ad\u001fAÈe¢\u0006p:CÞ\u001bòóÃÀßÖû\u0085\u0097\u007f³?O\u001djÌ\u0006ª\"h>FÚ\u0006õÓ\u0091¡\u00ad¢INe3\u0000î\u001c\u009d8\u0095ÔCð)\u0093Ï¯ÐK\u0080ge\u00032\u001f\u001c:ÎÖ¹òa\u008eE\u0004\u0004\u0018\u000e<ZP¶tÑ\u0088Í\u00ad\u0004Ávåµù\u0089\u001dÂ2\u001eVdj\\\u008e\u009a\u008fÐ\u0093Ò·\u0092Ûhÿ%\u0003\u0013&ÿJ«nnrX\u0096\u001a¹àÝ¼á\u009a[ÈX#D5`f\f\u009c(ÜÔþñ/\u009dI¹\u008b¥¥Aån7\nS6{Ò¨þÆ\u009b\u0019\u0087Y£}O¬kÐ\b945Ðiü\u0097\u0098Ì\u0084Ó¡.MXi\u0093\u0015±1ëÞ>úxæ\u0087\u0082·®úK\rwC\u0013q?®ÛÖø\u0012üõàãÄ°¨J\u008c\np(Uù9\u009f\u001d]\u0001så3Êá®\u0085\u0092\u00adv~Z\u0010?Ï#\u008f\u0007«ëzÏ\u0006¬ø\u0090ît\u009eXR<\u0010 (\u0005ãé\u0093Í}±k\u0095 zè^\u0088BP&j\n*V/J!n\u007f\u0002\u008f&ÒÚÏÿ0\u0093@·\u0085«¥Oý`\u0016\u0004y8mÜ¤ðÒ\u0095\f\u0089V\u00adnA¨\u0000I\u001c_8\u0016Töp¶\u008c\u009b©GÅ;áÊýË\u0019\u00856lR?n\u0018\u008aÜ¦\u0093Ãyß2û\u0006\u0017Æ3ºP`lD\u0000T\u001cP8\u0012}&a0Ec)\u0099\rÙñûÔ*¸L\u009c\u008e\u0080 dàK2/V\u0013~÷\u00adÛÃ¾\u001c¢\\\u0086xj©NÕ-+\u0011=õMÙ\u0081½Ã¡û\u00840h@L®0¸\u0014óû;ß[Ã\u0083§¹\u008bùn;RM6y\u001a·þÂÝ\u0000Á&\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6]R9n\u0011\u008aÂ¦¬Ãsß3û\u0017\u0017Æ3ºPPlX\u0088\u000e¤ìÀ\u008aÜ\u0095ùE\u0015(1ÿMÑi\u0083\u0086L¢4¾ð\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6ZR(n+\u008aÇ¦ºÃgß\u0017û\u001b\u0017Ç3±Pjlu\u0088\b¤öÀ½Ü\u009fùE\u0015(1ÎMÑi\u0081\u0086T¢#¾íÚßö\u0088\u0013p/4\u0000E\u001cG8\u0007Týp°\u008c\u0086©jÅ>áûýÍ\u0019\u008f6uR)n\u000f\u008aï¦»Ãqß1û\u0006\u0017Æ3¦\u0000V\u001cX8\u0006Töp«\u008c¶©IÅ9áüýÜ\u0019\u00846oR\u0000n\u0014\u008aÝ¦«Ãuß/û\u0017\u0017Ñ3\u0095PalW\u0088\u0017¤ìÀ¬Ü\u0088\u0000I\u001cp8/Táp¥\u008c\u009c©BÅ\u001cááýÍ\u0000I\u001cp8\u000fTáp¥\u008c\u009c©BÅ\u0000áíýÛ\u0019¼6rR)n\n\u008aí¦°Ã~ß5û\u0000\u0017Ì3¸PilS\u0088\u0015\u0000I\u001cp84Túp \u008c\u0090©IÅ\u001cááýÍ\u0000I\u001c\\8\u0012Táp¡\u008c\u0086©UÅ>áçý×\u0019®6zR8n\u001c\u0000I\u001cp8\u0010Túp§\u008c\u009d©kÅ2áìýÐ\u0019\u008b6MR%n\u0019\u008aË¦°ÃFß(û\u0017\u0017Ô\u0000B\u001cP8\u0011Töp\u0092\u008c\u009c©BÅ2áçýï\u0019\u00836~R;n1\u008aÇ¦¬Ãdß$û\u001c\u0017Æ3¦\u0000I\u001c_8\fTöp¶\u008c\u0094©EÅ#ááýÏ\u0019\u008f6]R9n\u0011\u008aÂ¦¬Ãsß3û\u0017\u0017Æ3ºPDlR\u0088\"¤îÀ¬Ü\u0094ù_\u0015/1ÁM×i\u009c\u0086T¢4¾ìÚÖö\u0096\u0013B//K\u0003gÀ\u0083\u0090 g¼KØ\u001eôø\u0010½,\u008cIYe\u000e\u0081ü\u009d\u0087¹\u0095ÖQò7(Ä4Ò\u0010\u0081|{X;¤\u0019\u0081Èí®ÉlÕB1\u0002\u001e×z¥F¦¢J\u008e7ëê÷\u0089Ó\u0089?K\u001b7xüDÈ ¦\u008c|è7ô\u0003ÑÃ=¿\u0019eeAA5®Ä\u008a¨\u0096gòwÞ\u0004;è\u0007¹c\u009fOV«'\u0088î\u0094Ùð\u008fÜT8\"\u0004\u0006aÜ\u0000g\u001cT8\u0016TÐp±\u008c\u0087©TÅ2áæýÍ\u0019º6iR#n\u001e\u008aË¦¬Ãcß$û\u0016\u0017ñ3±PtlC\u0088\u0002¤ëÀ½\u0087\u009d\u009b®¿ìÓ:÷N\u000b`.¨Bäf\u0016\u0000g\u001cT8\u0016TÒp \u008c¶©IÅ9áüýÜ\u0019\u00846o\u0000i\u001cB8$Tæp¨\u008c\u0099©UÅ4áúýÜ\u0019\u008f6uR\rn\u0019\u0000i\u001cB84Túp \u008c\u0090©IÅ\u0016áì:]&n\u0002,nêJ\u0092¶¦\u0093\u007fÿ\u0006ÛæÇë#¢\fNh\u0003T °ü\u009c°ùXå\u0017\u0000g\u001cT8\u0016Tßp¥\u008c\u008c©IÅ\"áü\u0000g\u001cT8\u0016TÀp¡\u008c\u0099©CÅ4áüýÜ\u0019\u008e6NR\"n\u0014\u008aÚ¦\u009cÃ\u007fß/û\u0006\u0017Ñ3»PilZ\u0088\u0002¤ê\u0000g\u001cT8\u0016TÀp¡\u008c\u0099©CÅ4áüýÜ\u0019\u008e6XR#n\u0013\u008aÚ¦ºÃ~ß5û1\u0017Ì3ºPqlD\u0088\b¤ôÀ¥Ü\u009fùY\u0000g\u001cT8\u0016TÖp²\u008c\u0090©HÅ#áûýõ\u0019\u00836hR8n\u0018\u008aÀ¦ºÃb©sµT\u0091\u0016ýÖÙ²%\u0090\u0000Hl#HûTõ°\u0083\u009fhû8Ç\u0018#À\u000fºjb\u0000g\u001cT8\u0016TÒp \u008c¦©VÅ8áü\u0000g\u001cT8\u0016TÆpª\u008c\u009c©RÅ\u0013ááýÊ\u0019\u009a6wR-n\u0004\u008aú¦¦Ã`ß$û7\u0017Í3¡Ph\u0000g\u001cT8\u0016TÞp¶\u008c\u0094©OÅ3áÊýØ\u0019\u00846uR)n\u000f\u008aø¦¶Ãuß6û;\u0017Ç\u0000g\u001cT8\u0016TÚp©\u008c\u0085©TÅ2áûýÊ\u0019\u00836tR\"n9\u008aÏ¦«Ãqß\u0005û\u001d\u0017Î3µPllX\u0000I\u001c\u007f86TÖp\u0096\u008c¦©rÅ\u001eáÜýð\u0019«6W\u0000L\u001cp8,T×p\u0097\u008c¶©gÅ\u0007áÍ\u009fI\u0083g§#ËÔï\u0094\u0000B\u001cp8,TÝp\u0081\u008c§ÉöÕÐñ\u0091\u009dv¹2E\u0015`Ç\f·\u0000S\u001c`87TÒp\u0096\u008c°\u0000V\u001ct80TÇp\u008d\u008c¶©gÅ\u001b\u0000D\u001ct8$TÒp\u0091\u008c¹©r".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1352);
        f100 = cArr;
        f101 = -5382659218389394383L;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static boolean m226(InneractiveAdSpot inneractiveAdSpot) {
        int i = f102 + 5;
        f103 = i % 128;
        int i2 = i % 2;
        boolean zIsVideoAd = inneractiveAdSpot.getAdContent().isVideoAd();
        int i3 = f102 + 15;
        f103 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 23 : (char) 17) != 23) {
            return zIsVideoAd;
        }
        int i4 = 43 / 0;
        return zIsVideoAd;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ int m228() {
        int i = f102 + 63;
        f103 = i % 128;
        if ((i % 2 == 0 ? '@' : 'U') == 'U') {
            return m225();
        }
        m225();
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static InneractiveAdRequest m231(InneractiveAdSpot inneractiveAdSpot) {
        int i = f102 + 31;
        f103 = i % 128;
        int i2 = i % 2;
        InneractiveAdRequest currentProcessedRequest = inneractiveAdSpot.getCurrentProcessedRequest();
        int i3 = f102 + 29;
        f103 = i3 % 128;
        int i4 = i3 % 2;
        return currentProcessedRequest;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ InneractiveAdSpot m233(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i = f103 + 105;
        f102 = i % 128;
        if ((i % 2 != 0 ? (char) 0 : '*') != 0) {
            return m241(inneractiveAdViewUnitController);
        }
        m241(inneractiveAdViewUnitController);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ boolean m239(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 69;
        f102 = i % 128;
        int i2 = i % 2;
        boolean zM229 = m229(inneractiveAdSpot);
        int i3 = f102 + 95;
        f103 = i3 % 128;
        int i4 = i3 % 2;
        return zM229;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ InneractiveAdRequest m240(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 73;
        f102 = i % 128;
        if ((i % 2 != 0 ? (char) 26 : 'Q') == 'Q') {
            return m231(inneractiveAdSpot);
        }
        m231(inneractiveAdSpot);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ InneractiveContentController.EventsListener m243(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        int i = f103 + 39;
        f102 = i % 128;
        int i2 = i % 2;
        InneractiveContentController.EventsListener eventsListenerM248 = m248(inneractiveFullscreenVideoContentController);
        int i3 = f103 + 29;
        f102 = i3 % 128;
        int i4 = i3 % 2;
        return eventsListenerM248;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ Object m249(InneractiveAdSpot inneractiveAdSpot) {
        int i = f102 + 51;
        f103 = i % 128;
        if ((i % 2 == 0 ? '<' : ',') != ',') {
            m230(inneractiveAdSpot);
            throw null;
        }
        Object objM230 = m230(inneractiveAdSpot);
        int i2 = f102 + 61;
        f103 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return objM230;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static InneractiveUnitController m223(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 81;
        f102 = i % 128;
        int i2 = i % 2;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        int i3 = f102 + 53;
        f103 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 6 : 'D') != 6) {
            return selectedUnitController;
        }
        int i4 = 11 / 0;
        return selectedUnitController;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m224(InneractiveAdSpot inneractiveAdSpot) {
        int i = f102 + 23;
        f103 = i % 128;
        int i2 = i % 2;
        String clickThroughUrl = inneractiveAdSpot.getAdContent().getClickThroughUrl();
        int i3 = f103 + 65;
        f102 = i3 % 128;
        if (i3 % 2 == 0) {
            return clickThroughUrl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int m225() {
        int i = f102 + 53;
        f103 = i % 128;
        int i2 = i % 2;
        int i3 = R.id.inneractive_webview_mraid;
        int i4 = f103 + 61;
        f102 = i4 % 128;
        if (i4 % 2 == 0) {
            return i3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ InneractiveUnitController m227(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 61;
        f102 = i % 128;
        if ((i % 2 != 0 ? 'D' : 'c') == 'D') {
            m223(inneractiveAdSpot);
            throw null;
        }
        InneractiveUnitController inneractiveUnitControllerM223 = m223(inneractiveAdSpot);
        int i2 = f102 + 125;
        f103 = i2 % 128;
        int i3 = i2 % 2;
        return inneractiveUnitControllerM223;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean m229(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 23;
        f102 = i % 128;
        int i2 = i % 2;
        boolean zIsFullscreenAd = inneractiveAdSpot.getAdContent().isFullscreenAd();
        int i3 = f102 + 65;
        f103 = i3 % 128;
        int i4 = i3 % 2;
        return zIsFullscreenAd;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static Object m230(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 63;
        f102 = i % 128;
        int i2 = i % 2;
        com.fyber.inneractive.sdk.c.f adContent = inneractiveAdSpot.getAdContent();
        int i3 = f102 + 51;
        f103 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return adContent;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Enum m232(String str) {
        byte b = 7;
        switch (str.hashCode()) {
            case -2032180703:
                if (!str.equals(m251((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 8, 1345 - View.resolveSizeAndState(0, 0, 0), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern())) {
                    b = -1;
                } else {
                    int i = f103 + 75;
                    f102 = i % 128;
                    if (i % 2 != 0) {
                        b = 102;
                    }
                }
                break;
            case -1841345251:
                if (!str.equals(m251(ExpandableListView.getPackedPositionGroup(0L) + 6, 1331 - ExpandableListView.getPackedPositionGroup(0L), (char) (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i2 = f102 + 83;
                    f103 = i2 % 128;
                    if (i2 % 2 != 0) {
                        b = 5;
                    } else {
                        b = 2;
                    }
                }
                break;
            case -1372958932:
                b = !str.equals(m251(12 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1292, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()))).intern()) ? (byte) -1 : (byte) 0;
                break;
            case -1201514634:
                b = str.equals(m251(9 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1336, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern()) ? (byte) 6 : (byte) -1;
                break;
            case -77725029:
                if (str.equals(m251(9 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1303 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) View.getDefaultSize(0, 0)).intern()) ? false : true) {
                    b = -1;
                } else {
                    int i3 = f103 + 37;
                    f102 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 1;
                }
                break;
            case 73622449:
                if (!str.equals(m251(5 - Color.blue(0), 1313 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (40709 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern())) {
                    b = -1;
                } else {
                    int i5 = f103;
                    int i6 = i5 + 21;
                    f102 = i6 % 128;
                    int i7 = i6 % 2;
                    int i8 = i5 + 7;
                    f102 = i8 % 128;
                    int i9 = i8 % 2;
                    b = 2;
                }
                break;
            case 543046670:
                b = (str.equals(m251(Color.green(0) + 8, 1323 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (51620 - TextUtils.indexOf("", "", 0, 0))).intern()) ? '$' : '\b') == '\b' ? (byte) -1 : (byte) 4;
                break;
            case 1951953708:
                b = !str.equals(m251(6 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1317 - Color.alpha(0), (char) Color.alpha(0)).intern()) ? (byte) -1 : (byte) 3;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return UnitDisplayType.INTERSTITIAL;
            case 1:
                return UnitDisplayType.LANDSCAPE;
            case 2:
                return UnitDisplayType.MRECT;
            case 3:
                return UnitDisplayType.BANNER;
            case 4:
                return UnitDisplayType.REWARDED;
            case 5:
                return UnitDisplayType.SQUARE;
            case 6:
                return UnitDisplayType.VERTICAL;
            case 7:
                return UnitDisplayType.DEFAULT;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ Object m234(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i = f103 + 39;
        f102 = i % 128;
        if ((i % 2 != 0 ? '=' : 'V') != '=') {
            return m238(inneractiveFullscreenAdActivity);
        }
        m238(inneractiveFullscreenAdActivity);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m242(ImpressionData impressionData) {
        int i = f103 + 87;
        f102 = i % 128;
        if (!(i % 2 == 0)) {
            m235(impressionData);
            throw null;
        }
        String strM235 = m235(impressionData);
        int i2 = f102 + 101;
        f103 = i2 % 128;
        int i3 = i2 % 2;
        return strM235;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Enum m244(String str) {
        int i = f102 + 11;
        f103 = i % 128;
        int i2 = i % 2;
        Enum enumM232 = m232(str);
        int i3 = f102 + 123;
        f103 = i3 % 128;
        if ((i3 % 2 == 0 ? '-' : (char) 16) == 16) {
            return enumM232;
        }
        int i4 = 20 / 0;
        return enumM232;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m252(InneractiveAdRequest inneractiveAdRequest) {
        int i = f103 + 55;
        f102 = i % 128;
        boolean z = i % 2 == 0;
        String strM246 = m246(inneractiveAdRequest);
        if (!z) {
            int i2 = 4 / 0;
        }
        int i3 = f103 + 9;
        f102 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM246;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m254() {
        HashMap map = new HashMap();
        map.put(m251(26 - (ViewConfiguration.getEdgeSlop() >> 16), 1033 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m264(List<Object> list, ch chVar) {
                return bu.m240((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m251(ExpandableListView.getPackedPositionChild(0L) + 10, 1059 - TextUtils.indexOf("", "", 0, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 34810)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m269(List<Object> list, ch chVar) {
                return bu.m252((InneractiveAdRequest) list.get(0));
            }
        });
        map.put(m251((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12, 1068 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) ((-1) - TextUtils.lastIndexOf("", '0'))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m258(List<Object> list, ch chVar) {
                return bu.m249((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m251(13 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 1081, (char) Color.green(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m270(List<Object> list, ch chVar) {
                return Boolean.valueOf(bu.m239((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m251(View.combineMeasuredStates(0, 0) + 9, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1095, (char) KeyEvent.normalizeMetaState(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.13
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m261(List<Object> list, ch chVar) {
                return Boolean.valueOf(bu.m237((InneractiveAdSpot) list.get(0)));
            }
        });
        map.put(m251(TextUtils.indexOf("", "") + 18, 1104 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (14905 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.14
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m262(List<Object> list, ch chVar) {
                return bu.m247((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m251(AndroidCharacter.getMirror('0') - '\'', 1121 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.12
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m260(List<Object> list, ch chVar) {
                return bu.m234((InneractiveFullscreenAdActivity) list.get(0));
            }
        });
        map.put(m251(25 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 1130, (char) Color.blue(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.11
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m259(List<Object> list, ch chVar) {
                return bu.m227((InneractiveAdSpot) list.get(0));
            }
        });
        map.put(m251(28 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1156, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.15
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m263(List<Object> list, ch chVar) {
                return bu.m245((InneractiveUnitController) list.get(0));
            }
        });
        map.put(m251((ViewConfiguration.getFadingEdgeLength() >> 16) + 17, 1182 - Process.getGidForName(""), (char) (Process.myTid() >> 22)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m265(List<Object> list, ch chVar) {
                return bu.m243((InneractiveFullscreenVideoContentController) list.get(0));
            }
        });
        map.put(m251(TextUtils.indexOf("", "", 0) + 17, TextUtils.indexOf("", "", 0, 0) + com.ironsource.mediationsdk.demandOnly.j.b.g, (char) (43264 - TextUtils.indexOf("", ""))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m267(List<Object> list, ch chVar) {
                bu.m236((InneractiveContentController) list.get(0), (VideoContentListener) list.get(1));
                return null;
            }
        });
        map.put(m251(9 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 1217, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m266(List<Object> list, ch chVar) {
                return bu.m233((InneractiveAdViewUnitController) list.get(0));
            }
        });
        map.put(m251(22 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1225 - Process.getGidForName(""), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m257(List<Object> list, ch chVar) {
                return bu.m244((String) list.get(0));
            }
        });
        map.put(m251(20 - (KeyEvent.getMaxKeyCode() >> 16), 1248 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m268(List<Object> list, ch chVar) {
                return Integer.valueOf(bu.m228());
            }
        });
        map.put(m251(22 - ExpandableListView.getPackedPositionChild(0L), AndroidCharacter.getMirror('0') + 1220, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m271(List<Object> list, ch chVar) {
                return bu.m242((ImpressionData) list.get(0));
            }
        });
        int i = f103 + 59;
        f102 = i % 128;
        if ((i % 2 != 0 ? (char) 6 : '2') == '2') {
            return map;
        }
        throw null;
    }

    public bu(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m236(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i = f102 + 43;
        f103 = i % 128;
        char c = i % 2 == 0 ? 'Y' : '#';
        m253(inneractiveContentController, eventsListener);
        if (c != 'Y') {
            return;
        }
        int i2 = 61 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Object m245(InneractiveUnitController inneractiveUnitController) {
        int i = f103 + 13;
        f102 = i % 128;
        if ((i % 2 != 0 ? (char) 19 : 'W') == 'W') {
            return m250(inneractiveUnitController);
        }
        m250(inneractiveUnitController);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00dc */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m255(String str) {
        byte b = 0;
        switch (str.hashCode()) {
            case -1764994669:
                b = !str.equals(m251(10 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (Process.myPid() >> 22) + 864, (char) TextUtils.getOffsetBefore("", 0)).intern()) ? (byte) -1 : (byte) 29;
                break;
            case -1757761411:
                if (!str.equals(m251(View.resolveSize(0, 0) + 27, 802 - TextUtils.lastIndexOf("", '0'), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i = f102 + 117;
                    f103 = i % 128;
                    b = i % 2 != 0 ? (byte) 26 : (byte) 108;
                }
                break;
            case -1751837367:
                b = !str.equals(m251((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 31, 104 - ExpandableListView.getPackedPositionChild(0L), (char) (38916 - (Process.myPid() >> 22))).intern()) ? (byte) -1 : (byte) 2;
                break;
            case -1661930846:
                if (!str.equals(m251((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 79, 247 - Gravity.getAbsoluteGravity(0, 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i2 = f103 + 27;
                    f102 = i2 % 128;
                    if (i2 % 2 == 0) {
                        b = 5;
                    } else {
                        b = 4;
                    }
                }
                break;
            case -1611796569:
                if (!str.equals(m251(36 - ((byte) KeyEvent.getModifierMetaStateMask()), 581 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 64700)).intern())) {
                    b = -1;
                } else {
                    int i3 = f103 + 11;
                    f102 = i3 % 128;
                    b = (i3 % 2 != 0 ? '2' : '\t') == '2' ? (byte) 65 : (byte) 18;
                }
                break;
            case -1452673136:
                b = !str.equals(m251(20 - Color.green(0), 345 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getEdgeSlop() >> 16)).intern()) ? (byte) -1 : (byte) 7;
                break;
            case -1264220508:
                if (!str.equals(m251(30 - Process.getGidForName(""), View.getDefaultSize(0, 0) + 477, (char) (50057 - View.resolveSizeAndState(0, 0, 0))).intern())) {
                    b = -1;
                } else {
                    int i4 = f103 + 107;
                    f102 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 13;
                }
                break;
            case -1205203919:
                b = (str.equals(m251(42 - TextUtils.indexOf((CharSequence) "", '0', 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 537, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 22633)).intern()) ? (byte) 1 : (byte) 0) == 1 ? (byte) 17 : (byte) -1;
                break;
            case -1190251081:
                b = !str.equals(m251(TextUtils.lastIndexOf("", '0', 0) + 36, 707 - TextUtils.lastIndexOf("", '0', 0), (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern()) ? (byte) -1 : (byte) 23;
                break;
            case -1115843213:
                b = (str.equals(m251(14 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 873 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()) ? (byte) 0 : (byte) 1) == 1 ? (byte) -1 : (byte) 30;
                break;
            case -955341033:
                if (!str.equals(m251((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 9, 830 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) ((-16777216) - Color.rgb(0, 0, 0))).intern())) {
                    b = -1;
                } else {
                    int i6 = f102 + 81;
                    f103 = i6 % 128;
                    b = i6 % 2 != 0 ? (byte) 27 : (byte) 104;
                }
                break;
            case -758374370:
                b = !str.equals(m251(39 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 743 - Gravity.getAbsoluteGravity(0, 0), (char) Drawable.resolveOpacity(0, 0)).intern()) ? (byte) -1 : (byte) 24;
                break;
            case -587023626:
                b = (str.equals(m251(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 25, TextUtils.lastIndexOf("", '0', 0, 0) + 841, (char) ((-1) - TextUtils.lastIndexOf("", '0'))).intern()) ? 'T' : '4') == '4' ? (byte) -1 : (byte) 28;
                break;
            case -312786562:
                if ((str.equals(m251(ImageFormat.getBitsPerPixel(0) + 35, View.MeasureSpec.getMode(0), (char) KeyEvent.keyCodeFromString("")).intern()) ? (char) 14 : '-') == '-') {
                    b = -1;
                }
                break;
            case -233888832:
                b = !str.equals(m251((ViewConfiguration.getDoubleTapTimeout() >> 16) + 55, 929 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern()) ? (byte) -1 : (byte) 33;
                break;
            case -50587944:
                b = (str.equals(m251(15 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getTouchSlop() >> 8) + IronSourceError.ERROR_CODE_INIT_FAILED, (char) (1105 - (ViewConfiguration.getWindowTouchSlop() >> 8))).intern()) ? (byte) 1 : (byte) 0) == 1 ? (byte) 14 : (byte) -1;
                break;
            case 82:
                b = !str.equals(m251(1 - Color.blue(0), 537 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (AndroidCharacter.getMirror('0') + 23402)).intern()) ? (byte) -1 : (byte) 16;
                break;
            case 83843:
                b = (str.equals(m251((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, 661 - View.getDefaultSize(0, 0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern()) ? 'a' : (char) 31) == 'a' ? (byte) 21 : (byte) -1;
                break;
            case 114221977:
                b = (str.equals(m251((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 27, TextUtils.getTrimmedLength("") + 424, (char) (60836 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern()) ? (byte) 0 : (byte) 1) == 1 ? (byte) -1 : (byte) 11;
                break;
            case 218220615:
                b = !str.equals(m251((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23, 385 - View.getDefaultSize(0, 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) ? (byte) -1 : (byte) 9;
                break;
            case 294386593:
                b = (str.equals(m251(16 - TextUtils.indexOf((CharSequence) "", '0', 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 327, (char) (35493 - Color.green(0))).intern()) ? '\n' : '\r') == '\n' ? (byte) 6 : (byte) -1;
                break;
            case 305774826:
                b = !str.equals(m251(Process.getGidForName("") + 50, 985 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 10381)).intern()) ? (byte) -1 : (byte) 34;
                break;
            case 334157136:
                b = !str.equals(m251((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20, TextUtils.getOffsetAfter("", 0) + 888, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1)).intern()) ? (byte) -1 : (byte) 31;
                break;
            case 598324252:
                b = !str.equals(m251((ViewConfiguration.getFadingEdgeLength() >> 16) + 25, 452 - View.getDefaultSize(0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 22040)).intern()) ? (byte) -1 : (byte) 12;
                break;
            case 652259752:
                b = !str.equals(m251(44 - ((Process.getThreadPriority(0) + 20) >> 6), 663 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (32111 - Drawable.resolveOpacity(0, 0))).intern()) ? (byte) -1 : (byte) 22;
                break;
            case 778319234:
                b = !str.equals(m251(21 - TextUtils.getOffsetBefore("", 0), 782 - Color.blue(0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1)).intern()) ? (byte) -1 : (byte) 25;
                break;
            case 809010015:
                b = !str.equals(m251(View.MeasureSpec.getSize(0) + 23, Color.argb(0, 0, 0, 0) + 638, (char) KeyEvent.getDeadChar(0, 0)).intern()) ? (byte) -1 : (byte) 20;
                break;
            case 986039922:
                b = (str.equals(m251(MotionEvent.axisFromString("") + 21, 618 - Color.green(0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 22136)).intern()) ? (byte) 1 : (byte) 0) == 1 ? (byte) 19 : (byte) -1;
                break;
            case 996606931:
                b = !str.equals(m251(((Process.getThreadPriority(0) + 20) >> 6) + 15, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + h3.a.b.i, (char) (TextUtils.getTrimmedLength("") + 50613)).intern()) ? (byte) -1 : (byte) 10;
                break;
            case 1840053850:
                if (!str.equals(m251((ViewConfiguration.getDoubleTapTimeout() >> 16) + 71, 34 - View.combineMeasuredStates(0, 0), (char) Drawable.resolveOpacity(0, 0)).intern())) {
                    b = -1;
                } else {
                    int i7 = f102 + 97;
                    f103 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 1;
                }
                break;
            case 1945237502:
                if (!str.equals(m251((ViewConfiguration.getFadingEdgeLength() >> 16) + 43, TextUtils.lastIndexOf("", '0', 0, 0) + h3.c.b.f, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 39397)).intern())) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 1956883725:
                b = !str.equals(m251(15 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 523 - TextUtils.indexOf("", ""), (char) (36758 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern()) ? (byte) -1 : (byte) 15;
                break;
            case 2019288557:
                b = !str.equals(m251(67 - ExpandableListView.getPackedPositionChild(0L), Gravity.getAbsoluteGravity(0, 0) + 136, (char) Color.green(0)).intern()) ? (byte) -1 : (byte) 3;
                break;
            case 2082429859:
                b = !str.equals(m251(View.resolveSizeAndState(0, 0, 0) + 21, 907 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) TextUtils.getOffsetAfter("", 0)).intern()) ? (byte) -1 : (byte) 32;
                break;
            case 2110184418:
                b = !str.equals(m251(21 - TextUtils.getOffsetBefore("", 0), 364 - Gravity.getAbsoluteGravity(0, 0), (char) Gravity.getAbsoluteGravity(0, 0)).intern()) ? (byte) -1 : (byte) 8;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InneractiveInternalBrowserActivity.class;
            case 2:
            case 3:
                return InneractiveFullscreenAdActivity.class;
            case 4:
            case 5:
                return InneractiveRichMediaVideoPlayerActivityCore.class;
            case 6:
                return InneractiveAdSpot.class;
            case 7:
                return InneractiveAdRequest.class;
            case 8:
                return InneractiveAdRenderer.class;
            case 9:
                return InneractiveMediationName.class;
            case 10:
                return IAConfigManager.class;
            case 11:
                return InneractiveContentController.class;
            case 12:
                return InneractiveUnitController.class;
            case 13:
                return InneractiveAdViewUnitController.class;
            case 14:
                return UnitDisplayType.class;
            case 15:
                return InneractiveUnitController.EventsListener.class;
            case 16:
                return R.class;
            case 17:
                return InneractiveFullscreenVideoContentController.class;
            case 18:
                return InneractiveFullscreenAdEventsListener.class;
            case 19:
                return VideoContentListener.class;
            case 20:
                return InneractiveInternalBrowserActivity.InternalBrowserListener.class;
            case 21:
                return Tap.class;
            case 22:
                return InneractiveFullscreenAdEventsListenerAdapter.class;
            case 23:
                return InneractiveFullscreenUnitController.class;
            case 24:
                return InneractiveAdViewVideoContentController.class;
            case 25:
                return InneractiveUnitController.EventsListenerAdapter.class;
            case 26:
                return VideoContentListenerAdapter.class;
            case 27:
                return IAMraidKit.class;
            case 28:
                return IAmraidWebViewController.class;
            case 29:
                return IAVideoKit.class;
            case 30:
                return ImpressionData.class;
            case 31:
                return IArichMediaVideoView.class;
            case 32:
                return IArichMediaVideoView.BaseVideoViewListener.class;
            case 33:
                return InneractiveFullscreenAdEventsListenerWithImpressionData.class;
            case 34:
                return InneractiveAdViewEventsListenerWithImpressionData.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m256() {
        int i = f103 + 69;
        f102 = i % 128;
        if (i % 2 != 0) {
            InneractiveAdManager.getVersion();
            throw null;
        }
        String version = InneractiveAdManager.getVersion();
        int i2 = f103 + 89;
        f102 = i2 % 128;
        if ((i2 % 2 != 0 ? 'J' : '5') != 'J') {
            return version;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m237(InneractiveAdSpot inneractiveAdSpot) {
        int i = f102 + 79;
        f103 = i % 128;
        int i2 = i % 2;
        boolean zM226 = m226(inneractiveAdSpot);
        int i3 = f102 + 71;
        f103 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return zM226;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m247(InneractiveAdSpot inneractiveAdSpot) {
        int i = f103 + 85;
        f102 = i % 128;
        int i2 = i % 2;
        String strM224 = m224(inneractiveAdSpot);
        int i3 = f102 + 27;
        f103 = i3 % 128;
        int i4 = i3 % 2;
        return strM224;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m250(InneractiveUnitController inneractiveUnitController) {
        int i = f102 + 103;
        f103 = i % 128;
        int i2 = i % 2;
        InneractiveContentController selectedContentController = inneractiveUnitController.getSelectedContentController();
        int i3 = f102 + 61;
        f103 = i3 % 128;
        int i4 = i3 % 2;
        return selectedContentController;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m235(ImpressionData impressionData) {
        int i = f102 + 125;
        f103 = i % 128;
        int i2 = i % 2;
        String advertiserDomain = impressionData.getAdvertiserDomain();
        int i3 = f103 + 81;
        f102 = i3 % 128;
        if ((i3 % 2 != 0 ? 'J' : 'G') != 'J') {
            return advertiserDomain;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m246(InneractiveAdRequest inneractiveAdRequest) {
        int i = f102 + 47;
        f103 = i % 128;
        char c = i % 2 == 0 ? (char) 25 : 'a';
        String spotId = inneractiveAdRequest.getSpotId();
        if (c == 25) {
            int i2 = 46 / 0;
        }
        int i3 = f102 + 45;
        f103 = i3 % 128;
        if ((i3 % 2 == 0 ? '\\' : '_') == '_') {
            return spotId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static InneractiveContentController.EventsListener m248(InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController) {
        int i = f103 + 101;
        f102 = i % 128;
        int i2 = i % 2;
        InneractiveContentController.EventsListener eventsListener = inneractiveFullscreenVideoContentController.getEventsListener();
        int i3 = f102 + 67;
        f103 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return eventsListener;
        }
        int i4 = 9 / 0;
        return eventsListener;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m253(InneractiveContentController inneractiveContentController, InneractiveContentController.EventsListener eventsListener) {
        int i = f102 + 5;
        f103 = i % 128;
        int i2 = i % 2;
        inneractiveContentController.setEventsListener(eventsListener);
        int i3 = f103 + 31;
        f102 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m251(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f100[i2 + i3]) ^ (((long) i3) * f101)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Object m238(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        int i = f102 + 11;
        f103 = i % 128;
        char c = i % 2 == 0 ? 'C' : (char) 11;
        ViewGroup layout = inneractiveFullscreenAdActivity.getLayout();
        if (c == 'C') {
            int i2 = 25 / 0;
        }
        int i3 = f103 + 43;
        f102 = i3 % 128;
        int i4 = i3 % 2;
        return layout;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static InneractiveAdSpot m241(InneractiveAdViewUnitController inneractiveAdViewUnitController) {
        int i = f103 + 7;
        f102 = i % 128;
        boolean z = i % 2 == 0;
        InneractiveAdSpot adSpot = inneractiveAdViewUnitController.getAdSpot();
        if (!z) {
            int i2 = 45 / 0;
        }
        int i3 = f103 + 87;
        f102 = i3 % 128;
        if (i3 % 2 == 0) {
            return adSpot;
        }
        throw null;
    }
}
