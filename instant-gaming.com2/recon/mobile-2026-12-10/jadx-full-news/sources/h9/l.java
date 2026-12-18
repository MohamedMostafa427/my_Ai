package h9;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d9.b f13598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d9.b f13599b;

    public /* synthetic */ l(d9.b bVar, d9.b bVar2, kotlin.jvm.internal.f fVar) {
        this(bVar, bVar2);
    }

    @Override // d9.b, d9.c, d9.a
    public abstract f9.d getDescriptor();

    public final d9.b m() {
        return this.f13598a;
    }

    public final d9.b n() {
        return this.f13599b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h9.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void g(g9.c decoder, Map builder, int i10, int i11) {
        kotlin.jvm.internal.k.f(decoder, "decoder");
        kotlin.jvm.internal.k.f(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        r8.d dVarJ = r8.g.j(r8.g.k(0, i11 * 2), 2);
        int iC = dVarJ.c();
        int iF = dVarJ.f();
        int iG = dVarJ.g();
        if ((iG <= 0 || iC > iF) && (iG >= 0 || iF > iC)) {
            return;
        }
        while (true) {
            h(decoder, i10 + iC, builder, false);
            if (iC == iF) {
                return;
            } else {
                iC += iG;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // h9.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void h(g9.c decoder, int i10, Map builder, boolean z10) {
        int iD;
        kotlin.jvm.internal.k.f(decoder, "decoder");
        kotlin.jvm.internal.k.f(builder, "builder");
        Object objC = g9.c.a.c(decoder, getDescriptor(), i10, this.f13598a, null, 8, null);
        if (z10) {
            iD = decoder.d(getDescriptor());
            if (iD != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iD).toString());
            }
        } else {
            iD = i10 + 1;
        }
        int i11 = iD;
        builder.put(objC, (!builder.containsKey(objC) || (this.f13599b.getDescriptor().e() instanceof f9.c)) ? g9.c.a.c(decoder, getDescriptor(), i11, this.f13599b, null, 8, null) : decoder.f(getDescriptor(), i11, this.f13599b, kotlin.collections.w.i(builder, objC)));
    }

    @Override // d9.c
    public void serialize(g9.f encoder, Object obj) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        int iE = e(obj);
        f9.d descriptor = getDescriptor();
        g9.d dVarG = encoder.g(descriptor, iE);
        Iterator itD = d(obj);
        int i10 = 0;
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            dVarG.n(getDescriptor(), i10, m(), key);
            i10 += 2;
            dVarG.n(getDescriptor(), i11, n(), value);
        }
        dVarG.b(descriptor);
    }

    private l(d9.b bVar, d9.b bVar2) {
        super(null);
        this.f13598a = bVar;
        this.f13599b = bVar2;
    }
}
