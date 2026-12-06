package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiConfigStatusTest extends AbstractOpenStringEnumTest<GitLabCiConfigStatus> {

    GitLabCiConfigStatusTest() {
        super(
                GitLabCiConfigStatus.class,
                GitLabCiConfigStatus::of,
                GitLabCiConfigStatus::value,
                "unknown-value",
                GitLabCiConfigStatus.UNRECOGNIZED);
    }
}
