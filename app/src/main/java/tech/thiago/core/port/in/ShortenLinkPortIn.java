package tech.thiago.core.port.in;

import tech.thiago.adapter.in.web.dto.ShortenLinkRequest;
import tech.thiago.adapter.in.web.dto.ShortenLinkResponse;
import tech.thiago.core.domain.Link;

public interface ShortenLinkPortIn {

    ShortenLinkResponse execute(Link link);

}
