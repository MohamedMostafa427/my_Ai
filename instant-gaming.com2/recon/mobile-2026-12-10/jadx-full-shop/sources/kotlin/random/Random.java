package kotlin.random;

import g8.b;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.f;
import p8.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Default f15030a = new Default(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Random f15031c = b.f13542a.b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Default extends Random implements Serializable {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static final class Serialized implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final Serialized f15032a = new Serialized();
            private static final long serialVersionUID = 0;

            private Serialized() {
            }

            private final Object readResolve() {
                return Random.f15030a;
            }
        }

        public /* synthetic */ Default(f fVar) {
            this();
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return Serialized.f15032a;
        }

        @Override // kotlin.random.Random
        public int b(int i10) {
            return Random.f15031c.b(i10);
        }

        @Override // kotlin.random.Random
        public double c() {
            return Random.f15031c.c();
        }

        @Override // kotlin.random.Random
        public int d() {
            return Random.f15031c.d();
        }

        @Override // kotlin.random.Random
        public int e(int i10) {
            return Random.f15031c.e(i10);
        }

        @Override // kotlin.random.Random
        public int f(int i10, int i11) {
            return Random.f15031c.f(i10, i11);
        }

        private Default() {
        }
    }

    public abstract int b(int i10);

    public abstract double c();

    public abstract int d();

    public abstract int e(int i10);

    public int f(int i10, int i11) {
        int iD;
        int i12;
        int iB;
        c.b(i10, i11);
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iB = b(c.c(i13));
            } else {
                do {
                    iD = d() >>> 1;
                    i12 = iD % i13;
                } while ((iD - i12) + (i13 - 1) < 0);
                iB = i12;
            }
            return i10 + iB;
        }
        while (true) {
            int iD2 = d();
            if (i10 <= iD2 && iD2 < i11) {
                return iD2;
            }
        }
    }
}
