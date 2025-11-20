package in.ankit.infrastructure.messages;

import in.ankit.messaging.user.vo.UserPublicId;
import in.ankit.messaging.vo.ConversationPublicId;

import java.util.List;

public record ConversationIdWithUsers(ConversationPublicId conversationPublicId,
                                      List<UserPublicId> users) {
}
