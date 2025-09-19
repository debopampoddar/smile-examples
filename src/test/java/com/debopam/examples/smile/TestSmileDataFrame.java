package com.debopam.examples.smile;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import smile.data.DataFrame;
import smile.data.vector.DoubleVector;
import smile.data.vector.IntVector;
import smile.data.vector.NullableDoubleVector;
import smile.data.vector.StringVector;
import smile.data.vector.ValueVector;

public class TestSmileDataFrame {
    static final Logger LOGGER = LoggerFactory.getLogger(TestSmileDataFrame.class);

    @Test
    public void createDataFrame() {
        DoubleVector doubleVector = ValueVector.of("Double Vector", 1.0, 2.0, Double.NaN);          // column with doubles
        IntVector intVector = ValueVector.of("Int Vector", 1, 2, 3);                    // column with ints
        StringVector stringVector = ValueVector.of("String Vector", "foo", "bar", "baz");     // column with strings
        ValueVector valueVector = ValueVector.nominal("Value Vector", "train", "test", "train"); // nominal/categorical data
        NullableDoubleVector nullableDoubleVector = ValueVector.ofNullable("Nullable Double Vector", 1.0, null, 3.0);

        DataFrame df = new DataFrame(doubleVector, intVector, stringVector, valueVector, nullableDoubleVector);
        LOGGER.info("Dataframe :{}", df);
        LOGGER.info("Dataframe schema :{}", df.schema());
        LOGGER.info("Dataframe summary field :{}", df.schema().field(0));
    }
}
