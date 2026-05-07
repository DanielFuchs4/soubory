import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws ParserConfigurationException {

        /*
        try {
            // 1. Inicializace DOM parseru [cite: 13, 14, 15]
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // 2. Načtení souboru [cite: 16]
            File xmlFile = new File("src/filmy.xml");
            Document doc = builder.parse(xmlFile);

            // Normalizace dokumentu pro správné čtení [cite: 17]
            doc.getDocumentElement().normalize();

            // 3. Získání seznamu filmů [cite: 18]
            NodeList filmy = doc.getElementsByTagName("film");

            System.out.println("--- Seznam všech filmů ---");

            Element nejstarsiFilmEle = null;
            int nejstarsiRok = Integer.MAX_VALUE;

            for (int i = 0; i < filmy.getLength(); i++) {
                Node node = filmy.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element film = (Element) node;

                    // Extrakce dat z elementů [cite: 21]
                    String nazev = film.getElementsByTagName("nazev").item(0).getTextContent();
                    String reziser = film.getElementsByTagName("reziser").item(0).getTextContent();
                    int rok = Integer.parseInt(film.getElementsByTagName("rok").item(0).getTextContent());
                    double hodnoceni = Double.parseDouble(film.getElementsByTagName("hodnoceni").item(0).getTextContent());

                    // Úkol: Výpis všech filmů [cite: 6, 7]
                    System.out.println("Název: " + nazev + " | Režisér: " + reziser + " | Rok: " + rok + " | Hodnocení: " + hodnoceni);

                    // Úkol: Nejstarší film (logika pro pozdější výpis)
                    if (rok < nejstarsiRok) {
                        nejstarsiRok = rok;
                        nejstarsiFilmEle = film;
                    }
                }
            }

            // Úkol: Filtrování (Hodnocení > 8.5)
            System.out.println("\n--- Filmy s hodnocením > 8.5 ---");
            for (int i = 0; i < filmy.getLength(); i++) {
                Element film = (Element) filmy.item(i);
                double hodnoceni = Double.parseDouble(film.getElementsByTagName("hodnoceni").item(0).getTextContent());
                if (hodnoceni > 8.5) {
                    System.out.println(film.getElementsByTagName("nazev").item(0).getTextContent());
                }
            }

            // Úkol: Výpis nejstaršího filmu
            if (nejstarsiFilmEle != null) {
                System.out.println("\n--- Nejstarší film ---");
                String nazev = nejstarsiFilmEle.getElementsByTagName("nazev").item(0).getTextContent();
                System.out.println("Název: " + nazev + " | Rok: " + nejstarsiRok);
            }

        } catch (FileNotFoundException e) {
            // Ošetření chybějícího souboru
            System.err.println("Chyba: Soubor 'filmy.xml' nebyl nalezen.");
        } catch (Exception e) {
            // Ošetření ostatních výjimek (SAXException, ParserConfigurationException atd.) [cite: 11]
            System.err.println("Nastala chyba při zpracování XML: " + e.getMessage());
        }

         *///ukol1

                try {
                    List<Product> seznamProduktu = nactiSklad("sklad.xml");

                    // Analýza stavu skladu
                    System.out.println("--- Produkty k doplnění (méně než 5 ks) ---");
                    for (Product p : seznamProduktu) {
                        if (p.getPocet() < 5) {
                            String status = (p.getPocet() == 0) ? " - VYPRODANO" : "";
                            System.out.println(p.toString() + status);
                        }
                    }

                    // Výpočet celkové hodnoty
                    double celkovaHodnota = 0;
                    for (Product p : seznamProduktu) {
                        celkovaHodnota += p.getCena() * p.getPocet();
                    }

                    // Výpis zaokrouhlený na 2 desetinná místa [cite: 38]
                    System.out.println("\nCelková hodnota skladu: " + String.format("%.2f", celkovaHodnota));

                } catch (SkladException e) {
                    System.err.println("Chyba skladu: " + e.getMessage());
                } catch (Exception e) {
                    System.err.println("Neočekávaná chyba: " + e.getMessage());
                }
            }

            public static List<Product> nactiSklad(String cesta) throws SkladException {
                List<Product> produkty = new ArrayList<>();
                File soubor = new File(cesta);

                // Kontrola existence a prázdnoty souboru
                if (!soubor.exists()) {
                    throw new SkladException("Soubor " + cesta + " neexistuje!");
                }
                if (soubor.length() == 0) {
                    throw new SkladException("Soubor " + cesta + " je prázdný!");
                }

                try {
                    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                    DocumentBuilder builder = factory.newDocumentBuilder();
                    Document doc = builder.parse(soubor);
                    doc.getDocumentElement().normalize();

                    NodeList nList = doc.getElementsByTagName("produkt");

                    for (int i = 0; i < nList.getLength(); i++) {
                        Node nNode = nList.item(i);
                        if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element eElement = (Element) nNode;

                            // Čtení ID jako XML atributu
                            int id = Integer.parseInt(eElement.getAttribute("id"));
                            String nazev = eElement.getElementsByTagName("nazev").item(0).getTextContent();
                            double cena = Double.parseDouble(eElement.getElementsByTagName("cena").item(0).getTextContent());
                            int pocet = Integer.parseInt(eElement.getElementsByTagName("pocet").item(0).getTextContent());

                            produkty.add(new Product(id, nazev, cena, pocet));
                        }
                    }
                } catch (Exception e) {
                    throw new SkladException("Chyba při parsování XML: " + e.getMessage());
                }
                return produkty;
            }
        }



    }
}