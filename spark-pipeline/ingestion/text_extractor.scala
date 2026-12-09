import numpy as np

# 3 chunks × 384‑dim embeddings (dummy values)
embeddings = np.random.rand(3, 384).astype("float32")
np.save("model/embeddings.npy", embeddings)