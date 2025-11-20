package in.ankit.infrastructure.messages;

import in.ankit.messaging.dtos.Message;
import in.ankit.messaging.user.vo.UserPublicId;

import java.util.List;

public record MessageWithUsers(Message message, List<UserPublicId> userToNotify) {
}
