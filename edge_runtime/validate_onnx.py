import onnx

onnx_model = onnx.load("edge_runtime/model/tutor_model.onnx")
onnx.checker.check_model(onnx_model)
print("Model is valid!")