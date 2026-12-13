# Páxines Marielles de la Policía Nacional de La Pola Siero (Asturianu / Bable)

Buscador de consola pa los datos de contautu y persones de referencia de la
**Policía Nacional de La Pola Siero** (Asturias), en dos versiones equivalentes
(Java pa Linux y C#/.NET pa Windows) que comparten los mesmos datos.

## Qué contién

- **28 entraes** (20 servicios/oficines y 8 persones de referencia
  identificaes **pol so cargu**) en [`../datos/contactos.csv`](../datos/contactos.csv),
  consultaes el 2026-12-10 dende:
  [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
  (C/ Maestros Martín Galache s/n, 33510 La Pola Siero; llistáu cola direición y el teléfono de
  comisaría) ·
  [Portal de la Policía Nacional](https://www.policia.es/) ·
  [Sede electrónica](https://sede.policia.gob.es/portalCiudadano/_es/index.php) ·
  [Llocalizador de dependencies](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador.php) ·
  [Oficina Virtual de Denuncies](https://denuncias.policia.es/) ·
  [060 Alministración](https://administracion.gob.es/) (112, 060, 016).
- **Persones de referencia pol cargu, ensin nomes inventaos:** les fontes
  consultaes nun publiquen quién ocupa cada responsabilidá, por eso les
  files `P01`–`P08` nomren el cargu (xefatura, estranxería…), non una
  persona. El validador (`herramientas/validar-datos.py`) fae cumplir eso.
- Cada fila guarda la so URL de fonte: si un teléfono cambia, sabes ónde comprobar.
- ℹ️ Policía Nacional ≠ Policía Municipal de La Pola Siero (serviciu municipal, distintu).

- 📍 Comisaría: C/ Maestros Martín Galache s/n, 33510 La Pola Siero — ☎ 985 726 590
  (DNI/Pasaporte: 985 726 590 · Estranxería: 985 726 590 ·
  Cartes d'invitación: 985 726 590) · ☎ **091** · **112** emerxencies

> ⚠️ Comprueba siempre'l datu na fonte enantes d'usalu; los teléfonos
> llocales y horarios vienen de el sede.policia.gob.es de 2026-12-10 citada.

## Linux — Java ☕

Necesites Java 17 o superior (`java -version`). Ensin Maven nin internet.

```bash
cd linux-java
./compilar.sh      # crea buscador.jar con javac
./probar.sh        # pruebes automátiques
./ejecutar.sh --buscar galache
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interactivu: escribi «extranjeria», «personas», «salir»
```

## Windows — .NET 🪟

Necesites el SDK de .NET 8 o superior ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar extranjeria
publish\BuscadorPolNacPol.exe --listar --tipo servicio
```

La versión .NET ye multiplataforma (de consola): el mesmu códigu pruébese
tamién en Linux con `../windows-dotnet/probar.sh`, ideal pa enseñar.

## Opciones (idéntiques en Java y .NET)

| Opción | Qué fai |
|---|---|
| `--buscar <testu...>` | Busca en nome, cargu, teléfono, direición y notes. Ensin acentos nin mayúscules; con delles pallabres exixe toes (AND). |
| `--listar [--tipo servicio\|persona]` | Llista too o solu servicios/oficines / solu persones de referencia. |
| `--tipo servicio\|persona` | Filtra una busqueda. |
| `--idioma es\|en\|eu\|ast` | Interfaz n'español, inglés, euskera o asturianu (bable). |
| `--datos <ruta.csv>` | Otro CSV. Por defeutu atopa `../datos/contactos.csv`. |
| `--exportar <ficheru.csv> [consulta]` | Guarda'l resultáu como CSV. |
| `--pruebas` (solo .NET) | Pruebes automátiques. En Java: `./probar.sh`. |
| `--ayuda` | Ayuda. Ensin argumentos: mou interactivu. |

Códigos de salida: `0` correutu · `1` error d'usu/datos · `2` ensin resultaos.

## Actualizar los datos

Edita solo `datos/contactos.csv` (separador `;`, 10 columnes, ver guía),
executa `python3 herramientas/validar-datos.py` (rexenera'l JSON) y llistu:
dambos programes lleen el mesmu ficheru, ensin recompilar.

## Aprender

Sigue la [guía didáutica n'asturianu](guia-didactica-ast.md).
Espeyu GitHub⇄GitLab: [MIRROR.md](MIRROR.md).

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
