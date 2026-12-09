package training

import org.apache.spark.ml.Pipeline
import org.apache.spark.ml.feature.{Tokenizer, HashingTF}
import org.apache.spark.ml.regression.LinearRegression
import org.apache.spark.sql.DataFrame

object qa_model {

  def train(df: DataFrame): Pipeline = {
    val tokenizer = new Tokenizer().setInputCol(“chunk”).setOutputCol(“words”)
    val hashingTF = new HashingTF().setInputCol(“words”).setOutputCol(“features”)
    val lr = new LinearRegression().setLabelCol(“label”)

    new Pipeline().setStages(Array(tokenizer, hashingTF, lr))
  }
}
