import {
 n as e
} from "./Bz8yU5al.js";
import {
 a as t,
 i as n,
 o as r
} from "./DXb2zgSG.js";

function i() {
 let {
  getInstantGamingDomain: i
 } = n(), {
  lang: a
 } = r(), {
  isDev: o
 } = t();

 function s(t, n, r, s, c = null) {
  let l = [],
   u = [];
  l.push({
   name: `description`,
   content: n
  }, {
   name: `keywords`,
   content: r
  }, {
   name: `fb:app_id`,
   content: `252070411609330`
  }, {
   property: `twitter:title`,
   content: t
  }, {
   property: `twitter:site`,
   content: `@InstantGaming`
  }, {
   property: `twitter:card`,
   content: `summary_large_image`
  }, {
   property: `twitter:creator`,
   content: `@InstantGaming`
  });
  let d = `favicon`;
  o.value && (d += `-dev`), u.push({
   rel: `icon`,
   type: `image/x-icon`,
   href: `${i()}/${d}.ico`
  }, {
   rel: `canonical`,
   href: s
  }), c !== null && l.push({
   name: `seo-name`,
   content: c
  }), e({
   title: t,
   meta: l,
   link: u,
   htmlAttrs: {
    lang: a.value
   }
  })
 }
 return {
  buildMetas: s
 }
}
export {
 i as t
};