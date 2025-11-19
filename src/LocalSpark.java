import org.apache.spark.sql.RowFactory;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.types.StructType;

import java.util.Arrays;

public class LocalSpark {
    public static void main(String[] args) {

        SparkSession spark = SparkSession.builder()
                .appName("SparkAerospike")
                .master("local[*]")
                .config("aerospike.seedhost", "localhost")
                .config("aerospike.port", "3000")
                .config("aerospike.namespace", "test")
                .getOrCreate();

        System.out.println("Spark version: " + SparkSession.active().version());
        System.out.println("Scala: " + scala.util.Properties.versionString());

        Dataset<Row> df = spark.createDataFrame(
                Arrays.asList(
                        RowFactory.create(5, "Joe", 29),
                        RowFactory.create(6, "John", 35),
                        RowFactory.create(7, "Sam", 30),
                        RowFactory.create(8, "Ray", 31)
                ),
                new StructType()
                        .add("id", "int")
                        .add("name", "string")
                        .add("age", "int")
        );

        df.show();

        df.write()
                .format("aerospike")
                .option("aerospike.writeset", "employee")
                .option("aerospike.write-with-key", "id")
                .option("aerospike.write.mode", "create_only")
                .mode("append")
                .save();

        spark.stop();
    }
}
