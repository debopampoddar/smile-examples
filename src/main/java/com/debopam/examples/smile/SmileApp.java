package com.debopam.examples.smile;

import org.apache.commons.csv.CSVFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import smile.data.DataFrame;
import smile.io.Read;

import java.net.URL;

public class SmileApp {
    static final Logger LOGGER = LoggerFactory.getLogger(SmileApp.class);

    public static void main(String[] args) throws Exception {
        // Load CSV file (replace with your actual data path)
        var csvFormat = CSVFormat.DEFAULT.withFirstRecordAsHeader();
        URL resource = SmileApp.class.getClassLoader().getResource("data/iris.csv");
        DataFrame df = Read.csv(resource.toURI().getPath(), csvFormat);

        // Print data structure and summary
        LOGGER.debug("Dataframe structure :{}", df.schema());
        LOGGER.info("Dataframe summary :{}", df.describe());
    }
}

