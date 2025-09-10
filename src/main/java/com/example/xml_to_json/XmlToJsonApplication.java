package com.example.xml_to_json;

import com.example.xml_to_json.util.XmlToJsonConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootApplication
public class XmlToJsonApplication {

    private static final Logger log = LoggerFactory.getLogger(XmlToJsonApplication.class);

    public static void main(String[] args) {
		SpringApplication.run(XmlToJsonApplication.class, args);
	}

    @Autowired
    XmlToJsonConverter converter;
    @Component
    class InnerClass implements CommandLineRunner {

        @Override
        public void run(String... args) throws Exception {
            Path path = Paths.get("C:/Users/abhinav.nath/spring boot practice/xml-to-json/3rd Code Xml Data.txt");

            //reading xml content from a file
            log.info("Reading xml file from path: {}", path);
            String xmlData = Files.readString(path);
            log.info("Read xml data.");

            //converting xml to json
           log.info("Callin xmltojson converter method");
            String json = converter.convertXmlToJson(xmlData);
            log.info("Covnersion completed");

            //Final json
            log.info("Converted Json: {}", json);
        }
    }
}
