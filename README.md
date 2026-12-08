# solid-order-management-base
#Este repositorio contiene la refactorización del proyecto Java Order Management System (OMS) para la actividad grupal de Calidad de Software (Semana 11, grupo Martes_GR_5: Jonathan Tipan, Ronny Quispe y Wilson Egas), 

# 1. Base original (Wilson Egas)
git init && git branch -M main
git config --local user.name "Wilson Egas"
git config --local user.email "correo-wilson@ejemplo.com"
git add . && git commit -m "chore: register original OMS project"
git remote add origin https://github.com/USUARIO/repo.git
git push -u origin main

# 2. SRP + OCP / VIP (Jonathan Tipan)
git clone https://github.com/USUARIO/repo.git && cd repo
git config --local user.name "Jonathan Tipan"
git config --local user.email "correo-jonathan@ejemplo.com"
git add src/ && git commit -m "refactor: apply SRP and OCP with VIP discount"
git push origin main

# 3. LSP + ISP (Ronny Quispe)
git pull --ff-only origin main
git config --local user.name "Ronny Quispe"
git config --local user.email "correo-ronny@ejemplo.com"
git add -A && git commit -m "refactor: apply LSP and ISP interfaces"
git push origin main

# 4. DIP + pruebas + README (Wilson Egas)
git pull --ff-only origin main
git config --local user.name "Wilson Egas"
git config --local user.email "correo-wilson@ejemplo.com"
git add -A && git commit -m "refactor: apply DIP, tests and README"
git push origin main
