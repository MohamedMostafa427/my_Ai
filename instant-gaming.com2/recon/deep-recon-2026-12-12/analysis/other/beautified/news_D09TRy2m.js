import {
 I as e
} from "./Bz8yU5al.js";

function t() {
 let t = Object.freeze({
   MOBILE: `Mobile`,
   TABLET: `Tablet`,
   DESKTOP: `Desktop`
  }),
  n = e(() => {
   let e = navigator.userAgent;
   return /iPhone|iPad|iPod|Android|BlackBerry|Opera Mini|IEMobile|CRiOS|OPiOS|Mobile|FxiOS/i.test(e) ? t.MOBILE : /iPad|Tablet/i.test(e) ? t.TABLET : t.DESKTOP
  });
 return {
  isDesktop: e(() => n.value === t.DESKTOP),
  isUAGApp: /instant-gaming-uag/i.test(navigator.userAgent)
 }
}
export {
 t
};