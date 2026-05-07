package web.digital.human.ai;

import java.util.Map;

/**
 * @author znn
 */
public record ChatRequest(
        String conversationId, String question,
        Map<String, Object> extraBody) {
}