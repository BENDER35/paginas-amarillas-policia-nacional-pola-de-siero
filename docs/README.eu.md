# La Pola Sieroko Polizia Nazionalaren Orri Horiak (Euskara)

La Pola Sieroko **Polizia Nazionalaren** (Estatuko Polizia) kontaktuetarako eta
erreferentziazko pertsonetarako kontsola-bilatzailea, bi inplementazio
baliokidetan (Java Linuxerako eta C#/.NET Windows-erako), datu-fitxategi
berbera partekatuz.

## Edukia

- **28 sarrera** (20 zerbitzu/bulego eta 8 erreferentziazko pertsona
  **karguaren arabera identifikatuta**) [`../datos/contactos.csv`](../datos/contactos.csv)
  fitxategian, 2026-12-10ean kontsultatuta:
  [sede.policia.gob.es (listado oficial de dependencias, tipod=1)](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador_accesible_servicios.php?tipod=1)
  (C/ Maestros Martín Galache s/n, 33510 La Pola Siero; komisariaren helbidea eta telefonoa duen zerrenda,
  NAN/Pasaporte, Atzerritarrak eta Gonbidapen-gutunen telefonoekin) ·
  [Polizia Nazionalaren ataria](https://www.policia.es/) ·
  [Sede elektronikoa](https://sede.policia.gob.es/portalCiudadano/_es/index.php) ·
  [Bulegoen bilatzailea](https://sede.policia.gob.es/portalCiudadano/_es/dependencias_localizador.php) ·
  [Salaketa birtualaren bulegoa](https://denuncias.policia.es/) ·
  [060 Administrazioa](https://administracion.gob.es/) (112, 060, 016).
- **Erreferentziazko pertsonak karguaren arabera, izen asmatutarik gabe:**
  kontsultatutako iturriek ez dute argitaratzen nor den bulego bakoitzaren
  arduraduna; horregatik `P01`–`P08` ilarek kargua izendatzen dute
  (buruzagitza, atzerritarrak…), pertsona bat ez. Balidatzaileak
  (`herramientas/validar-datos.py`) hori betearazten du.
- Lerro bakoitzak bere iturrizko URLa gordetzen du.
- ℹ️ Polizia Nazionala **ez** da La Pola Sieroko Udal Polizia (udalaren zerbitzu
  bereizia, beste telefonorekin).

- 📍 Komisaria: C/ Maestros Martín Galache s/n, 33510 La Pola Siero — ☎ 985 726 590
  (NAN/Pasaportea: 985 726 590 · Atzerritarrak: 985 726 590 ·
  Gonbidapen-gutunak: 985 726 590) · ☎ **091** · **112** larrialdietarako

> ⚠️ Erabili aurretik beti egiaztatu datua iturrian; tokiko telefonoak eta
> ordutegiak aipatutako 2026-12-10ko sede.policia.gob.es oharrarenak dira.

## Linux — Java ☕

Java 17+ behar da (`java -version`). Mavenik eta internetik gabe.

```bash
cd linux-java
./compilar.sh      # buscador.jar sortzen du javac-ekin
./probar.sh        # proba automatikoak
./ejecutar.sh --buscar galache
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interaktiboa: «extranjeria», «personas», «salir»
```

## Windows — .NET 🪟

.NET 8 SDK edo berriagoa behar da ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar extranjeria
publish\BuscadorPolNacPol.exe --listar --tipo servicio
```

.NET bertsioa multiplataforma da (kontsola): kode bera Linuxen ere
probatu daiteke `../windows-dotnet/probar.sh` scriptarekin.

## Aukerak (berdinak Java eta .NETen)

| Aukera | Zer egiten duen |
|---|---|
| `--buscar <testua...>` | Izen, kargu, telefono, helbide eta oharretan bilatzen du. Azentu eta maiuskula gabe; hitz anitzek guztiek etorri behar dute (AND). |
| `--listar [--tipo servicio\|persona]` | Guztia zerrendatzen du, edo zerbitzuak/bulegoak bakarrik / erreferentziazko pertsonak bakarrik. |
| `--tipo servicio\|persona` | Bilaketa bat iragazten du. |
| `--idioma es\|en\|eu\|ast` | Interfaz gaztelaniaz, ingelesez, euskaraz edo asturieraz (bable). |
| `--datos <bidea.csv>` | Beste CSV bat. Lehenespenez `../datos/contactos.csv` aurkitzen du. |
| `--exportar <fitxategia.csv> [kontsulta]` | Emaitza CSV gisa gordetzen du. |
| `--pruebas` (.NET bakarrik) | Proba automatikoak. Javan: `./probar.sh`. |
| `--ayuda` | Laguntza. Argumenturik gabe: modu interaktiboa. |

Irteera-kodeak: `0` ondo · `1` erabilera/datu errorea · `2` emaitzarik ez.

## Datuak eguneratzea

Editatu bakarrik `datos/contactos.csv` (`;` bereizgailua, 10 zutabe,
ikus gida), exekutatu `python3 herramientas/validar-datos.py` (JSONa
birsortzen du), eta kitto: bi programak fitxategi bera irakurtzen dute,
berriro konpilatu gabe.

## Ikasteko

Jarraitu [gida didaktikoa euskaraz](guia-didactica-eu.md).
GitHub⇄GitLab ispilu: [MIRROR.md](MIRROR.md).
