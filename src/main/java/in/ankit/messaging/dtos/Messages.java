package in.ankit.messaging.dtos;

import java.util.List;

import in.ankit.exceptions.Assert;

public record Messages(List<Messages> messages) {
    public Messages {
        Assert.field("messages", messages).notNull().noNullElement();
    }
}
