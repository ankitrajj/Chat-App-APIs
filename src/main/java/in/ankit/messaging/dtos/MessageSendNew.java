package in.ankit.messaging.dtos;

import org.jilt.Builder;

import in.ankit.messaging.vo.ConversationPublicId;
import in.ankit.messaging.vo.MessageContent;

@Builder
public record MessageSendNew(ConversationPublicId conversationPublicId, MessageContent messageContent
                             ) {
}
