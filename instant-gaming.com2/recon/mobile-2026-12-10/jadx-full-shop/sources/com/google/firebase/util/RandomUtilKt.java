package com.google.firebase.util;

import a8.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import kotlin.random.Random;
import r8.f;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    public static final String nextAlphanumericString(Random random, int i10) {
        j.f(random, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("invalid length: " + i10).toString());
        }
        f fVarK = g.k(0, i10);
        ArrayList arrayList = new ArrayList(k.w(fVarK, 10));
        Iterator it = fVarK.iterator();
        while (it.hasNext()) {
            ((i) it).nextInt();
            arrayList.add(Character.valueOf(kotlin.text.f.P0(ALPHANUMERIC_ALPHABET, random)));
        }
        return k.U(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }
}
