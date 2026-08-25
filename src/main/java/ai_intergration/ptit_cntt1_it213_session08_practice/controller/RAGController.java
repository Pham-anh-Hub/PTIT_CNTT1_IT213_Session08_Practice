package ai_intergration.ptit_cntt1_it213_session08_practice.controller;


import ai_intergration.ptit_cntt1_it213_session08_practice.model.dto.request.DocumentRequest;
import ai_intergration.ptit_cntt1_it213_session08_practice.service.RAGVector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/rag")
public class RAGController {
    @Autowired
    private RAGVector ragVector;

    @PostMapping("/add")
    public String importFile(@ModelAttribute DocumentRequest documentRequest){
        return ragVector.loadAndSaveDocument(documentRequest.getFile());
    }

    @PostMapping("/search")
    public String search(String keyword){
        return ragVector.searchDocument(keyword);
    }
}
