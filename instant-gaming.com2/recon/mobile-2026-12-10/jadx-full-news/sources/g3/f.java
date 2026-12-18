package g3;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f implements u2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.g f13485b;

    public f(u2.g gVar) {
        this.f13485b = (u2.g) k.e(gVar);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        this.f13485b.a(messageDigest);
    }

    @Override // u2.g
    public w2.c b(Context context, w2.c cVar, int i10, int i11) {
        c cVar2 = (c) cVar.get();
        w2.c gVar = new com.bumptech.glide.load.resource.bitmap.g(cVar2.e(), com.bumptech.glide.b.c(context).f());
        w2.c cVarB = this.f13485b.b(context, gVar, i10, i11);
        if (!gVar.equals(cVarB)) {
            gVar.a();
        }
        cVar2.m(this.f13485b, (Bitmap) cVarB.get());
        return cVar;
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f13485b.equals(((f) obj).f13485b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f13485b.hashCode();
    }
}
