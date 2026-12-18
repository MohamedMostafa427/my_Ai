import {
 J as p,
 K as f,
 a3 as g,
 u as d
} from "#entry";

function y() {
 const {
  getInstantGamingDomain: o
 } = p(), {
  lang: r
 } = f(), {
  isDev: s
 } = g();

 function c(n, l, u, m, e = null) {
  let t = [],
   a = [];
  t.push({
   name: "description",
   content: l
  }, {
   name: "keywords",
   content: u
  }, {
   name: "fb:app_id",
   content: "252070411609330"
  }, {
   property: "twitter:title",
   content: n
  }, {
   property: "twitter:site",
   content: "@InstantGamingEN"
  }, {
   property: "twitter:card",
   content: "summary_large_image"
  }, {
   property: "twitter:creator",
   content: "@InstantGamingEN"
  });
  let i = "favicon";
  s.value && (i += "-dev"), a.push({
   rel: "icon",
   type: "image/x-icon",
   href: `${o()}/${i}.ico`
  }, {
   rel: "canonical",
   href: m
  }), e !== null && t.push({
   name: "seo-name",
   content: e
  }), d({
   title: n,
   meta: t,
   link: a,
   htmlAttrs: {
    lang: r.value
   }
  })
 }
 return {
  buildMetas: c
 }
}
export {
 y as u
};