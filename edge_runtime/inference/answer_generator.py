import onnxruntime as ort

class AnswerGenerator:
    def __init__(self, model_path):
        self.session = ort.InferenceSession(model_path)

    def generate(self, context, question):
        inputs = {
            “context”: context.encode(“utf-8”),
            “question”: question.encode(“utf-8”)
        }
        output = self.session.run(None, inputs)
        return output[0].decode(“utf-8”)
