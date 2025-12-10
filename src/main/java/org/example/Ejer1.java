package org.example;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class Ejer1 {
    public static void main(String[] args) throws ParserConfigurationException, TransformerException {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        DOMImplementation impl = builder.getDOMImplementation();

        Document document = impl.createDocument(null, null, null);
        document.setXmlVersion("1.0");
        document.setXmlStandalone(true);

        Element modulos = document.createElement("Modulos");
        modulos.setAttribute("curso", "2ºDAM");
        document.appendChild(modulos);

        Element modulo = document.createElement("Modulo");
        modulo.setAttribute("codigo", "AD");

        Element nombre = document.createElement("Nombre");
        nombre.setTextContent("Acceso a Datos");

        Element tema = document.createElement("Tema");
        tema.setTextContent("Manejo de Ficheros");

        modulo.appendChild(nombre);
        modulo.appendChild(tema);
        modulos.appendChild(modulo);

        Source origen = new DOMSource(document);
        Result destino = new StreamResult(new File("modulos2.xml"));

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.transform(new DOMSource(document), new StreamResult(new File("modulos2.xml")));
        transformer.transform(origen, destino);


        System.out.println("Se ha creado el XML");

    }
}
