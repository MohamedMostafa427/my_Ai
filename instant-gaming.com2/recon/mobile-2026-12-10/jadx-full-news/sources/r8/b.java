package r8;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends a8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17130a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17131c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17132e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17133h;

    public b(char c10, char c11, int i10) {
        this.f17130a = i10;
        this.f17131c = c11;
        boolean z10 = false;
        if (i10 <= 0 ? k.g(c10, c11) >= 0 : k.g(c10, c11) <= 0) {
            z10 = true;
        }
        this.f17132e = z10;
        this.f17133h = z10 ? c10 : c11;
    }

    @Override // a8.f
    public char b() {
        int i10 = this.f17133h;
        if (i10 != this.f17131c) {
            this.f17133h = this.f17130a + i10;
        } else {
            if (!this.f17132e) {
                throw new NoSuchElementException();
            }
            this.f17132e = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f17132e;
    }
}
