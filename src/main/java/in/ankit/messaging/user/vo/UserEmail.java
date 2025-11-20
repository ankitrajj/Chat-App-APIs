package in.ankit.messaging.user.vo;

import in.ankit.exceptions.Assert;

public record UserEmail(String value) {

    public UserEmail {
        Assert.field(value, value).maxLength(255);
    }
}
