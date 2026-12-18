package com.bytedance.adsdk.IlO.MY.EO.IlO;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF extends vCE {
    @Override // com.bytedance.adsdk.IlO.MY.EO.IlO.vCE
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        com.bytedance.adsdk.IlO.MY.MY.IlO ilOPollFirst;
        if (')' != IlO(i, str)) {
            return ilO.IlO(str, i, deque);
        }
        LinkedList<com.bytedance.adsdk.IlO.MY.MY.IlO> linkedList = new LinkedList();
        while (true) {
            ilOPollFirst = deque.pollFirst();
            if (ilOPollFirst == null || ilOPollFirst.IlO() == com.bytedance.adsdk.IlO.MY.tV.MY.IlO || ilOPollFirst.IlO() == com.bytedance.adsdk.IlO.MY.tV.tV.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(ilOPollFirst);
        }
        if (ilOPollFirst != null) {
            if (ilOPollFirst.IlO() == com.bytedance.adsdk.IlO.MY.tV.MY.IlO) {
                com.bytedance.adsdk.IlO.MY.MY.IlO.NV nv = (com.bytedance.adsdk.IlO.MY.MY.IlO.NV) ilOPollFirst;
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                for (com.bytedance.adsdk.IlO.MY.MY.IlO ilO2 : linkedList) {
                    if (ilO2.IlO() == com.bytedance.adsdk.IlO.MY.tV.tV.COMMA) {
                        linkedList2.add(com.bytedance.adsdk.IlO.MY.Cc.MY.IlO(linkedList3, str, i));
                        linkedList3.clear();
                    } else {
                        linkedList3.addLast(ilO2);
                    }
                }
                if (!linkedList3.isEmpty()) {
                    linkedList2.add(com.bytedance.adsdk.IlO.MY.Cc.MY.IlO(linkedList3, str, i));
                }
                nv.IlO((com.bytedance.adsdk.IlO.MY.MY.IlO[]) linkedList2.toArray(new com.bytedance.adsdk.IlO.MY.MY.IlO[linkedList2.size()]));
                int i2 = i + 1;
                deque.push(nv);
                return i2;
            }
            deque.push(com.bytedance.adsdk.IlO.MY.Cc.MY.IlO(linkedList, str, i));
            return i + 1;
        }
        throw new IllegalArgumentException(str.substring(0, i));
    }
}
