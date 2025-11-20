package in.ankit.messaging.dtos;

import java.util.List;

import in.ankit.exceptions.Assert;

public record Conversations(List<Conversation> conversations) {

    public Conversations {
        Assert.field("conversations", conversations).notNull().noNullElement();
    }
}
