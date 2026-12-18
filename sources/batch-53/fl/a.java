package fl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.fourthline.cling.model.meta.ActionArgument;

/* JADX INFO: compiled from: MutableAction.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public String a;
    public List<b> b = new ArrayList();

    public org.fourthline.cling.model.meta.a a() {
        return new org.fourthline.cling.model.meta.a(this.a, b());
    }

    public ActionArgument[] b() {
        ActionArgument[] actionArgumentArr = new ActionArgument[this.b.size()];
        Iterator<b> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            actionArgumentArr[i] = it.next().a();
            i++;
        }
        return actionArgumentArr;
    }
}
