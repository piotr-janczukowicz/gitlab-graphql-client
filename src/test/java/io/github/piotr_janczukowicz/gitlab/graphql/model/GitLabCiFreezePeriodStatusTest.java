package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiFreezePeriodStatusTest extends AbstractOpenStringEnumTest<GitLabCiFreezePeriodStatus> {

    GitLabCiFreezePeriodStatusTest() {
        super(
                GitLabCiFreezePeriodStatus.class,
                GitLabCiFreezePeriodStatus::of,
                GitLabCiFreezePeriodStatus::value,
                "unknown-value",
                GitLabCiFreezePeriodStatus.UNRECOGNIZED);
    }
}
