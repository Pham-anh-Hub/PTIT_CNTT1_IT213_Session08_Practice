package ai_intergration.ptit_cntt1_it213_session08_practice.controller;


import ai_intergration.ptit_cntt1_it213_session08_practice.model.dto.request.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    @Autowired
     private ChatClient chatClient;
    @Autowired
    private PgVectorStore vectorStore;

    @PostMapping
    public String chat(@RequestBody ChatRequest chatRequest){
        return chatClient.prompt()
                .user(chatRequest.getMessage())
                .advisors(advisorSpec -> advisorSpec.param("chat_request_conversation_id", chatRequest.getConversationId()))
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .call()
                .content();
    }
}
