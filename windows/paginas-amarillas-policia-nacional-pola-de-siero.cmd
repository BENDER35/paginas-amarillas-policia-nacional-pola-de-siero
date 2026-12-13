@echo off
rem Lanzador Windows para 📒 Páginas Amarillas de la Policía Nacional de La Pola Siero (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-policia-nacional-pola-de-siero.ps1" %*
exit /b %ERRORLEVEL%
