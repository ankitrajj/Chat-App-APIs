package in.ankit.infrastructure.controllers;

import fr.codecake.whatsappclone.infrastructure.primary.conversation.RestConversationToCreateBuilder;
import fr.codecake.whatsappclone.messaging.domain.message.aggregate.ConversationToCreateBuilder;
import in.ankit.messaging.dtos.ConversationToCreate;
import in.ankit.messaging.user.vo.UserPublicId;
import in.ankit.messaging.vo.ConversationName;

import org.jilt.Builder;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Builder
public record RestConversationToCreate(Set<UUID> members, String name) {

    public static ConversationToCreate toDomain(RestConversationToCreate restConversationToCreate) {
        @SuppressWarnings("unused")
		RestConversationToCreateBuilder restConversationToCreateBuilder = RestConversationToCreateBuilder.restConversationToCreate();

        Set<UserPublicId> userUUIDs = restConversationToCreate.members
                .stream()
                .map(UserPublicId::new)
                .collect(Collectors.toSet());

        return ConversationToCreateBuilder.conversationToCreate()
                .name(new ConversationName(restConversationToCreate.name()))
                .members(userUUIDs)
                .build();
    }
}
