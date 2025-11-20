package in.ankit.messaging.user.vo;

import in.ankit.exceptions.Assert;

public record AuthorityName(String name) {

    public AuthorityName {
        Assert.field("name", name).notNull();
    }
}
