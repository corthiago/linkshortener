package tech.thiago.core.usecase;

import org.springframework.stereotype.Component;
import tech.thiago.adapter.in.web.dto.ShortenLinkRequest;
import tech.thiago.adapter.in.web.dto.ShortenLinkResponse;
import tech.thiago.core.domain.Link;
import tech.thiago.core.exception.LinkAlreadyExistsException;
import tech.thiago.core.port.in.ShortenLinkPortIn;
import tech.thiago.core.port.out.LinkRepositoryPortOut;

@Component
public class ShortenLinkUseCase implements ShortenLinkPortIn {

    private final LinkRepositoryPortOut linkRepositoryPortOut;

    public ShortenLinkUseCase(LinkRepositoryPortOut linkRepositoryPortOut) {
        this.linkRepositoryPortOut = linkRepositoryPortOut;
    }

    @Override
    public ShortenLinkResponse execute(Link link) {

        var optLink = linkRepositoryPortOut.findById(link.getLinkId());

        if(optLink.isPresent()){
            throw new LinkAlreadyExistsException();
        }

        linkRepositoryPortOut.save(link);

        return new ShortenLinkResponse("http://localhost:3000/" + link.getLinkId() );

    }

}
