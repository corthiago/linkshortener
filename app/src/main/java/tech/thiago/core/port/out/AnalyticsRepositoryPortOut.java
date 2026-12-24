package tech.thiago.core.port.out;

import tech.thiago.core.domain.Link;

public interface AnalyticsRepositoryPortOut {

    void updateClickCount(Link link);

}
