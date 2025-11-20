package in.ankit.messaging.user.vo;

import in.ankit.exceptions.Assert;

public record UserLastName(String value) {

    public UserLastName {
        Assert.field(value, value).maxLength(255);
    }
}
