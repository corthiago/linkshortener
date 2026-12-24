package tech.thiago.core.usecase;

import org.springframework.stereotype.Component;
import tech.thiago.adapter.out.persistence.AnalyticsDynamoDbAdapterOut;
import tech.thiago.core.exception.LinkExpiredException;
import tech.thiago.core.exception.LinkNotFoundException;
import tech.thiago.core.port.in.RedirectPortIn;
import tech.thiago.core.port.out.LinkRepositoryPortOut;

import java.time.LocalDateTime;

@Component
public class RedirectUseCase implements RedirectPortIn {

    private final LinkRepositoryPortOut linkRepositoryPortOut;
    private final AnalyticsDynamoDbAdapterOut analyticsDynamoDbAdapterOut;

    public RedirectUseCase(LinkRepositoryPortOut linkRepositoryPortOut, AnalyticsDynamoDbAdapterOut analyticsDynamoDbAdapterOut) {
        this.linkRepositoryPortOut = linkRepositoryPortOut;
        this.analyticsDynamoDbAdapterOut = analyticsDynamoDbAdapterOut;
    }

    @Override
    public String execute(String linkId) {

        var link = linkRepositoryPortOut.findById(linkId)
                .orElseThrow(LinkNotFoundException::new);

        if(!link.isActive()){
            throw new LinkNotFoundException();
        }

        if(link.getExpirationDateTime().isBefore(LocalDateTime.now())){
            throw new LinkExpiredException();
        }

        analyticsDynamoDbAdapterOut.updateClickCount(link);

        return link.generateFullUrl();

    }

}
