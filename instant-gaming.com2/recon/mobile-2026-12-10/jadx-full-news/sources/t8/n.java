package t8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends l {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterable, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f17544a;

        public a(f fVar) {
            this.f17544a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f17544a.iterator();
        }
    }

    public static Iterable g(f fVar) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        return new a(fVar);
    }

    public static f h(f fVar, int i10) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return fVar;
            }
            return fVar instanceof c ? ((c) fVar).a(i10) : new b(fVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final f i(f fVar, m8.l predicate) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        kotlin.jvm.internal.k.f(predicate, "predicate");
        return new d(fVar, false, predicate);
    }

    public static final f j(f fVar) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        f fVarI = i(fVar, new m8.l() { // from class: t8.m
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n.k(obj));
            }
        });
        kotlin.jvm.internal.k.d(fVarI, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return fVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(Object obj) {
        return obj == null;
    }

    public static final Appendable l(f fVar, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, m8.l lVar) throws IOException {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        kotlin.jvm.internal.k.f(buffer, "buffer");
        kotlin.jvm.internal.k.f(separator, "separator");
        kotlin.jvm.internal.k.f(prefix, "prefix");
        kotlin.jvm.internal.k.f(postfix, "postfix");
        kotlin.jvm.internal.k.f(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : fVar) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            kotlin.text.f.a(buffer, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String m(f fVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, m8.l lVar) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        kotlin.jvm.internal.k.f(separator, "separator");
        kotlin.jvm.internal.k.f(prefix, "prefix");
        kotlin.jvm.internal.k.f(postfix, "postfix");
        kotlin.jvm.internal.k.f(truncated, "truncated");
        return ((StringBuilder) l(fVar, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
    }

    public static /* synthetic */ String n(f fVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, m8.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        m8.l lVar2 = lVar;
        return m(fVar, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static f o(f fVar, m8.l transform) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        kotlin.jvm.internal.k.f(transform, "transform");
        return new o(fVar, transform);
    }

    public static f p(f fVar, m8.l transform) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        kotlin.jvm.internal.k.f(transform, "transform");
        return j(new o(fVar, transform));
    }

    public static List q(f fVar) {
        kotlin.jvm.internal.k.f(fVar, "<this>");
        Iterator it = fVar.iterator();
        if (!it.hasNext()) {
            return kotlin.collections.k.l();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.k.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
