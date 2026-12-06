package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCarStatusTest extends AbstractOpenStringEnumTest<GitLabCarStatus> {

    GitLabCarStatusTest() {
        super(
                GitLabCarStatus.class,
                GitLabCarStatus::of,
                GitLabCarStatus::value,
                "unknown-value",
                GitLabCarStatus.UNRECOGNIZED);
    }
}
