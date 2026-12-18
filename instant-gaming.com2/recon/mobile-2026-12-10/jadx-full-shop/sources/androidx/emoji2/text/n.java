package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1.b f3443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f3444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3445c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f3446d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f3447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p f3448b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray sparseArray = this.f3447a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        final p b() {
            return this.f3448b;
        }

        void c(p pVar, int i10, int i11) {
            a aVarA = a(pVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f3447a.put(pVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(pVar, i10 + 1, i11);
            } else {
                aVarA.f3448b = pVar;
            }
        }

        a(int i10) {
            this.f3447a = new SparseArray(i10);
        }
    }

    private n(Typeface typeface, g1.b bVar) {
        this.f3446d = typeface;
        this.f3443a = bVar;
        this.f3444b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(g1.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            p pVar = new p(this, i10);
            Character.toChars(pVar.f(), this.f3444b, i10 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            l0.m.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            l0.m.b();
        }
    }

    public char[] c() {
        return this.f3444b;
    }

    public g1.b d() {
        return this.f3443a;
    }

    int e() {
        return this.f3443a.l();
    }

    a f() {
        return this.f3445c;
    }

    Typeface g() {
        return this.f3446d;
    }

    void h(p pVar) {
        p0.g.h(pVar, "emoji metadata cannot be null");
        p0.g.b(pVar.c() > 0, "invalid metadata codepoint length");
        this.f3445c.c(pVar, 0, pVar.c() - 1);
    }
}
