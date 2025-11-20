package in.ankit.messaging.vo;

import in.ankit.exceptions.Assert;

public record ConversationName(String name) {

    public ConversationName {
        Assert.field("name", name).minLength(3).maxLength(255);
    }
}
