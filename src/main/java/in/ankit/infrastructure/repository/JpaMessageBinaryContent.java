package in.ankit.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.infrastructure.entity.MessageContentBinaryEntity;

public interface JpaMessageBinaryContent extends JpaRepository<MessageContentBinaryEntity, Long> {
}
