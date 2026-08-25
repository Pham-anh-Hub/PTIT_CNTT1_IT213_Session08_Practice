package ai_intergration.ptit_cntt1_it213_session08_practice.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RAGVector {
    @Autowired
    private VectorStore vectorStore;


    public String loadAndSaveDocument(MultipartFile file){
        try{
            // C2: Sử dụng lưu tài liệu lên cloud
            Resource resource = file.getResource();
            TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resource);
            List<Document> documents = tikaDocumentReader.get();
            TokenTextSplitter tokenTextSplitter = TokenTextSplitter.builder().build();
            List<Document> chunkDocuments = tokenTextSplitter.split(documents);

            vectorStore.add(chunkDocuments);
            return "Thêm tài liệu dữ liệu vào hệ thống thành công";
        } catch (Exception e) {
            log.error(e.getMessage());
            return e.getMessage();
        }
    }

    public String searchDocument(String keyword){
        List<Document> documents = vectorStore.similaritySearch(
            SearchRequest.builder().topK(3).query(keyword).build()
        );
        return documents.stream().map(document -> document.getText()).collect(Collectors.joining("\n"));

    }

}
