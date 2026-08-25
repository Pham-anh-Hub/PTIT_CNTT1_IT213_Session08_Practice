package ai_intergration.ptit_cntt1_it213_session08_practice.model.dto.request;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ChatRequest {
    private String message;
    private String conversationId;
}
