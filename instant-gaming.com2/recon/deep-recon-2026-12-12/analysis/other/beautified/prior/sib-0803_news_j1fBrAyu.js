import {
 f as i
} from "#entry";

function a() {
 const e = Object.freeze({
   MOBILE: "Mobile",
   TABLET: "Tablet",
   DESKTOP: "Desktop"
  }),
  n = i(() => {
   const t = navigator.userAgent;
   return /iPhone|iPad|iPod|Android|BlackBerry|Opera Mini|IEMobile|CRiOS|OPiOS|Mobile|FxiOS/i.test(t) ? e.MOBILE : /iPad|Tablet/i.test(t) ? e.TABLET : e.DESKTOP
  }),
  r = i(() => n.value === e.DESKTOP),
  s = /instant-gaming-uag/i.test(navigator.userAgent);
 return {
  isDesktop: r,
  isUAGApp: s
 }
}
export {
 a as u
};