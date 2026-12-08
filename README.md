# solid-order-management-base
#Este repositorio contiene la refactorización del proyecto Java Order Management System (OMS) para la actividad grupal de Calidad de Software (Semana 11, grupo Martes_GR_5: Jonathan Tipan, Ronny Quispe y Wilson Egas), 

# 1. Base original (Wilson Egas) — Registra el código base sin modificar en la rama principal
git init && git branch -M main
git add . && git commit -m "chore: register original OMS project"
git remote add origin https://github.com/WilsonEgassoftware/solid-order-management-base.git
git push -u origin main

# 2. SRP + OCP con descuento VIP del 20 % (Jonathan Tipan) — Separa facturas y notificaciones, y agrega políticas de descuento (incluido VIP 20 %)
git clone https://github.com/WilsonEgassoftware/solid-order-management-base.git && cd solid-order-management-base
git add src/ && git commit -m "refactor: apply SRP and OCP with VIP discount"
git push origin main

# 3. LSP + ISP (Ronny Quispe) — Unifica el contrato de pagos sin verificar tipos y segrega las interfaces de notificación por canal
git pull --ff-only origin main
git add -A && git commit -m "refactor: apply LSP and ISP interfaces"
git push origin main

# 4. DIP + pruebas + README final (Wilson Egas) — Inyecta el repositorio y dependencias mediante abstracciones, agrega pruebas y completa el README
git pull --ff-only origin main
git add -A && git commit -m "refactor: apply DIP, tests and README"
git push origin main
