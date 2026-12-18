import {
 B as e,
 Dt as t,
 G as n,
 I as r,
 L as i,
 Pt as a,
 R as o,
 _t as s,
 gt as c,
 lt as l,
 rn as u,
 z as d
} from "./Bz8yU5al.js";
import {
 $ as f,
 ct as p
} from "./DSxfzGzR.js";
import {
 j as m,
 r as h,
 t as g
} from "./DXb2zgSG.js";
import {
 i as _
} from "#entry";
import {
 t as v
} from "./BhuynIs2.js";
import {
 t as y
} from "./DKXZ0Tmo.js";
import {
 n as b,
 t as x
} from "./qCiR3Eb8.js";
var S = {
  id: `news-categories`,
  class: `search`
 },
 C = {
  key: 0,
  class: `icon-loading icon-m`
 },
 w = {
  key: 1,
  class: `search-content`
 },
 T = {
  key: 2,
  class: `noresult-browse`
 },
 E = Object.assign({
  name: `CategoriesPage`
 }, {
  __name: `[slug]`,
  async setup(E) {
   let D, O, k = p(),
    {
     t: A
    } = h(),
    {
     getAPIUrl: j
    } = g(),
    {
     categories: M,
     setSelectedCategorySlug: N,
     showCategoriesPanel: P,
     canShowCategoriesPanel: F
    } = _(),
    {
     capitalize: I
    } = v(),
    {
     buildMetas: L
    } = y(),
    R = t([]),
    z = t(null),
    B = t(1),
    V = t(!1),
    H = t(``),
    U = t({}),
    W = window.appData && window.appData.content.isCategoryDataPreloaded,
    G = W ? window.appData : ([D, O] = s(() => m(j(`categories/${k.params.slug}?page=${B.value}`), {
     onResponseError({
      response: e
     }) {
      if (e.status === 404) throw f({
       statusCode: 404,
       statusMessage: `Page Not Found`
      })
     }
    }, `$MDcZbzrwoj`)), D = await D, O(), D).data.value;
   R.value = G.content.hits, z.value = G.content.nbPages, B.value = G.content.page + 1, V.value = !1, H.value = G.content.title, U.value = G.content.meta;
   let K = r(() => M.value.find(e => e.slug === k.params.slug));
   K.value !== null && N(K.value.slug);
   let q = r(() => K.value === null ? null : K.value.label);
   L(H.value, U.value.description, U.value.description, U.value.canonical), W && (window.appData.content.hits = null, window.appData.content.nbPages = null, window.appData.content.page = null, window.appData.content.isCategoryDataPreloaded = !1), c(() => k.query.page, () => {
    J(k.query.page)
   });
   async function J(e) {
    if (V.value) return !1;
    V.value = !0;
    let t = `categories/${k.params.slug}`;
    e !== 1 && (t += `?page=${e}`), await m(j(t), `$yNHxS--akT`).then(e => {
     let {
      data: t
     } = e;
     R.value = t.value.content.hits, z.value = t.value.content.nbPages, B.value = t.value.content.page + 1, V.value = !1
    })
   }
   return (t, r) => {
    let s = b,
     c = x;
    return l(), e(`div`, S, [a(V) ? (l(), e(`div`, C)) : a(R).length > 0 ? (l(), e(`div`, w, [n(s, {
     hits: a(R),
     "container-title": a(q)
    }, null, 8, [`hits`, `container-title`]), a(z) > 1 ? (l(), o(c, {
     key: 0,
     page: a(B),
     "nb-pages": a(z)
    }, null, 8, [`page`, `nb-pages`])) : d(``, !0)])) : a(R).length === 0 ? (l(), e(`div`, T, [r[0] ||= i(`div`, {
     class: `icon-search icon-l`
    }, null, -1), i(`h3`, null, u(a(A)(`_NEWS_SEARCH_NO_RESULT_TITLE_`)), 1), i(`span`, null, u(a(A)(`_NEWS_SEARCH_NO_RESULT_`)), 1)])) : d(``, !0)])
   }
  }
 });
export {
 E as
 default
};