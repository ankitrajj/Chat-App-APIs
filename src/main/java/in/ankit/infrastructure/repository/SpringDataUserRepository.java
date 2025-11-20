package in.ankit.infrastructure.repository;

import in.ankit.infrastructure.entity.UserEntity;
import in.ankit.messaging.dtos.User;
import in.ankit.messaging.repository.UserRepository;
import in.ankit.messaging.user.vo.UserEmail;
import in.ankit.messaging.user.vo.UserPublicId;
import in.ankit.messaging.vo.ConversationPublicId;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public class SpringDataUserRepository implements UserRepository {

    private final JpaUserRepository jpaUserRepository;

    public SpringDataUserRepository(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public void save(User user) {
        if (user.getDbId() != null) {
            Optional<UserEntity> userToUpdateOpt = jpaUserRepository.findById(user.getDbId());
            if (userToUpdateOpt.isPresent()) {
                UserEntity userToUpdate = userToUpdateOpt.get();
                userToUpdate.updateFromUser(user);
                jpaUserRepository.saveAndFlush(userToUpdate);
            }
        } else {
            jpaUserRepository.save(UserEntity.from(user));
        }
    }

    @Override
    public Optional<User> get(UserPublicId userPublicId) {
        return Optional.empty();
    }

    @Override
    public Optional<User> getOneByEmail(UserEmail userEmail) {
        return jpaUserRepository.findByEmail(userEmail.value())
                .map(UserEntity::toDomain);
    }

    @Override
    public List<User> getByPublicIds(Set<UserPublicId> userPublicIds) {
        List<UUID> rawPublicIds = userPublicIds.stream().map(UserPublicId::value).toList();
        return jpaUserRepository.findByPublicIdIn(rawPublicIds)
                .stream()
                .map(UserEntity::toDomain)
                .toList();
    }

    @Override
    public Page<User> search(Pageable pageable, String query) {
        return jpaUserRepository.search(pageable, query).map(UserEntity::toDomain);
    }

    @Override
    public int updateLastSeenByPublicId(UserPublicId userPublicId, Instant lastSeen) {
        return jpaUserRepository.updateLastSeen(userPublicId.value(), lastSeen);
    }

    @Override
    public List<User> getRecipientByConversationIdExcludingReader(ConversationPublicId conversationPublicId, UserPublicId readerPublicId) {
        return jpaUserRepository.findByConversationsPublicIdAndPublicIdIsNot(conversationPublicId.value(), readerPublicId.value())
                .stream().map(UserEntity::toDomain).toList();
    }

    @Override
    public Optional<User> getOneByPublicId(UserPublicId userPublicId) {
        return jpaUserRepository.findOneByPublicId(userPublicId.value())
                .map(UserEntity::toDomain);
    }
}
