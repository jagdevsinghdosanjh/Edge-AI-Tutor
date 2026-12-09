package preprocessing

import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._

object chunker {

  def chunk(df: DataFrame, chunkSize: Int = 400): DataFrame = {
    val splitUDF = udf { text: String =>
      text.split(” “).grouped(chunkSize).map(_.mkString(” “)).toSeq
    }

    df.withColumn(“chunks”, splitUDF(col(“clean_text”)))
      .select(explode(col(“chunks”)).alias(“chunk”))
  }
}