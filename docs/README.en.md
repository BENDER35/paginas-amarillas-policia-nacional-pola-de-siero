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

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
