package in.ankit.messaging.user.vo;

import in.ankit.exceptions.Assert;

public record UserImageUrl(String value) {

    public UserImageUrl {
        Assert.field(value, value).maxLength(255);
    }
}
