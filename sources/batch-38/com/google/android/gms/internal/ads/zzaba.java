package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzaba extends zztp implements zzabq {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private int zzA;
    private int zzB;
    private int zzC;

    @Nullable
    private zzmh zzD;
    private boolean zzE;
    private long zzF;
    private int zzG;
    private long zzH;
    private zzcd zzI;

    @Nullable
    private zzcd zzJ;
    private int zzK;
    private int zzL;

    @Nullable
    private zzabo zzM;
    private long zzN;
    private long zzO;
    private boolean zzP;
    private boolean zzQ;
    private int zzR;
    private final Context zze;
    private final boolean zzf;
    private final zzach zzg;
    private final boolean zzh;
    private final zzabr zzi;
    private final zzabp zzj;
    private final long zzk;
    private final PriorityQueue zzl;
    private zzaaz zzm;
    private boolean zzn;
    private boolean zzo;
    private zzacn zzp;
    private boolean zzq;
    private int zzr;
    private List zzs;

    @Nullable
    private Surface zzt;

    @Nullable
    private zzabd zzu;
    private zzeo zzv;
    private boolean zzw;
    private int zzx;
    private int zzy;
    private long zzz;

    /* JADX WARN: Code duplicated, block: B:100:0x0148 */
    /* JADX WARN: Code duplicated, block: B:102:0x0150 */
    /* JADX WARN: Code duplicated, block: B:103:0x0154 */
    /* JADX WARN: Code duplicated, block: B:105:0x015c */
    /* JADX WARN: Code duplicated, block: B:106:0x0160 */
    /* JADX WARN: Code duplicated, block: B:108:0x0168 */
    /* JADX WARN: Code duplicated, block: B:109:0x016c */
    /* JADX WARN: Code duplicated, block: B:111:0x0174 */
    /* JADX WARN: Code duplicated, block: B:112:0x0178 */
    /* JADX WARN: Code duplicated, block: B:114:0x0180 */
    /* JADX WARN: Code duplicated, block: B:115:0x0184 */
    /* JADX WARN: Code duplicated, block: B:117:0x018c */
    /* JADX WARN: Code duplicated, block: B:118:0x0190 */
    /* JADX WARN: Code duplicated, block: B:120:0x0198 */
    /* JADX WARN: Code duplicated, block: B:121:0x019c */
    /* JADX WARN: Code duplicated, block: B:123:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:124:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:126:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:127:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:129:0x01bc */
    /* JADX WARN: Code duplicated, block: B:130:0x01c0 */
    /* JADX WARN: Code duplicated, block: B:132:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:133:0x01cc */
    /* JADX WARN: Code duplicated, block: B:135:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:136:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:139:0x01e4 */
    /* JADX WARN: Code duplicated, block: B:141:0x01ec */
    /* JADX WARN: Code duplicated, block: B:142:0x01f0 */
    /* JADX WARN: Code duplicated, block: B:144:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:145:0x01fc */
    /* JADX WARN: Code duplicated, block: B:147:0x0204 */
    /* JADX WARN: Code duplicated, block: B:148:0x0208 */
    /* JADX WARN: Code duplicated, block: B:150:0x0210 */
    /* JADX WARN: Code duplicated, block: B:151:0x0214 */
    /* JADX WARN: Code duplicated, block: B:153:0x021c */
    /* JADX WARN: Code duplicated, block: B:154:0x0220 */
    /* JADX WARN: Code duplicated, block: B:156:0x0228 */
    /* JADX WARN: Code duplicated, block: B:157:0x022c */
    /* JADX WARN: Code duplicated, block: B:159:0x0234 */
    /* JADX WARN: Code duplicated, block: B:160:0x0238 */
    /* JADX WARN: Code duplicated, block: B:162:0x0240 */
    /* JADX WARN: Code duplicated, block: B:163:0x0244 */
    /* JADX WARN: Code duplicated, block: B:165:0x024c */
    /* JADX WARN: Code duplicated, block: B:166:0x0250 */
    /* JADX WARN: Code duplicated, block: B:168:0x0258 */
    /* JADX WARN: Code duplicated, block: B:169:0x025c */
    /* JADX WARN: Code duplicated, block: B:171:0x0264 */
    /* JADX WARN: Code duplicated, block: B:172:0x0268 */
    /* JADX WARN: Code duplicated, block: B:174:0x0270 */
    /* JADX WARN: Code duplicated, block: B:175:0x0274 */
    /* JADX WARN: Code duplicated, block: B:177:0x027c */
    /* JADX WARN: Code duplicated, block: B:178:0x0280 */
    /* JADX WARN: Code duplicated, block: B:180:0x0288 */
    /* JADX WARN: Code duplicated, block: B:181:0x028c */
    /* JADX WARN: Code duplicated, block: B:183:0x0294 */
    /* JADX WARN: Code duplicated, block: B:184:0x0298 */
    /* JADX WARN: Code duplicated, block: B:186:0x02a0 */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4 */
    /* JADX WARN: Code duplicated, block: B:189:0x02ac */
    /* JADX WARN: Code duplicated, block: B:190:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:192:0x02b8 */
    /* JADX WARN: Code duplicated, block: B:193:0x02bc */
    /* JADX WARN: Code duplicated, block: B:195:0x02c4 */
    /* JADX WARN: Code duplicated, block: B:196:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:198:0x02d0 */
    /* JADX WARN: Code duplicated, block: B:199:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:201:0x02dc */
    /* JADX WARN: Code duplicated, block: B:202:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:204:0x02e8 */
    /* JADX WARN: Code duplicated, block: B:205:0x02eb */
    /* JADX WARN: Code duplicated, block: B:207:0x02f3 */
    /* JADX WARN: Code duplicated, block: B:208:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:210:0x02ff */
    /* JADX WARN: Code duplicated, block: B:211:0x0303 */
    /* JADX WARN: Code duplicated, block: B:213:0x030b */
    /* JADX WARN: Code duplicated, block: B:214:0x030f */
    /* JADX WARN: Code duplicated, block: B:216:0x0317 */
    /* JADX WARN: Code duplicated, block: B:217:0x031b */
    /* JADX WARN: Code duplicated, block: B:219:0x0323 */
    /* JADX WARN: Code duplicated, block: B:220:0x0327 */
    /* JADX WARN: Code duplicated, block: B:222:0x032f */
    /* JADX WARN: Code duplicated, block: B:223:0x0333 */
    /* JADX WARN: Code duplicated, block: B:225:0x033b */
    /* JADX WARN: Code duplicated, block: B:226:0x033f */
    /* JADX WARN: Code duplicated, block: B:228:0x0347 */
    /* JADX WARN: Code duplicated, block: B:229:0x034b */
    /* JADX WARN: Code duplicated, block: B:231:0x0353 */
    /* JADX WARN: Code duplicated, block: B:232:0x0357 */
    /* JADX WARN: Code duplicated, block: B:234:0x035f */
    /* JADX WARN: Code duplicated, block: B:235:0x0363 */
    /* JADX WARN: Code duplicated, block: B:237:0x036b */
    /* JADX WARN: Code duplicated, block: B:238:0x036f */
    /* JADX WARN: Code duplicated, block: B:240:0x0377 */
    /* JADX WARN: Code duplicated, block: B:241:0x037b */
    /* JADX WARN: Code duplicated, block: B:243:0x0383 */
    /* JADX WARN: Code duplicated, block: B:244:0x0387 */
    /* JADX WARN: Code duplicated, block: B:246:0x038f */
    /* JADX WARN: Code duplicated, block: B:247:0x0393 */
    /* JADX WARN: Code duplicated, block: B:249:0x039b */
    /* JADX WARN: Code duplicated, block: B:250:0x039f */
    /* JADX WARN: Code duplicated, block: B:252:0x03a7 */
    /* JADX WARN: Code duplicated, block: B:253:0x03ab */
    /* JADX WARN: Code duplicated, block: B:255:0x03b3 */
    /* JADX WARN: Code duplicated, block: B:256:0x03b6 */
    /* JADX WARN: Code duplicated, block: B:258:0x03be */
    /* JADX WARN: Code duplicated, block: B:259:0x03c2 */
    /* JADX WARN: Code duplicated, block: B:261:0x03ca */
    /* JADX WARN: Code duplicated, block: B:262:0x03cd */
    /* JADX WARN: Code duplicated, block: B:264:0x03d5 */
    /* JADX WARN: Code duplicated, block: B:265:0x03d8 */
    /* JADX WARN: Code duplicated, block: B:267:0x03e0 */
    /* JADX WARN: Code duplicated, block: B:268:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:270:0x03ec */
    /* JADX WARN: Code duplicated, block: B:271:0x03f0 */
    /* JADX WARN: Code duplicated, block: B:273:0x03f8 */
    /* JADX WARN: Code duplicated, block: B:274:0x03fc */
    /* JADX WARN: Code duplicated, block: B:276:0x0404 */
    /* JADX WARN: Code duplicated, block: B:277:0x0408 */
    /* JADX WARN: Code duplicated, block: B:279:0x0410 */
    /* JADX WARN: Code duplicated, block: B:280:0x0414 */
    /* JADX WARN: Code duplicated, block: B:282:0x041c */
    /* JADX WARN: Code duplicated, block: B:283:0x0420 */
    /* JADX WARN: Code duplicated, block: B:285:0x0428 */
    /* JADX WARN: Code duplicated, block: B:286:0x042c */
    /* JADX WARN: Code duplicated, block: B:288:0x0434 */
    /* JADX WARN: Code duplicated, block: B:289:0x0438 */
    /* JADX WARN: Code duplicated, block: B:291:0x0440 */
    /* JADX WARN: Code duplicated, block: B:292:0x0444 */
    /* JADX WARN: Code duplicated, block: B:294:0x044c */
    /* JADX WARN: Code duplicated, block: B:295:0x0450 */
    /* JADX WARN: Code duplicated, block: B:297:0x0458 */
    /* JADX WARN: Code duplicated, block: B:298:0x045c */
    /* JADX WARN: Code duplicated, block: B:300:0x0464 */
    /* JADX WARN: Code duplicated, block: B:301:0x0468 */
    /* JADX WARN: Code duplicated, block: B:303:0x0470 */
    /* JADX WARN: Code duplicated, block: B:304:0x0474 */
    /* JADX WARN: Code duplicated, block: B:306:0x047c */
    /* JADX WARN: Code duplicated, block: B:307:0x0480 */
    /* JADX WARN: Code duplicated, block: B:309:0x0488 */
    /* JADX WARN: Code duplicated, block: B:310:0x048c */
    /* JADX WARN: Code duplicated, block: B:312:0x0494 */
    /* JADX WARN: Code duplicated, block: B:313:0x0497 */
    /* JADX WARN: Code duplicated, block: B:315:0x049f */
    /* JADX WARN: Code duplicated, block: B:316:0x04a2 */
    /* JADX WARN: Code duplicated, block: B:318:0x04aa */
    /* JADX WARN: Code duplicated, block: B:319:0x04ad */
    /* JADX WARN: Code duplicated, block: B:321:0x04b5 */
    /* JADX WARN: Code duplicated, block: B:322:0x04b9 */
    /* JADX WARN: Code duplicated, block: B:325:0x04c3 */
    /* JADX WARN: Code duplicated, block: B:327:0x04cb */
    /* JADX WARN: Code duplicated, block: B:328:0x04ce */
    /* JADX WARN: Code duplicated, block: B:330:0x04d6 */
    /* JADX WARN: Code duplicated, block: B:331:0x04d9 */
    /* JADX WARN: Code duplicated, block: B:333:0x04e1 */
    /* JADX WARN: Code duplicated, block: B:334:0x04e5 */
    /* JADX WARN: Code duplicated, block: B:336:0x04ed */
    /* JADX WARN: Code duplicated, block: B:337:0x04f1 */
    /* JADX WARN: Code duplicated, block: B:339:0x04f9 */
    /* JADX WARN: Code duplicated, block: B:340:0x04fd */
    /* JADX WARN: Code duplicated, block: B:342:0x0505 */
    /* JADX WARN: Code duplicated, block: B:343:0x0509 */
    /* JADX WARN: Code duplicated, block: B:345:0x0511 */
    /* JADX WARN: Code duplicated, block: B:346:0x0515 */
    /* JADX WARN: Code duplicated, block: B:348:0x051d */
    /* JADX WARN: Code duplicated, block: B:349:0x0521 */
    /* JADX WARN: Code duplicated, block: B:351:0x0529 */
    /* JADX WARN: Code duplicated, block: B:352:0x052d */
    /* JADX WARN: Code duplicated, block: B:354:0x0535 */
    /* JADX WARN: Code duplicated, block: B:355:0x0539 */
    /* JADX WARN: Code duplicated, block: B:357:0x0541 */
    /* JADX WARN: Code duplicated, block: B:358:0x0545 */
    /* JADX WARN: Code duplicated, block: B:360:0x054d */
    /* JADX WARN: Code duplicated, block: B:361:0x0551 */
    /* JADX WARN: Code duplicated, block: B:363:0x0559 */
    /* JADX WARN: Code duplicated, block: B:364:0x055d */
    /* JADX WARN: Code duplicated, block: B:366:0x0565 */
    /* JADX WARN: Code duplicated, block: B:367:0x0569 */
    /* JADX WARN: Code duplicated, block: B:369:0x0571 */
    /* JADX WARN: Code duplicated, block: B:370:0x0575 */
    /* JADX WARN: Code duplicated, block: B:372:0x057d */
    /* JADX WARN: Code duplicated, block: B:373:0x0581 */
    /* JADX WARN: Code duplicated, block: B:375:0x0589 */
    /* JADX WARN: Code duplicated, block: B:376:0x058d */
    /* JADX WARN: Code duplicated, block: B:378:0x0595 */
    /* JADX WARN: Code duplicated, block: B:379:0x0599 */
    /* JADX WARN: Code duplicated, block: B:381:0x05a1 */
    /* JADX WARN: Code duplicated, block: B:382:0x05a5 */
    /* JADX WARN: Code duplicated, block: B:384:0x05ad */
    /* JADX WARN: Code duplicated, block: B:385:0x05b1 */
    /* JADX WARN: Code duplicated, block: B:387:0x05b9 */
    /* JADX WARN: Code duplicated, block: B:388:0x05bd */
    /* JADX WARN: Code duplicated, block: B:390:0x05c5 */
    /* JADX WARN: Code duplicated, block: B:391:0x05c9 */
    /* JADX WARN: Code duplicated, block: B:393:0x05d1 */
    /* JADX WARN: Code duplicated, block: B:394:0x05d5 */
    /* JADX WARN: Code duplicated, block: B:396:0x05dd */
    /* JADX WARN: Code duplicated, block: B:397:0x05e1 */
    /* JADX WARN: Code duplicated, block: B:399:0x05e9 */
    /* JADX WARN: Code duplicated, block: B:400:0x05ed */
    /* JADX WARN: Code duplicated, block: B:402:0x05f5 */
    /* JADX WARN: Code duplicated, block: B:403:0x05f9 */
    /* JADX WARN: Code duplicated, block: B:405:0x0601 */
    /* JADX WARN: Code duplicated, block: B:406:0x0605 */
    /* JADX WARN: Code duplicated, block: B:408:0x060d */
    /* JADX WARN: Code duplicated, block: B:409:0x0611 */
    /* JADX WARN: Code duplicated, block: B:411:0x0619 */
    /* JADX WARN: Code duplicated, block: B:412:0x061d */
    /* JADX WARN: Code duplicated, block: B:414:0x0625 */
    /* JADX WARN: Code duplicated, block: B:415:0x0629 */
    /* JADX WARN: Code duplicated, block: B:417:0x0631 */
    /* JADX WARN: Code duplicated, block: B:418:0x0635 */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 */
    /* JADX WARN: Code duplicated, block: B:420:0x063d */
    /* JADX WARN: Code duplicated, block: B:421:0x0641 */
    /* JADX WARN: Code duplicated, block: B:423:0x0649 */
    /* JADX WARN: Code duplicated, block: B:424:0x064d */
    /* JADX WARN: Code duplicated, block: B:426:0x0655 */
    /* JADX WARN: Code duplicated, block: B:427:0x0658 */
    /* JADX WARN: Code duplicated, block: B:429:0x0660 */
    /* JADX WARN: Code duplicated, block: B:42:0x0083 */
    /* JADX WARN: Code duplicated, block: B:430:0x0663 */
    /* JADX WARN: Code duplicated, block: B:432:0x066b */
    /* JADX WARN: Code duplicated, block: B:433:0x066f */
    /* JADX WARN: Code duplicated, block: B:435:0x0677 */
    /* JADX WARN: Code duplicated, block: B:436:0x067b */
    /* JADX WARN: Code duplicated, block: B:438:0x0683 */
    /* JADX WARN: Code duplicated, block: B:439:0x0687 */
    /* JADX WARN: Code duplicated, block: B:441:0x068f */
    /* JADX WARN: Code duplicated, block: B:442:0x0693 */
    /* JADX WARN: Code duplicated, block: B:444:0x069b */
    /* JADX WARN: Code duplicated, block: B:445:0x069f */
    /* JADX WARN: Code duplicated, block: B:447:0x06a7 */
    /* JADX WARN: Code duplicated, block: B:448:0x06ab */
    /* JADX WARN: Code duplicated, block: B:450:0x06b3 */
    /* JADX WARN: Code duplicated, block: B:451:0x06b7 */
    /* JADX WARN: Code duplicated, block: B:453:0x06bf */
    /* JADX WARN: Code duplicated, block: B:454:0x06c3 */
    /* JADX WARN: Code duplicated, block: B:456:0x06cb */
    /* JADX WARN: Code duplicated, block: B:457:0x06cf */
    /* JADX WARN: Code duplicated, block: B:459:0x06d7 */
    /* JADX WARN: Code duplicated, block: B:460:0x06db */
    /* JADX WARN: Code duplicated, block: B:462:0x06e3 */
    /* JADX WARN: Code duplicated, block: B:463:0x06e7 */
    /* JADX WARN: Code duplicated, block: B:465:0x06ef */
    /* JADX WARN: Code duplicated, block: B:466:0x06f3 */
    /* JADX WARN: Code duplicated, block: B:468:0x06fb */
    /* JADX WARN: Code duplicated, block: B:469:0x06ff */
    /* JADX WARN: Code duplicated, block: B:471:0x0707 */
    /* JADX WARN: Code duplicated, block: B:472:0x070b */
    /* JADX WARN: Code duplicated, block: B:474:0x0713 */
    /* JADX WARN: Code duplicated, block: B:475:0x0717 */
    /* JADX WARN: Code duplicated, block: B:477:0x071f */
    /* JADX WARN: Code duplicated, block: B:478:0x0723 */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 */
    /* JADX WARN: Code duplicated, block: B:480:0x072b */
    /* JADX WARN: Code duplicated, block: B:481:0x072e */
    /* JADX WARN: Code duplicated, block: B:483:0x0736 */
    /* JADX WARN: Code duplicated, block: B:484:0x0739 */
    /* JADX WARN: Code duplicated, block: B:486:0x0741 */
    /* JADX WARN: Code duplicated, block: B:487:0x0744 */
    /* JADX WARN: Code duplicated, block: B:489:0x074c */
    /* JADX WARN: Code duplicated, block: B:490:0x074f */
    /* JADX WARN: Code duplicated, block: B:492:0x0757 */
    /* JADX WARN: Code duplicated, block: B:493:0x075a */
    /* JADX WARN: Code duplicated, block: B:495:0x0762 */
    /* JADX WARN: Code duplicated, block: B:496:0x0765 */
    /* JADX WARN: Code duplicated, block: B:498:0x076d */
    /* JADX WARN: Code duplicated, block: B:499:0x0770 */
    /* JADX WARN: Code duplicated, block: B:501:0x0778 */
    /* JADX WARN: Code duplicated, block: B:502:0x077b */
    /* JADX WARN: Code duplicated, block: B:504:0x0783 */
    /* JADX WARN: Code duplicated, block: B:505:0x0786 */
    /* JADX WARN: Code duplicated, block: B:507:0x078a */
    /* JADX WARN: Code duplicated, block: B:511:0x0794 */
    /* JADX WARN: Code duplicated, block: B:51:0x009f */
    /* JADX WARN: Code duplicated, block: B:532:? */
    /* JADX WARN: Code duplicated, block: B:533:? */
    /* JADX WARN: Code duplicated, block: B:534:? */
    /* JADX WARN: Code duplicated, block: B:535:? */
    /* JADX WARN: Code duplicated, block: B:536:? */
    /* JADX WARN: Code duplicated, block: B:537:? */
    /* JADX WARN: Code duplicated, block: B:538:? */
    /* JADX WARN: Code duplicated, block: B:539:? */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:540:? */
    /* JADX WARN: Code duplicated, block: B:541:? */
    /* JADX WARN: Code duplicated, block: B:542:? */
    /* JADX WARN: Code duplicated, block: B:543:? */
    /* JADX WARN: Code duplicated, block: B:544:? */
    /* JADX WARN: Code duplicated, block: B:545:? */
    /* JADX WARN: Code duplicated, block: B:546:? */
    /* JADX WARN: Code duplicated, block: B:547:? */
    /* JADX WARN: Code duplicated, block: B:548:? */
    /* JADX WARN: Code duplicated, block: B:549:? */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:550:? */
    /* JADX WARN: Code duplicated, block: B:551:? */
    /* JADX WARN: Code duplicated, block: B:552:? */
    /* JADX WARN: Code duplicated, block: B:553:? */
    /* JADX WARN: Code duplicated, block: B:554:? */
    /* JADX WARN: Code duplicated, block: B:555:? */
    /* JADX WARN: Code duplicated, block: B:556:? */
    /* JADX WARN: Code duplicated, block: B:557:? */
    /* JADX WARN: Code duplicated, block: B:558:? */
    /* JADX WARN: Code duplicated, block: B:559:? */
    /* JADX WARN: Code duplicated, block: B:560:? */
    /* JADX WARN: Code duplicated, block: B:561:? */
    /* JADX WARN: Code duplicated, block: B:562:? */
    /* JADX WARN: Code duplicated, block: B:563:? */
    /* JADX WARN: Code duplicated, block: B:564:? */
    /* JADX WARN: Code duplicated, block: B:565:? */
    /* JADX WARN: Code duplicated, block: B:566:? */
    /* JADX WARN: Code duplicated, block: B:567:? */
    /* JADX WARN: Code duplicated, block: B:568:? */
    /* JADX WARN: Code duplicated, block: B:569:? */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:570:? */
    /* JADX WARN: Code duplicated, block: B:571:? */
    /* JADX WARN: Code duplicated, block: B:572:? */
    /* JADX WARN: Code duplicated, block: B:573:? */
    /* JADX WARN: Code duplicated, block: B:574:? */
    /* JADX WARN: Code duplicated, block: B:575:? */
    /* JADX WARN: Code duplicated, block: B:576:? */
    /* JADX WARN: Code duplicated, block: B:577:? */
    /* JADX WARN: Code duplicated, block: B:578:? */
    /* JADX WARN: Code duplicated, block: B:579:? */
    /* JADX WARN: Code duplicated, block: B:57:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:580:? */
    /* JADX WARN: Code duplicated, block: B:581:? */
    /* JADX WARN: Code duplicated, block: B:582:? */
    /* JADX WARN: Code duplicated, block: B:583:? */
    /* JADX WARN: Code duplicated, block: B:584:? */
    /* JADX WARN: Code duplicated, block: B:585:? */
    /* JADX WARN: Code duplicated, block: B:586:? */
    /* JADX WARN: Code duplicated, block: B:587:? */
    /* JADX WARN: Code duplicated, block: B:588:? */
    /* JADX WARN: Code duplicated, block: B:589:? */
    /* JADX WARN: Code duplicated, block: B:590:? */
    /* JADX WARN: Code duplicated, block: B:591:? */
    /* JADX WARN: Code duplicated, block: B:592:? */
    /* JADX WARN: Code duplicated, block: B:593:? */
    /* JADX WARN: Code duplicated, block: B:594:? */
    /* JADX WARN: Code duplicated, block: B:595:? */
    /* JADX WARN: Code duplicated, block: B:596:? */
    /* JADX WARN: Code duplicated, block: B:597:? */
    /* JADX WARN: Code duplicated, block: B:598:? */
    /* JADX WARN: Code duplicated, block: B:599:? */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb */
    /* JADX WARN: Code duplicated, block: B:600:? */
    /* JADX WARN: Code duplicated, block: B:601:? */
    /* JADX WARN: Code duplicated, block: B:602:? */
    /* JADX WARN: Code duplicated, block: B:603:? */
    /* JADX WARN: Code duplicated, block: B:604:? */
    /* JADX WARN: Code duplicated, block: B:605:? */
    /* JADX WARN: Code duplicated, block: B:606:? */
    /* JADX WARN: Code duplicated, block: B:607:? */
    /* JADX WARN: Code duplicated, block: B:608:? */
    /* JADX WARN: Code duplicated, block: B:609:? */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd */
    /* JADX WARN: Code duplicated, block: B:610:? */
    /* JADX WARN: Code duplicated, block: B:611:? */
    /* JADX WARN: Code duplicated, block: B:612:? */
    /* JADX WARN: Code duplicated, block: B:613:? */
    /* JADX WARN: Code duplicated, block: B:614:? */
    /* JADX WARN: Code duplicated, block: B:615:? */
    /* JADX WARN: Code duplicated, block: B:616:? */
    /* JADX WARN: Code duplicated, block: B:617:? */
    /* JADX WARN: Code duplicated, block: B:618:? */
    /* JADX WARN: Code duplicated, block: B:619:? */
    /* JADX WARN: Code duplicated, block: B:620:? */
    /* JADX WARN: Code duplicated, block: B:621:? */
    /* JADX WARN: Code duplicated, block: B:622:? */
    /* JADX WARN: Code duplicated, block: B:623:? */
    /* JADX WARN: Code duplicated, block: B:624:? */
    /* JADX WARN: Code duplicated, block: B:625:? */
    /* JADX WARN: Code duplicated, block: B:626:? */
    /* JADX WARN: Code duplicated, block: B:627:? */
    /* JADX WARN: Code duplicated, block: B:628:? */
    /* JADX WARN: Code duplicated, block: B:629:? */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:630:? */
    /* JADX WARN: Code duplicated, block: B:631:? */
    /* JADX WARN: Code duplicated, block: B:632:? */
    /* JADX WARN: Code duplicated, block: B:633:? */
    /* JADX WARN: Code duplicated, block: B:634:? */
    /* JADX WARN: Code duplicated, block: B:635:? */
    /* JADX WARN: Code duplicated, block: B:636:? */
    /* JADX WARN: Code duplicated, block: B:637:? */
    /* JADX WARN: Code duplicated, block: B:638:? */
    /* JADX WARN: Code duplicated, block: B:639:? */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:640:? */
    /* JADX WARN: Code duplicated, block: B:641:? */
    /* JADX WARN: Code duplicated, block: B:642:? */
    /* JADX WARN: Code duplicated, block: B:643:? */
    /* JADX WARN: Code duplicated, block: B:644:? */
    /* JADX WARN: Code duplicated, block: B:645:? */
    /* JADX WARN: Code duplicated, block: B:646:? */
    /* JADX WARN: Code duplicated, block: B:647:? */
    /* JADX WARN: Code duplicated, block: B:648:? */
    /* JADX WARN: Code duplicated, block: B:649:? */
    /* JADX WARN: Code duplicated, block: B:650:? */
    /* JADX WARN: Code duplicated, block: B:651:? */
    /* JADX WARN: Code duplicated, block: B:652:? */
    /* JADX WARN: Code duplicated, block: B:653:? */
    /* JADX WARN: Code duplicated, block: B:654:? */
    /* JADX WARN: Code duplicated, block: B:655:? */
    /* JADX WARN: Code duplicated, block: B:656:? */
    /* JADX WARN: Code duplicated, block: B:657:? */
    /* JADX WARN: Code duplicated, block: B:658:? */
    /* JADX WARN: Code duplicated, block: B:659:? */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf */
    /* JADX WARN: Code duplicated, block: B:660:? */
    /* JADX WARN: Code duplicated, block: B:661:? */
    /* JADX WARN: Code duplicated, block: B:662:? */
    /* JADX WARN: Code duplicated, block: B:663:? */
    /* JADX WARN: Code duplicated, block: B:664:? */
    /* JADX WARN: Code duplicated, block: B:665:? */
    /* JADX WARN: Code duplicated, block: B:666:? */
    /* JADX WARN: Code duplicated, block: B:667:? */
    /* JADX WARN: Code duplicated, block: B:668:? */
    /* JADX WARN: Code duplicated, block: B:669:? */
    /* JADX WARN: Code duplicated, block: B:66:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:670:? */
    /* JADX WARN: Code duplicated, block: B:671:? */
    /* JADX WARN: Code duplicated, block: B:672:? */
    /* JADX WARN: Code duplicated, block: B:673:? */
    /* JADX WARN: Code duplicated, block: B:674:? */
    /* JADX WARN: Code duplicated, block: B:675:? */
    /* JADX WARN: Code duplicated, block: B:676:? */
    /* JADX WARN: Code duplicated, block: B:677:? */
    /* JADX WARN: Code duplicated, block: B:678:? */
    /* JADX WARN: Code duplicated, block: B:679:? */
    /* JADX WARN: Code duplicated, block: B:680:? */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:69:0x00db */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed */
    /* JADX WARN: Code duplicated, block: B:75:0x00ef */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:78:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd */
    /* JADX WARN: Code duplicated, block: B:82:0x0101 */
    /* JADX WARN: Code duplicated, block: B:85:0x010c */
    /* JADX WARN: Code duplicated, block: B:87:0x0114 */
    /* JADX WARN: Code duplicated, block: B:88:0x0118 */
    /* JADX WARN: Code duplicated, block: B:90:0x0120 */
    /* JADX WARN: Code duplicated, block: B:91:0x0124 */
    /* JADX WARN: Code duplicated, block: B:93:0x012c */
    /* JADX WARN: Code duplicated, block: B:94:0x0130 */
    /* JADX WARN: Code duplicated, block: B:96:0x0138 */
    /* JADX WARN: Code duplicated, block: B:97:0x013c */
    /* JADX WARN: Code duplicated, block: B:99:0x0144 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final boolean zzba(String str) {
        String str2;
        byte b;
        String str3;
        byte b2;
        boolean z = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzaba.class) {
            if (!zzc) {
                int i = Build.VERSION.SDK_INT;
                byte b3 = 28;
                byte b4 = -1;
                if (i <= 28) {
                    String str4 = Build.DEVICE;
                    switch (str4.hashCode()) {
                        case -1339091551:
                            b2 = !str4.equals("dangal") ? (byte) -1 : (byte) 1;
                            break;
                        case -1220081023:
                            b2 = !str4.equals("dangalFHD") ? (byte) -1 : (byte) 3;
                            break;
                        case -1220066608:
                            b2 = !str4.equals("dangalUHD") ? (byte) -1 : (byte) 2;
                            break;
                        case -1012436106:
                            b2 = !str4.equals("oneday") ? (byte) -1 : (byte) 7;
                            break;
                        case -760312546:
                            b2 = !str4.equals("aquaman") ? (byte) -1 : (byte) 0;
                            break;
                        case -64886864:
                            b2 = !str4.equals("magnolia") ? (byte) -1 : (byte) 4;
                            break;
                        case 3415681:
                            b2 = !str4.equals("once") ? (byte) -1 : (byte) 6;
                            break;
                        case 825323514:
                            b2 = !str4.equals("machuca") ? (byte) -1 : (byte) 5;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        default:
                            if (i <= 27 || !"HWEML".equals(Build.DEVICE)) {
                                str2 = Build.MODEL;
                                switch (str2.hashCode()) {
                                    case -349662828:
                                        if (!str2.equals("AFTJMST12")) {
                                            b = -1;
                                        } else {
                                            b = 6;
                                        }
                                        break;
                                    case -321033677:
                                        if (!str2.equals("AFTKMST12")) {
                                            b = -1;
                                        } else {
                                            b = 7;
                                        }
                                        break;
                                    case 2006354:
                                        if (!str2.equals("AFTA")) {
                                            b = -1;
                                        } else {
                                            b = 0;
                                        }
                                        break;
                                    case 2006367:
                                        if (!str2.equals("AFTN")) {
                                            b = -1;
                                        } else {
                                            b = 1;
                                        }
                                        break;
                                    case 2006371:
                                        if (!str2.equals("AFTR")) {
                                            b = -1;
                                        } else {
                                            b = 2;
                                        }
                                        break;
                                    case 1785421873:
                                        if (!str2.equals("AFTEU011")) {
                                            b = -1;
                                        } else {
                                            b = 3;
                                        }
                                        break;
                                    case 1785421876:
                                        if (!str2.equals("AFTEU014")) {
                                            b = -1;
                                        } else {
                                            b = 4;
                                        }
                                        break;
                                    case 1798172390:
                                        if (!str2.equals("AFTSO001")) {
                                            b = -1;
                                        } else {
                                            b = 8;
                                        }
                                        break;
                                    case 2119412532:
                                        if (!str2.equals("AFTEUFF014")) {
                                            b = -1;
                                        } else {
                                            b = 5;
                                        }
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    default:
                                        if (i <= 26) {
                                            str3 = Build.DEVICE;
                                            switch (str3.hashCode()) {
                                                case -2144781245:
                                                    if (!str3.equals("GIONEE_SWW1609")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 54;
                                                    }
                                                    break;
                                                case -2144781185:
                                                    if (!str3.equals("GIONEE_SWW1627")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 55;
                                                    }
                                                    break;
                                                case -2144781160:
                                                    if (!str3.equals("GIONEE_SWW1631")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 56;
                                                    }
                                                    break;
                                                case -2097309513:
                                                    if (!str3.equals("K50a40")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 74;
                                                    }
                                                    break;
                                                case -2022874474:
                                                    if (!str3.equals("CP8676_I02")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 22;
                                                    }
                                                    break;
                                                case -1978993182:
                                                    if (!str3.equals("NX541J")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 89;
                                                    }
                                                    break;
                                                case -1978990237:
                                                    if (!str3.equals("NX573J")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 90;
                                                    }
                                                    break;
                                                case -1936688988:
                                                    if (!str3.equals("PGN528")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 101;
                                                    }
                                                    break;
                                                case -1936688066:
                                                    if (!str3.equals("PGN610")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 102;
                                                    }
                                                    break;
                                                case -1936688065:
                                                    if (!str3.equals("PGN611")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 103;
                                                    }
                                                    break;
                                                case -1931988508:
                                                    if (!str3.equals("AquaPowerM")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 13;
                                                    }
                                                    break;
                                                case -1885099851:
                                                    if (!str3.equals("RAIJIN")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 116;
                                                    }
                                                    break;
                                                case -1696512866:
                                                    if (!str3.equals("XT1663")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 137;
                                                    }
                                                    break;
                                                case -1680025915:
                                                    if (!str3.equals("ComioS1")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 21;
                                                    }
                                                    break;
                                                case -1615810839:
                                                    if (!str3.equals("Phantom6")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 104;
                                                    }
                                                    break;
                                                case -1600724499:
                                                    if (!str3.equals("pacificrim")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 95;
                                                    }
                                                    break;
                                                case -1554255044:
                                                    if (!str3.equals("vernee_M5")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 130;
                                                    }
                                                    break;
                                                case -1481772737:
                                                    if (!str3.equals("panell_dl")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 97;
                                                    }
                                                    break;
                                                case -1481772730:
                                                    if (!str3.equals("panell_ds")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 98;
                                                    }
                                                    break;
                                                case -1481772729:
                                                    if (!str3.equals("panell_dt")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 99;
                                                    }
                                                    break;
                                                case -1320080169:
                                                    if (!str3.equals("GiONEE_GBL7319")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 52;
                                                    }
                                                    break;
                                                case -1217592143:
                                                    if (!str3.equals("BRAVIA_ATV2")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 18;
                                                    }
                                                    break;
                                                case -1180384755:
                                                    if (!str3.equals("iris60")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 70;
                                                    }
                                                    break;
                                                case -1139198265:
                                                    if (!str3.equals("Slate_Pro")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 118;
                                                    }
                                                    break;
                                                case -1052835013:
                                                    if (!str3.equals("namath")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 87;
                                                    }
                                                    break;
                                                case -993250464:
                                                    if (!str3.equals("A10-70F")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 5;
                                                    }
                                                    break;
                                                case -993250458:
                                                    if (!str3.equals("A10-70L")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 6;
                                                    }
                                                    break;
                                                case -965403638:
                                                    if (!str3.equals("s905x018")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 120;
                                                    }
                                                    break;
                                                case -958336948:
                                                    if (!str3.equals("ELUGA_Ray_X")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 34;
                                                    }
                                                    break;
                                                case -879245230:
                                                    if (!str3.equals("tcl_eu")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 126;
                                                    }
                                                    break;
                                                case -842500323:
                                                    if (!str3.equals("nicklaus_f")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 88;
                                                    }
                                                    break;
                                                case -821392978:
                                                    if (!str3.equals("A7000-a")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 9;
                                                    }
                                                    break;
                                                case -797483286:
                                                    if (!str3.equals("SVP-DTV15")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 119;
                                                    }
                                                    break;
                                                case -794946968:
                                                    if (!str3.equals("watson")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 131;
                                                    }
                                                    break;
                                                case -788334647:
                                                    if (!str3.equals("whyred")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 132;
                                                    }
                                                    break;
                                                case -782144577:
                                                    if (!str3.equals("OnePlus5T")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 91;
                                                    }
                                                    break;
                                                case -575125681:
                                                    if (!str3.equals("GiONEE_CBL7513")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 51;
                                                    }
                                                    break;
                                                case -521118391:
                                                    if (!str3.equals("GIONEE_GBL7360")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 53;
                                                    }
                                                    break;
                                                case -430914369:
                                                    if (!str3.equals("Pixi4-7_3G")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 105;
                                                    }
                                                    break;
                                                case -290434366:
                                                    if (!str3.equals("taido_row")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 121;
                                                    }
                                                    break;
                                                case -282781963:
                                                    if (!str3.equals("BLACK-1X")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 17;
                                                    }
                                                    break;
                                                case -277133239:
                                                    if (!str3.equals("Z12_PRO")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 138;
                                                    }
                                                    break;
                                                case -173639913:
                                                    if (!str3.equals("ELUGA_A3_Pro")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 31;
                                                    }
                                                    break;
                                                case -56598463:
                                                    if (!str3.equals("woods_fn")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 134;
                                                    }
                                                    break;
                                                case 2126:
                                                    if (!str3.equals("C1")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 20;
                                                    }
                                                    break;
                                                case 2564:
                                                    if (!str3.equals("Q5")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 113;
                                                    }
                                                    break;
                                                case 2715:
                                                    if (!str3.equals("V1")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 127;
                                                    }
                                                    break;
                                                case 2719:
                                                    if (!str3.equals("V5")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 129;
                                                    }
                                                    break;
                                                case 3091:
                                                    if (!str3.equals("b5")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 16;
                                                    }
                                                    break;
                                                case 3483:
                                                    if (!str3.equals("mh")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 84;
                                                    }
                                                    break;
                                                case 73405:
                                                    if (!str3.equals("JGZ")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 73;
                                                    }
                                                    break;
                                                case 75537:
                                                    if (!str3.equals("M04")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 79;
                                                    }
                                                    break;
                                                case 75739:
                                                    if (!str3.equals("M5c")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 80;
                                                    }
                                                    break;
                                                case 76779:
                                                    if (!str3.equals("MX6")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 86;
                                                    }
                                                    break;
                                                case 78669:
                                                    if (!str3.equals("P85")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 94;
                                                    }
                                                    break;
                                                case 79305:
                                                    if (!str3.equals("PLE")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 107;
                                                    }
                                                    break;
                                                case 80618:
                                                    if (!str3.equals("QX1")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 115;
                                                    }
                                                    break;
                                                case 88274:
                                                    if (!str3.equals("Z80")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 139;
                                                    }
                                                    break;
                                                case 98846:
                                                    if (!str3.equals("cv1")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 26;
                                                    }
                                                    break;
                                                case 98848:
                                                    if (!str3.equals("cv3")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 27;
                                                    }
                                                    break;
                                                case 99329:
                                                    if (!str3.equals("deb")) {
                                                        b3 = -1;
                                                    }
                                                    break;
                                                case 101481:
                                                    if (!str3.equals("flo")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 49;
                                                    }
                                                    break;
                                                case 1513190:
                                                    if (!str3.equals("1601")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 0;
                                                    }
                                                    break;
                                                case 1514184:
                                                    if (!str3.equals("1713")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 1;
                                                    }
                                                    break;
                                                case 1514185:
                                                    if (!str3.equals("1714")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 2;
                                                    }
                                                    break;
                                                case 2133089:
                                                    if (!str3.equals("F01H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 36;
                                                    }
                                                    break;
                                                case 2133091:
                                                    if (!str3.equals("F01J")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 37;
                                                    }
                                                    break;
                                                case 2133120:
                                                    if (!str3.equals("F02H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 38;
                                                    }
                                                    break;
                                                case 2133151:
                                                    if (!str3.equals("F03H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 39;
                                                    }
                                                    break;
                                                case 2133182:
                                                    if (!str3.equals("F04H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 40;
                                                    }
                                                    break;
                                                case 2133184:
                                                    if (!str3.equals("F04J")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 41;
                                                    }
                                                    break;
                                                case 2436959:
                                                    if (!str3.equals("P681")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 93;
                                                    }
                                                    break;
                                                case 2463773:
                                                    if (!str3.equals("Q350")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 109;
                                                    }
                                                    break;
                                                case 2464648:
                                                    if (!str3.equals("Q427")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 111;
                                                    }
                                                    break;
                                                case 2689555:
                                                    if (!str3.equals("XE2X")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 136;
                                                    }
                                                    break;
                                                case 3154429:
                                                    if (!str3.equals("fugu")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 50;
                                                    }
                                                    break;
                                                case 3284551:
                                                    if (!str3.equals("kate")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 75;
                                                    }
                                                    break;
                                                case 3351335:
                                                    if (!str3.equals("mido")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 85;
                                                    }
                                                    break;
                                                case 3386211:
                                                    if (!str3.equals("p212")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 92;
                                                    }
                                                    break;
                                                case 41325051:
                                                    if (!str3.equals("MEIZU_M5")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 83;
                                                    }
                                                    break;
                                                case 51349633:
                                                    if (!str3.equals("601LV")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 3;
                                                    }
                                                    break;
                                                case 51350594:
                                                    if (!str3.equals("602LV")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 4;
                                                    }
                                                    break;
                                                case 55178625:
                                                    if (!str3.equals("Aura_Note_2")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 15;
                                                    }
                                                    break;
                                                case 61542055:
                                                    if (!str3.equals("A1601")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 7;
                                                    }
                                                    break;
                                                case 65355429:
                                                    if (!str3.equals("E5643")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 30;
                                                    }
                                                    break;
                                                case 66214468:
                                                    if (!str3.equals("F3111")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 42;
                                                    }
                                                    break;
                                                case 66214470:
                                                    if (!str3.equals("F3113")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 43;
                                                    }
                                                    break;
                                                case 66214473:
                                                    if (!str3.equals("F3116")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 44;
                                                    }
                                                    break;
                                                case 66215429:
                                                    if (!str3.equals("F3211")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 45;
                                                    }
                                                    break;
                                                case 66215431:
                                                    if (!str3.equals("F3213")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 46;
                                                    }
                                                    break;
                                                case 66215433:
                                                    if (!str3.equals("F3215")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 47;
                                                    }
                                                    break;
                                                case 66216390:
                                                    if (!str3.equals("F3311")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 48;
                                                    }
                                                    break;
                                                case 76402249:
                                                    if (!str3.equals("PRO7S")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 108;
                                                    }
                                                    break;
                                                case 76404105:
                                                    if (!str3.equals("Q4260")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 110;
                                                    }
                                                    break;
                                                case 76404911:
                                                    if (!str3.equals("Q4310")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 112;
                                                    }
                                                    break;
                                                case 80963634:
                                                    if (!str3.equals("V23GB")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 128;
                                                    }
                                                    break;
                                                case 82882791:
                                                    if (!str3.equals("X3_HK")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 135;
                                                    }
                                                    break;
                                                case 98715550:
                                                    if (!str3.equals("i9031")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 67;
                                                    }
                                                    break;
                                                case 101370885:
                                                    if (!str3.equals("l5460")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 76;
                                                    }
                                                    break;
                                                case 102844228:
                                                    if (!str3.equals("le_x6")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 77;
                                                    }
                                                    break;
                                                case 165221241:
                                                    if (!str3.equals("A2016a40")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 8;
                                                    }
                                                    break;
                                                case 182191441:
                                                    if (!str3.equals("CPY83_I00")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 25;
                                                    }
                                                    break;
                                                case 245388979:
                                                    if (!str3.equals("marino_f")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 82;
                                                    }
                                                    break;
                                                case 287431619:
                                                    if (!str3.equals("griffin")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 60;
                                                    }
                                                    break;
                                                case 307593612:
                                                    if (!str3.equals("A7010a48")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 11;
                                                    }
                                                    break;
                                                case 308517133:
                                                    if (!str3.equals("A7020a48")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 12;
                                                    }
                                                    break;
                                                case 316215098:
                                                    if (!str3.equals("TB3-730F")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 122;
                                                    }
                                                    break;
                                                case 316215116:
                                                    if (!str3.equals("TB3-730X")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 123;
                                                    }
                                                    break;
                                                case 316246811:
                                                    if (!str3.equals("TB3-850F")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 124;
                                                    }
                                                    break;
                                                case 316246818:
                                                    if (!str3.equals("TB3-850M")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 125;
                                                    }
                                                    break;
                                                case 407160593:
                                                    if (!str3.equals("Pixi5-10_4G")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 106;
                                                    }
                                                    break;
                                                case 507412548:
                                                    if (!str3.equals("QM16XE_U")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 114;
                                                    }
                                                    break;
                                                case 793982701:
                                                    if (!str3.equals("GIONEE_WBL5708")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 57;
                                                    }
                                                    break;
                                                case 794038622:
                                                    if (!str3.equals("GIONEE_WBL7365")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 58;
                                                    }
                                                    break;
                                                case 794040393:
                                                    if (!str3.equals("GIONEE_WBL7519")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 59;
                                                    }
                                                    break;
                                                case 835649806:
                                                    if (!str3.equals("manning")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 81;
                                                    }
                                                    break;
                                                case 917340916:
                                                    if (!str3.equals("A7000plus")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 10;
                                                    }
                                                    break;
                                                case 958008161:
                                                    if (!str3.equals("j2xlteins")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 72;
                                                    }
                                                    break;
                                                case 1060579533:
                                                    if (!str3.equals("panell_d")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 96;
                                                    }
                                                    break;
                                                case 1150207623:
                                                    if (!str3.equals("LS-5017")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 78;
                                                    }
                                                    break;
                                                case 1176899427:
                                                    if (!str3.equals("itel_S41")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 71;
                                                    }
                                                    break;
                                                case 1280332038:
                                                    if (!str3.equals("hwALE-H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 62;
                                                    }
                                                    break;
                                                case 1306947716:
                                                    if (!str3.equals("EverStar_S")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 35;
                                                    }
                                                    break;
                                                case 1349174697:
                                                    if (!str3.equals("htc_e56ml_dtul")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 61;
                                                    }
                                                    break;
                                                case 1522194893:
                                                    if (!str3.equals("woods_f")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 133;
                                                    }
                                                    break;
                                                case 1691543273:
                                                    if (!str3.equals("CPH1609")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 23;
                                                    }
                                                    break;
                                                case 1691544261:
                                                    if (!str3.equals("CPH1715")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 24;
                                                    }
                                                    break;
                                                case 1709443163:
                                                    if (!str3.equals("iball8735_9806")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 68;
                                                    }
                                                    break;
                                                case 1865889110:
                                                    if (!str3.equals("santoni")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 117;
                                                    }
                                                    break;
                                                case 1906253259:
                                                    if (!str3.equals("PB2-670M")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 100;
                                                    }
                                                    break;
                                                case 1977196784:
                                                    if (!str3.equals("Infinix-X572")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 69;
                                                    }
                                                    break;
                                                case 2006372676:
                                                    if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 19;
                                                    }
                                                    break;
                                                case 2019281702:
                                                    if (!str3.equals("DM-01K")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 29;
                                                    }
                                                    break;
                                                case 2029784656:
                                                    if (!str3.equals("HWBLN-H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 63;
                                                    }
                                                    break;
                                                case 2030379515:
                                                    if (!str3.equals("HWCAM-H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 64;
                                                    }
                                                    break;
                                                case 2033393791:
                                                    if (!str3.equals("ASUS_X00AD_2")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 14;
                                                    }
                                                    break;
                                                case 2047190025:
                                                    if (!str3.equals("ELUGA_Note")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 32;
                                                    }
                                                    break;
                                                case 2047252157:
                                                    if (!str3.equals("ELUGA_Prim")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 33;
                                                    }
                                                    break;
                                                case 2048319463:
                                                    if (!str3.equals("HWVNS-H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 65;
                                                    }
                                                    break;
                                                case 2048855701:
                                                    if (!str3.equals("HWWAS-H")) {
                                                        b3 = -1;
                                                    } else {
                                                        b3 = 66;
                                                    }
                                                    break;
                                                default:
                                                    b3 = -1;
                                                    break;
                                            }
                                            switch (b3) {
                                                default:
                                                    if (str2.hashCode() == -594534941 && str2.equals("JSN-L21")) {
                                                        b4 = 0;
                                                    }
                                                    if (b4 == 0) {
                                                    }
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case 32:
                                                case 33:
                                                case 34:
                                                case 35:
                                                case 36:
                                                case 37:
                                                case 38:
                                                case 39:
                                                case 40:
                                                case 41:
                                                case 42:
                                                case 43:
                                                case 44:
                                                case 45:
                                                case 46:
                                                case 47:
                                                case 48:
                                                case 49:
                                                case 50:
                                                case 51:
                                                case 52:
                                                case 53:
                                                case 54:
                                                case 55:
                                                case 56:
                                                case 57:
                                                case 58:
                                                case 59:
                                                case 60:
                                                case 61:
                                                case 62:
                                                case 63:
                                                case 64:
                                                case 65:
                                                case 66:
                                                case 67:
                                                case 68:
                                                case 69:
                                                case 70:
                                                case 71:
                                                case 72:
                                                case 73:
                                                case 74:
                                                case 75:
                                                case 76:
                                                case 77:
                                                case 78:
                                                case 79:
                                                case 80:
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 84:
                                                case 85:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case 89:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case 93:
                                                case 94:
                                                case 95:
                                                case 96:
                                                case 97:
                                                case 98:
                                                case 99:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case 112:
                                                case 113:
                                                case 114:
                                                case 115:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case 123:
                                                case 124:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 132:
                                                case 133:
                                                case 134:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                    z = true;
                                                    break;
                                            }
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        z = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            z = true;
                            break;
                    }
                } else if (i <= 27) {
                    str2 = Build.MODEL;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b = -1;
                            } else {
                                b = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b = -1;
                            } else {
                                b = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b = -1;
                            } else {
                                b = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b = -1;
                            } else {
                                b = 5;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        default:
                            if (i <= 26) {
                                str3 = Build.DEVICE;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 54;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 55;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 22;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 89;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 90;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 13;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 21;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 95;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 52;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 18;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 70;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 87;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 88;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 91;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 51;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 53;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 31;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 20;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 127;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 16;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 84;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 73;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 79;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 94;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 26;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 27;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b3 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 49;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 37;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 38;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 39;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 40;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 93;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 50;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 75;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 85;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 92;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 83;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 15;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 30;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 45;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 46;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 47;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 67;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 25;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 11;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 12;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 57;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 81;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 72;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 71;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 62;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 35;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 23;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 24;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 68;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 69;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 29;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 63;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 14;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 65;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 66;
                                        }
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                switch (b3) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            b4 = 0;
                                        }
                                        if (b4 == 0) {
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                    case 58:
                                    case 59:
                                    case 60:
                                    case 61:
                                    case 62:
                                    case 63:
                                    case 64:
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                    case 71:
                                    case 72:
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case 89:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 94:
                                    case 95:
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case 112:
                                    case 113:
                                    case 114:
                                    case 115:
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                        z = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z = true;
                            break;
                    }
                } else {
                    str2 = Build.MODEL;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b = -1;
                            } else {
                                b = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b = -1;
                            } else {
                                b = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b = -1;
                            } else {
                                b = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b = -1;
                            } else {
                                b = 5;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        default:
                            if (i <= 26) {
                                str3 = Build.DEVICE;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 54;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 55;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 22;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 89;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 90;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 13;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 21;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 95;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 52;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 18;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 70;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 87;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 88;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 91;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 51;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 53;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 31;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 20;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 127;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 16;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 84;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 73;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 79;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 94;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 26;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 27;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b3 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 49;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 37;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 38;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 39;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 40;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 93;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 50;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 75;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 85;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 92;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 83;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 15;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 30;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 45;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 46;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 47;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 67;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 25;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 11;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 12;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 57;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 81;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 72;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 71;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 62;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 35;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 23;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 24;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 68;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 69;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 29;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 63;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 14;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 65;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 66;
                                        }
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                switch (b3) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            b4 = 0;
                                        }
                                        if (b4 == 0) {
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                    case 58:
                                    case 59:
                                    case 60:
                                    case 61:
                                    case 62:
                                    case 63:
                                    case 64:
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                    case 71:
                                    case 72:
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case 89:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 94:
                                    case 95:
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case 112:
                                    case 113:
                                    case 114:
                                    case 115:
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                        z = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z = true;
                            break;
                    }
                }
                zzd = z;
                zzc = true;
            }
        }
        return zzd;
    }

    public static final boolean zzbb(zzti zztiVar) {
        return Build.VERSION.SDK_INT >= 35 && zztiVar.zzh;
    }

    public final void zzD() {
        this.zzA = 0;
        this.zzz = zzi().zzb();
        this.zzF = 0L;
        this.zzG = 0;
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzx();
        } else {
            this.zzi.zzd();
        }
    }

    public final String zzU() {
        return "MediaCodecVideoRenderer";
    }

    @CallSuper
    public final void zzaH(zzhs zzhsVar) throws zzin {
        this.zzR = 0;
        this.zzC++;
    }

    public final boolean zzaR() {
        return this.zzD == null || this.zzE || zzaM() || zzav() != -9223372036854775807L;
    }

    public final void zzaX(long j) {
        zzid zzidVar = ((zztp) this).zza;
        zzidVar.zzk += j;
        zzidVar.zzl++;
        this.zzF += j;
        this.zzG++;
    }

    public final void zzu(int i, @Nullable Object obj) throws zzin {
        if (i == 1) {
            zzbi(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            zzabo zzaboVar = (zzabo) obj;
            this.zzM = zzaboVar;
            zzacn zzacnVar = this.zzp;
            if (zzacnVar != null) {
                zzacnVar.zzv(zzaboVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.zzL != iIntValue) {
                this.zzL = iIntValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.zzx = iIntValue2;
            zztf zztfVarZzaB = zzaB();
            if (zztfVarZzaB != null) {
                zztfVarZzaB.zzr(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.zzy = iIntValue3;
            zzacn zzacnVar2 = this.zzp;
            if (zzacnVar2 != null) {
                zzacnVar2.zzq(iIntValue3);
                return;
            } else {
                this.zzi.zzh(iIntValue3);
                return;
            }
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbz.zza)) {
                zzacn zzacnVar3 = this.zzp;
                if (zzacnVar3 == null || !zzacnVar3.zzC()) {
                    return;
                }
                zzacnVar3.zzm();
                return;
            }
            this.zzs = list;
            zzacn zzacnVar4 = this.zzp;
            if (zzacnVar4 != null) {
                zzacnVar4.zzu(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            zzeo zzeoVar = (zzeo) obj;
            if (zzeoVar.zzb() == 0 || zzeoVar.zza() == 0) {
                return;
            }
            this.zzv = zzeoVar;
            zzacn zzacnVar5 = this.zzp;
            if (zzacnVar5 != null) {
                Surface surface = this.zzt;
                zzdd.zzb(surface);
                zzacnVar5.zzs(surface, zzeoVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.zzK = ((Integer) obj).intValue();
                zztf zztfVarZzaB2 = zzaB();
                if (zztfVarZzaB2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.zzK));
                    zztfVarZzaB2.zzq(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.zzt;
                zzbi(null);
                obj.getClass();
                ((zzaba) obj).zzu(1, surface2);
                break;
            case 18:
                boolean z = this.zzD != null;
                zzmh zzmhVar = (zzmh) obj;
                this.zzD = zzmhVar;
                if (z != (zzmhVar != null)) {
                    zzaV();
                }
                break;
            default:
                super.zzu(i, obj);
                break;
        }
    }

    public final void zzx() {
        this.zzJ = null;
        this.zzO = -9223372036854775807L;
        this.zzw = false;
        this.zzE = true;
        try {
            super.zzx();
        } finally {
            zzach zzachVar = this.zzg;
            zzachVar.zzm(((zztp) this).zza);
            zzachVar.zzt(zzcd.zza);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 */
    public static int zzad(zzti zztiVar, zzz zzzVar) {
        int i = zzzVar.zzv;
        int i2 = zzzVar.zzw;
        if (i != -1 && i2 != -1) {
            String str = zzzVar.zzo;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                int i3 = zzuc.zza;
                Pair pairZza = zzdk.zza(zzzVar);
                if (pairZza == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairZza.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            int i4 = 4;
            switch (str) {
                case "video/3gpp":
                case "video/mp4v-es":
                case "video/av01":
                case "video/x-vnd.on2.vp8":
                    return ((i * i2) * 3) / i4;
                case "video/hevc":
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case "video/avc":
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !zztiVar.zzf)))) {
                        String str3 = zzex.zza;
                        return ((((i + 15) / 16) * ((i2 + 15) / 16)) * 768) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    i4 = 8;
                    return ((i * i2) * 3) / i4;
            }
        }
        return -1;
    }

    public static int zzae(zzti zztiVar, zzz zzzVar) {
        int i = zzzVar.zzp;
        if (i == -1) {
            return zzad(zztiVar, zzzVar);
        }
        List list = zzzVar.zzr;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    @Nullable
    private final Surface zzbc(zzti zztiVar) {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            return zzacnVar.zzb();
        }
        Surface surface = this.zzt;
        if (surface != null) {
            return surface;
        }
        if (zzbb(zztiVar)) {
            return null;
        }
        zzdd.zzf(zzaZ(zztiVar));
        zzabd zzabdVar = this.zzu;
        if (zzabdVar != null) {
            if (zzabdVar.zza != zztiVar.zzf) {
                zzbh();
            }
        }
        if (this.zzu == null) {
            this.zzu = zzabd.zza(this.zze, zztiVar.zzf);
        }
        return this.zzu;
    }

    private static List zzbd(Context context, zztr zztrVar, zzz zzzVar, boolean z, boolean z2) throws zztw {
        String str = zzzVar.zzo;
        if (str == null) {
            return zzfyf.zzn();
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            List listZzc = zzuc.zzc(zztrVar, zzzVar, z, z2);
            if (!listZzc.isEmpty()) {
                return listZzc;
            }
        }
        return zzuc.zze(zztrVar, zzzVar, z, z2);
    }

    private final void zzbe() {
        zzcd zzcdVar = this.zzJ;
        if (zzcdVar != null) {
            this.zzg.zzt(zzcdVar);
        }
    }

    private final void zzbf(long j, long j2, zzz zzzVar) {
        zzabo zzaboVar = this.zzM;
        if (zzaboVar != null) {
            zzaboVar.zzcT(j, j2, zzzVar, zzay());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzbg() {
        this.zzg.zzq(this.zzt);
        this.zzw = true;
    }

    private final void zzbh() {
        zzabd zzabdVar = this.zzu;
        if (zzabdVar != null) {
            zzabdVar.release();
            this.zzu = null;
        }
    }

    private final void zzbi(@Nullable Object obj) throws zzin {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzt == surface) {
            if (surface != null) {
                zzbe();
                Surface surface2 = this.zzt;
                if (surface2 == null || !this.zzw) {
                    return;
                }
                this.zzg.zzq(surface2);
                return;
            }
            return;
        }
        this.zzt = surface;
        if (this.zzp == null) {
            this.zzi.zzk(surface);
        }
        this.zzw = false;
        int iZzcU = zzcU();
        zztf zztfVarZzaB = zzaB();
        if (zztfVarZzaB != null && this.zzp == null) {
            zzti zztiVarZzaD = zzaD();
            zztiVarZzaD.getClass();
            if (!zzbj(zztiVarZzaD) || this.zzn) {
                zzaI();
                zzaF();
            } else {
                Surface surfaceZzbc = zzbc(zztiVarZzaD);
                if (surfaceZzbc != null) {
                    zztfVarZzaB.zzp(surfaceZzbc);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    zztfVarZzaB.zzi();
                }
            }
        }
        if (surface != null) {
            zzbe();
        } else {
            this.zzJ = null;
            zzacn zzacnVar = this.zzp;
            if (zzacnVar != null) {
                zzacnVar.zzi();
            }
        }
        if (iZzcU == 2) {
            zzacn zzacnVar2 = this.zzp;
            if (zzacnVar2 != null) {
                zzacnVar2.zzk(true);
            } else {
                this.zzi.zzc(true);
            }
        }
    }

    private final boolean zzbj(zzti zztiVar) {
        if (this.zzp != null) {
            return true;
        }
        Surface surface = this.zzt;
        return (surface != null && surface.isValid()) || zzbb(zztiVar) || zzaZ(zztiVar);
    }

    public final void zzA() {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar == null || !this.zzf) {
            return;
        }
        zzacnVar.zzn();
    }

    public final void zzE() {
        if (this.zzA > 0) {
            long jZzb = zzi().zzb();
            this.zzg.zzn(this.zzA, jZzb - this.zzz);
            this.zzA = 0;
            this.zzz = jZzb;
        }
        int i = this.zzG;
        if (i != 0) {
            this.zzg.zzr(this.zzF, i);
            this.zzF = 0L;
            this.zzG = 0;
        }
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzy();
        } else {
            this.zzi.zze();
        }
    }

    @CallSuper
    public final void zzV(long j, long j2) throws zzin {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            try {
                zzacnVar.zzo(j, j2);
            } catch (zzacm e) {
                throw zzcX(e, e.zza, false, 7001);
            }
        }
        super.zzV(j, j2);
    }

    public final float zzZ(float f, zzz zzzVar, zzz[] zzzVarArr) {
        zzti zztiVarZzaD;
        float fMax = -1.0f;
        for (zzz zzzVar2 : zzzVarArr) {
            float f2 = zzzVar2.zzz;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.zzD == null || (zztiVarZzaD = zzaD()) == null) {
            return f3;
        }
        float fZza = zztiVarZzaD.zza(zzzVar.zzv, zzzVar.zzw);
        return f3 != -1.0f ? Math.max(f3, fZza) : fZza;
    }

    public final zzth zzaC(Throwable th, @Nullable zzti zztiVar) {
        return new zzaau(th, zztiVar, this.zzt);
    }

    @CallSuper
    public final boolean zzaP(zzz zzzVar) throws zzin {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar == null || zzacnVar.zzC()) {
            return true;
        }
        try {
            zzacnVar.zzA(zzzVar);
            return true;
        } catch (zzacm e) {
            throw zzcX(e, zzzVar, false, 7000);
        }
    }

    public final void zzaW(int i, int i2) {
        zzid zzidVar = ((zztp) this).zza;
        zzidVar.zzh += i;
        int i3 = i + i2;
        zzidVar.zzg += i3;
        this.zzA += i3;
        int i4 = this.zzB + i3;
        this.zzB = i4;
        zzidVar.zzi = Math.max(i4, zzidVar.zzi);
    }

    public final boolean zzaY(long j, long j2, long j3, boolean z, boolean z2) throws zzin {
        int iZzd;
        if (this.zzp != null && this.zzf) {
            j2 -= -this.zzN;
        }
        long j4 = this.zzk;
        if (j4 != -9223372036854775807L) {
            this.zzQ = j2 > zzf() + 200000 && j < j4;
        }
        if (j >= -500000 || z || (iZzd = zzd(j2)) == 0) {
            return false;
        }
        if (z2) {
            zzid zzidVar = ((zztp) this).zza;
            int i = zzidVar.zzd + iZzd;
            zzidVar.zzd = i;
            zzidVar.zzf += this.zzC;
            zzidVar.zzd = i + this.zzl.size();
        } else {
            ((zztp) this).zza.zzj++;
            zzaW(iZzd + this.zzl.size(), this.zzC);
        }
        zzaL();
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzj(false);
        }
        return true;
    }

    public final boolean zzaZ(zzti zztiVar) {
        return !zzba(zztiVar.zza) && (!zztiVar.zzf || zzabd.zzb(this.zze));
    }

    public final int zzaa(zztr zztrVar, zzz zzzVar) throws zztw {
        boolean z;
        String str = zzzVar.zzo;
        if (!zzay.zzj(str)) {
            return 128;
        }
        Context context = this.zze;
        int i = 0;
        boolean z2 = zzzVar.zzs != null;
        List listZzbd = zzbd(context, zztrVar, zzzVar, z2, false);
        if (z2 && listZzbd.isEmpty()) {
            listZzbd = zzbd(context, zztrVar, zzzVar, false, false);
        }
        if (listZzbd.isEmpty()) {
            return 129;
        }
        if (!zztp.zzaU(zzzVar)) {
            return 130;
        }
        zzti zztiVar = (zzti) listZzbd.get(0);
        boolean zZzf = zztiVar.zzf(zzzVar);
        if (!zZzf) {
            int i2 = 1;
            while (true) {
                if (i2 >= listZzbd.size()) {
                    z = true;
                    break;
                }
                zzti zztiVar2 = (zzti) listZzbd.get(i2);
                if (zztiVar2.zzf(zzzVar)) {
                    zZzf = true;
                    z = false;
                    zztiVar = zztiVar2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = true != zZzf ? 3 : 4;
        int i4 = true != zztiVar.zzg(zzzVar) ? 8 : 16;
        int i5 = true != zztiVar.zzg ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            i6 = 256;
        }
        if (zZzf) {
            List listZzbd2 = zzbd(context, zztrVar, zzzVar, z2, true);
            if (!listZzbd2.isEmpty()) {
                zzti zztiVar3 = (zzti) zzuc.zzf(listZzbd2, zzzVar).get(0);
                if (zztiVar3.zzf(zzzVar) && zztiVar3.zzg(zzzVar)) {
                    i = 32;
                }
            }
        }
        return i6 | i3 | i4 | i | i5;
    }

    public final zztc zzag(zzti zztiVar, zzz zzzVar, @Nullable MediaCrypto mediaCrypto, float f) {
        int i;
        int i2;
        zzaaz zzaazVar;
        Point pointZzb;
        int i3;
        zzz[] zzzVarArr;
        byte b;
        boolean z;
        int iZzad;
        zzz[] zzzVarArrZzT = zzT();
        int length = zzzVarArrZzT.length;
        int iZzae = zzae(zztiVar, zzzVar);
        int i4 = zzzVar.zzw;
        int i5 = zzzVar.zzv;
        if (length == 1) {
            if (iZzae != -1 && (iZzad = zzad(zztiVar, zzzVar)) != -1) {
                iZzae = Math.min((int) (iZzae * 1.5f), iZzad);
            }
            zzaazVar = new zzaaz(i5, i4, iZzae);
            i = i4;
            i2 = i5;
        } else {
            int iMax = i4;
            int iMax2 = i5;
            int i6 = 0;
            boolean z2 = false;
            while (i6 < length) {
                zzz zzzVarZzan = zzzVarArrZzT[i6];
                zzk zzkVar = zzzVar.zzE;
                if (zzkVar != null && zzzVarZzan.zzE == null) {
                    zzx zzxVarZzb = zzzVarZzan.zzb();
                    zzxVarZzb.zzF(zzkVar);
                    zzzVarZzan = zzxVarZzb.zzan();
                }
                if (zztiVar.zzc(zzzVar, zzzVarZzan).zzd != 0) {
                    int i7 = zzzVarZzan.zzv;
                    b = -1;
                    if (i7 != -1) {
                        zzzVarArr = zzzVarArrZzT;
                        if (zzzVarZzan.zzw != -1) {
                            z = false;
                        }
                        z2 |= z;
                        iMax2 = Math.max(iMax2, i7);
                        iMax = Math.max(iMax, zzzVarZzan.zzw);
                        iZzae = Math.max(iZzae, zzae(zztiVar, zzzVarZzan));
                    } else {
                        zzzVarArr = zzzVarArrZzT;
                    }
                    z = true;
                    z2 |= z;
                    iMax2 = Math.max(iMax2, i7);
                    iMax = Math.max(iMax, zzzVarZzan.zzw);
                    iZzae = Math.max(iZzae, zzae(zztiVar, zzzVarZzan));
                } else {
                    zzzVarArr = zzzVarArrZzT;
                    b = -1;
                }
                i6++;
                zzzVarArrZzT = zzzVarArr;
            }
            if (z2) {
                zzea.zzf("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax2 + "x" + iMax);
                boolean z3 = i4 > i5;
                int i8 = z3 ? i4 : i5;
                int i9 = true != z3 ? i4 : i5;
                int[] iArr = zzb;
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        float f2 = i9;
                        i = i4;
                        float f3 = i8;
                        i2 = i5;
                        int i11 = iArr[i10];
                        int[] iArr2 = iArr;
                        float f4 = i11;
                        if (i11 > i8 && (i3 = (int) (f4 * (f2 / f3))) > i9) {
                            int i12 = true != z3 ? i11 : i3;
                            if (true != z3) {
                                i11 = i3;
                            }
                            pointZzb = zztiVar.zzb(i12, i11);
                            float f5 = zzzVar.zzz;
                            if (pointZzb != null) {
                                if (zztiVar.zzh(pointZzb.x, pointZzb.y, f5)) {
                                    break;
                                }
                            }
                            i10++;
                            i4 = i;
                            i5 = i2;
                            iArr = iArr2;
                            z3 = z3;
                        }
                    } else {
                        i = i4;
                        i2 = i5;
                    }
                    pointZzb = null;
                    break;
                }
                if (pointZzb != null) {
                    iMax2 = Math.max(iMax2, pointZzb.x);
                    iMax = Math.max(iMax, pointZzb.y);
                    zzx zzxVarZzb2 = zzzVar.zzb();
                    zzxVarZzb2.zzam(iMax2);
                    zzxVarZzb2.zzQ(iMax);
                    iZzae = Math.max(iZzae, zzad(zztiVar, zzxVarZzb2.zzan()));
                    zzea.zzf("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax2 + "x" + iMax);
                }
            } else {
                i = i4;
                i2 = i5;
            }
            zzaazVar = new zzaaz(iMax2, iMax, iZzae);
        }
        String str = zztiVar.zzc;
        this.zzm = zzaazVar;
        boolean z4 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i2);
        mediaFormat.setInteger("height", i);
        zzed.zzb(mediaFormat, zzzVar.zzr);
        float f6 = zzzVar.zzz;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        zzed.zza(mediaFormat, "rotation-degrees", zzzVar.zzA);
        zzk zzkVar2 = zzzVar.zzE;
        if (zzkVar2 != null) {
            zzed.zza(mediaFormat, "color-transfer", zzkVar2.zzd);
            zzed.zza(mediaFormat, "color-standard", zzkVar2.zzb);
            zzed.zza(mediaFormat, "color-range", zzkVar2.zzc);
            byte[] bArr = zzkVar2.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzzVar.zzo)) {
            int i13 = zzuc.zza;
            Pair pairZza = zzdk.zza(zzzVar);
            if (pairZza != null) {
                zzed.zza(mediaFormat, "profile", ((Integer) pairZza.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", zzaazVar.zza);
        mediaFormat.setInteger("max-height", zzaazVar.zzb);
        zzed.zza(mediaFormat, "max-input-size", zzaazVar.zzc);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzK));
        }
        Surface surfaceZzbc = zzbc(zztiVar);
        if (this.zzp != null && !zzex.zzL(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zztc.zzb(zztiVar, mediaFormat, zzzVar, surfaceZzbc, null);
    }

    public final List zzah(zztr zztrVar, zzz zzzVar, boolean z) throws zztw {
        return zzuc.zzf(zzbd(this.zze, zztrVar, zzzVar, false, false), zzzVar);
    }

    public final void zzaj(zztf zztfVar, int i, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zztfVar.zzn(i, j2);
        Trace.endSection();
        ((zztp) this).zza.zze++;
        this.zzB = 0;
        if (this.zzp == null) {
            zzcd zzcdVar = this.zzI;
            if (!zzcdVar.equals(zzcd.zza) && !zzcdVar.equals(this.zzJ)) {
                this.zzJ = zzcdVar;
                this.zzg.zzt(zzcdVar);
            }
            if (!this.zzi.zzn() || this.zzt == null) {
                return;
            }
            zzbg();
        }
    }

    @TargetApi(29)
    public final void zzak(zzhs zzhsVar) throws zzin {
        if (this.zzo) {
            ByteBuffer byteBuffer = zzhsVar.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zztf zztfVarZzaB = zzaB();
                        zztfVarZzaB.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zztfVarZzaB.zzq(bundle);
                    }
                }
            }
        }
    }

    public final void zzal(Exception exc) {
        zzea.zzd("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    public final void zzam(String str, zztc zztcVar, long j, long j2) {
        this.zzg.zzk(str, j, j2);
        this.zzn = zzba(str);
        zzti zztiVarZzaD = zzaD();
        zztiVarZzaD.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(zztiVarZzaD.zzb)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zztiVarZzaD.zzi()) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.zzo = z;
    }

    public final void zzan(String str) {
        this.zzg.zzl(str);
    }

    public final void zzao(zzz zzzVar, @Nullable MediaFormat mediaFormat) {
        zztf zztfVarZzaB = zzaB();
        if (zztfVarZzaB != null) {
            zztfVarZzaB.zzr(this.zzx);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = zzzVar.zzB;
        int i = zzzVar.zzA;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.zzI = new zzcd(integer, integer2, f);
        zzacn zzacnVar = this.zzp;
        if (zzacnVar == null || !this.zzP) {
            this.zzi.zzj(zzzVar.zzz);
        } else {
            zzx zzxVarZzb = zzzVar.zzb();
            zzxVarZzb.zzam(integer);
            zzxVarZzb.zzQ(integer2);
            zzxVarZzb.zzad(f);
            zzz zzzVarZzan = zzxVarZzb.zzan();
            int i3 = this.zzr;
            List listZzn = this.zzs;
            if (listZzn == null) {
                listZzn = zzfyf.zzn();
            }
            zzacnVar.zzl(1, zzzVarZzan, zzax(), i3, listZzn);
            this.zzr = 2;
        }
        this.zzP = false;
    }

    public final void zzap(zztf zztfVar, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        zztfVar.zzo(i, false);
        Trace.endSection();
        ((zztp) this).zza.zzf++;
    }

    public final void zzaq() {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzw();
            long jZzax = this.zzN;
            if (jZzax == -9223372036854775807L) {
                jZzax = zzax();
                this.zzN = jZzax;
            }
            this.zzp.zzp(-jZzax);
        } else {
            this.zzi.zzf(2);
        }
        this.zzP = true;
    }

    public final void zzar() {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzw();
        }
    }

    public final boolean zzas(long j, long j2, @Nullable zztf zztfVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzz zzzVar) throws zzin {
        zztfVar.getClass();
        long jZzaw = j3 - zzaw();
        int i4 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzl;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            i4++;
        }
        zzaW(i4, 0);
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            if (!z || z2) {
                return zzacnVar.zzz(j3, new zzaaw(this, zztfVar, i, jZzaw));
            }
            zzap(zztfVar, i, jZzaw);
            return true;
        }
        zzabr zzabrVar = this.zzi;
        long jZzax = zzax();
        zzabp zzabpVar = this.zzj;
        int iZza = zzabrVar.zza(j3, j, j2, jZzax, z, z2, zzabpVar);
        if (iZza == 0) {
            long jZzc = zzi().zzc();
            zzbf(jZzaw, jZzc, zzzVar);
            zzaj(zztfVar, i, jZzaw, jZzc);
            zzaX(zzabpVar.zzc());
            return true;
        }
        if (iZza == 1) {
            long jZzd = zzabpVar.zzd();
            long jZzc2 = zzabpVar.zzc();
            if (jZzd == this.zzH) {
                zzap(zztfVar, i, jZzaw);
            } else {
                zzbf(jZzaw, jZzd, zzzVar);
                zzaj(zztfVar, i, jZzaw, jZzd);
            }
            zzaX(jZzc2);
            this.zzH = jZzd;
            return true;
        }
        if (iZza != 2) {
            if (iZza != 3) {
                return false;
            }
            zzap(zztfVar, i, jZzaw);
            zzaX(zzabpVar.zzc());
            return true;
        }
        Trace.beginSection("dropVideoBuffer");
        zztfVar.zzo(i, false);
        Trace.endSection();
        zzaW(0, 1);
        zzaX(zzabpVar.zzc());
        return true;
    }

    public final void zzt() {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar == null) {
            this.zzi.zzb();
            return;
        }
        int i = this.zzr;
        if (i == 0 || i == 1) {
            this.zzr = 0;
        } else {
            zzacnVar.zzh();
        }
    }

    public final void zzz(long j, boolean z) throws zzin {
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null && !z) {
            zzacnVar.zzj(true);
        }
        super.zzz(j, z);
        if (this.zzp == null) {
            this.zzi.zzg();
        }
        if (z) {
            zzacn zzacnVar2 = this.zzp;
            if (zzacnVar2 != null) {
                zzacnVar2.zzk(false);
            } else {
                this.zzi.zzc(false);
            }
        }
        this.zzB = 0;
    }

    public zzaba(zzaay zzaayVar) {
        boolean z;
        super(2, zzaay.zzc(zzaayVar), zzaay.zzd(zzaayVar), false, 30.0f);
        Context applicationContext = zzaay.zza(zzaayVar).getApplicationContext();
        this.zze = applicationContext;
        this.zzp = null;
        this.zzg = new zzach(zzaay.zzb(zzaayVar), zzaay.zzi(zzaayVar));
        if (this.zzp == null) {
            z = true;
        } else {
            z = false;
        }
        this.zzf = z;
        this.zzi = new zzabr(applicationContext, this, 0L);
        this.zzj = new zzabp();
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzv = zzeo.zza;
        this.zzx = 1;
        this.zzy = 0;
        this.zzI = zzcd.zza;
        this.zzL = 0;
        this.zzJ = null;
        this.zzK = -1000;
        this.zzN = -9223372036854775807L;
        this.zzO = -9223372036854775807L;
        this.zzl = new PriorityQueue();
        this.zzk = -9223372036854775807L;
        this.zzD = null;
    }

    public final void zzF(zzz[] zzzVarArr, long j, long j2, zzvh zzvhVar) throws zzin {
        super.zzF(zzzVarArr, j, j2, zzvhVar);
        zzbl zzblVarZzh = zzh();
        if (zzblVarZzh.zzo()) {
            this.zzO = -9223372036854775807L;
        } else {
            this.zzO = zzblVarZzh.zzn(zzvhVar.zza, new zzbj()).zzd;
        }
    }

    public final void zzM(float f, float f2) throws zzin {
        super.zzM(f, f2);
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzt(f);
        } else {
            this.zzi.zzl(f);
        }
    }

    public final boolean zzW() {
        zzacn zzacnVar;
        if (super.zzW() && ((zzacnVar = this.zzp) == null || zzacnVar.zzB())) {
            return true;
        }
        return false;
    }

    public final boolean zzX() {
        boolean zZzX = super.zzX();
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            return zzacnVar.zzD(zZzX);
        }
        if (zZzX && zzaB() == null) {
            return true;
        }
        return this.zzi.zzm(zZzX);
    }

    @CallSuper
    public final void zzaG(long j) {
        super.zzaG(j);
        this.zzC--;
    }

    @CallSuper
    public final void zzaJ() {
        super.zzaJ();
        this.zzl.clear();
        this.zzQ = false;
        this.zzC = 0;
        this.zzR = 0;
        this.zzE = false;
    }

    public final boolean zzaQ(zzhs zzhsVar) {
        boolean z;
        if (!zzQ() && !zzhsVar.zzh() && this.zzO != -9223372036854775807L) {
            if (this.zzO - (zzhsVar.zze - zzaw()) > 100000) {
                if (zzhsVar.zze < zzf()) {
                    z = true;
                } else {
                    z = false;
                }
                if ((z || this.zzQ) && !zzhsVar.zze() && zzhsVar.zzi()) {
                    zzhsVar.zzb();
                    if (z) {
                        ((zztp) this).zza.zzd++;
                    } else if (this.zzQ) {
                        this.zzl.add(Long.valueOf(zzhsVar.zze));
                        this.zzR++;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean zzaS(zzti zztiVar) {
        return zzbj(zztiVar);
    }

    public final boolean zzaT() {
        zzti zztiVarZzaD = zzaD();
        if (this.zzp != null && zztiVarZzaD != null) {
            String str = zztiVarZzaD.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.zzaT();
    }

    public final zzie zzab(zzti zztiVar, zzz zzzVar, zzz zzzVar2) {
        int i;
        int i2;
        zzie zzieVarZzc = zztiVar.zzc(zzzVar, zzzVar2);
        int i3 = zzieVarZzc.zze;
        zzaaz zzaazVar = this.zzm;
        zzaazVar.getClass();
        if (zzzVar2.zzv > zzaazVar.zza || zzzVar2.zzw > zzaazVar.zzb) {
            i3 |= 256;
        }
        if (zzae(zztiVar, zzzVar2) > zzaazVar.zzc) {
            i3 |= 64;
        }
        String str = zztiVar.zza;
        if (i3 != 0) {
            i2 = i3;
            i = 0;
        } else {
            i = zzieVarZzc.zzd;
            i2 = 0;
        }
        return new zzie(str, zzzVar, zzzVar2, i, i2);
    }

    @Nullable
    public final zzie zzac(zzkv zzkvVar) throws zzin {
        zzie zzieVarZzac = super.zzac(zzkvVar);
        zzz zzzVar = zzkvVar.zza;
        zzzVar.getClass();
        this.zzg.zzp(zzzVar, zzieVarZzac);
        return zzieVarZzac;
    }

    public final void zzy(boolean z, boolean z2) throws zzin {
        super.zzy(z, z2);
        zzn();
        this.zzg.zzo(((zztp) this).zza);
        if (!this.zzq) {
            if (this.zzs != null && this.zzp == null) {
                zzabg zzabgVar = new zzabg(this.zze, this.zzi);
                zzabgVar.zze(true);
                zzabgVar.zzd(zzi());
                zzabn zzabnVarZzf = zzabgVar.zzf();
                zzabnVarZzf.zzt(1);
                this.zzp = zzabnVarZzf.zze(0);
            }
            this.zzq = true;
        }
        int i = !z2 ? 1 : 0;
        zzacn zzacnVar = this.zzp;
        if (zzacnVar != null) {
            zzacnVar.zzr(new zzaav(this), zzgdt.zzc());
            zzabo zzaboVar = this.zzM;
            if (zzaboVar != null) {
                this.zzp.zzv(zzaboVar);
            }
            if (this.zzt != null && !this.zzv.equals(zzeo.zza)) {
                this.zzp.zzs(this.zzt, this.zzv);
            }
            this.zzp.zzq(this.zzy);
            this.zzp.zzt(zzau());
            List list = this.zzs;
            if (list != null) {
                this.zzp.zzu(list);
            }
            this.zzr = i;
            zzaE();
            return;
        }
        zzabr zzabrVar = this.zzi;
        zzabrVar.zzi(zzi());
        zzabrVar.zzf(i);
    }

    public final void zzC() {
        try {
            super.zzC();
        } finally {
            this.zzq = false;
            this.zzN = -9223372036854775807L;
            zzbh();
        }
    }
}
