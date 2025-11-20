package in.ankit.messaging.dtos;

import in.ankit.exceptions.Assert;
import in.ankit.messaging.user.vo.AuthorityName;

import org.jilt.Builder;

@Builder
public class Authority {

    private AuthorityName name;

    public Authority(AuthorityName name) {
        Assert.notNull("name", name);
        this.name = name;
    }

    public AuthorityName getName() {
        return name;
    }
}
