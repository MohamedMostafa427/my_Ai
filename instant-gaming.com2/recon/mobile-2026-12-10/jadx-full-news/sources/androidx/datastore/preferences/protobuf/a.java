package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class AbstractC0037a implements c0.a {
        protected static void e(Iterable iterable, List list) {
            q.a(iterable);
            f(iterable, list);
        }

        private static void f(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static UninitializedMessageException g(c0 c0Var) {
            return new UninitializedMessageException(c0Var);
        }
    }

    protected static void a(Iterable iterable, List list) {
        AbstractC0037a.e(iterable, list);
    }

    abstract int b(p0 p0Var);

    UninitializedMessageException c() {
        return new UninitializedMessageException(this);
    }

    public void e(OutputStream outputStream) {
        CodedOutputStream codedOutputStreamY = CodedOutputStream.Y(outputStream, CodedOutputStream.C(getSerializedSize()));
        d(codedOutputStreamY);
        codedOutputStreamY.V();
    }
}
