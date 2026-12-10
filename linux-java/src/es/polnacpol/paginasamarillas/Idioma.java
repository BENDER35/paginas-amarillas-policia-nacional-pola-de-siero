package es.polnacpol.paginasamarillas;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Textos de la interfaz en español, inglés, euskera y asturiano (bable).
 * Los datos (denominaciones oficiales y cargos) permanecen en castellano
 * porque son nombres propios oficiales; la interfaz sí cambia de idioma.
 */
public final class Idioma {
    private final String codigo;
    private final Map<String, String> t;

    private Idioma(String codigo, Map<String, String> t) { this.codigo = codigo; this.t = t; }

    public String get(String clave) { return t.getOrDefault(clave, clave); }
    public String codigo() { return codigo; }

    public static Idioma de(String codigo) {
        String c = codigo == null ? "es" : codigo.toLowerCase();
        return switch (c) {
            case "en", "english" -> new Idioma("en", EN);
            case "eu", "euskera", "basque" -> new Idioma("eu", EU);
            case "ast", "bable", "asturiano", "asturian" -> new Idioma("ast", AST);
            default -> new Idioma("es", ES);
        };
    }

    /** Map.of solo admite 10 pares; este helper admite los que hagan falta. */
    static Map<String, String> crearMapa(String... pares) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < pares.length; i += 2) m.put(pares[i], pares[i + 1]);
        return Map.copyOf(m);
    }

    static final Map<String, String> ES = crearMapa(
        "titulo", "Páginas Amarillas de la Policía Nacional de La Pola Siero",
        "fuente", "Fuentes: listado oficial de dependencias policiales (sede.policia.gob.es, tipod=1) y webs oficiales policia.es / sede.policia.gob.es / denuncias.policia.es (consultado 2026-12-10). Comprueba siempre el dato en la fuente antes de usarlo.",
        "resultados", "resultados",
        "sinResultados", "Sin resultados para esa búsqueda. Prueba con menos palabras o con --listar.",
        "prompt", "buscar> ",
        "ayudaInter", "Escribe un término (ej: galache, extranjeria, dni, 091), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exportado a", "cargados", "contactos cargados",
        "uso", """
            Uso:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos ruta/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <texto...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <fichero.csv> [consulta...]
              java -jar buscador.jar --ayuda
            Sin argumentos arranca el modo interactivo. La búsqueda ignora
            acentos y mayúsculas: «poladesiero» encuentra a «La Pola Siero» y
            «extranjeria» encuentra a «Extranjería».
            """);

    static final Map<String, String> EN = crearMapa(
        "titulo", "Yellow Pages of the National Police of La Pola Siero",
        "fuente", "Sources: official list of police stations (sede.policia.gob.es, tipod=1) and the official sites policia.es / sede.policia.gob.es / denuncias.policia.es (checked 2026-12-10). Always verify the data at the source before use.",
        "resultados", "results",
        "sinResultados", "No results for that search. Try fewer words or --listar.",
        "prompt", "search> ",
        "ayudaInter", "Type a term (e.g. galache, extranjeria, dni, 091), 'listar', 'servicios', 'personas', 'ayuda' or 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exported to", "cargados", "contacts loaded",
        "uso", """
            Usage:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos path/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <text...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <file.csv> [query...]
              java -jar buscador.jar --ayuda
            With no arguments it starts interactive mode. Search ignores
            accents and case: "poladesiero" finds "La Pola Siero" and
            "extranjeria" finds "Extranjería".
            """);

    static final Map<String, String> EU = crearMapa(
        "titulo", "La Pola Sieroko Polizia Nazionalaren Orri Horiak",
        "fuente", "Iturriak: Polizia Nazionalaren mendekotasunen zerrenda ofiziala (sede.policia.gob.es, tipod=1) eta policia.es / sede.policia.gob.es / denuncias.policia.es webgune ofizialak (2026-12-10ean kontsultatuta). Erabili aurretik beti egiaztatu datua iturrian.",
        "resultados", "emaitza",
        "sinResultados", "Ez dago emaitzarik bilaketa horretarako. Saiatu hitz gutxiagorekin edo --listar aukerarekin.",
        "prompt", "bilatu> ",
        "ayudaInter", "Idatzi termino bat (adib. galache, extranjeria, dni, 091), 'listar', 'servicios', 'personas', 'ayuda' edo 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Esportatua hona", "cargados", "kontaktu kargatuak",
        "uso", """
            Erabilera:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos bidea/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <testua...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <fitxategia.csv> [kontsulta...]
              java -jar buscador.jar --ayuda
            Argumenturik gabe modu interaktiboa irekitzen da. Bilaketak
            azentuak eta maiuskulak alde batera uzten ditu: «poladesiero»
            hitzak «La Pola Siero» aurkitzen du.
            """);

    static final Map<String, String> AST = crearMapa(
        "titulo", "Páxines Marielles de la Policía Nacional de La Pola Siero",
        "fuente", "Fontes: llistáu oficial de dependencies policiales (sede.policia.gob.es, tipod=1) y webs oficiales policia.es / sede.policia.gob.es / denuncias.policia.es (consultáu'l 2026-12-10). Comprueba siempre'l datu na fonte enantes d'usalu.",
        "resultados", "resultaos",
        "sinResultados", "Ensin resultaos pa esa busqueda. Prueba con menos pallabres o con --listar.",
        "prompt", "buscar> ",
        "ayudaInter", "Escribi un términu (ex: galache, extranjeria, dni, 091), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exportáu a", "cargados", "contactos cargaos",
        "uso", """
            Usu:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos ruta/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <testu...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <ficheru.csv> [consulta...]
              java -jar buscador.jar --ayuda
            Ensin argumentos arranca'l mou interactivu. La busqueda
            ignora acentos y mayuscules: «poladesiero» atopa a «La Pola Siero».
            """);
}
