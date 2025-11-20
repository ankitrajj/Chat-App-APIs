package in.ankit.infrastructure.user;

import fr.codecake.whatsappclone.infrastructure.primary.user.RestUserBuilder;
import in.ankit.messaging.dtos.User;

import org.jilt.Builder;

import java.util.Set;
import java.util.UUID;

@Builder
public record RestUser(Set<RestAuthority> authorities, 
		String email,
		String firstName, 
		String imageUrl,
		String lastName,
		UUID publicId
        ){

    public static RestUser from(User user) {
        RestUserBuilder restUserBuilder = RestUserBuilder.restUser();

        if(user.getImageUrl() != null) {
            restUserBuilder.imageUrl(user.getImageUrl().value());
        }

        return restUserBuilder
                .email(user.getEmail().value())
                .firstName(user.getFirstname().value())
                .lastName(user.getLastName().value())
                .publicId(user.getUserPublicId().value())
                .authorities(RestAuthority.fromSet(user.getAuthorities()))
                .build();
    }
}
