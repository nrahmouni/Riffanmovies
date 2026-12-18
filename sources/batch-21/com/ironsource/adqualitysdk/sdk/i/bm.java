package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.bytedance.pangle.activity.GenerateProxyActivity;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.R;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdManagerFactory;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadInfo;
import com.bytedance.sdk.openadsdk.TTBannerAd;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.TTInteractionAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.bytedance.sdk.openadsdk.activity.AdActivity;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.base.TTMiddlePageActivity;
import com.bytedance.sdk.openadsdk.activity.base.TTPlayableWebPageActivity;
import com.bytedance.sdk.openadsdk.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.activity.base.TTWebPageActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTDelegateDirectActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTFullScreenVideoDirectActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTPlayableWebPageDirectActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTRewardVideoDirectActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTVideoWebPageDirectActivity;
import com.bytedance.sdk.openadsdk.activity.direct.TTWebPageDirectActivity;
import com.bytedance.sdk.openadsdk.adapter.activity.TTStandardActivity;
import com.bytedance.sdk.openadsdk.adapter.activity.TTStandardDelegateActivity;
import com.bytedance.sdk.openadsdk.adapter.activity.TTStandardLandscapeActivity;
import com.bytedance.sdk.openadsdk.adapter.activity.TTStandardOrientationActivity;
import com.bytedance.sdk.openadsdk.adapter.activity.TTStandardPortraitActivity;
import com.bytedance.sdk.openadsdk.api.PAGAdListener;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressVideoView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BrandBannerController;
import com.bytedance.sdk.openadsdk.core.nativeexpress.ExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderTextureView;
import com.bytedance.sdk.openadsdk.core.video.renderview.SSSurfaceView;
import com.bytedance.sdk.openadsdk.multipro.TTMultiProvider;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_Activity;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_SingleTask_Activity;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_SingleTask_Activity_T;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Activity;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Activity_T;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Landscape_Activity;
import com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Portrait_Activity;
import com.bytedance.sdk.openadsdk.widget.SSWebView;
import com.ss.android.downloadlib.AdWebViewDownloadManagerImpl;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bm extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f0 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f1 = null;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f3;

    static {
        char[] cArr = new char[5671];
        ByteBuffer.wrap("6!K;Ì\u0000A_ÂNG\u0093Ø\u0082\u0000T}Núuw*ô%qãîòk×è·e\u008fãvñ\u0017\u008c\r\u000b1\u0086x\u0005G\u0080\u00ad\u001f\u008c\u009a\u0096\u0019á\u0094Ì\u0012\"\u00913,-«x&K¥  \u008c¿¸:ô¹Ù7\"²\u00171\u0016ÌaKJ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0096\u0091\u0088\u000e°\u008ce\tF\u0086(\u0003\r\u0080\u001býàzÉ÷£t\u008eñ¬o}ìJi-æ\rc=àõ]ÄÚ£W\u0092Ô\u0097RlÏK\u0000T}Núrw;ô\u0004qîîÏkÕè¢e\u008fãa`pÝnZ;×\bTãÑÏNûË·H\u009aÆaCTÀU=\"º\t7È´Å1Í®½\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u0080>ýçzÀ÷ªt³ñ\u0099ofìKi-æ\fc*àÿ]ÔÚ¯W\u008bÔ¿R{ÏFL%É\u0010FéÃî@Í\u0000T}Núrw;ô\u0004qîîÏkÕè¢e\u008fãa`pÝnZ;×\bTãÑÏNþË½H\u009cÆmCAÀH=\u0017º\u00137þ´Í1È®±+\u0086©u\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014¦\u0091µ\u000e\u0084\u008cu\tI\u00860\u0003p\u0080,ýÆzê÷³t\u008cñ\u0096oGìMi:æ\u0007c\u0019àø]æÚ£W\u0080Ô\u009bRwÏvL%É\u0014FåÃù@À½\u008f:\u008b¸v5u²@/9¬\u001e)ý\u0000T}Núvw/ô\u001bqçîÊkßè´e\u008fãk`_Ý[Z&×\u0005TðÑÉNÎË\u00adçÄ\u009aÒ\u001dþ\u0090Ç\u0013\u00ad\u0096\\\tO\u008ct\u000f\u0013\u0082,\u0004Í\u0087Ú:ú½Û0¸³E6l©3,\u001c¯9!Ê¤ë'úÚ\u0095]¤ÐIShÖ7I\u001eÌ6NßÁèD\u0091Ç\u0094z§ýPp!ó1v/é\u0013kÖîþa\u0086ä¯g¶\u001aQ\u009dn\u0010\u000e\u0093\u0006\u0016>\u0088Ç\u000bà\u008e\u0099\u0001¬\u0084¯\u0007H,éQóÖË[\u0092Ø¦]ZÂwGbÄ\tI2ÏÖLâñæv\u009bû¸xMýtbsç\u0010d\u0011êÔoììä\u0012\u0080o\u0096èºe\u0083æéc\u0018ü\u000by0úWwhñ\u0089r\u009eÏ¾H\u009fÅüF\u0001Ã(\\wÙXZ}Ô\u008eQ¯Ò¾/Ñ¨à%\r¦,#s¼Z9r»\u009b4¬±Õ2Ð\u008fã\b\u0014\u0085e\u0006C\u0083^\u001cf\u009e\u0096\u001bç\u0094ó\u0011é\u0092Ùï\u0010h<å@fUãp}\u0093þ¨{ÄôÀqüò\u0001O:È_EnÆi@\u0082{ \u0006:\u0081\u0012\f_\u008fk\n\u0097\u0095\u009a\u0010¦\u0093ò\u001e÷\u0098\u0014\u001b\u000f¦#!g¬{/\u0086ª½5¸°É3î½\u0005¾WÃADmÉTJ>ÏÏPÜÕçV\u0080Û¿]^ÞIciäHi+êÖoÿð u\u008föªxYýx~i\u0083\u0006\u00047\u0089Ú\nû\u008f¤\u0010\u008d\u0095¥\u0017L\u0098{\u001d\u0002\u009e\u0007#4¤Ã)²ª¢/¼°\u00902A·i8\u0011½\u0018>(CðÄñI\u0096Ê±O¡ÑaRy×\bX?Ý>^Ëãðd\u0087y!\u0004;\u0083\u0013\u000e^\u008dj\b\u0096\u0097\u009b\u0012§\u0091ó\u001cö\u009a\u0015\u0019\u000e¤\"#f®z-\u0087¨¼7¹²È1ï¿\u0004:\u0015¹(DPÃ`\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u0080*ý÷zÛ÷§t\u0092ñ\u009eoBìGi,æ\u0007c\u0013à×]ÓÚ¾W\u008dÔ\u0088RqÏFL5\u0000T}Núfw+ô\u001fqãîîkÒè\u0086e\u0083ã``{ÝWZ\u0016×\u0005TôÑÅNÙË H¯ÆkCVÀU= º\u00197þ´Ýùã\u0084õ\u0003Ù\u008eà\r\u008a\u0088{\u0017h\u0092S\u00114\u009c\u000b\u001aê\u0099ý$Ý£ü.\u009f\u00adb(K·\u00142;±\u001e?íºÌ9ÝÄ²C\u0083ÎnMOÈ\u0010W9Ò\u0011PøßÏZ¶Ù³d\u0080ãwn\u0006í&h5÷\u0004uõðÉ\u007f°úðy¬\u0004F\u0083~\u000e#\u008d\u0017\b\u001b\u0096æ\u0015Ê\u0090\u009e\u001f\u008b\u009a\u0098\u0019s¤_#\u000e®\r-\f«ý6Ñµ¸0§¿c:n¹]D8Ã\u0001AöÌå!_\\EÛyV0Õ\u000fPåÏÄJÞÉ©D\u0084ÂjA{üe{0ö\u0003uèðÄoðê»\u0000F}oúXw\"ô;qáîîkÓèµe\u0084ãR`wÝ\\Z7×\u0003TÇÑÄNóËºH\u009aÆmCPÀ]=5º\u00047ã´Ë1Ð®\u0094+\u009b©\u007f&R£% 4\u009d\u0011\u001aüò\b\u008f\u0012\b:\u0085w\u0006C\u0083¿\u001c²\u0099\u008e\u001aÚ\u0097ß\u0011<\u0092'/\u000b¨O%T\u0000R}\u007fúCw/ô\u001aqæîÝkÒè\u0099e\u0084ãp`{ÝJZ3×\u000fTòÑÉNÕËºH¢ÆaCQÀH=3º\u001e7ï´Ö\u0000A}~úgw\"ô\u0007qö\u0004¼y¦þ\u009dsÂðÎu\u000bê\u0000o7ìNagù\u0098\u0084\u0082\u0003±\u008eì\rÐ\u0088+\u0017\"\u0092\u001b\u0011\u007f\u009cR\u001a¡\u0099½$\u009a£ß.Ä\u0000I}tú@w+ô\u001aqãîÿkÂè¹e\u0085ãj`_Ý\\Z\u001e×\u0005TõÑÔNßËºH\u008bÆz\u0000A}~ú}w ô\u001cqçîîk×è³e\u009eãm`qÝVZ\u001e×\u0005TõÑÔNßËºH\u008bÆz\u0000F}oúXw\"ô;qáîîkÓèµe\u0084ãR`wÝ\\Z7×\u0003TÇÑÄNöË½H\u009dÆ|CGÀR=3º\u0002\u0000R}\u007fúCw/ô\u001aqæîÊkßè´e\u008fãk`_Ý\\Z\u001e×\u0005TõÑÔNßËºH\u008bÆzÈ\rµ42\u0006¿q<E¹´&\u0083£\u008c Â\u00adÝ+)¨4\u0015\u0003\u0092b\u001fW\u009cª¤ÜÙå^ÄÓ¾P\u0093ÕnJCÏLL\u0002Á\u001dGéÄôyÃþ¢s\u0097ðj'*Z0Ý\u0006PQÓxV\u0098É\u008bL¦ÏÉBÄÄ\u001bG\u0007ú#}mðqs\u008cö·i²ìÃoäá\u000f\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0096\u0091\u0088\u000eº\u008cq\tD\u0086 \u00037\u0080\u0016ýõzü÷§t\u0087ñ\u009foUìMi<æ\u000bc\nàÿ]ÄÚ³\u0000T}Núbw'ô\fqçîókúè±e\u0084ã``wÝVZ5×<TçÑÇNßË\u0095H\u008dÆ|CKÀJ=?º\u00047ó\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0096\u0091\u0088\u000e \u008cy\tN\u0086!\u00031\u00804ýózÂ÷¢t\u0089ñ\u0094osì~i)æ\u0005c\u0019à×]ÓÚ¾W\u008dÔ\u0088RqÏFL5\u0000T}Núbw'ô\fqçîókáèµe\u0088ãT`\u007fÝ_Z7×-TåÑÔNÓË¢H\u0087Æ|C[\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u0080.ýûzÈ÷£t\u008fñ\u00adoqìLi\u0018æ\u0003c\u001bàó]ñÚ©W\u0090Ô\u0097RnÏ[L8É\u001f\u0000T}Núbw'ô\fqçîókáèµe\u0088ãT`\u007fÝ_Z7×(TïÑÒNßË·H\u009aÆICAÀH=?º\u00067ã´Ð1Ç\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014¦\u0091µ\u000e\u0084\u008cu\tI\u00860\u0003p\u0080,ýÆzú÷¯t\u0084ñ\u009fo{ìyi-æ\u0000c,à÷]×Ú¯W Ô\u0097RjÏWL/É\u0012FÁÃù@À½§:\u009e¸k5h²O\u0000T}Núcw+ô\nqÒîýkÑèµe«ãg`jÝQZ$×\u0005TòÑÙ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u0080/ý÷zÎ÷\u0096t\u0081ñ\u009doqìoi+æ\u0016c\u0015àà]ÙÚ¾W\u009d\u0000T}Núcw+ô\nqÒîýkÑèµe®ãm`lÝ]Z1×\u0018TÇÑÃNÎË½H\u0098ÆaCVÀE^\u0012#\u0004¤()\u0011ª{/\u008a°\u00995¢¶Å;ú½\u001b>\f\u0083,\u0004\r\u0089n\n\u0093\u008fº\u0010å\u0095Ê\u0016ï\u0098\u001c\u001d=\u009e,cCäri\u009fê¾oáðÈuà÷\tx>ýG~BÃqD\u0086É÷J×ÏÄPõÒ\u0004W8ØA]\u0001Þ]£·$\u008a©Ò*ó¯Û1\u0004²87\\¸W=d¾\u0095\u0003¤\u0084Ø\tá\u008aÎ\f\n\u00917\u0012T\u0097a\u0018\u0098\u009d\u009f\u001e¼\u0000T}Núdw\"ô\tqûîýkÔè¼e\u008fãS`{ÝZZ\u0002×\rTáÑÅNûË·H\u009aÆaCTÀU=\"º\t\u0007\u0013z\u0005ý)p\u0010ózv\u008bé\u0098l£ïÄbûä\u001ag\rÚ-]\fÐoS\u0092Ö»IäÌËOîÁ\u001dD<Ç-:B½s0\u009e³¿6à©É,á®\b!?¤F'C\u009ap\u001d\u0087\u0090ö\u0013Ð\u0096Í\tõ\u008b\u0005\u000et\u0081`\u0004z\u0087Xú\u008e}½ðÏsñöèh\bë;noáwdnç¶Z¡ÝÝPñÓÏU\u000bÈ6KUÎ`A\u0099Ä\u009eG½\u0000T}Núdw\"ô\tqûîýkÔè¼e\u008fãS`{ÝZZ\u0002×\rTáÑÅNþË½H\u009cÆmCAÀH=\u0017º\u00137þ´Í1È®±+\u0086©u\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014¦\u0091µ\u000e\u0084\u008cu\tI\u00860\u0003p\u0080,ýÆzü÷ªt\u0081ñ\u0083ouìLi$æ\u0007c+àó]ÒÚ\u009aW\u0085Ô\u0099R}ÏvL%É\u0014FåÃù@À½\u008f:\u008b¸v5u²@/9¬\u001e)ý\u0000T}Núpw+ô\u0004qçîûk×è¤e\u008fãE`}ÝLZ;×\u001aTïÑÔNÃ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0096\u0091\u0088\u000e²\u008cu\tF\u0086!\u00039\u0080\u0019ýæzÉ÷\u0087t\u0083ñ\u008eo}ìXi!æ\u0016c\u0005\u0000T}Núpw+ô\u0004qçîûk×è¤e\u008fãE`}ÝLZ;×\u001aTïÑÔNÃË\u0096H\u008fÆ{CGVv+`¬L!u¢\u001f'î¸ý=Æ¾¡3\u009eµ\u007f6h\u008bH\fi\u0081\n\u0002÷\u0087Þ\u0018\u0081\u009d®\u001e\u008b\u0090x\u0015Y\u0096Hk'ì\u0016aûâÚg\u0085ø¬}\u0084ÿmpZõ#v&Ë\u0015LâÁ\u0093BµÇ¨X\u0090Ú`_\u0011Ð\u0005U\u001fÖ)«â,Õ¡¶\"\u0092§\u008e9uº^?\u001c°\u00145\u001d¶ê\u000bÓ\u008c¶\u0001\u0085\u0082\u0092=ö@ìÇÒJ\u0089É¦LEÓYVuÕ\u0006X-Þâ]Õàèg\u0095ê\u00adiPìCs{ö\u0002u%ûÜ~éýê\u0000\u008d\u0093xîniBä{g\u0011âà}óøÈ{¯ö\u0090pqófNFÉgD\u0004ÇùBÐÝ\u008fX Û\u0085UvÐWSF®))\u0018¤õ'Ô¢\u008b=¢¸\u008a:cµT0-³(\u000e\u001b\u0089ì\u0004\u009d\u0087½\u0002®\u009d\u009f\u001fn\u009aR\u0015+\u0090k\u00137nÝéód¸ç\u0097b\u0084üh\u007fTú'u\u001cð#säÎÙI´Ä\u009cG\u0091ÁB\\Jß#Z\u0014ÕíPèÓÛ.¬ÄA¹[>`³+0\rµÓ*æ¯Ô,«¡\u0093'~¤j\u0019I\u009e\u000e\u0013\u0017\u0090õ\u0015ÚF\u0084;\u009e¼·1î²Ô73¨?-\u000e®A#^\u0000T}Núvw/ô\u0006qìîùkÄè\u0091e\u008e\u0000T}Núuw*ô+qíîòkÐè¹e\u008d\u0000N}{ú@w'ô\u001eqçîÊkßè´e\u008fãk`JÝKZ\u0004×\u0005TãÑ×\nçwñðÝ}äþ\u008e{\u007fälaWâ0o\u000féîjù×ÙPøÝ\u009b^fÛOD\u0010Á?B\u001aÌéIÈÊÙ7¶°\u0087=j¾K;\u0014¤?!\u0019£ú,Ç©ê*¨\u0097\u0099\u0010n\u009dI\u001e)\u009bv\u0004\u001c\u0086õ\u0003Ú\u008c©\t¬\u008a\u0099÷`pAý&~\u0001û\u0011e¾æäc\u00adì\u0092i\u0091êdWQÐ\u0018]\tÞ\u001eXùÅÙF\u009cÃ\u0091LRÉwJU·=\u0000S}Iúgw;ô\u001aqäîýkÕèµe¼ãm`{ÝO!\u0084\\\u0092Û¾V\u0087ÕíP\u001cÏ\u000fJ4ÉSDlÂ\u008dA\u009aüº{\u009böøu\u0005ð,osê\\iyç\u008ab«áº\u001cÕ\u009bä\u0016\t\u0095(\u0010w\u008f\\\nz\u0088\u0099\u0007¤\u0082\u0089\u0001Ë¼ú;\r¶*5J°\u0015/c\u00ad\u0092(£§Ç\"Ü¡íÜ\u0003[\"ÖDUpÐ3N Í\u009aHüÇðBéÁ\u0017|6ûNvfõOs\u0096î°mÜÚV§j C\u00ad-.\f«ä4ü±å2¼¿\u008a9v\u0011]lKëgf^å4`ÅÿÖzíù\u008atµòTqCÌcKBÆ!EÜÀõ_ªÚ\u0085Y ×SRrÑc,\f«=&Ð¥ñ ®¿\u0085:£¸@7}²P1\u0012\u008c#\u000bÔ\u0086ó\u0005\u0093\u0080Ì\u001fº\u009dK\u0018z\u0097\u001e\u0012\u0005\u00914ìÚkûæ\u009de©àê~yýex\u0004÷:r#ñËLëË¢F³Å¥CQ\u008e\u008có\u0096t¹ùôzÙÿ9`&å\u001bf[ëPm£îµS\u0092ÔÿYÖÚ\u000f_\u0016À\u0000E|²yÏoHCÅzF\u0010Ãá\\òÙÉZ®×\u0091QpÒgoGèfe\u0005æøcÑü\u008ey¡ú\u0084twñVrG\u008f(\b\u0019\u0085ô\u0006Õ\u0083\u008a\u001c¡\u0099\u0087\u001bd\u0094Y\u0011t\u00926/\u0007¨ð%×¦·#è¼\u009e>o»^4:±!2\u0010OþÈßE¹Æ\u008dCÎÝ]^gÛ\u0000T\u001dÑ\bRèïÏh¢åªf\u0081àz}\\þ#{\u000eôÿqÖòÇ\u000f±\u0088\u0085±\u001eÌ\u0004K3ÆqENÀ¼_¿Ú¬YèÔÏR8Ñ=l\u0016ë}fT\u0000T}Núuw*ô%qãîòk×è·e\u008fãv`XÝYZ1×\u0018TéÑÒNÃë\u009f\u0096 \u0011½\u009cõ\u001fÔ\u009a\n\u0005+\u0080\r\u0003y\u008ep\bµ\u008b·6\u0088±à<Ý¿9:\u001a¥) k£^-·¨\u009b+\u0087ÖúQçÜ9_\nÚ\f0ÙMÃÊøG§Ä¦A`Þ\u007f[HØ)U\u0006ÓçPç\u0000T}Núyw'ô\fqæîðkÓè\u0080e\u008bãc`{ÝyZ1×\u0018TïÑÖNÓË H\u0097\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u00805ýûzÈ÷¢t\u008cñ\u009foDìOi/æ\u0007c=àõ]ÄÚ£W\u0092Ô\u0097RlÏKðÁ\u008dÛ\n÷\u0087²\u0004\u0099\u0081r\u001ef\u009bp\u0018&\u0095\r\u0013þ\u0090ç-Áª\u0090'\u009c¤q!e¾N;&¸\u001e6Ü³Ô0ÝÍªJ\u0093ÇvDEÁR\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014 \u0091½\u000e\u0085\u008cu\t\u0004\u0086\u0010\u0003\n\u0080.ýûzÈ÷£t\u008fñ©owì\\i'æ\u000ec\u0010àÁ]ÕÚ¨W´Ô\u009fR\u007fÏWL\rÉ\u0005FôÃó@Â½§:\u009c¸{ãð\u009eê\u0019À\u0094\u0088\u0017©\u0092w\rV\u0088p\u000b\u0004\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¯+\u009b©h&A£% .\u009dZ\u001aÝ\u0097û\u0014\u0095\u0091¹\u000e\u0094\u008cF\tC\u0086!\u0003)\u0000T}Núgw:ô\tqìîøk×è¢e\u008eãE`}ÝLZ;×\u001aTïÑÔNÃ>5C#Ä\u000fI6Ê\\O\u00adÐ¾U\u0085Öâ[ÝÝ<^+ã\u000bd*éIj´ï\u009dpÂõívÈø;}\u001aþ\u000b\u0003d\u0084U\t¸\u008a\u0099\u000fÆ\u0090ï\u0015À\u0097;\u0018\u0000\u009db\u001ei£P$ö©\u009f*÷¯þ0É²07\u0015¸f=q¾\u0000Ã\u0090D®ÉÃJÂÏÍQ,Ò\u001cW\u007fØF]NÞ\u0081c\u0085äèiÛêÞl'ñ\u0010rc/\u000fR\u0015Õ<XaÛR^·Á£D\u008cÇùJÕÌ\u001bO ò\u000fuløP{¼þ\u008fa\u0084äÎgÖé'l\u0010ï\u0011\u0012d\u0095_\u0018¨\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0096©m&V£4 ?\u009d\u0006\u001a \u0097É\u0014¡\u0091¨\u000e\u009f\u008cf\tC\u00860\u0003'\u0080VýÆzø÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÒ]ÕÚ¦W\u0081Ô\u0099RyÏFL)É'FãÃî@Ý½¸:\u0081¸v5e\u0000T}Núgw:ô\tqìîøk×è¢e\u008eãH`\u007fÝVZ6×\u001fTåÑÁNÊË±H¯ÆkCVÀU= º\u00197þ´Ý\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0096©m&V£4 ?\u009d\u0006\u001a \u0097É\u0014¡\u0091¨\u000e\u009f\u008cf\tC\u00860\u0003'\u0080VýÆzø÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÚ]ÑÚ¤W\u0080Ô\u008dR{ÏSL<É\u0003FÁÃù@À½§:\u009e¸k5h²O\u0000T}Núgw:ô\tqìîøk×è¢e\u008eãK`lÝQZ7×\u0002TòÑÁNÎË½H\u0081ÆfCcÀ_=\"º\u00197ü´Í1Ê®¡J\u00957\u0083°¯=\u0096¾ü;\r¤\u001e!%¢B/}©\u009c*\u008b\u0097«\u0010\u008a\u009dé\u001e\u0014\u009b=\u0004b\u0081M\u0002h\u008c\u009b\tº\u008a«wÄðõ}\u0018þ9{fäOa`ã\u009bl éÂjÉ×ðPVÝ?^WÛ^DiÆ\u0090CµÌÆIÑÊ ·00\u000e½c>b»m%\u008c¦¼#ß¬æ)îª/\u00174\u0090U\u001dw\u009ef\u0018\u009a\u0085¥\u0006Î\u0083ù\f\u0019\u0089\u0002\n\u0003÷[pjò\u009d\u007f\u009cø©eÒæå\u0000T}Núgw:ô\tqìîøk×è¢e\u008eãT`qÝJZ&×\u001eTçÑÉNÎË\u0095H\u008dÆ|CKÀJ=?º\u00047ó\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0096©m&V£4 ?\u009d\u0006\u001a \u0097É\u0014¡\u0091¨\u000e\u009f\u008cf\tC\u00860\u0003'\u0080VýÆzø÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÆ]ßÚ¸W\u0090Ô\u008cRyÏ[L8É'FãÃî@Ý½¸:\u0081¸v5e\u0000G}\u007fúZw+ô\u001aqãîèkÓè\u0080e\u0098ãk`fÝAZ\u0013×\u000fTòÑÉNÌË½H\u009aÆqd]\u0019K\u009eg\u0013^\u00904\u0015Å\u008aÖ\u000fí\u008c\u008a\u0001µ\u0087T\u0004C¹c>B³\"0Ùµð*ã¯\u0086,µ¢\u0018'}¤aY\u001cÞ'SÂÐóUôÊ\u009fOâÍuB}Ç\u0010D\u0001ù8~Ñóâp\u0099õ²jºèAmlâ\u0003g!ä%\u0099Ø\u001eû\u0093\u008e\u0010·\u0095°\u000bSÏ\u0019²$5\u000b¸f;}¾\u0089!µ¤\u0088'óªÖ,'¯ \u0012\u000bùÝ\u0084Ë\u0003ç\u008eÞ\r´\u0088E\u0017V\u0092m\u0011\n\u009c5\u001aÔ\u0099Ã$ã£Â.¡\u00ad\\(u·*2\u0005± ?Óºò9ãÄ\u008cC½ÎPMqÈ.W\u0015Ò8PÇßúZÐÙ\u0085d©ãDn\u007fí\nh\u000b÷<u×ðº\u007f©ú\u0094y³\u0004N\u0083M\u000e9\u008d=\b0\u0096Ã\u0015æ\u0090\u009f\u001f¨\u009a»\u0000S}núAw,ô7qÑîõkØè·e\u0086ãa`JÝYZ!×\u0007TÙÑáNÙË H\u0087Æ~CKÀH=/\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®«+\u0086©y&D£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086\u0017\u0003*\u0080\rýðzó÷\u0095t\u0089ñ\u0094osìBi-æ6c\u001dàå]ÛÚ\u0095W¥Ô\u009dRlÏ[L:É\u000fFôÃã\u0000S}núAw,ô7qÑîõkØè·e\u0086ãa`JÝYZ!×\u0007TÙÑáNÙË H\u0087Æ~CKÀH=/º/7Þ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®«+\u0086©y&D£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086\u0017\u0003*\u0080\rýðzó÷\u0095t\u0089ñ\u0094osìBi-æ6c\u001dàå]ÛÚ\u0095W¥Ô\u009dRlÏ[L:É\u000fFôÃã@ë½\u009a\u0087\u000eú3}\u001cðqsjö\u008ciµì\u008aoãâÓd8ç1Z\u0001ÝPPpÓ¸V\u0089É\u008eLÿÏÚA!Ä\u0006\b.u8ò\u0014\u007f-üGy¶æ¥c\u009eàùmÆë'h0Õ\u0010R1ßR\\¯Ù\u0086FÙÃö@ÓÎ K\u0001È\u00105\u007f²N?£¼\u00829Ý¦æ#Ë¡4.\t«#(v\u0095Z\u0012·\u009f\u008c\u001cù\u0099ø\u0006Ï\u0084$\u0001I\u008eZ\u000bg\u0088@õ½r¾ÿØ|ÙùÖg7ä\u0007adî]kUè\u0084U¼Òä_ÝÜÚZ#Ç\u0016DuÁR\u0000S}núAw,ô7qÑîèk×è¾e\u008eãe`lÝ\\Z\r×-TåÑÔNÓË¢H\u0087Æ|C[Àc=\u0002\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®«+\u0086©y&D£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086\u0017\u0003*\u0080\rýðzó÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÉ]ñÚ©W\u0090Ô\u0097RnÏ[L8É\u001fFßÃÎªÚ×çPÈÝ¥^¾ÛXDaÁ^B7Ï\u0007IìÊåwÕð\u0084}©þn{GäWa.â\u0004làéÛjÐ\u0097\u0080\u0010¸\u009d`\u001eY\u009b^\u0004'\u0081\u0012\u0003ñ\u008cÖ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®«+\u0086©y&D£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086\u0017\u0003*\u0080\rýðzó÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÉ]üÚ«W\u008aÔ\u009aRkÏQL-É\u0016FåÃÅ@õ½\u00ad:\u009c¸k5j²_/$¬\u0013äÄ\u0099ù\u001eÖ\u0093»\u0010 \u0095F\n\u007f\u008f@\f)\u0081\u0019\u0007ò\u0084û9Ë¾\u009a3«°~5EªY/1¬\u0018\"ö§Á$ôÙ\u0080^\u0084ÓiPZÕ_J&Ï\u0011Mâ\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®«+\u0086©y&D£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086\u0017\u0003*\u0080\rýðzó÷\u0095t\u0094ñ\u009bozìJi)æ\u0010c\u0018àÉ]àÚ¥W\u0096Ô\u008aRjÏSL%É\u0012FßÃÛ@×½º:\u0081¸t5u²B/)\u0000P}vúAw)ô\u0001qì\u0000T}Núvw/ô\u001bqçîÊkßè´e\u008fãk`_Ý[Z&×\u0005TðÑÉNÎË\u00adH\u00adÆgCPÀYf>\u001b(\u009c\u0004\u0011=\u0092W\u0017¦\u0088µ\r\u008e\u008eé\u0003Ö\u00857\u0006 »\u0000<!±B2¿·\u0096(É\u00adæ.Ã 0%\u0011¦\u0000[oÜ^Q³Ò\u0092WÍÈæMÀÏ#@\u001eÅ3FfûJ|§ñ\u009cré÷èhßê4oYàMeWæg\u009b®\u001c\u0082\u0091þ\u0012ë\u0097Î\t-\u008a\u0016\u000fz\u0080~\u0005B\u0086¿;\u0084¼á1Ð²×4<?ØBÂÅèH®Ë\u0085NwÑqTX×0Z\u0003Üß_÷âÖe\u008eè\u0081kmîIqwô;w\u0016ùí|ØÿÙ\u0002®\u0085\u0085\bE\u008bG\u000e@\u00911\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®»+\u009d©~&C£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086&\u0003?\u0080\u000bý÷z\u0082÷\u0092t´ñªoxìOi1æ\u0003c\u001eàú]ÕÚ\u009dW\u0081Ô\u009cRHÏSL+É\u0003FÁÃù@À½§:\u009e¸k5h²O\u0000T}Núbw'ô\fqçîókáèµe\u0088ãT`\u007fÝ_Z7×-TåÑÔNÓË¢H\u0087Æ|C[À\u007f=9º\u00027ïñÐ\u008cÆ\u000bê\u0086Ó\u0005¹\u0080H\u001f[\u009a`\u0019\u0007\u00948\u0012Ù\u0091Î,î«Ï&¬¥Q x¿':\b¹-7Þ²ÿ1îÌ\u0081K°Æ]E|À#_\bÚ.XÍ×ðRÝÑ\u0088l¤ëIfrå\u0007`\u0006ÿ1}Úø·w\u0095ò\u008cq¸\fD\u008b1\u0006!\u0085\u0007\u0000\u001f\u009eÎ\u001dù\u0098\u009e\u0017¾\u0092\u0098\u0011@¬a+)¦6%*£Î>À½\u009c8¡·Z2_±nL\tË\"\u0000T}Núcw+ô\nqÒîýkÑèµe«ãg`jÝQZ$×\u0005TòÑÙNùË»H\u009cÆm\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®»+\u009d©~&C£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086&\u0003?\u0080\u000bý÷z\u0082÷\u0092t´ñ\u00adoqìLi\u0018æ\u0003c\u001bàó]ñÚ©W\u0090Ô\u0097RnÏ[L8É\u001f\u009f\u0092â\u0088e¶èíkÂî!q=ô\u0011wbúI|\u0083ÿ»B\u008aÅýHÜË)N\u0012Ñ\u0005TQ×GY¼Ü\u0081Ä\u0000¹\u0016>:³\u00030iµ\u0098*\u008b¯°,×¡è'\t¤\u001e\u0019>\u009e\u001f\u0013|\u0090\u0081\u0015¨\u008a÷\u000fØ\u008cý\u0002\u000e\u0087/\u0004>ùQ~`ó\u008dp¬õójØïþm\u001dâ g\räXYtÞ\u0099S¢Ð×UÖÊáH\nÍgBEÇ\\Dh9\u0094¾á3ñ°×5Ý«\u0012(!\u00adN\"f§~$\u0081\u0099¶\u001eè\u0093ä\u0010é\u0096\u0012\u000b'\u0088F\rq\u0082\u009aÞ'£=$\u0015©X*l¯\u00900\u009dµ¡6õ»ð=\u0013¾\b\u0003$\u0084`\t|\u008a\u0081\u000fº\u0090¿\u0015Î\u0096é\u0018\u0002\u009d\u0012\u001e ãWdfÏ¶² 5\u008c¸µ;ß¾.!=¤\u0006'aª^,¿¯¨\u0012\u0088\u0095©\u0018Ê\u009b7\u001e\u001e\u0081A\u0004n\u0087K\t¸\u008c\u0099\u000f\u0088òçuÖø;{\u001aþEanäHf«é\u0096l»ïîRÂÕ/X\u0014Ûa^`ÁWC¼ÆÑIóÌêOÞ2\"µW8G»a>} ¤#\u008c¦ü)Å¬Í/\u0015\u0092\f\u0015{\u0098T\u001bD\u009d\u008c\u0000\u0084\u0083í\u0006Ú\u0089#\f&\u008f\u0015rb\u0000T}Núrw;ô\u0004qîîÏkÕè¢e\u008fãa`pÝnZ;×\bTãÑÏNûË·H\u009aÆaCTÀU=\"º\t7É´Ë1Ì®½\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®»+\u009d©~&C£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086&\u0003?\u0080\u000bý÷z\u0082÷\u0092t´ñ¼oaìBi$æ1c\u001fàä]ÕÚ¯W\u008aÔ¨RqÏVL)É\tFÁÃù@À½§:\u009e¸k5h²OHv5l²[?\u0005¼.9Ä¦Ò#ñ ¢-©«A(Y\u0095[\u0012\u0013\u009f:\u001cÍ\u0099ô\u0006ñ\u0083\u0082\u0000µ\u008ei\u000bo\u0088lu\u0011\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®»+\u009d©~&C£n ;\u009d\u0017\u001aú\u0097Á\u0014´\u0091µ\u000e\u0082\u008ci\t\u0004\u0086&\u0003?\u0080\u000bý÷z\u0082÷\u0092t´ñ·o}ìJi,æ\u000ec\u0019àÆ]ÑÚ\u00adW\u0081Ô¿R{ÏFL%É\u0010FéÃî@Í\u0000T}Núbw'ô\fqçîókåè³e\u0098ãk`rÝTZ\u0005×\tTäÑðNÛË³H\u008bÆICAÀH=?º\u00067ã´Ð1Ç®\u009b+\u009d©~&C×\u008dª\u009b-· \u008e#ä¦\u00159\u0006¼=?Z²e4\u0084·\u0093\n³\u008d\u0092\u0000ñ\u0083\f\u0006%\u0099z\u001cU\u009fp\u0011\u0083\u0094¢\u0017³êÜmíà\u0000c!æ~yUüs~\u0090ñ\u00adt\u0080÷ÕJùÍ\u0014@/ÃZF[Ùl[\u0087ÞêQÈÔÑWå*\u0019\u00adl |£Z&B¸\u0093;¤¾Ã1ã´Á7\u001b\u008a,\rK\u0080f\u0003|\u0085¡\u0018¹\u009bÀ\u001eØ\u0091\u000f\u0014\u0013\u0097?jaíeo\u0098â\u009be®ø×{ðþ\u00137øJÓÍò@\u0081Ã¬FOÙu\\zÕç¨ì/Ä¢¸!»¤y;B¾r=\u0013°86ÝµÌ\bý#\u001f^\u0014Ù<TH×IR¹Í¶H\u008bËìFÑÀ\"C%þ\u001ey|ôOw\u0088ò\u008bÿi\u0082b\u0005J\u0088%\u000b4\u008eÌ\u0011Ä\u0094ý\u0017\u008d\u009a¶\u001cY\u009ff\"e\u0093Vî]iuä\u0001g\u0000âð}ÿøÂ{¥ö\u0098pkólNWÉ5D\u0006ÇÁBÂÝõX¼Û\u009cUkÐVS[®3)\u0002¤å'Í¢Ö=\u0092¸\u009d:yµT0#³2\u000e\u0017\u0089ú\u0007CzHý`p\u000fó\u001evæéîl×ï§b\u009cäsgLÚO]\bÐ\u0011SáÖÖIÛÌ¦O\u009eÁoDXÇ@:+½/0ð³Ä6Ù©®,\u008f®z!G|\u0015\u0001\u001e\u00866\u000bY\u0088H\r°\u0092¸\u0017\u0081\u0094ñ\u0019æ\u009f5\u001c>¡\u0010\u0000B}{úZw ô\rqðîÙkÎè e\u0098ãa`mÝKZ\u0004×\u0005TãÑ×ýs\u0080e\u0007I\u008ap\t\u001a\u008cë\u0013ø\u0096Ã\u0015¤\u0098\u009b\u001ez\u009dm M§l*\u000f©ò,Û³\u00846«µ\u008e;}¾\\=MÀ\"G\u0013ÊþIßÌ\u0080S«Ö\u008dTnÛS^~Ý(`\u0005çðjÖé·l¾ó\u0083qxôJ{&þ+}\u001b\u0000ñ\u0087\u0092\n\u0094\u0089\u0091\f\u0084\u0092j\u0011[\u0094*\u001b7\u009e\u0014\u001dö Ò'¿ª\u0087)\u009d¯^2K±94\u0001ã\u0083\u009e¶\u0019\u008d\u0094ê\u0017Ó\u0092*\r\u0014\u0088\u0003\u000bm\u0086U\u0000¬\u0083 >\u0086¹É4È·.2\u001aíO\u0090Y\u0017u\u009aL\u0019&\u009c×\u0003Ä\u0086ÿ\u0005\u0098\u0088§\u000eF\u008dQ0q·P:3¹Î<ç£¸&\u0097¥²+A®`-qÐ\u001eW/ÚÂYãÜ¼C\u0097Æ±DRËoNBÍ\u0018p9÷Özíù\u0098|\u0095ã¿aDävk\u001aî\u0017m'\u0010Í\u0097®\u001a¤\u0099\u00ad\u001c¢\u0082Q\u0001t\u0084\u0001\u000b\u000b\u008e(\rÊ°î7\u0083º»9¡¿b\"w¡\u0005$=H!5\u0018²9?C¼n9\u0093¦º#\u00ad Ã-û«\u0002(\u000e\u0095(\u0012g\u009ff\u001c\u0081\u0099¦\u0006¶\u0083á\u0000ä\u008e\u000e\u000b6 p]fÚJWsÔ\u0019QèÎûKÀÈ§E\u0098Ãy@nýNzo÷\ftññØn\u0087ë¨h\u008dæ~c_àN\u001d!\u009a\u0010\u0017ý\u0094Ü\u0011\u0083\u008e¨\u000b\u008e\u0089m\u0006P\u0083}\u0000+½\u0006:ó·Õ4´±½.\u0080¬{)I¦%#( \u0018ÝòZ\u0091×\u0097T\u0092Ñ\u0087OiÌXI)Æ4C\u0017Àõ}Ñú¼w\u0084ô\u009er]ïHl;é\u0010füãß`Î\u009d¸\u001a\u008c\u0000P}[úsw\fô\tqìîòkÓè¢e«ã`\u0000P}[úsw\fô\tqìîòkÓè¢e«ã``RÝWZ3×\bTÊÑÉNÉË H\u008bÆfCGÀNk\u0015\u0016\u001e\u00916\u001cI\u009fL\u001a©\u0085·\u0000\u0096\u0083ç\u000eî\u0088%\u000b\u0012¶\u00131c¼L?±º\u0084%\u009c å#Â\u00ad\"(\t«5VzÑF\\»ß\u0084Z\u0095Åø@Å\u0081¶ü½{\u0095öêuïð\no\u0014ê5iDäMb\u0086á¯\\¬ÛÕVúÕ\u0010P#Ï.J~ÉaG\u009dÂ°A¿¼Þ;ó¶\u001e\u0000P}[úsw\fô\tqìîòkÓè¢e¸ãa`oÝMZ7×\u001fTò-¿P´×\u009cZãÙæ\\\u0003Ã\u001dF<ÅMHVÎ\u0082M\u008bð²\n!w\u0016ð\"}Gþd{\u008cä\u009ca\u009aâÛoûé\u0004j\t×<PTÝ}^\u008aÛªD±ÁòBêÌ\u0001I+Ê;7R°v=\u0084Ô(©2.\f£[ g¥\u0092:\u0089¿¡<É±Ò7\u0011´\u0003\t(\u008eA\u0003w\u0080»\u0005¾\u009aµ\u001fÜ\u009cà\u0012\u0015\u0097=\u00144\u009a\u0013ç>`\u0002í\u007fnoë¦t·ñ\u009drðÿÝy\u0003ú:G\u001eÀ|M\\Î³K³Ô\u0096QôÒÜ²HÏqHPÅ*F\u0007Ãú\\ÓÙÄZª×\u0092QkÒgoAè\u001ae\u0007æïcÁüÅy®ú²tkñMrA\u0000B}{úWw%ô\u001dqòîÊkßèµe\u009dÚK§a \\\u00ad).\u0005«É4ô±Ñ2·¿\u00869\u007fºT\u0007^\u00805\r\u0011\u008eý\u000bÆ\u0094ß\u0011±\u0092\u0082\u001cs\u0000E}búDw<ô\rqñîïkàè¹e\u008eãa`qÝnZ;×\tTñYw$|£T.*\u00ad#(Ì·Þ2ÿ±\u0083<\u008fºJ9]\u0084{\u0003\u001c\u008e%\rÆ\u0004\u0087y¸þ³sëðÚu-ê,o\u0019ìbaU\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0083\u0091¸\u000e·\u008cs\t^\u0086-\u0003(\u0080\u0011ýæzÕ\u009e\u0003ã\u0019d\"éijOï\u009ap»õ\u0084véûü}7þ\bC\fÄqIRÊ§O\u009eÐ\u0099Uú\u0000c}uúYw`ô\nqûîèkÓè´e\u008bãj`}Ý]Z|×\u001fTâÑËN\u0094Ë»H\u009eÆmCLÀ]=2º\u00037î´Ï1\u0090®¹+\u0091©x&O£6 3\u009d\u0000\u001a÷\u0097\u0086\u0014\u0096\u0091\u0088\u000e·\u008c`\tZ\u0086\u000b\u0003.\u0080\u001dýüzí÷¢t¡ñ\u0099o`ìGi>æ\u000bc\bàï\u008a\u0084÷\u009ep¥ýú~ùû1d8á\u000fbvïSi ê·\u008dôðâwÎú÷y\u009dülc\u007fæDe#è\u001cnýíêPÊ×ëZ\u0088Ùu\\\\Ã\u0003F,Å\tKúÎÛMÊ°¥7\u0094ºy9X¼\u0007#.¦\u0006$ï«Ø.¡\u00ad¤\u0010\u0097\u0097`\u001a\u0011\u0099\u0001\u001c\u001f\u0083 \u0001ã\u0084ü\u000b°\u008e½\r\u0086ps÷Rz%ù\u000e\u009c!á9f\u0006ëIhJí\u0087rµ÷\u009etðùÅ\u007f%ü\u0019A\u000eÆdKcÈ¤\u0000g}\u007fú@w\u000fô\fqÁîókØè¶e\u0083ãc`ZÝYZ&×\r]\u0007 \u001f§ *z©\\,«³\u00926¥µÕ8ø¾\u0010=?\u0080<\u0007{\u008aa\t\u0081\u008c\u0096\u0013³\u0096Ñ\u0015ù\u009b!\u001e&8\u000fE\u0017Â(OkÌeI\u008eÖ\u009dS¿Ðý]úÛ\u0018X\u0004å1bsïjl\u0088é§Xô%ì¢Ó/\u008f¬\u009e)f¶n3W°'=8»ú8â\u0085Þ\u0002¯\u008f\u008b\u0000g}\u007fú@w\u001cô\rqõîýkÄè´e¤ãe`sÝ]\u0000s}\u007fú@w\u000fô\fqËîòkÂèµe\u0098ãe`}ÝLZ;×\u0003TèÑìNÓË§H\u009aÆmCLÀY=$\u0000s}\u007fú@w\u000bô\u0010qòîîkÓè£e\u0099ãM`pÝLZ7×\u001eTçÑÃNÎË½H\u0081ÆfCnÀU=%º\u00047ï´Ê1Û®ª\u0000g}\u007fú@w\fô\tqìîòkÓè¢e¼ãm`{ÝO".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 5671);
        f1 = cArr;
        f3 = -5485097655411311334L;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m5(PAGRewardItem pAGRewardItem) {
        int i = f2 + 59;
        f0 = i % 128;
        int i2 = i % 2;
        String strM17 = m17(pAGRewardItem);
        int i3 = f2 + 107;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return strM17;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ View m9(PAGBannerAd pAGBannerAd) {
        int i = f2 + 43;
        f0 = i % 128;
        int i2 = i % 2;
        View viewM2 = m2(pAGBannerAd);
        int i3 = f2 + 69;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return viewM2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m12(TTAdConfig tTAdConfig) {
        int i = f2 + 55;
        f0 = i % 128;
        if (i % 2 != 0) {
            m10(tTAdConfig);
            throw null;
        }
        String strM10 = m10(tTAdConfig);
        int i2 = f0 + 103;
        f2 = i2 % 128;
        int i3 = i2 % 2;
        return strM10;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ int m13(PAGRewardItem pAGRewardItem) {
        int i = f2 + 89;
        f0 = i % 128;
        if ((i % 2 != 0 ? 'a' : (char) 29) != 'a') {
            return m8(pAGRewardItem);
        }
        m8(pAGRewardItem);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m21() {
        int i = f0 + 71;
        f2 = i % 128;
        try {
            if ((i % 2 == 0 ? '4' : 'S') == '4') {
                TTAdSdk.getAdManager().getSDKVersion();
                throw null;
            }
            String sDKVersion = TTAdSdk.getAdManager().getSDKVersion();
            int i2 = f2 + 3;
            f0 = i2 % 128;
            int i3 = i2 % 2;
            return sDKVersion;
        } catch (Throwable unused) {
            try {
                return PAGSdk.getSDKVersion();
            } catch (Throwable unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ int m0() {
        int i = f2 + 35;
        f0 = i % 128;
        int i2 = i % 2;
        int iM1 = m1();
        int i3 = f0 + 15;
        f2 = i3 % 128;
        if ((i3 % 2 == 0 ? 'K' : (char) 7) != 'K') {
            return iM1;
        }
        int i4 = 93 / 0;
        return iM1;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int m1() {
        int i = f0 + 103;
        f2 = i % 128;
        int i2 = i % 2;
        int i3 = R.id.tt_insert_ad_img;
        int i4 = f0 + 63;
        f2 = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m7(BannerExpressView bannerExpressView, PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        int i = f0 + 15;
        f2 = i % 128;
        boolean z = i % 2 != 0;
        m11(bannerExpressView, pAGBannerAdWrapperListener);
        if (z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m14(TTAdConfig tTAdConfig) {
        int i = f0 + 107;
        f2 = i % 128;
        boolean z = i % 2 == 0;
        String strM4 = m4(tTAdConfig);
        if (z) {
            int i2 = 32 / 0;
        }
        return strM4;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m19() {
        HashMap map = new HashMap();
        map.put(m3(TextUtils.getTrimmedLength("") + 16, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 5506, (char) (40007 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m26(List<Object> list, ch chVar) {
                return bm.m14((TTAdConfig) list.get(0));
            }
        });
        map.put(m3(14 - TextUtils.lastIndexOf("", '0'), (ViewConfiguration.getJumpTapTimeout() >> 16) + 5523, (char) (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m22(List<Object> list, ch chVar) {
                return bm.m12((TTAdConfig) list.get(0));
            }
        });
        map.put(m3(22 - (Process.myTid() >> 22), MotionEvent.axisFromString("") + 5539, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23903)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m23(List<Object> list, ch chVar) {
                return Integer.valueOf(bm.m0());
            }
        });
        map.put(m3((Process.myPid() >> 22) + 17, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 5559, (char) (14439 - Process.getGidForName(""))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m25(List<Object> list, ch chVar) {
                return bm.m15((PangleAd) list.get(0));
            }
        });
        map.put(m3(15 - TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 5576, (char) (Color.argb(0, 0, 0, 0) + 22675)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m24(List<Object> list, ch chVar) {
                return Integer.valueOf(bm.m13((PAGRewardItem) list.get(0)));
            }
        });
        map.put(m3(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 14, 5593 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getEdgeSlop() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m29(List<Object> list, ch chVar) {
                return bm.m5((PAGRewardItem) list.get(0));
            }
        });
        map.put(m3((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, 5604 - ImageFormat.getBitsPerPixel(0), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m27(List<Object> list, ch chVar) {
                bm.m16((PAGBannerAd) list.get(0), (PAGBannerAdInteractionListener) list.get(1));
                return null;
            }
        });
        map.put(m3(30 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), Process.getGidForName("") + 5630, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m28(List<Object> list, ch chVar) {
                bm.m7((BannerExpressView) list.get(0), (PAGBannerAdWrapperListener) list.get(1));
                return null;
            }
        });
        map.put(m3(13 - (ViewConfiguration.getJumpTapTimeout() >> 16), View.getDefaultSize(0, 0) + 5658, (char) View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bm.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m30(List<Object> list, ch chVar) {
                return bm.m9((PAGBannerAd) list.get(0));
            }
        });
        int i = f0 + 81;
        f2 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:282:0x0d0b */
    /* JADX WARN: Code duplicated, block: B:318:0x0ee8 */
    /* JADX WARN: Code duplicated, block: B:4:0x0024 */
    /* JADX WARN: Code duplicated, block: B:511:0x1862 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m20(String str) {
        byte b = 64;
        byte b2 = 6;
        switch (str.hashCode()) {
            case -2147482553:
                b2 = -1;
                if (!str.equals(m3(72 - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 4385, (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern())) {
                    b = b2;
                } else {
                    b = 115;
                }
                break;
            case -2084483744:
                b2 = -1;
                if (!str.equals(m3(29 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), KeyEvent.getDeadChar(0, 0) + 105, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b = b2;
                } else {
                    b = 4;
                }
                break;
            case -2084440530:
                b2 = -1;
                if (!str.equals(m3(TextUtils.indexOf("", "", 0) + 29, View.MeasureSpec.getSize(0) + 4356, (char) (ImageFormat.getBitsPerPixel(0) + 1)).intern())) {
                    b = b2;
                } else {
                    b = 114;
                }
                break;
            case -2080197861:
                b = 25;
                b2 = -1;
                if (!str.equals(m3(21 - TextUtils.getOffsetAfter("", 0), Color.red(0) + 466, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 31604)).intern())) {
                    b = b2;
                } else {
                    int i = f2 + 15;
                    f0 = i % 128;
                    if (i % 2 == 0) {
                        b = 12;
                    }
                }
                break;
            case -2073361553:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getJumpTapTimeout() >> 16) + 23, Drawable.resolveOpacity(0, 0) + 5185, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 54396)).intern())) {
                    b = b2;
                } else {
                    b = 140;
                }
                break;
            case -2006952045:
                b2 = -1;
                if (!str.equals(m3(TextUtils.getOffsetBefore("", 0) + 20, (ViewConfiguration.getPressedStateDuration() >> 16) + 2385, (char) (MotionEvent.axisFromString("") + 1)).intern())) {
                    b = b2;
                } else {
                    b = 69;
                }
                break;
            case -1935156672:
                b2 = -1;
                if (!str.equals(m3((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18, View.combineMeasuredStates(0, 0) + 2327, (char) Color.green(0)).intern())) {
                    b = b2;
                } else {
                    b = 66;
                }
                break;
            case -1912632363:
                b2 = -1;
                if (!str.equals(m3(21 - Color.blue(0), TextUtils.indexOf("", "") + 979, (char) (10110 - (ViewConfiguration.getDoubleTapTimeout() >> 16))).intern())) {
                    b = b2;
                } else {
                    b = 31;
                }
                break;
            case -1901307053:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 5, 3805 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) KeyEvent.getDeadChar(0, 0)).intern())) {
                    b = b2;
                } else {
                    b = 101;
                }
                break;
            case -1894963060:
                b2 = -1;
                if (!str.equals(m3(TextUtils.indexOf("", "", 0, 0) + 25, 545 - View.MeasureSpec.getMode(0), (char) (31094 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)))).intern())) {
                    b = b2;
                } else {
                    b = 14;
                }
                break;
            case -1894919846:
                b2 = -1;
                if (!str.equals(m3(ExpandableListView.getPackedPositionGroup(0L) + 25, ExpandableListView.getPackedPositionType(0L) + 4263, (char) (56948 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))).intern())) {
                    b = b2;
                } else {
                    b = 112;
                }
                break;
            case -1882970486:
                b2 = -1;
                if (!str.equals(m3(28 - KeyEvent.getDeadChar(0, 0), 2467 - Color.green(0), (char) (61588 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern())) {
                    b = b2;
                } else {
                    b = 71;
                }
                break;
            case -1855814164:
                b2 = -1;
                if (!str.equals(m3(TextUtils.indexOf("", "") + 71, 2724 - MotionEvent.axisFromString(""), (char) TextUtils.getOffsetAfter("", 0)).intern())) {
                    b = b2;
                } else {
                    b = 78;
                }
                break;
            case -1836618638:
                b2 = -1;
                if (!str.equals(m3(10 - (ViewConfiguration.getEdgeSlop() >> 16), 5315 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 1222)).intern())) {
                    b = b2;
                } else {
                    b = 147;
                }
                break;
            case -1812280864:
                b2 = -1;
                if (!str.equals(m3(MotionEvent.axisFromString("") + 29, ExpandableListView.getPackedPositionType(0L) + 1233, (char) (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b = b2;
                } else {
                    b = 37;
                }
                break;
            case -1751610425:
                b2 = -1;
                if (!str.equals(m3(73 - TextUtils.lastIndexOf("", '0', 0, 0), 2924 - KeyEvent.getDeadChar(0, 0), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19190)).intern())) {
                    b = b2;
                } else {
                    b = 82;
                }
                break;
            case -1710811530:
                b2 = -1;
                if (!str.equals(m3(Color.red(0) + 62, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2405, (char) (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b = b2;
                } else {
                    b = 70;
                }
                break;
            case -1638377655:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getWindowTouchSlop() >> 8) + 68, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3351, (char) Color.argb(0, 0, 0, 0)).intern())) {
                    b = b2;
                } else {
                    b = 92;
                }
                break;
            case -1563756446:
                b2 = -1;
                if (!str.equals(m3(29 - Gravity.getAbsoluteGravity(0, 0), 2895 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) Color.blue(0)).intern())) {
                    b = b2;
                } else {
                    b = 81;
                }
                break;
            case -1555384436:
                b2 = -1;
                if (!str.equals(m3(View.MeasureSpec.getSize(0) + 18, TextUtils.getOffsetBefore("", 0) + 2618, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern())) {
                    b = b2;
                } else {
                    b = 75;
                }
                break;
            case -1542093832:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 13, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 4774, (char) (31813 - (ViewConfiguration.getKeyRepeatDelay() >> 16))).intern())) {
                    b = b2;
                } else {
                    b = 126;
                }
                break;
            case -1541276185:
                b2 = -1;
                if (!str.equals(m3((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 12, Color.alpha(0) + 4693, (char) (View.MeasureSpec.getSize(0) + 65337)).intern())) {
                    b = b2;
                } else {
                    b = 123;
                }
                break;
            case -1519379164:
                b2 = -1;
                if (!str.equals(m3((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 25, 1499 - (ViewConfiguration.getScrollBarSize() >> 8), (char) View.combineMeasuredStates(0, 0)).intern())) {
                    b = b2;
                } else {
                    b = 43;
                }
                break;
            case -1502683615:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 36, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4706, (char) (37638 - (ViewConfiguration.getWindowTouchSlop() >> 8))).intern())) {
                    b = b2;
                } else {
                    b = 124;
                }
                break;
            case -1489776488:
                b2 = -1;
                if (!str.equals(m3(TextUtils.lastIndexOf("", '0', 0) + 64, (ViewConfiguration.getEdgeSlop() >> 16) + 570, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b = b2;
                } else {
                    b = 15;
                }
                break;
            case -1463580076:
                b2 = -1;
                if (!str.equals(m3(69 - View.resolveSizeAndState(0, 0, 0), 2243 - Color.red(0), (char) (45595 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                    b = b2;
                }
                break;
            case -1414407790:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 16, 1333 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b = b2;
                } else {
                    b = 39;
                }
                break;
            case -1360683101:
                b2 = -1;
                if (!str.equals(m3(TextUtils.indexOf((CharSequence) "", '0', 0) + 22, 880 - Drawable.resolveOpacity(0, 0), (char) (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    b = b2;
                } else {
                    b = 26;
                }
                break;
            case -1323162830:
                b2 = -1;
                if (!str.equals(m3((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 27, (ViewConfiguration.getEdgeSlop() >> 16) + 5159, (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 2662)).intern())) {
                    b = b2;
                } else {
                    b = 139;
                }
                break;
            case -1299821331:
                b2 = -1;
                if (!str.equals(m3((ViewConfiguration.getScrollDefaultDelay() >> 16) + 16, 5129 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern())) {
                    b = b2;
                } else {
                    b = 137;
                }
                break;
            case -1258012061:
                if (!str.equals(m3(View.MeasureSpec.getMode(0) + 36, TextUtils.lastIndexOf("", '0') + 751, (char) View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 19;
                }
                break;
            case -1207533646:
                if (!str.equals(m3((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 72, ExpandableListView.getPackedPositionType(0L) + 2823, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 80;
                }
                break;
            case -1198366225:
                if (!str.equals(m3((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 25, 18 - View.combineMeasuredStates(0, 0), (char) (ImageFormat.getBitsPerPixel(0) + 61764)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 2;
                }
                break;
            case -1179852487:
                if (!str.equals(m3(Color.argb(0, 0, 0, 0) + 66, TextUtils.getOffsetBefore("", 0) + 3529, (char) (TextUtils.lastIndexOf("", '0') + 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 96;
                }
                break;
            case -1170907271:
                if (!str.equals(m3(Process.getGidForName("") + 72, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 659, (char) (63872 - Color.argb(0, 0, 0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 17;
                }
                break;
            case -1156421119:
                if (!str.equals(m3(68 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), View.getDefaultSize(0, 0) + 2008, (char) (2692 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 58;
                }
                break;
            case -1043389578:
                if (!str.equals(m3((ViewConfiguration.getFadingEdgeLength() >> 16) + 61, 405 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (4834 - TextUtils.indexOf((CharSequence) "", '0', 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i2 = f2 + 111;
                    f0 = i2 % 128;
                    int i3 = i2 % 2;
                    b = 11;
                }
                break;
            case -1031004297:
                if (!str.equals(m3(TextUtils.indexOf("", "", 0) + 17, TextUtils.getTrimmedLength("") + 1944, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 50197)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 53;
                }
                break;
            case -1023179768:
                if (!str.equals(m3((ViewConfiguration.getEdgeSlop() >> 16) + 21, 3095 - ((Process.getThreadPriority(0) + 20) >> 6), (char) TextUtils.indexOf("", "", 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 85;
                }
                break;
            case -1011913335:
                if (!str.equals(m3((Process.myTid() >> 22) + 21, (ViewConfiguration.getEdgeSlop() >> 16) + 859, (char) TextUtils.indexOf("", "")).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 25;
                }
                break;
            case -976477695:
                if (!str.equals(m3(Color.blue(0) + 58, (ViewConfiguration.getPressedStateDuration() >> 16) + 487, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 48692)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 13;
                }
                break;
            case -952850133:
                if (!str.equals(m3(23 - (ViewConfiguration.getFadingEdgeLength() >> 16), Color.blue(0) + 5228, (char) ((ViewConfiguration.getTapTimeout() >> 16) + 45578)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 142;
                }
                break;
            case -940195592:
                if (!str.equals(m3(((Process.getThreadPriority(0) + 20) >> 6) + 31, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 200, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b2 = -1;
                }
                b = b2;
                break;
            case -937243809:
                if (!str.equals(m3(23 - ExpandableListView.getPackedPositionGroup(0L), 5051 - (Process.myPid() >> 22), (char) Color.green(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 134;
                }
                break;
            case -937176233:
                if (!str.equals(m3(25 - (ViewConfiguration.getJumpTapTimeout() >> 16), Gravity.getAbsoluteGravity(0, 0) + 901, (char) (TextUtils.lastIndexOf("", '0') + 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i4 = f0 + 121;
                    f2 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b = 27;
                    } else {
                        b = 95;
                    }
                }
                break;
            case -907411716:
                if (!str.equals(m3(65 - (ViewConfiguration.getWindowTouchSlop() >> 8), View.MeasureSpec.getSize(0) + 4198, (char) (KeyEvent.normalizeMetaState(0) + 50275)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 111;
                }
                break;
            case -903152352:
                if (!str.equals(m3(22 - TextUtils.indexOf("", ""), 3420 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 34653)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 93;
                }
                break;
            case -826443394:
                if (!(str.equals(m3(Color.blue(0) + 17, ImageFormat.getBitsPerPixel(0) + 4869, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 58317)).intern()))) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i5 = f0 + 19;
                    f2 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 129;
                }
                break;
            case -808912197:
                if (!str.equals(m3(59 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + 1001, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 32;
                }
                break;
            case -792892084:
                if (!str.equals(m3((ViewConfiguration.getPressedStateDuration() >> 16) + 49, (ViewConfiguration.getLongPressTimeout() >> 16) + 5458, (char) (TextUtils.getTrimmedLength("") + 36247)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 152;
                }
                break;
            case -780459158:
                if (!str.equals(m3(View.MeasureSpec.getMode(0) + 11, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 7, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 1;
                }
                break;
            case -778612409:
                if (str.equals(m3(63 - TextUtils.getCapsMode("", 0, 0), 2636 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (TextUtils.getOffsetAfter("", 0) + 15958)).intern()) ? false : true) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 76;
                }
                break;
            case -640236353:
                if (!str.equals(m3((KeyEvent.getMaxKeyCode() >> 16) + 64, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4884, (char) (KeyEvent.getDeadChar(0, 0) + 60716)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i7 = f0 + 27;
                    f2 = i7 % 128;
                    b = i7 % 2 != 0 ? (byte) 130 : (byte) 18949;
                }
                break;
            case -611240996:
                if (!str.equals(m3(62 - TextUtils.indexOf((CharSequence) "", '0', 0), 2090 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (8680 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 60;
                }
                break;
            case -562343315:
                if (!str.equals(m3(69 - TextUtils.lastIndexOf("", '0', 0), 2495 - View.MeasureSpec.getSize(0), (char) Drawable.resolveOpacity(0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 72;
                }
                break;
            case -498500791:
                if (!str.equals(m3((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 17, 4787 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) View.MeasureSpec.getMode(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 127;
                }
                break;
            case -488645006:
                if (!str.equals(m3((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13, 2076 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) View.MeasureSpec.getMode(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 59;
                }
                break;
            case -426064593:
                if (!str.equals(m3(15 - (KeyEvent.getMaxKeyCode() >> 16), 785 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (62044 - View.resolveSize(0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 20;
                }
                break;
            case -387502687:
                if (!str.equals(m3(30 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5074, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 27460)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 135;
                }
                break;
            case -346013451:
                if (!str.equals(m3(Gravity.getAbsoluteGravity(0, 0) + 24, (Process.myTid() >> 22) + 3505, (char) TextUtils.getOffsetBefore("", 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 95;
                }
                break;
            case -341836472:
                if (!str.equals(m3(MotionEvent.axisFromString("") + 75, 3626 - Process.getGidForName(""), (char) ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i8 = f0 + 49;
                    f2 = i8 % 128;
                    int i9 = i8 % 2;
                    b = 98;
                }
                break;
            case -338016673:
                if (!str.equals(m3(TextUtils.indexOf((CharSequence) "", '0') + 21, 5207 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (39493 - TextUtils.getTrimmedLength(""))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 141;
                }
                break;
            case -291162505:
                if (!str.equals(m3((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 7, ViewConfiguration.getScrollDefaultDelay() >> 16, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 13941)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 0;
                }
                break;
            case -262365637:
                if (!str.equals(m3(67 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 4481 - Color.red(0), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 117;
                }
                break;
            case -251976957:
                if (!str.equals(m3((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, 731 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 8458)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 18;
                }
                break;
            case -236799324:
                if (!str.equals(m3(Process.getGidForName("") + 62, 3834 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (ExpandableListView.getPackedPositionChild(0L) + 26206)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 103;
                }
                break;
            case -216229772:
                if (!str.equals(m3(67 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 3259 - Color.alpha(0), (char) KeyEvent.getDeadChar(0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 90;
                }
                break;
            case -203663630:
                if (!str.equals(m3(Color.green(0) + 12, 5446 - (KeyEvent.getMaxKeyCode() >> 16), (char) (Drawable.resolveOpacity(0, 0) + 35536)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 151;
                }
                break;
            case -195402654:
                if (!str.equals(m3(Gravity.getAbsoluteGravity(0, 0) + 31, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3701, (char) (Drawable.resolveOpacity(0, 0) + 58519)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 99;
                }
                break;
            case -181326934:
                if (!str.equals(m3(15 - Color.alpha(0), ((byte) KeyEvent.getModifierMetaStateMask()) + 2313, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 45386)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 65;
                }
                break;
            case -128562923:
                if (!str.equals(m3(64 - TextUtils.getOffsetBefore("", 0), 4804 - View.MeasureSpec.getSize(0), (char) (ExpandableListView.getPackedPositionGroup(0L) + 64784)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 128;
                }
                break;
            case -66748307:
                if (!str.equals(m3((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 30, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1591, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 45;
                }
                break;
            case -47208081:
                if (!str.equals(m3((ViewConfiguration.getFadingEdgeLength() >> 16) + 21, View.resolveSizeAndState(0, 0, 0) + 5261, (char) (TextUtils.indexOf("", "") + 55817)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 144;
                }
                break;
            case 29745412:
                if (!str.equals(m3(33 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 3595 - TextUtils.indexOf("", ""), (char) (43658 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 97;
                }
                break;
            case 30265955:
                if (!str.equals(m3(13 - (ViewConfiguration.getPressedStateDuration() >> 16), 5146 - View.MeasureSpec.getMode(0), (char) (View.combineMeasuredStates(0, 0) + 11759)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 138;
                }
                break;
            case 68374888:
                if ((str.equals(m3(17 - KeyEvent.normalizeMetaState(0), (Process.myTid() >> 22) + 1991, (char) (Process.myTid() >> 22)).intern()) ? (char) 1 : (char) 18) == 1) {
                    b = 57;
                } else {
                    b2 = -1;
                    b = b2;
                }
                break;
            case 136876928:
                if (!str.equals(m3(13 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3167, (char) (53066 - Color.green(0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 87;
                }
                break;
            case 137694947:
                if (!str.equals(m3(29 - View.getDefaultSize(0, 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 3895, (char) (ExpandableListView.getPackedPositionGroup(0L) + 16268)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 104;
                }
                break;
            case 144567765:
                if (!str.equals(m3(61 - ((byte) KeyEvent.getModifierMetaStateMask()), Color.red(0) + 43, (char) View.MeasureSpec.getMode(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 3;
                }
                break;
            case 151153869:
                if (!str.equals(m3(KeyEvent.getDeadChar(0, 0) + 75, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 231, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 7;
                }
                break;
            case 157549360:
                if (!str.equals(m3((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 68, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1431, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 24177)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 42;
                }
                break;
            case 195705047:
                if (!str.equals(m3(22 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1147 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 35;
                }
                break;
            case 207727747:
                if (!str.equals(m3(View.MeasureSpec.getSize(0) + 56, KeyEvent.getDeadChar(0, 0) + 5390, (char) Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 150;
                }
                break;
            case 208252830:
                if (!str.equals(m3(74 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 3732 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 100;
                }
                break;
            case 230436436:
                if (!str.equals(m3(KeyEvent.getDeadChar(0, 0) + 18, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1698, (char) ((-1) - MotionEvent.axisFromString(""))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 47;
                }
                break;
            case 234018573:
                if (!str.equals(m3(13 - ExpandableListView.getPackedPositionGroup(0L), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 4662, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 54710)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 121;
                }
                break;
            case 251491772:
                if (!str.equals(m3(MotionEvent.axisFromString("") + 56, 3181 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (63934 - TextUtils.indexOf("", ""))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 88;
                }
                break;
            case 265037010:
                if (!str.equals(m3((ViewConfiguration.getLongPressTimeout() >> 16) + 11, 2152 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (55813 - TextUtils.indexOf("", ""))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 61;
                }
                break;
            case 334194850:
                if (!str.equals(m3(27 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 5103 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 33254)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 136;
                }
                break;
            case 361648460:
                if (!str.equals(m3(47 - Drawable.resolveOpacity(0, 0), 5324 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 148;
                }
                break;
            case 367566052:
                if (!str.equals(m3(View.combineMeasuredStates(0, 0) + 51, (ViewConfiguration.getLongPressTimeout() >> 16) + 3116, (char) (25662 - ((Process.getThreadPriority(0) + 20) >> 6))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 86;
                }
                break;
            case 425573405:
                if (!str.equals(m3(19 - TextUtils.indexOf("", ""), (Process.myPid() >> 22) + 5371, (char) (40535 - (ViewConfiguration.getPressedStateDuration() >> 16))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 149;
                }
                break;
            case 445071175:
                if (!str.equals(m3(((byte) KeyEvent.getModifierMetaStateMask()) + 27, 2997 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) View.MeasureSpec.getSize(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 83;
                }
                break;
            case 449069354:
                if (!str.equals(m3((ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, (ViewConfiguration.getTapTimeout() >> 16) + 382, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 11453)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 10;
                }
                break;
            case 449112568:
                if (!str.equals(m3(23 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), Color.alpha(0) + 3811, (char) ((-16777216) - Color.rgb(0, 0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 102;
                }
                break;
            case 462373235:
                if (!str.equals(m3(68 - View.MeasureSpec.getSize(0), TextUtils.lastIndexOf("", '0', 0) + 4289, (char) (Color.red(0) + 53205)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 113;
                }
                break;
            case 568504692:
                if (!str.equals(m3(63 - KeyEvent.normalizeMetaState(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1084, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 34;
                }
                break;
            case 617609264:
                if (!str.equals(m3(TextUtils.getCapsMode("", 0, 0) + 24, 3235 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 89;
                }
                break;
            case 714373586:
                if (!str.equals(m3(24 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 4456, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 18467)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 116;
                }
                break;
            case 754578761:
                if (!str.equals(m3(32 - (ViewConfiguration.getTouchSlop() >> 8), 4548 - KeyEvent.normalizeMetaState(0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 118;
                }
                break;
            case 800555300:
                if (!(str.equals(m3(27 - View.resolveSize(0, 0), 633 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) TextUtils.getOffsetBefore("", 0)).intern()) ? false : true)) {
                    b = 16;
                } else {
                    b2 = -1;
                    b = b2;
                }
                break;
            case 812379549:
                if (!str.equals(m3(TextUtils.indexOf((CharSequence) "", '0') + 25, View.getDefaultSize(0, 0) + 1852, (char) (15778 - TextUtils.getOffsetBefore("", 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 51;
                }
                break;
            case 814331752:
                if (!str.equals(m3(ExpandableListView.getPackedPositionType(0L) + 68, 1876 - TextUtils.indexOf("", "", 0), (char) (37659 - View.combineMeasuredStates(0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 52;
                }
                break;
            case 817018885:
                if (!str.equals(m3(26 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 3325 - ExpandableListView.getPackedPositionGroup(0L), (char) ((-1) - ExpandableListView.getPackedPositionChild(0L))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 91;
                }
                break;
            case 865259444:
                if (!str.equals(m3(44 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2574, (char) Color.blue(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 74;
                }
                break;
            case 880412762:
                if (!str.equals(m3(15 - ExpandableListView.getPackedPositionChild(0L), 5297 - MotionEvent.axisFromString(""), (char) (22823 - ExpandableListView.getPackedPositionGroup(0L))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 146;
                }
                break;
            case 884492167:
                if (!str.equals(m3(12 - View.MeasureSpec.makeMeasureSpec(0, 0), 2373 - (ViewConfiguration.getTouchSlop() >> 8), (char) (TextUtils.getOffsetAfter("", 0) + 12429)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 68;
                }
                break;
            case 900498768:
                if (!str.equals(m3(69 - ExpandableListView.getPackedPositionGroup(0L), 4971 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (MotionEvent.axisFromString("") + 8212)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 132;
                }
                break;
            case 916755356:
                if (!str.equals(m3(22 - KeyEvent.keyCodeFromString(""), View.MeasureSpec.getMode(0) + 4949, (char) (18530 - ExpandableListView.getPackedPositionChild(0L))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 131;
                }
                break;
            case 982603533:
                if (!str.equals(m3(27 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2796, (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 79;
                }
                break;
            case 985782065:
                if (!str.equals(m3(26 - (ViewConfiguration.getScrollBarSize() >> 8), View.MeasureSpec.getSize(0) + 2699, (char) (MotionEvent.axisFromString("") + 12124)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 77;
                }
                break;
            case 1024601154:
                if (!str.equals(m3(74 - TextUtils.lastIndexOf("", '0'), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1622, (char) TextUtils.getTrimmedLength("")).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 46;
                }
                break;
            case 1057178930:
                if (!str.equals(m3(76 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) + 4580, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 55278)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 119;
                }
                break;
            case 1059475367:
                if (!str.equals(m3(10 - (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 5251, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 143;
                }
                break;
            case 1112878853:
                if (!str.equals(m3(10 - TextUtils.indexOf((CharSequence) "", '0'), Process.getGidForName("") + 5041, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i10 = f2 + 69;
                    f0 = i10 % 128;
                    b = i10 % 2 == 0 ? (byte) 133 : (byte) 32060;
                }
                break;
            case 1127063046:
                if (!str.equals(m3(7 - TextUtils.indexOf((CharSequence) "", '0', 0), 4654 - Process.getGidForName(""), (char) (14248 - ExpandableListView.getPackedPositionType(0L))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 120;
                }
                break;
            case 1204033814:
                if ((str.equals(m3((KeyEvent.getMaxKeyCode() >> 16) + 26, View.resolveSizeAndState(0, 0, 0) + 3996, (char) KeyEvent.keyCodeFromString("")).intern()) ? '9' : (char) 31) == 31) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 106;
                }
                break;
            case 1223351908:
                if (!str.equals(m3(64 - TextUtils.getOffsetBefore("", 0), 3441 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (View.getDefaultSize(0, 0) + 2125)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 94;
                }
                break;
            case 1257823156:
                if (!str.equals(m3(26 - ExpandableListView.getPackedPositionChild(0L), 801 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (Process.getGidForName("") + 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 21;
                }
                break;
            case 1318898426:
                if (!str.equals(m3(64 - Color.red(0), View.MeasureSpec.getMode(0) + 1169, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 36;
                }
                break;
            case 1364034533:
                if (!str.equals(m3(TextUtils.getOffsetAfter("", 0) + 10, TextUtils.getTrimmedLength("") + 1981, (char) (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 56;
                }
                break;
            case 1387141086:
                if (!str.equals(m3((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, Color.red(0) + 947, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 51293)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 29;
                }
                break;
            case 1489489084:
                if (!str.equals(m3(61 - KeyEvent.keyCodeFromString(""), TextUtils.lastIndexOf("", '0') + 2164, (char) (4415 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 62;
                }
                break;
            case 1496888875:
                if (!str.equals(m3(72 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1261 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 38;
                }
                break;
            case 1505622627:
                if (!str.equals(m3(15 - MotionEvent.axisFromString(""), 963 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 42141)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 30;
                }
                break;
            case 1542959707:
                if (str.equals(m3(24 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 1409, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern()) ? false : true) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 41;
                }
                break;
            case 1555324741:
                if (!str.equals(m3((ViewConfiguration.getLongPressTimeout() >> 16) + 22, KeyEvent.normalizeMetaState(0) + 1770, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 49;
                }
                break;
            case 1555367955:
                if (!str.equals(m3(22 - ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 4176, (char) (40901 - ((byte) KeyEvent.getModifierMetaStateMask()))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 110;
                }
                break;
            case 1596007306:
                if (!(str.equals(m3(11 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), KeyEvent.keyCodeFromString("") + 1961, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 18128)).intern()))) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 54;
                }
                break;
            case 1607560298:
                if (!str.equals(m3(19 - KeyEvent.keyCodeFromString(""), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2224, (char) (36575 - View.resolveSize(0, 0))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 63;
                }
                break;
            case 1608882478:
                if (!str.equals(m3((ViewConfiguration.getScrollBarSize() >> 8) + 55, (ViewConfiguration.getJumpTapTimeout() >> 16) + 1715, (char) (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i11 = f0 + 69;
                    f2 = i11 % 128;
                    if (i11 % 2 != 0) {
                        b = 48;
                    } else {
                        b = 45;
                    }
                }
                break;
            case 1648509008:
                if (str.equals(m3((Process.myPid() >> 22) + 16, View.MeasureSpec.makeMeasureSpec(0, 0) + 5282, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern()) ? false : true) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 145;
                }
                break;
            case 1656441335:
                if (!str.equals(m3(60 - TextUtils.indexOf("", ""), (ViewConfiguration.getScrollBarSize() >> 8) + 1792, (char) (TextUtils.getCapsMode("", 0, 0) + 22037)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 50;
                }
                break;
            case 1666207930:
                if (!str.equals(m3(10 - (ViewConfiguration.getFadingEdgeLength() >> 16), View.MeasureSpec.getSize(0) + 834, (char) (1255 - Process.getGidForName(""))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 23;
                }
                break;
            case 1674205967:
                if (!str.equals(m3(View.MeasureSpec.makeMeasureSpec(0, 0) + 10, 1971 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) KeyEvent.keyCodeFromString("")).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 55;
                }
                break;
            case 1699144785:
                if (str.equals(m3(TextUtils.indexOf((CharSequence) "", '0', 0) + 22, Color.alpha(0) + 4091, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern())) {
                    b = 108;
                } else {
                    b2 = -1;
                    b = b2;
                }
                break;
            case 1705997695:
                if (!str.equals(m3(69 - (ViewConfiguration.getTouchSlop() >> 8), 4023 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (61874 - ExpandableListView.getPackedPositionChild(0L))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 107;
                }
                break;
            case 1720043907:
                if (!str.equals(m3((ViewConfiguration.getTouchSlop() >> 8) + 21, 926 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    int i12 = f0 + 7;
                    f2 = i12 % 128;
                    int i13 = i12 % 2;
                    b = 28;
                }
                break;
            case 1725157173:
                if (!str.equals(m3(TextUtils.indexOf("", "", 0) + 15, View.resolveSizeAndState(0, 0, 0) + 844, (char) (63949 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 24;
                }
                break;
            case 1739338785:
                if (!str.equals(m3(TextUtils.lastIndexOf("", '0', 0) + 68, TextUtils.indexOf("", "") + 1524, (char) (1905 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 44;
                }
                break;
            case 1777253151:
                if (!str.equals(m3(ImageFormat.getBitsPerPixel(0) + 57, View.getDefaultSize(0, 0) + 326, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 59303)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 9;
                }
                break;
            case 1817629081:
                if (!str.equals(m3((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 9, 2565 - TextUtils.indexOf("", "", 0, 0), (char) (TextUtils.indexOf("", "") + 58275)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 73;
                }
                break;
            case 1818181007:
                if (!(str.equals(m3(58 - MotionEvent.axisFromString(""), 1351 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern()))) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 40;
                }
                break;
            case 1826471804:
                if (!str.equals(m3(Color.rgb(0, 0, 0) + 16777288, (ViewConfiguration.getLongPressTimeout() >> 16) + 3924, (char) KeyEvent.normalizeMetaState(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 105;
                }
                break;
            case 1845366671:
                if (!str.equals(m3(28 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2344, (char) (ExpandableListView.getPackedPositionType(0L) + 60382)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 67;
                }
                break;
            case 1874023402:
                if (!str.equals(m3(64 - Color.alpha(0), 4112 - Color.argb(0, 0, 0, 0), (char) Color.argb(0, 0, 0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 109;
                }
                break;
            case 1887223962:
                if (!str.equals(m3(26 - (ViewConfiguration.getPressedStateDuration() >> 16), Color.red(0) + 1058, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 33;
                }
                break;
            case 1898442242:
                if (!str.equals(m3(View.resolveSizeAndState(0, 0, 0) + 71, 3024 - ((Process.getThreadPriority(0) + 20) >> 6), (char) View.getDefaultSize(0, 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 84;
                }
                break;
            case 1929043839:
                if (!str.equals(m3((ViewConfiguration.getFadingEdgeLength() >> 16) + 32, TextUtils.indexOf("", "") + 4742, (char) (View.combineMeasuredStates(0, 0) + 1811)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 125;
                }
                break;
            case 1955826913:
                if (!str.equals(m3(ExpandableListView.getPackedPositionType(0L) + 6, (ViewConfiguration.getTapTimeout() >> 16) + 828, (char) TextUtils.getOffsetAfter("", 0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 22;
                }
                break;
            case 1995098809:
                if (!str.equals(m3(MotionEvent.axisFromString("") + 20, 308 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) View.MeasureSpec.getMode(0)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 8;
                }
                break;
            case 2047757957:
                if (!str.equals(m3(17 - KeyEvent.keyCodeFromString(""), KeyEvent.normalizeMetaState(0) + 4676, (char) ((Process.myTid() >> 22) + 9039)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 122;
                }
                break;
            case 2060351724:
                if (!str.equals(m3(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 68, 134 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern())) {
                    b2 = -1;
                    b = b2;
                } else {
                    b = 5;
                }
                break;
            default:
                b2 = -1;
                b = b2;
                break;
        }
        switch (b) {
            case 0:
                return TTAdSdk.class;
            case 1:
                return TTAdManager.class;
            case 2:
            case 3:
                return TTFullScreenVideoActivity.class;
            case 4:
            case 5:
                int i14 = f2 + 27;
                f0 = i14 % 128;
                if (i14 % 2 == 0) {
                    return com.bytedance.sdk.openadsdk.activity.base.TTFullScreenVideoActivity.class;
                }
                throw null;
            case 6:
            case 7:
                return TTFullScreenVideoDirectActivity.class;
            case 8:
            case 9:
                return TTBaseVideoActivity.class;
            case 10:
            case 11:
                return com.bytedance.sdk.openadsdk.activity.base.TTBaseVideoActivity.class;
            case 12:
            case 13:
                return TTRewardVideoActivity.class;
            case 14:
            case 15:
                return com.bytedance.sdk.openadsdk.activity.base.TTRewardVideoActivity.class;
            case 16:
            case 17:
                return TTRewardVideoDirectActivity.class;
            case 18:
                return TTFullScreenVideoAd.class;
            case 19:
                return TTFullScreenVideoAd.FullScreenVideoAdInteractionListener.class;
            case 20:
                return TTRewardVideoAd.class;
            case 21:
                return TTRewardVideoAd.RewardAdInteractionListener.class;
            case 22:
                return AdSlot.class;
            case 23:
                return TTAdNative.class;
            case 24:
                return TTInteractionAd.class;
            case 25:
                return TTAdNative.InteractionAdListener.class;
            case 26:
                return TTInteractionAd.AdInteractionListener.class;
            case 27:
                return TTAdNative.FullScreenVideoAdListener.class;
            case 28:
                return TTAdNative.RewardVideoAdListener.class;
            case 29:
                return TTAdNative.SplashAdListener.class;
            case 30:
                return TTAdNative.BannerAdListener.class;
            case 31:
            case 32:
                return TTLandingPageActivity.class;
            case 33:
            case 34:
                return TTVideoLandingPageActivity.class;
            case 35:
            case 36:
                return TTVideoWebPageActivity.class;
            case 37:
            case 38:
                return TTVideoWebPageDirectActivity.class;
            case 39:
            case 40:
                return TTWebPageActivity.class;
            case 41:
            case 42:
                return TTWebPageDirectActivity.class;
            case 43:
            case 44:
                return TTPlayableWebPageActivity.class;
            case 45:
            case 46:
                return TTPlayableWebPageDirectActivity.class;
            case 47:
            case 48:
                return TTDelegateActivity.class;
            case 49:
            case 50:
                return com.bytedance.sdk.openadsdk.activity.base.TTDelegateActivity.class;
            case 51:
            case 52:
                return TTDelegateDirectActivity.class;
            case 53:
                return TTAppDownloadInfo.class;
            case 54:
                return TTSplashAd.class;
            case 55:
                return TTBannerAd.class;
            case 56:
                return TTAdConfig.class;
            case 57:
            case 58:
                return NativeVideoTsView.class;
            case 59:
            case 60:
                return SSSurfaceView.class;
            case 61:
            case 62:
                return SurfaceView.class;
            case 63:
            case 64:
                return SSRenderTextureView.class;
            case 65:
                return TTMultiProvider.class;
            case 66:
                return TTAdManagerFactory.class;
            case 67:
                return AdWebViewDownloadManagerImpl.class;
            case 68:
                return TTAdConstant.class;
            case 69:
            case 70:
                return TTMiddlePageActivity.class;
            case 71:
            case 72:
                return TTVideoScrollWebPageActivity.class;
            case 73:
            case 74:
                return SSWebView.class;
            case 75:
            case 76:
                return TTStandardActivity.class;
            case 77:
            case 78:
                return TTStandardDelegateActivity.class;
            case 79:
            case 80:
                return TTStandardLandscapeActivity.class;
            case 81:
            case 82:
                return TTStandardOrientationActivity.class;
            case 83:
            case 84:
                return TTStandardPortraitActivity.class;
            case 85:
            case 86:
                return GenerateProxyActivity.class;
            case 87:
            case 88:
                return Stub_Activity.class;
            case 89:
            case 90:
                return Stub_SingleTask_Activity.class;
            case 91:
            case 92:
                return Stub_SingleTask_Activity_T.class;
            case 93:
            case 94:
                return Stub_Standard_Activity.class;
            case 95:
            case 96:
                return Stub_Standard_Activity_T.class;
            case 97:
            case 98:
                return Stub_Standard_Landscape_Activity.class;
            case 99:
            case 100:
                return Stub_Standard_Portrait_Activity.class;
            case 101:
                return Plugin.class;
            case 102:
            case 103:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTBaseVideoActivity.class;
            case 104:
            case 105:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTPlayableWebPageActivity.class;
            case 106:
            case 107:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity.class;
            case 108:
            case 109:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity.class;
            case 110:
            case 111:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity.class;
            case 112:
            case 113:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTRewardVideoActivity.class;
            case 114:
            case 115:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTFullScreenVideoActivity.class;
            case 116:
            case 117:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTMiddlePageActivity.class;
            case 118:
            case 119:
                return com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity.class;
            case 120:
                return PangleAd.class;
            case 121:
                return PAGAdListener.class;
            case 122:
                return PAGInterstitialAd.class;
            case 123:
                return PAGRewardedAd.class;
            case 124:
                return PAGInterstitialAdInteractionListener.class;
            case 125:
                return PAGRewardedAdInteractionListener.class;
            case 126:
                return PAGRewardItem.class;
            case 127:
            case 128:
                return BannerExpressView.class;
            case 129:
            case 130:
                return NativeExpressView.class;
            case 131:
            case 132:
                return BannerExpressVideoView.class;
            case 133:
                return PAGBannerAd.class;
            case 134:
                return PAGBannerAdLoadListener.class;
            case 135:
                return PAGBannerAdInteractionListener.class;
            case 136:
                return PAGBannerAdWrapperListener.class;
            case 137:
                return PAGBannerRequest.class;
            case 138:
                return PAGBannerSize.class;
            case 139:
                return TTAdDislike.DislikeInteractionCallback.class;
            case 140:
                return TTDislikeDialogAbstract.class;
            case 141:
                return VastBannerBackupView.class;
            case 142:
                return BannerExpressBackupView.class;
            case 143:
                return BackupView.class;
            case 144:
                return BrandBannerController.class;
            case 145:
                return ExpressVideoView.class;
            case 146:
                return PAGClientBidding.class;
            case 147:
            case 148:
                return AdActivity.class;
            case 149:
            case 150:
                return TTAppOpenAdActivity.class;
            case 151:
            case 152:
                return TTAdActivity.class;
            default:
                return null;
        }
    }

    public bm(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m4(TTAdConfig tTAdConfig) {
        int i = f2 + 83;
        f0 = i % 128;
        int i2 = i % 2;
        String appId = tTAdConfig.getAppId();
        int i3 = f0 + 93;
        f2 = i3 % 128;
        if (i3 % 2 != 0) {
            return appId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Map m15(PangleAd pangleAd) {
        int i = f0 + 39;
        f2 = i % 128;
        if (i % 2 == 0) {
            m6(pangleAd);
            throw null;
        }
        Map<String, Object> mapM6 = m6(pangleAd);
        int i2 = f2 + 71;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return mapM6;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<String, Object> m6(PangleAd pangleAd) {
        int i = f2 + 53;
        f0 = i % 128;
        if ((i % 2 != 0 ? '\r' : (char) 28) != '\r') {
            return pangleAd.getMediaExtraInfo();
        }
        pangleAd.getMediaExtraInfo();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m16(PAGBannerAd pAGBannerAd, PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        int i = f2 + 31;
        f0 = i % 128;
        boolean z = i % 2 != 0;
        m18(pAGBannerAd, pAGBannerAdInteractionListener);
        if (z) {
            int i2 = 77 / 0;
        }
        int i3 = f0 + 71;
        f2 = i3 % 128;
        if ((i3 % 2 == 0 ? '<' : '=') != '<') {
            return;
        }
        int i4 = 73 / 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static View m2(PAGBannerAd pAGBannerAd) {
        int i = f0 + 49;
        f2 = i % 128;
        boolean z = i % 2 != 0;
        View bannerView = pAGBannerAd.getBannerView();
        if (!z) {
            int i2 = 73 / 0;
        }
        return bannerView;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m3(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f1[i2 + i3]) ^ (((long) i3) * f3)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m17(PAGRewardItem pAGRewardItem) {
        int i = f2 + 63;
        f0 = i % 128;
        if (i % 2 != 0) {
            pAGRewardItem.getRewardName();
            throw null;
        }
        String rewardName = pAGRewardItem.getRewardName();
        int i2 = f0 + 119;
        f2 = i2 % 128;
        int i3 = i2 % 2;
        return rewardName;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m18(PAGBannerAd pAGBannerAd, PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        int i = f2 + 1;
        f0 = i % 128;
        boolean z = i % 2 != 0;
        pAGBannerAd.setAdInteractionListener(pAGBannerAdInteractionListener);
        if (z) {
            throw null;
        }
        int i2 = f0 + 9;
        f2 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 7 : (char) 28) != 7) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m10(TTAdConfig tTAdConfig) {
        int i = f2 + 89;
        f0 = i % 128;
        if (i % 2 == 0) {
            return tTAdConfig.getData();
        }
        tTAdConfig.getData();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int m8(PAGRewardItem pAGRewardItem) {
        int i = f0 + 95;
        f2 = i % 128;
        char c = i % 2 == 0 ? '\f' : (char) 0;
        int rewardAmount = pAGRewardItem.getRewardAmount();
        if (c == '\f') {
            int i2 = 56 / 0;
        }
        return rewardAmount;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m11(BannerExpressView bannerExpressView, PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        int i = f2 + 53;
        f0 = i % 128;
        boolean z = i % 2 == 0;
        bannerExpressView.setExpressInteractionListener(pAGBannerAdWrapperListener);
        if (!z) {
            throw null;
        }
        int i2 = f2 + 65;
        f0 = i2 % 128;
        int i3 = i2 % 2;
    }
}
