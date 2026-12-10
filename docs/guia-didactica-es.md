# Guía didáctica — Páginas Amarillas de la Policía Nacional de La Pola Siero

> Para quién es: quien sabe usar un ordenador y quiere entender, paso a paso,
> cómo funciona un programa buscador sencillo escrito en dos lenguajes
> (Java para Linux y C#/.NET para Windows) con los **mismos datos**.
> No necesitas saber programar para seguir los capítulos 1–3.

## 1. El problema, en lenguaje llano

«Necesito el teléfono de Extranjería en La Pola Siero», «¿dónde está la
comisaría?» o «quiero denunciar». La solución no es memorizar 28 contactos:
es guardarlos en una tabla (un CSV) y escribir un programa que la lea y
responda preguntas. Eso es exactamente este proyecto: un buscador de las
**Páginas Amarillas de la Policía Nacional de La Pola Siero**.

Ojo con un matiz importante: la **Policía Nacional** es un cuerpo estatal
(comisarías, DNI/pasaporte, extranjería, denuncias). La **Policía
Municipal de La Pola Siero** es otra cosa: un servicio del ayuntamiento. Este
programa busca solo la primera.

## 2. Los datos: una tabla con 10 columnas

`datos/contactos.csv` es texto plano, separador `;` (punto y coma, porque
las direcciones llevan comas). Cada línea es un contacto:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
S01;servicio;Comisaría de La Pola Siero (Policía Nacional) (sede principal);Atención al Ciudadano - Comisaría;985726590;;C/ Maestros Martín Galache s/n|33510 La Pola Siero (Asturias);;Dirección y teléfono según el listado oficial de dependencias de la Policía Nacional (sede electrónica, dependencias tipo 1), consultado el 2026-12-10. La Pola Siero es la capital del concejo de Siero (Asturias), también citada como Pola de Siero. Verifica el horario y los trámites en la sede oficial antes de acudir;https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1
```

- `tipo` = `servicio` (20 oficinas/servicios: comisaría, DNI, extranjería,
  denuncias en línea, 091, 112…) o `persona` (8 personas de referencia).
- La última columna, `fuente`, es la URL de donde salió el dato. Un dato
  sin fuente caduca en silencio; con fuente, siempre se puede comprobar.

**Las personas de referencia van por cargo, y es a propósito.**
Las fuentes públicas consultadas (sede.policia.gob.es y las webs oficiales de la
Policía Nacional) dan la dirección y los teléfonos de cada oficina, pero
**no publican el nombre** de quien la dirige. Inventar un «Comisario
Fulano» sería crear un dato falso que puede hacer perder el tiempo a
alguien que necesita ayuda. Por eso las filas `P01`–`P08` dicen, por
ejemplo, «Responsable de la Oficina de Extranjería» con su teléfono, y el
validador de datos comprueba que ninguna fila de tipo `persona` se inventa
un nombre. Si un día una fuente oficial publica un nombre, añádelo tú como
fila nueva (`P09`) con su cargo, su teléfono y la URL de la fuente.

**Fuentes de esta tabla** (consultadas el 2026-12-10, cada fila lleva la suya):
el listado de [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
(versión 6, 2026-12-10) para dirección y teléfonos locales —
C/ Maestros Martín Galache s/n; comisaría 985 726 590; DNI/Pasaporte 985 726 590;
Extranjería 985 726 590; Cartas de invitación 985 726 590— y las webs
oficiales [policia.es](https://www.policia.es/),
[sede.policia.gob.es](https://sede.policia.gob.es/portalCiudadano/_es/index.php)
(sede, localizador de dependencias, cita previa),
[denuncias.policia.es](https://denuncias.policia.es/) y
[administracion.gob.es](https://administracion.gob.es/) (112, 060, 016).

**Ejercicio 1.** Abre el CSV con un editor de texto. Cambia un teléfono
ficticio, guarda, ejecuta el buscador y comprueba que encuentra el cambio
*sin recompilar nada*. Esa es la ventaja de separar datos y programa.

## 3. La idea del buscador: normalizar

Buscar «poladesiero» debe encontrar «La Pola Siero» y «extranjeria» debe encontrar
«Extranjería». Por eso, antes de comparar, ambos programas convierten el
texto a minúsculas y le quitan los acentos (*normalización*):

- Java: `Normalizer` + quitar las marcas `\p{Mn}` (ver `Buscador.java`).
- C#: `Normalize(FormD)` + descartar `NonSpacingMark` (ver `Buscador.cs`).

Y la búsqueda es «AND»: si escribes `cartas invitacion`, la ficha debe
contener las dos palabras. Con una palabra basta en la mayoría de los casos.

**Ejercicio 2.** Prueba en ambos programas: `poladesiero`, `MÓSTOLES`,
`LaPolaSiero` y compara. Luego prueba `xyzzy`: ningún resultado y código de salida 2.

## 4. Mapa del proyecto (2 programas, 1 tabla)

```
datos/contactos.csv          ← la ÚNICA fuente de datos (28 filas)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main  (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas (C#)
herramientas/                validador y generador de JSON (Python)
```

Cada par Java/C# hace lo mismo con la misma lógica, para aprender a
comparar lenguajes sobre un caso real. Tabla de equivalencias:

| Concepto | Java | C# / .NET |
|---|---|---|
| Ficha inmutable | `record Contacto(...)` | `record Contacto(...)` |
| Quitar acentos | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Leer líneas UTF-8 | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Punto de entrada | `Main.main(String[])` | `Program.Main(string[])` |
| Salir con código | `System.exit(n)` | `return n` en `Main` |
| Modo interactivo | `Scanner` | `Console.ReadLine()` |

**Ejercicio 3.** Abre `Buscador.java` y `Buscador.cs` lado a lado.
Subraya mentalmente dónde están las dos normalizaciones. Son 6 líneas en
cada lenguaje: el concepto es el mismo, cambia la biblioteca.

## 5. Compilar y ejecutar

### Linux (Java)

```bash
cd linux-java && ./compilar.sh        # javac --release 17 + jar (sin Maven, sin internet)
./ejecutar.sh --buscar galache        # o directamente: java -jar buscador.jar --buscar galache
python3 ../herramientas/validar-datos.py   # valida la tabla antes de publicar un cambio
```

El `.jar` busca `contactos.csv` en `datos/`, `../datos/` o con `--datos`.
También existe `pom.xml` por si prefieres Maven (`mvn package`).

### Windows (.NET)

En PowerShell o CMD, dentro de `windows-dotnet\`:

```bat
probar-windows.bat      REM pruebas automáticas
compilar-windows.bat    REM crea publish\BuscadorPolNacPol.exe
ejecutar-windows.bat --buscar extranjeria
```

El `.exe` es de consola, igual que en Linux: usarás la misma sintaxis
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
Si solo tienes .NET 10 instalado, el proyecto (net8.0 + `RollForward`)
funciona igualmente; en un Windows «normal» basta el runtime de .NET 8.

## 6. Las pruebas: la red de seguridad

`probar-todo.sh` (Linux/macOS) o los `.bat` (Windows) ejecutan la misma
batería en ambos programas: carga de ≥24 contactos, «galache» encuentra la
comisaría, «extranjeria» sin acento encuentra a la responsable (persona),
búsqueda por teléfono (985726590), filtro por tipo, las cuatro interfaces
de idioma, exportación a CSV y códigos de salida 0/1/2.

**Ejercicio 4.** Rompe algo a propósito (borra un campo de una fila del
CSV) y ejecuta `python3 herramientas/validar-datos.py`: debe fallar con
un mensaje claro. Después arréglalo. Ese bucle *romper → ver el error →
corregir* es programar. (Ojo: al borrar un `;` desaparece una columna;
cuenta los separadores, que cada línea necesita exactamente 9.)

**Ejercicio 5.** Añade **tu** contacto de referencia (por ejemplo, el turno
en el que sueles llamar): copia una fila con un id nuevo (`P09`, tipo
`persona`, tu cargo y la fuente «agenda personal»), valida, genera el JSON
y busca tu término sin acentos. Acabas de publicar un dato nuevo… sin recompilar.

## 7. Idiomas de la interfaz

`--idioma en` cambia los textos del programa (ayuda, avisos) a inglés,
euskera (`eu`) o asturiano/bable (`ast`). Los nombres propios y los cargos
oficiales **no** se traducen: «Oficina de Extranjería» es la denominación
oficial, y traducirla crearía un dato falso. Lee [README.eu.md](README.eu.md)
o [README.ast.md](README.ast.md) para ver la documentación en esos idiomas.

## 8. Problemas frecuentes (y su arreglo)

| Síntoma | Causa probable | Arreglo |
|---|---|---|
| `No se encuentra contactos.csv` | Ejecutaste fuera de la carpeta del proyecto | Ejecuta desde la raíz o `linux-java/`, o pasa `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | Olvidaste un `;` (un campo vacío también necesita su `;`) | Cada línea lleva exactamente 9 `;`. Por ejemplo, S14 tiene el email, la dirección y el horario vacíos: `016;;;;Notas...` |
| `â€¦` o rarezas con acentos | El CSV se guardó en otro encoding | Guárdalo como **UTF-8**; ambos programas leen UTF-8 |
| En Windows, «dotnet no se reconoce» | Falta el SDK | Instala .NET 8 LTS desde https://dotnet.microsoft.com/download |
| «extranjeria» no encuentra nada | Consulta con caracteres de más, p. ej. `extranjería,` | Quita la puntuación: la búsqueda es por palabras sueltas |
| Java: `javac` no encontrado | JDK no instalado (solo runtime) | `sudo apt install default-jdk` (Debian/Ubuntu) o tu gestor habitual |

## 9. Para seguir aprendiendo

1. Exporta (`--exportar resultado.csv`) y abre el resultado en una hoja de cálculo.
2. Añade una opción `--campo telefono` que busque solo en el teléfono.
3. Convierte el modo interactivo en una ventanita gráfica (Swing en Java,
   WPF/WinForms en .NET) reutilizando `Buscador` tal cual.
4. Publica tus cambios en las dos «copias» remotas: mira [MIRROR.md](MIRROR.md).

*Datos consultados el 2026-12-10 en el listado oficial de dependencias (sede.policia.gob.es) (listado oficial de dependencias, tipod=1) y en
policia.es / sede.policia.gob.es / denuncias.policia.es. Proyecto
independiente, sin afiliación con la Policía Nacional ni con el Ayuntamiento
de La Pola Siero. Verifica siempre el dato en la fuente antes de usarlo.*
