package com.example.xml_to_json.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.InputStream;


@Slf4j
@Component
public class XmlToJsonConverter {
    public String convertXmlToJson(String xmlData) throws Exception {
        log.info("Starting XML to JSON conversion method");
        //Initializing XmlMapper for parsing xml
        log.info("Initializing Xml Mapper");
        XmlMapper xmlMapper = new XmlMapper();
       // Envelope envelope = xmlMapper.readValue(xmlData, Envelope.class);

        //Initialize objectMapper for JSON
        log.info("Initialize object mapper for json conversion");
        ObjectMapper jsonMapper = new ObjectMapper();

        //Convert XML String to InputStream for parsing
        log.info("Converting xml to inputstream");
        InputStream inputStream = new ByteArrayInputStream(xmlData.getBytes());

       //parse xml into jsonNode tree structure
        log.info("parsing inputstream into jsonNode");
        JsonNode node = xmlMapper.readTree(inputStream);

        //convert JsonNode to formatted Json string and return
        log.info("Conversion completed");
        return jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);
    }
}
