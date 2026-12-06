package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdServiceHealthTest extends AbstractOpenStringEnumTest<GitLabCdServiceHealth> {

    GitLabCdServiceHealthTest() {
        super(
                GitLabCdServiceHealth.class,
                GitLabCdServiceHealth::of,
                GitLabCdServiceHealth::value,
                "unknown-value",
                GitLabCdServiceHealth.UNRECOGNIZED);
    }
}
