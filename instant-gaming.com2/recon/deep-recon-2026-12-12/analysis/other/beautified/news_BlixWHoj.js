import {
 B as e,
 Pt as t,
 _t as n,
 lt as r
} from "./Bz8yU5al.js";
import {
 j as i,
 t as a
} from "./DXb2zgSG.js";
var o = [`innerHTML`],
 s = {
  __name: `guidelines`,
  async setup(s) {
   let c, l, {
     getAPIUrl: u
    } = a(),
    {
     data: d
    } = ([c, l] = n(() => i(u(`guidelines`), `$GCQS2GLopS`)), c = await c, l(), c);
   return (n, i) => (r(), e(`div`, {
    class: `community-guidelines readable`,
    innerHTML: t(d).content.guidelines
   }, null, 8, o))
  }
 };
export {
 s as
 default
};