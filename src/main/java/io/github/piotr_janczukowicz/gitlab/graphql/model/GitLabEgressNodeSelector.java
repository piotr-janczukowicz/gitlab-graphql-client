package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;

public interface GitLabEgressNodeSelector {

    BigInteger artifactsEgress();

    String date();

    BigInteger packagesEgress();

    BigInteger registryEgress();

    BigInteger repositoryEgress();

    BigInteger totalEgress();
}
