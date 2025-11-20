package in.ankit.messaging.vo;

import java.time.Instant;

import in.ankit.exceptions.Assert;

public record MessageSentTime(Instant date) {
    public MessageSentTime {
        Assert.field("date", date).notNull();
    }
}
