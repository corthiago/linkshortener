package tech.thiago.core.usecase;

import org.springframework.stereotype.Component;
import tech.thiago.core.exception.LinkNotFoundException;
import tech.thiago.core.port.in.RedirectPortIn;
import tech.thiago.core.port.out.LinkRepositoryPortOut;

@Component
public class RedirectUseCase implements RedirectPortIn {

    private final LinkRepositoryPortOut linkRepositoryPortOut;

    public RedirectUseCase(LinkRepositoryPortOut linkRepositoryPortOut) {
        this.linkRepositoryPortOut = linkRepositoryPortOut;
    }

    @Override
    public String execute(String linkId) {

        var link = linkRepositoryPortOut.findById(linkId)
                .orElseThrow(LinkNotFoundException::new);

        return link.generateFullUrl();

    }

}
