package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class e implements Iterator, n8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f15035j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f15036a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15037c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15038e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15040i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public e(CharSequence string) {
        kotlin.jvm.internal.k.f(string, "string");
        this.f15036a = string;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f15037c = 0;
        int i10 = this.f15039h;
        int i11 = this.f15038e;
        this.f15038e = this.f15040i + i10;
        return this.f15036a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f15037c;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f15040i < 0) {
            this.f15037c = 2;
            return false;
        }
        int length = this.f15036a.length();
        int length2 = this.f15036a.length();
        for (int i13 = this.f15038e; i13 < length2; i13++) {
            char cCharAt = this.f15036a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f15036a.length() && this.f15036a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f15037c = 1;
                this.f15040i = i10;
                this.f15039h = length;
                return true;
            }
        }
        i10 = -1;
        this.f15037c = 1;
        this.f15040i = i10;
        this.f15039h = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
