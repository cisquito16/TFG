package org.example;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class Ejer2 {
    public static void main(String[] args) {
        try {
            //Profe aqui he tenido q meter la ruta absoluta porque no me cogia el Archivo "discos.xml"
            File archivo = new File("C:\\Users\\franl\\IdeaProjects\\ExamenTEMA1\\src\\main\\java\\org\\example\\discos.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(archivo);

            NodeList discos = document.getElementsByTagName("disco");

            for (int i = 0; i < discos.getLength(); i++) {
                Node nodo = discos.item(i);
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element disco = (Element) nodo;
                    String titulo = disco.getElementsByTagName("titulo").item(0).getTextContent();
                    String artista = disco.getElementsByTagName("artista").item(0).getTextContent();
                    String genero = disco.getElementsByTagName("genero").item(0).getTextContent();

                    System.out.println("Título: " + titulo);
                    System.out.println("Artista: " + artista);
                    System.out.println("Género: " + genero);
                    System.out.println("----------------------");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
