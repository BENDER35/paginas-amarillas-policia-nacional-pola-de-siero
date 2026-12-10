# Teaching guide — Yellow Pages of the National Police of La Pola Siero

> Who this is for: anyone who can use a computer and wants to understand,
> step by step, how a simple search program works in two languages
> (Java for Linux and C#/.NET for Windows) using the **same data**.
> You do not need to know how to program to follow chapters 1–3.

## 1. The problem, in plain words

"I need the Immigration office phone number in La Pola Siero", "where is the
police station?" or "I want to report something". The solution is not
memorising 28 contacts: it is storing them in a table (a CSV) and writing
a program that reads it and answers questions. That is exactly this
project: a search tool for the **Yellow Pages of the National Police of
La Pola Siero**.

One important nuance: the **National Police** (Policía Nacional) is a
state body (stations, ID/passport, immigration, reports). The **La Pola Siero
Municipal Police** is something else: a town-hall service. This program
searches only the first one.

## 2. The data: a table with 10 columns

`datos/contactos.csv` is plain text with a `;` separator (semicolon,
because addresses contain commas). Each line is one contact:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
S01;servicio;Comisaría de La Pola Siero (Policía Nacional) (sede principal);Atención al Ciudadano - Comisaría;985726590;;C/ Maestros Martín Galache s/n|33510 La Pola Siero (Asturias);;Dirección y teléfono según el listado oficial de dependencias de la Policía Nacional (sede electrónica, dependencias tipo 1), consultado el 2026-12-10. La Pola Siero es la capital del concejo de Siero (Asturias), también citada como Pola de Siero. Verifica el horario y los trámites en la sede oficial antes de acudir;https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1
```

- `tipo` = `servicio` (20 offices/services: station, ID, immigration,
  online reports, 091, 112…) or `persona` (8 reference contacts).
- The last column, `fuente`, is the URL each datum came from. A datum
  without a source silently expires; with a source you can always check it.

**Reference contacts are listed by role, on purpose.** The public sources
consulted (sede.policia.gob.es and the National Police official websites) give
each office's address and phone numbers but do **not publish the name** of
the person in charge. Inventing a "Chief Inspector Someone" would create
false data that could waste the time of someone who needs help. So rows
`P01`–`P08` say e.g. "Responsible for the Immigration Office" with its
phone number, and the data validator checks that no `persona` row invents
a name. If an official source ever publishes a name, add it yourself as a
new row (`P09`) with role, phone and the source URL.

**Sources of this table** (checked 2026-12-10; every row carries its own):
the [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
note (version 6, 2026-12-10) for the address and local numbers —
C/ Maestros Martín Galache s/n; station +34 985 726 590; ID/Passport +34 985 726 590;
Immigration +34 985 726 590; Invitation letters +34 985 726 590 — and the
official sites [policia.es](https://www.policia.es/),
[sede.policia.gob.es](https://sede.policia.gob.es/portalCiudadano/_es/index.php)
(electronic office, station locator, appointments),
[denuncias.policia.es](https://denuncias.policia.es/) and
[administracion.gob.es](https://administracion.gob.es/) (112, 060, 016).

**Exercise 1.** Open the CSV in a text editor. Change a phone number to a
fictitious one, save, run the search tool and check it finds your change
*without recompiling anything*. That is the advantage of separating data
from program.

## 3. The search idea: normalising

Searching "poladesiero" must find "La Pola Siero", and "extranjeria" must find
"Extranjería". So before comparing, both programs lowercase the text and
strip accents (*normalisation*):

- Java: `Normalizer` + removing `\p{Mn}` marks (see `Buscador.java`).
- C#: `Normalize(FormD)` + dropping `NonSpacingMark` (see `Buscador.cs`).

And the search is "AND": typing `cartas invitacion` requires both words in
the entry. One word is enough most of the time.

**Exercise 2.** In both programs try: `poladesiero`, `MÓSTOLES`, `LaPolaSiero`,
and compare. Then try `xyzzy`: no results and exit code 2.

## 4. Project map (2 programs, 1 table)

```
datos/contactos.csv          ← the ONLY data source (28 rows)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main  (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas (C#)
herramientas/                validator and JSON generator (Python)
```

Each Java/C# pair does the same thing with the same logic, so you can
learn to compare languages on a real case. Equivalence table:

| Concept | Java | C# / .NET |
|---|---|---|
| Immutable record | `record Contacto(...)` | `record Contacto(...)` |
| Stripping accents | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Reading UTF-8 lines | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Entry point | `Main.main(String[])` | `Program.Main(string[])` |
| Exiting with a code | `System.exit(n)` | `return n` in `Main` |
| Interactive mode | `Scanner` | `Console.ReadLine()` |

**Exercise 3.** Open `Buscador.java` and `Buscador.cs` side by side.
Mentally underline where the two normalisations live. Six lines in each
language: same concept, different library.

## 5. Compile and run

### Linux (Java)

```bash
cd linux-java && ./compilar.sh        # javac --release 17 + jar (no Maven, no internet)
./ejecutar.sh --buscar galache        # or directly: java -jar buscador.jar --buscar galache
python3 ../herramientas/validar-datos.py   # validate the table before publishing a change
```

The `.jar` looks for `contactos.csv` in `datos/`, `../datos/` or via
`--datos`. A `pom.xml` is also included if you prefer Maven (`mvn package`).

### Windows (.NET)

In PowerShell or CMD, inside `windows-dotnet\`:

```bat
probar-windows.bat      REM automated tests
compilar-windows.bat    REM builds publish\BuscadorPolNacPol.exe
ejecutar-windows.bat --buscar extranjeria
```

The `.exe` is a console program, just like on Linux: same syntax
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
If you only have .NET 10 installed, the project (net8.0 + `RollForward`)
still works; on a normal Windows machine the .NET 8 runtime is enough.

## 6. Tests: your safety net

`probar-todo.sh` (Linux/macOS) or the `.bat` files (Windows) run the same
battery on both programs: loading ≥24 contacts, "galache" finds the
station, accent-free "extranjeria" finds the immigration head (persona),
search by phone (985726590), filter by type, the four interface languages,
CSV export and exit codes 0/1/2.

**Exercise 4.** Break something on purpose (delete a field from a CSV row)
and run `python3 herramientas/validar-datos.py`: it must fail with a clear
message. Then fix it. That *break → see the error → fix* loop is programming.
(Note: deleting a `;` removes a column; every line needs exactly 9 separators.)

**Exercise 5.** Add **your own** reference contact (e.g. the shift you
usually call): copy a row with a new id (`P09`, type `persona`, your role
and "personal agenda" as source), validate, regenerate the JSON and search
your term without accents. You just published new data… without recompiling.

## 7. Interface languages

`--idioma en` switches the program texts (help, messages) to English,
Basque (`eu`) or Asturian/bable (`ast`). Proper names and official role
titles are **not** translated: "Oficina de Extranjería" is the official
name, and translating it would create false data. Read
[README.eu.md](README.eu.md) or [README.ast.md](README.ast.md) for the
documentation in those languages.

## 8. Common problems (and their fix)

| Symptom | Likely cause | Fix |
|---|---|---|
| `No se encuentra contactos.csv` | You ran it outside the project folder | Run it from the root or `linux-java/`, or pass `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | You forgot a `;` (empty fields still need their `;`) | Each line has exactly 9 `;`. E.g. S14 has empty email, address and hours: `016;;;;Notes...` |
| `â€¦` or weird accents | The CSV was saved in another encoding | Save it as **UTF-8**; both programs read UTF-8 |
| On Windows, "dotnet is not recognized" | SDK missing | Install .NET 8 LTS from https://dotnet.microsoft.com/download |
| "extranjeria" finds nothing | Query with extra characters, e.g. `extranjería,` | Drop the punctuation: search is by separate words |
| Java: `javac` not found | JDK not installed (runtime only) | `sudo apt install default-jdk` (Debian/Ubuntu) or your usual package manager |

## 9. Keep learning

1. Export (`--exportar resultado.csv`) and open the result in a spreadsheet.
2. Add a `--campo telefono` option that searches only the phone field.
3. Turn the interactive mode into a small GUI (Swing in Java,
   WPF/WinForms in .NET) reusing `Buscador` as-is.
4. Publish your changes to both remotes: see [MIRROR.md](MIRROR.md).

*Data checked on 2026-12-10 at the official list at sede.policia.gob.es (listado oficial de dependencias, tipod=1) and at
policia.es / sede.policia.gob.es / denuncias.policia.es. Independent
project, unaffiliated with the National Police or the La Pola Siero town hall.
Always verify the data at the source before use.*
