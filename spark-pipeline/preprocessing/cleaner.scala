package preprocessing

import org.apache.spark.sql.{DataFrame}
import org.apache.spark.sql.functions._

object cleaner {

  def clean(df: DataFrame): DataFrame = {
    df.withColumn(“clean_text”,
      regexp_replace(col(“content”), “[^\\x00-\\x7F]”, “”)
    ).withColumn(“clean_text”,
      regexp_replace(col(“clean_text”), “\\s+”, ” “)
    )
  }
}