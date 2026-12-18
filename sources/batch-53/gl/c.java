package gl;

import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import ql.l;

/* JADX INFO: compiled from: ServiceDescriptorBinder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface c {
    <T extends l> T a(T t, String str) throws ValidationException, DescriptorBindingException;

    String b(l lVar) throws DescriptorBindingException;
}
