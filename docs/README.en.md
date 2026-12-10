# Yellow Pages of the National Police of La Pola Siero (English)

Console search tool for the contact details and reference contacts of the
**Policía Nacional (National Police) station in La Pola Siero** (Asturias), in two
equivalent implementations (Java for Linux and C#/.NET for Windows)
sharing the same data file.

## What it contains

- **28 entries** (20 services/offices and 8 reference contacts identified
  by their **role**) in [`../datos/contactos.csv`](../datos/contactos.csv),
  checked on 2026-12-10 from:
  [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
  (C/ Maestros Martín Galache s/n, 33510 La Pola Siero; list with the address and phone number of the station,
  ID/Passport, Immigration and Invitation Letter phone numbers) ·
  [National Police portal](https://www.policia.es/) ·
  [Electronic office](https://sede.policia.gob.es/portalCiudadano/_es/index.php) ·
  [Station locator](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador.php) ·
  [Online Reporting Office](https://denuncias.policia.es/) ·
  [060 Administration](https://administracion.gob.es/) (112, 060, 016).
- **Reference contacts by role, no invented names:** the sources consulted
  do not publish who holds each responsibility, so rows `P01`–`P08` name
  the role (head of station, immigration…) rather than a person. The
  validator (`herramientas/validar-datos.py`) enforces this.
- Every row keeps its source URL, so you can re-check a changed number.
- ℹ️ The National Police is **not** the La Pola Siero Municipal Police (a
  separate town-hall service with different numbers).

- 📍 Station: C/ Maestros Martín Galache s/n, 33510 La Pola Siero — ☎ +34 985 726 590
  (ID/Passport +34 985 726 590 · Immigration +34 985 726 590 ·
  Invitation letters +34 985 726 590) · ☎ **091** · **112** emergencies

> ⚠️ Always verify the data at the source before use; local numbers and
> opening hours come from the 2026-12-10 official list cited above.

## Linux — Java ☕

Requires Java 17+ (`java -version`). No Maven or internet needed.

```bash
cd linux-java
./compilar.sh      # builds buscador.jar with javac
./probar.sh        # automated tests
./ejecutar.sh --buscar galache
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interactive: type «extranjeria», «personas», «salir»
```

## Windows — .NET 🪟

Requires the .NET 8 SDK or newer ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar extranjeria
publish\BuscadorPolNacPol.exe --listar --tipo servicio
```

The .NET version is cross-platform (console): the same code is tested on
Linux with `../windows-dotnet/probar.sh`, which is handy for teaching.

## Options (identical in Java and .NET)

| Option | What it does |
|---|---|
| `--buscar <text...>` | Searches name, role, phone, address and notes. Accent- and case-insensitive; multiple words must all match (AND). |
| `--listar [--tipo servicio\|persona]` | Lists everything, or only services/offices / only reference contacts. |
| `--tipo servicio\|persona` | Filters a search. |
| `--idioma es\|en\|eu\|ast` | Interface in Spanish, English, Basque or Asturian (bable). |
| `--datos <path.csv>` | Another CSV file. By default it finds `../datos/contactos.csv`. |
| `--exportar <file.csv> [query]` | Saves the result as CSV. |
| `--pruebas` (.NET only) | Automated tests. On Java: `./probar.sh`. |
| `--ayuda` | Help. With no arguments: interactive mode. |

Exit codes: `0` ok · `1` usage/data error · `2` no results.

## Updating the data

Edit only `datos/contactos.csv` (`;` separator, 10 columns, see the guide),
run `python3 herramientas/validar-datos.py` (regenerates the JSON), done:
both programs read the same file with no recompilation.
Found a role-holder's name published by an official source? Add a `P09`
row with role, phone and the source URL.

## Learning

Follow the [teaching guide in English](guia-didactica-en.md).
GitHub⇄GitLab mirror: [MIRROR.md](MIRROR.md).
