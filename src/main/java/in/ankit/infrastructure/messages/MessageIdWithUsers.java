package in.ankit.infrastructure.messages;

import java.util.List;

import in.ankit.messaging.user.vo.UserPublicId;

public record MessageIdWithUsers(ConversationViewedForNotification conversationViewedForNotification,
                                 List<UserPublicId> usersToNotify) {
}
