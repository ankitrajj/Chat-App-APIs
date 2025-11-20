package in.ankit.messaging.repository;

import in.ankit.messaging.dtos.Conversation;
import in.ankit.messaging.dtos.Message;
import in.ankit.messaging.dtos.User;
import in.ankit.messaging.user.vo.UserPublicId;
import in.ankit.messaging.vo.ConversationPublicId;
import in.ankit.messaging.vo.MessageSendState;

import java.util.List;

public interface MessageRepository {

    Message save(Message message, User sender, Conversation conversation);

    int updateMessageSendState(ConversationPublicId conversationPublicId, UserPublicId userPublicId, MessageSendState state);

    List<Message> findMessageToUpdateSendState(ConversationPublicId conversationPublicId, UserPublicId userPublicId);

}
