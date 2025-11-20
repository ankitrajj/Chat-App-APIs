package in.ankit.infrastructure.user;

import fr.codecake.whatsappclone.infrastructure.primary.user.RestSearchUserBuilder;
import in.ankit.messaging.dtos.User;

import org.jilt.Builder;

import java.util.UUID;

@Builder
public record RestSearchUser(String email,
                             String firstName,
                             String imageUrl,
                             String lastName,
                             UUID publicId) {

    public static RestSearchUser from(User user) {
        RestSearchUserBuilder restSearchUserBuilder = RestSearchUserBuilder.restSearchUser();

        if (user.getLastName() != null) {
            restSearchUserBuilder.lastName(user.getLastName().value());
        }

        if (user.getFirstname() != null) {
            restSearchUserBuilder.firstName(user.getFirstname().value());
        }

        if (user.getImageUrl() != null) {
            restSearchUserBuilder.imageUrl(user.getImageUrl().value());
        }

        return restSearchUserBuilder.email(user.getEmail().value())
                .publicId(user.getUserPublicId().value())
                .build();
    }
}
