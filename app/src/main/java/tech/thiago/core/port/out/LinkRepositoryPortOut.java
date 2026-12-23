package tech.thiago.core.port.out;

import tech.thiago.core.domain.Link;

import java.util.Optional;

public interface LinkRepositoryPortOut {

    Link save(Link link);

    Optional<Link> findById(String id);

}
