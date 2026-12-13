# Páginas Amarillas de la Policía Nacional de La Pola Siero (Español)

Buscador por consola de los datos de contacto y las personas de referencia
de la Policía Nacional de La Pola Siero, en dos implementaciones gemelas
(Java para Linux y C#/.NET para Windows) que comparten los mismos datos.

## Qué contiene

- **28 contactos** (20 servicios/oficinas y 8 personas de referencia por
  cargo) en [`../datos/contactos.csv`](../datos/contactos.csv), consultados
  el 2026-12-10 desde:
  [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
  (C/ Maestros Martín Galache s/n, 33510 La Pola Siero; listado con la dirección y el teléfono de
  comisaría) ·
  [Portal de la Policía Nacional](https://www.policia.es/) ·
  [Sede electrónica](https://sede.policia.gob.es/portalCiudadano/_es/index.php) ·
  [Localizador de dependencias](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador.php) ·
  [Oficina Virtual de Denuncias](https://denuncias.policia.es/) ·
  [060 Administración](https://administracion.gob.es/) (112, 060, 016).
- **Personas de referencia por cargo, sin nombres inventados:** las fuentes
  consultadas no publican quién ocupa cada responsabilidad, por eso las
  filas `P01`–`P08` nombran el cargo (jefatura, extranjería…) y no a una
  persona. El validador (`herramientas/validar-datos.py`) lo comprueba.
- Cada fila guarda su URL de origen: si un teléfono cambia, sabes dónde comprobarlo.
- ℹ️ Policía Nacional ≠ Policía Municipal de La Pola Siero (servicio municipal, distinto).

## Linux — Java ☕

Requisitos: Java 17 o superior (`java -version`). Sin Maven ni internet.

```bash
cd linux-java
./compilar.sh      # crea buscador.jar con javac
./probar.sh        # pruebas automáticas
./ejecutar.sh --buscar galache
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interactivo: escribe «extranjeria», «personas», «salir»
```

## Windows — .NET 🪟

Requisitos: SDK de .NET 8 o superior ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar extranjeria
publish\BuscadorPolNacPol.exe --listar --tipo servicio
```

La versión .NET es multiplataforma (de consola): el mismo código se prueba
en Linux con `../windows-dotnet/probar.sh`, ideal para docencia.

## Opciones (idénticas en Java y .NET)

| Opción | Qué hace |
|---|---|
| `--buscar <texto...>` | Busca en nombre, cargo, teléfono, dirección y notas. Sin acentos ni mayúsculas; con varias palabras exige todas (AND). |
| `--listar [--tipo servicio\|persona]` | Lista todo o solo servicios/oficinas / solo personas de referencia. |
| `--tipo servicio\|persona` | Filtra una búsqueda. |
| `--idioma es\|en\|eu\|ast` | Interfaz en español, inglés, euskera o asturiano (bable). |
| `--datos <ruta.csv>` | Otro CSV. Por defecto encuentra `../datos/contactos.csv`. |
| `--exportar <fichero.csv> [consulta]` | Guarda el resultado como CSV. |
| `--pruebas` (solo .NET) | Pruebas automáticas. En Java: `./probar.sh`. |
| `--ayuda` | Ayuda. Sin argumentos: modo interactivo. |

Códigos de salida: `0` ok · `1` error de uso/datos · `2` sin resultados.

## Actualizar los datos

Edita solo `datos/contactos.csv` (separador `;`, 10 columnas, ver guía),
ejecuta `python3 herramientas/validar-datos.py` (regenera el JSON) y listo:
ambos programas leen el mismo archivo, sin recompilar.
¿Has conseguido un nombre de responsable publicado por una fuente oficial?
Añade una fila `P09` con su cargo, teléfono y la URL de la fuente.

## Aprender

Sigue la [guía didáctica en español](guia-didactica-es.md).
Espejo GitHub⇄GitLab: [MIRROR.md](MIRROR.md).

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.
