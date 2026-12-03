package com.course.SpringAImode.Embeddings;


import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/semantic")
public class SemanticSearchController {

    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public SemanticSearchController(VectorStore vectorStore, EmbeddingModel embeddingModel) {

        this.vectorStore = vectorStore;
        this.embeddingModel = embeddingModel;
    }

    @GetMapping("/embed")
    public EmbeddingsResult embed(String text) {
        float[] vector = embeddingModel.embed(text);
        return new EmbeddingsResult(text, vector.length, vector);
    }

    @GetMapping("/similarity")
    public SimilarityResult similarity(@RequestParam String text1, @RequestParam String text2)
    {
        float[] vector1 = embeddingModel.embed(text1);
        float[] vector2 = embeddingModel.embed(text2);

        double similarity = SimpleVectorStore.EmbeddingMath.cosineSimilarity(vector1,vector2);
        return new SimilarityResult(text1,text2,similarity);
    }
}
