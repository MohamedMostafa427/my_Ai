package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m implements u2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.g f7041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7042c;

    public m(u2.g gVar, boolean z10) {
        this.f7041b = gVar;
        this.f7042c = z10;
    }

    private w2.c d(Context context, w2.c cVar) {
        return l0.f(context.getResources(), cVar);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        this.f7041b.a(messageDigest);
    }

    @Override // u2.g
    public w2.c b(Context context, w2.c cVar, int i10, int i11) {
        x2.d dVarF = com.bumptech.glide.b.c(context).f();
        Drawable drawable = (Drawable) cVar.get();
        w2.c cVarA = l.a(dVarF, drawable, i10, i11);
        if (cVarA != null) {
            w2.c cVarB = this.f7041b.b(context, cVarA, i10, i11);
            if (!cVarB.equals(cVarA)) {
                return d(context, cVarB);
            }
            cVarB.a();
            return cVar;
        }
        if (!this.f7042c) {
            return cVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f7041b.equals(((m) obj).f7041b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f7041b.hashCode();
    }

    public u2.g c() {
        return this;
    }
}
