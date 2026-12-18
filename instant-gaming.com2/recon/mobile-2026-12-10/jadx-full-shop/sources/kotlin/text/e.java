package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class e implements Iterator, n8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f15051j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f15052a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15053c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15054e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15056i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public e(CharSequence string) {
        kotlin.jvm.internal.j.f(string, "string");
        this.f15052a = string;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f15053c = 0;
        int i10 = this.f15055h;
        int i11 = this.f15054e;
        this.f15054e = this.f15056i + i10;
        return this.f15052a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f15053c;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f15056i < 0) {
            this.f15053c = 2;
            return false;
        }
        int length = this.f15052a.length();
        int length2 = this.f15052a.length();
        for (int i13 = this.f15054e; i13 < length2; i13++) {
            char cCharAt = this.f15052a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f15052a.length() && this.f15052a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f15053c = 1;
                this.f15056i = i10;
                this.f15055h = length;
                return true;
            }
        }
        i10 = -1;
        this.f15053c = 1;
        this.f15056i = i10;
        this.f15055h = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
