package org.example.hackathon_de06.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RAGService {
    private final PgVectorStore pgVectorStore;
    public String ingestDocument(String document) {
        Resource resource = new ClassPathResource("De06_EduProAcademy_ThongTin.pdf");
        if(!resource.exists()) {
            throw new IllegalArgumentException("File PDF không tồn tại trong thư mục resources.");
        }
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documentList = reader.get();
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .withMinChunkSizeChars(5)
                .withKeepSeparator(true)
                .withMaxNumChunks(10000)
                .build();
        List<Document> chunks = splitter.apply(documentList);
        pgVectorStore.accept(chunks);
        return "File PDF đã được ingest thành công và lưu vào cơ sở dữ liệu.";
    }
}
