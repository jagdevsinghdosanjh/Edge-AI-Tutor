package preprocessing

import org.apache.spark.sql.DataFrame
import org.apache.spark.ml.feature.Tokenizer

object tokenizer {

  def tokenize(df: DataFrame): DataFrame = {
    val tokenizer = new Tokenizer()
      .setInputCol("clean_text")
      .setOutputCol("tokens")

    tokenizer.transform(df)
  }
}