package com.google.firebase.util;

import a8.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.random.Random;
import r8.f;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    public static final String nextAlphanumericString(Random random, int i10) {
        k.f(random, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("invalid length: " + i10).toString());
        }
        f fVarK = g.k(0, i10);
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(fVarK, 10));
        Iterator it = fVarK.iterator();
        while (it.hasNext()) {
            ((i) it).nextInt();
            arrayList.add(Character.valueOf(kotlin.text.f.P0(ALPHANUMERIC_ALPHABET, random)));
        }
        return kotlin.collections.k.U(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }
}
