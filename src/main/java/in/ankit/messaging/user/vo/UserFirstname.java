package in.ankit.messaging.user.vo;

import in.ankit.exceptions.Assert;

public record UserFirstname(String value) {

    public UserFirstname {
        Assert.field(value, value).maxLength(255);
    }
}
