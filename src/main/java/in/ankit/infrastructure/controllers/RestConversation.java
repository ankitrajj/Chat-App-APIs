package in.ankit.infrastructure.controllers;

import fr.codecake.whatsappclone.infrastructure.primary.conversation.RestConversationBuilder;
import in.ankit.infrastructure.messages.RestMessage;
import in.ankit.messaging.dtos.Conversation;

import org.jilt.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record RestConversation(List<RestUserForConversation> members,
                               List<RestMessage> messages, String name, UUID publicId) {

    public static RestConversation from(Conversation conversation) {
        RestConversationBuilder restConversationBuilder = RestConversationBuilder.restConversation()
                .name(conversation.getConversationName().name())
                .publicId(conversation.getConversationPublicId().value())
                .members(RestUserForConversation.from(conversation.getMembers()));

        if (conversation.getMessages() != null) {
            restConversationBuilder.messages(RestMessage.from(conversation.getMessages()));
        }

        return restConversationBuilder.build();
    }

}
