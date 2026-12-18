package g3;

import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d implements u2.f {
    @Override // u2.f
    public EncodeStrategy b(u2.d dVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // u2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w2.c cVar, File file, u2.d dVar) throws Throwable {
        try {
            p3.a.f(((c) cVar.get()).c(), file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
