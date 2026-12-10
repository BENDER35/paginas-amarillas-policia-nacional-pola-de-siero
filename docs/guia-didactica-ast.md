# Guía didáutica — Páxines Marielles de la Policía Nacional de La Pola Siero

> Pa quién ye: pa quien sabe usar un ordenador y quier entender, pasu a
> pasu, cómo funciona un programa buscador cenciellu escritu en dos
> llingües (Java pa Linux y C#/.NET pa Windows) colos **mesmos datos**.
> Nun necesites saber programar pa siguir los capítulos 1–3.

## 1. El problema, en llinguaxe llanu

«Necesito'l teléfono d'Estranxería en La Pola Siero», «ónde ta la comisaría?»
o «quiero denunciar». La solución nun ye memorizar 28 contautos: ye
guardalos nuna tabla (un CSV) y escribir un programa que la llea y
responda entrugues. Eso ye esautamente esti proyeutu: un buscador de les
**Páxines Marielles de la Policía Nacional de La Pola Siero**.

Ojo con un matiz importante: la **Policía Nacional** ye un cuerpu estatal
(comisaries, DNI/pasaporte, estranxería, denuncies). La **Policía
Municipal de La Pola Siero** ye otra cosa: un serviciu del conceyu. Esti
programa busca solo la primera.

## 2. Los datos: una tabla con 10 columnes

`datos/contactos.csv` ye testu planu, separador `;` (puntu y coma, porque
les direiciones lleven comes). Cada llinia ye un contautu:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
S01;servicio;Comisaría de La Pola Siero (Policía Nacional) (sede principal);Atención al Ciudadano - Comisaría;985726590;;C/ Maestros Martín Galache s/n|33510 La Pola Siero (Asturias);;Dirección y teléfono según el listado oficial de dependencias de la Policía Nacional (sede electrónica, dependencias tipo 1), consultado el 2026-12-10. La Pola Siero es la capital del concejo de Siero (Asturias), también citada como Pola de Siero. Verifica el horario y los trámites en la sede oficial antes de acudir;https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1
```

- `tipo` = `servicio` (20 oficines/servicios: comisaría, DNI, estranxería,
  denuncies en llinia, 091, 112…) o `persona` (8 persones de referencia).
- La última columna, `fuente`, ye la URL de la que salió'l datu. Un datu
  ensin fonte caduca en silenciu; con fonte, siempre puede comprobase.

**Les persones de referencia van pol cargu, y ye adrede.** Les fontes
públiques consultaes (sede.policia.gob.es y les webs oficiales de la Policía
Nacional) dan la direición y los teléfonos de cada oficina, pero **nun
publiquen el nome** de quién la dirixe. Inventar un «Comisariu Fulano»
sería crear un datu falsu que puede facer perder el tiempu a daquién que
necesita ayuda. Por eso les files `P01`–`P08` dicen, por exemplu,
«Responsable de la Oficina de Extranjería» col so teléfono, y el validador
de datos comprueba que ninguna fila de tipu `persona` invente un nome. Si
un día una fonte oficial publica un nome, añádilu tú como fila nueva
(`P09`) col so cargu, el so teléfono y la URL de la fonte.

**Fontes d'esta tabla** (consultaes el 2026-12-10, cada fila lleva la suya):
el [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
(versión 6, 2026-12-10) pa direición y teléfonos llocales —
C/ Maestros Martín Galache s/n; comisaría 985 726 590; DNI/Pasaporte 985 726 590;
Estranxería 985 726 590; Cartes d'invitación 985 726 590— y les webs
oficiales [policia.es](https://www.policia.es/),
[sede.policia.gob.es](https://sede.policia.gob.es/portalCiudadano/_es/index.php)
(sede, llocalizador de dependencies, cita previa),
[denuncias.policia.es](https://denuncias.policia.es/) y
[administracion.gob.es](https://administracion.gob.es/) (112, 060, 016).

**Exerciciu 1.** Abri'l CSV con un editor de testu. Cambia un teléfono
ficticiu, guarda, executa'l buscador y comproba que atopa'l cambiu *ensin
recompilar nada*. Esa ye la ventaya de separar datos y programa.

## 3. La idea del buscador: normalizar

Busca «poladesiero» debe atopar «La Pola Siero» y «extranjeria» debe atopar
«Extranjería». Por eso, enantes de comparar, dambos programes convierten
el testu a minúscules y-y quiten los acentos (*normalización*):

- Java: `Normalizer` + quitar les marques `\p{Mn}` (ver `Buscador.java`).
- C#: `Normalize(FormD)` + refugiar `NonSpacingMark` (ver `Buscador.cs`).

Y la busqueda ye «AND»: si escribes `cartas invitacion`, la ficha tien de
contener les dos pallabres. Con una pallabra basta na mayoría de los casos.

**Exerciciu 2.** Prueba en dambos programes: `poladesiero`, `MÓSTOLES`,
`LaPolaSiero` y compara. Depués prueba `xyzzy`: nengún resultáu y códigu de salida 2.

## 4. Mapa del proyeutu (2 programes, 1 tabla)

```
datos/contactos.csv          ← la ÚNICA fonte de datos (28 files)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main  (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas (C#)
herramientas/                validador y xenerador de JSON (Python)
```

Cada par Java/C# fai lo mesmo cola mesma lóxica, pa aprender a comparar
llingües sobre un casu real. Tabla d'equivalencies:

| Conceutu | Java | C# / .NET |
|---|---|---|
| Ficha inmutable | `record Contacto(...)` | `record Contacto(...)` |
| Quitar acentos | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Lle llinies UTF-8 | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Puntu d'entrada | `Main.main(String[])` | `Program.Main(string[])` |
| Salir con códigu | `System.exit(n)` | `return n` en `Main` |
| Mou interactivu | `Scanner` | `Console.ReadLine()` |

**Exerciciu 3.** Abri `Buscador.java` y `Buscador.cs` llau a llau.
Suxraya mentalmente ónde tán les dos normalizaciones. Son 6 llinies en
cada llingua: el conceutu ye'l mesmu, camuda la biblioteca.

## 5. Compilar y executar

### Linux (Java)

```bash
cd linux-java && ./compilar.sh        # javac --release 17 + jar (ensin Maven, ensin internet)
./ejecutar.sh --buscar galache        # o direutamente: java -jar buscador.jar --buscar galache
python3 ../herramientas/validar-datos.py   # valida la tabla enantes de publicar un cambiu
```

El `.jar` busca `contactos.csv` en `datos/`, `../datos/` o con `--datos`.
Tamién esiste `pom.xml` por si prefieres Maven (`mvn package`).

### Windows (.NET)

En PowerShell o CMD, dientro de `windows-dotnet\`:

```bat
probar-windows.bat      REM pruebes automátiques
compilar-windows.bat    REM crea publish\BuscadorPolNacPol.exe
ejecutar-windows.bat --buscar extranjeria
```

El `.exe` ye de consola, igual que en Linux: usarás la mesma sintaxis
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
Si solo tienes .NET 10 instaláu, el proyeutu (net8.0 + `RollForward`)
funciona igual; nun Windows «normal» basta'l runtime de .NET 8.

## 6. Les pruebes: la rede de seguridá

`probar-todo.sh` (Linux/macOS) o los `.bat` (Windows) executen la mesma
batería en dambos programes: carga de ≥24 contautos, «galache» atopa la
comisaría, «extranjeria» ensin acentu atopa a la responsable (persona),
busqueda por teléfono (985726590), filtru por tipu, les cuatro interfaces
d'idioma, esportación a CSV y códigos de salida 0/1/2.

**Exerciciu 4.** Rompi daqué adrede (borra un campu d'una fila del CSV) y
executa `python3 herramientas/validar-datos.py`: tien de fallar con un
mensaje claru. Depués arréglalu. Esi bucle *romper → ver l'error →
acorregir* ye programar. (Ojo: al borrar un `;` sum una columna; cada
llinia necesita esautamente 9 separadores.)

**Exerciciu 5.** Añadi **el to** contautu de referencia (por exemplu, el
turnu nel que sueles llamar): copia una fila con un id nuevu (`P09`, tipu
`persona`, el to cargu y la fonte «axenda personal»), valida, xenera'l
JSON y busca'l to términu ensin acentos. Acabes de publicar un datu nuevu… ensin recompilar.

## 7. Idiomes de la interfaz

`--idioma en` camuda los testos del programa (ayuda, avisos) a inglés,
euskera (`eu`) o asturianu/bable (`ast`). Los nomes propios y los cargos
oficiales **nun** se traducen: «Oficina de Extranjería» ye la denominación
oficial, y traducila crearía un datu falsu. Llee [README.eu.md](README.eu.md)
o [README.ast.md](README.ast.md) pa ver la documentación nestos idiomes.

## 8. Problemes frecuentes (y el so arreglu)

| Síntoma | Causa probable | Arreglu |
|---|---|---|
| `No se encuentra contactos.csv` | Executesti fuera de la carpeta del proyeutu | Executa dende la raíz o `linux-java/`, o pasa `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | Escaecisti un `;` (un campu vacíu tamién necesita'l so `;`) | Cada llinia lleva esautamente 9 `;`. Por exemplu, S14 tien l'email, la direición y l'horariu vacíos: `016;;;;Notes...` |
| `â€¦` o rareces con acentos | El CSV guardóse n'otra codificación | Guárdalu como **UTF-8**; dambos programes lleen UTF-8 |
| En Windows, «dotnet no se reconoce» | Falta'l SDK | Instala .NET 8 LTS dende https://dotnet.microsoft.com/download |
| «extranjeria» nun atopa nada | Consulta con carauteres de más, p. ex. `extranjería,` | Quita la puntuación: la busqueda ye por pallabres sueltes |
| Java: `javac` nun s'atopa | JDK nun instaláu (solo runtime) | `sudo apt install default-jdk` (Debian/Ubuntu) o'l to xestor habitual |

## 9. Pa siguir aprendiendo

1. Esporta (`--exportar resultado.csv`) y abri'l resultáu nuna fueya de cálculu.
2. Añadi una opción `--campo telefono` que busque solo nel teléfono.
3. Convierti'l mou interactivu nuna ventanina gráfica (Swing en Java,
   WPF/WinForms en .NET) reutilizando `Buscador` tal cual.
4. Publica los tos cambios nes dos «copies» remotes: mira [MIRROR.md](MIRROR.md).

*Datos consultaos el 2026-12-10 nel llistáu oficial de dependencies (sede.policia.gob.es) (listado oficial de dependencias, tipod=1) y en
policia.es / sede.policia.gob.es / denuncias.policia.es. Proyeutu
independiente, ensin afiliación cola Policía Nacional nin col Conceyu de
La Pola Siero. Comprueba siempre'l datu na fonte enantes d'usalu.*
