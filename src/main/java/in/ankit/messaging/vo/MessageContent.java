package in.ankit.messaging.vo;

import org.jilt.Builder;

@Builder
public class MessageContent {
    private MessageMediaContent media;
    private String text;
    private MessageType type;

    public MessageContent(MessageMediaContent messageMediaContent, String string, MessageType messageType) {
        this.setMedia(messageMediaContent);
        this.setText(string);
        this.setType(messageType);
    }

	public MessageMediaContent getMedia() {
		return media;
	}

	public void setMedia(MessageMediaContent media) {
		this.media = media;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public MessageType getType() {
		return type;
	}

	public void setType(MessageType type) {
		this.type = type;
	}
}